package cesur.dam.g1.service;

import cesur.dam.g1.models.CitaJson;
import cesur.dam.g1.models.ClienteJson;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FicherosService {

    private final ObjectMapper mapper;

    public FicherosService() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public List<ClienteJson> leerClientes(String ruta) {
        try {
            ClienteJson[] clientes = mapper.readValue(new File(ruta), ClienteJson[].class);
            return List.of(clientes);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * H2. Escribe en un fichero las citas de un día, ordenadas por nombre de cliente.
     * Cada línea empieza por el nombre del cliente, así que al ordenar las líneas quedan ordenadas por cliente.
     * Si ese día no hay citas, el fichero se crea igualmente y lo indica.
     *
     * @param clientes clientes leídos en la H1
     * @param fecha día de la agenda
     * @return nombre del fichero generado
     */
    public String generarAgenda(List<ClienteJson> clientes, LocalDate fecha) {
        List<String> citasDelDia = new ArrayList<>();
        for (ClienteJson cliente : clientes) {
            for (CitaJson cita : cliente.citas()) {
                if (cita.fecha().equals(fecha)) {
                    citasDelDia.add(cliente.nombre() + " - " + cita.motivo());
                }
            }
        }
        Collections.sort(citasDelDia);

        List<String> lineas = new ArrayList<>();
        lineas.add("AGENDA DEL " + fecha);
        lineas.add("=====================");
        if (citasDelDia.isEmpty()) {
            lineas.add("No hay citas para este día");
        } else {
            lineas.addAll(citasDelDia);
        }
        lineas.add("");
        lineas.add("Total de citas: " + citasDelDia.size());

        String fichero = "agenda_" + fecha + ".txt";
        try {
            Files.write(Path.of(fichero), lineas);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return fichero;
    }
}
