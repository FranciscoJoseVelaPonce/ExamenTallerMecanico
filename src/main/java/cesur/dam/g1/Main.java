package cesur.dam.g1;

import cesur.dam.g1.models.ClienteJson;
import cesur.dam.g1.service.FicherosService;

import java.time.LocalDate;
import java.util.List;

public class Main {
    static void main() {

        FicherosService ficheros = new FicherosService();

        System.out.println("-".repeat(80));
        System.out.println("H1 leerClientes");

        List<ClienteJson> clientes = ficheros.leerClientes("clientes.json");
        clientes.forEach(System.out::println);

    }
}
