package cesur.dam.g1;

import cesur.dam.g1.models.ClienteJson;
import cesur.dam.g1.service.FicherosService;
import cesur.dam.g1.service.JdbcService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    static void main() {

        FicherosService ficheros = new FicherosService();
        JdbcService jdbc = new JdbcService();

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

    }
}
