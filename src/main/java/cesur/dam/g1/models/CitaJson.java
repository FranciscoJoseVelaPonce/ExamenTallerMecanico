package cesur.dam.g1.models;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CitaJson(LocalDate fecha, String motivo, BigDecimal importe) {
}
