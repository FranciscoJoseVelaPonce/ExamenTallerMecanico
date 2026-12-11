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
}
