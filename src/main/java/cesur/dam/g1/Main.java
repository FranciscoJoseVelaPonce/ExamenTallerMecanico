package cesur.dam.g1;

import cesur.dam.g1.models.Cita;
import cesur.dam.g1.models.Cliente;
import cesur.dam.g1.models.ClienteJson;
import cesur.dam.g1.service.FicherosService;
import cesur.dam.g1.service.HibernateService;
import cesur.dam.g1.service.JdbcService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    static void main() {

        FicherosService ficheros = new FicherosService();
        JdbcService jdbc = new JdbcService();
        HibernateService hibernate = new HibernateService();

        System.out.println("-".repeat(80));
        System.out.println("H1 leerClientes");

        List<ClienteJson> clientes = ficheros.leerClientes("clientes.json");
        clientes.forEach(System.out::println);

        System.out.println("-".repeat(80));
        System.out.println("H2 generarAgenda");

        System.out.println("Generado: " + ficheros.generarAgenda(clientes, LocalDate.of(2025, 3, 5)));
        System.out.println("Generado: " + ficheros.generarAgenda(clientes, LocalDate.of(2025, 1, 1)));

        System.out.println("-".repeat(80));
        System.out.println("H3 importarClientes");

        System.out.println("Insertados: " + jdbc.importarClientes(clientes));
        System.out.println("Insertados la segunda vez: " + jdbc.importarClientes(clientes));

        System.out.println("-".repeat(80));
        System.out.println("H4 registrarCita");

        System.out.println(jdbc.registrarCita(1, LocalDate.of(2025, 5, 20), "Cambio de embrague", new BigDecimal("450.00")));
        System.out.println(jdbc.registrarCita(9999, LocalDate.of(2025, 5, 20), "Cliente que no existe", new BigDecimal("10.00")));

        System.out.println("-".repeat(80));
        System.out.println("H5 facturacionPorCliente");

        jdbc.facturacionPorCliente().forEach((id, total) -> System.out.println("Cliente " + id + ": " + total + " €"));

        System.out.println("-".repeat(80));
        System.out.println("H6 guardarClienteConCitas");

        Cliente nuevo = new Cliente();
        nuevo.setNombre("Autoescuela Sur");
        nuevo.setTipo("Empresa");
        nuevo.setFechaAlta(LocalDate.now());
        nuevo.setPersonaContacto("Ana Sur");
        nuevo.setTelefonoContacto("600555666");

        Cita c1 = new Cita();
        c1.setFecha(LocalDate.of(2025, 6, 1));
        c1.setMotivo("Revisión ITV");
        c1.setImporte(new BigDecimal("90.00"));
        nuevo.añadirCita(c1);

        Cita c2 = new Cita();
        c2.setFecha(LocalDate.of(2025, 6, 2));
        c2.setMotivo("Cambio de correa");
        c2.setImporte(new BigDecimal("300.00"));
        nuevo.añadirCita(c2);

        hibernate.guardarClienteConCitas(nuevo);
        System.out.println(nuevo);

        System.out.println("-".repeat(80));
        System.out.println("H7 buscarFichaCompleta");

        System.out.println(hibernate.buscarFichaCompleta(nuevo.getId()));
        System.out.println(hibernate.buscarFichaCompleta(9999));

        System.out.println("-".repeat(80));
        System.out.println("H8 moverCita");

        System.out.println("Movido: " + hibernate.moverCita(c2.getId(), 1));
        System.out.println(hibernate.buscarFichaCompleta(nuevo.getId()));
        System.out.println(hibernate.buscarFichaCompleta(1));
        System.out.println("Movido: " + hibernate.moverCita(9999, 1));
        System.out.println("Movido: " + hibernate.moverCita(c1.getId(), 9999));

        System.out.println("-".repeat(80));
        System.out.println("H9 citasCaras");

        for (Cita cita : hibernate.citasCaras(new BigDecimal("100"))) {
            System.out.println(cita.getFecha() + " | " + cita.getMotivo() + " | " + cita.getImporte() + " € | "
                    + cita.getCliente().getNombre() + " | " + cita.getCliente().getPersonaContacto());
        }
    }
}
