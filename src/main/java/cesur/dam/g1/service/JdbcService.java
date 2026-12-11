package cesur.dam.g1.service;

import cesur.dam.g1.models.CitaJson;
import cesur.dam.g1.models.ClienteJson;
import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JdbcService {

    private final DataSource ds;

    public JdbcService() {
        MysqlDataSource mysql = new MysqlDataSource();
        mysql.setURL("jdbc:mysql://localhost:3308/taller_clientes");
        mysql.setUser("root");
        mysql.setPassword("pwd");
        this.ds = mysql;
    }

    /**
     * H3. Inserta los clientes del JSON (con sus citas) que no existan ya en la base de datos.
     * Un cliente existe si coinciden nombre y persona de contacto, así que la segunda vez inserta 0.
     *
     * @param clientes clientes leídos del JSON
     * @return número de clientes insertados
     */
    public int importarClientes(List<ClienteJson> clientes) {
        String sqlExiste = "select id from cliente where nombre = ? and persona_contacto = ?";
        String sqlCliente = "insert into cliente (nombre, tipo, fecha_alta, persona_contacto, telefono_contacto) values (?,?,?,?,?)";
        String sqlCita = "insert into cita (fecha, motivo, importe, cliente_id) values (?,?,?,?)";
        int insertados = 0;

        try (Connection conn = ds.getConnection();
             PreparedStatement pstExiste = conn.prepareStatement(sqlExiste);
             PreparedStatement pstCliente = conn.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement pstCita = conn.prepareStatement(sqlCita)) {

            for (ClienteJson c : clientes) {
                pstExiste.setString(1, c.nombre());
                pstExiste.setString(2, c.personaContacto());
                try (ResultSet rs = pstExiste.executeQuery()) {
                    if (rs.next()) {
                        continue;
                    }
                }

                pstCliente.setString(1, c.nombre());
                pstCliente.setString(2, c.tipo());
                pstCliente.setDate(3, Date.valueOf(c.fechaAlta()));
                pstCliente.setString(4, c.personaContacto());
                pstCliente.setString(5, c.telefonoContacto());
                pstCliente.executeUpdate();

                int idCliente = 0;
                try (ResultSet rs = pstCliente.getGeneratedKeys()) {
                    if (rs.next()) {
                        idCliente = rs.getInt(1);
                    }
                }

                for (CitaJson cita : c.citas()) {
                    pstCita.setDate(1, Date.valueOf(cita.fecha()));
                    pstCita.setString(2, cita.motivo());
                    pstCita.setBigDecimal(3, cita.importe());
                    pstCita.setInt(4, idCliente);
                    pstCita.executeUpdate();
                }
                insertados++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return insertados;
    }

    /**
     * H4. Registra una cita y actualiza la ultima_cita del cliente en una transacción:
     * o se hacen las dos operaciones o ninguna.
     *
     * @return true si se registró, false si el cliente no existe (rollback)
     */
    public boolean registrarCita(int idCliente, LocalDate fecha, String motivo, BigDecimal importe) {
        String sqlUltima = "update cliente set ultima_cita = ? where id = ?";
        String sqlCita = "insert into cita (fecha, motivo, importe, cliente_id) values (?,?,?,?)";

        try (Connection conn = ds.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pstUltima = conn.prepareStatement(sqlUltima);
                 PreparedStatement pstCita = conn.prepareStatement(sqlCita)) {

                pstUltima.setDate(1, Date.valueOf(fecha));
                pstUltima.setInt(2, idCliente);
                if (pstUltima.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }

                pstCita.setDate(1, Date.valueOf(fecha));
                pstCita.setString(2, motivo);
                pstCita.setBigDecimal(3, importe);
                pstCita.setInt(4, idCliente);
                pstCita.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw new RuntimeException(e);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<Integer, BigDecimal> facturacionPorCliente() {
        String sql = "select cliente_id, sum(importe) as total from cita group by cliente_id";
        Map<Integer, BigDecimal> resultado = new HashMap<>();

        try (Connection conn = ds.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                resultado.put(rs.getInt("cliente_id"), rs.getBigDecimal("total"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return resultado;
    }
}
