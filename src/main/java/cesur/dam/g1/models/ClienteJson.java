package cesur.dam.g1.models;

import java.time.LocalDate;
import java.util.List;

public record ClienteJson(String nombre, String tipo, LocalDate fechaAlta, String personaContacto,
                          String telefonoContacto, List<CitaJson> citas) {
}
