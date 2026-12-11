package cesur.dam.g1.models;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "cita")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate fecha;

    private String motivo;

    @Column(nullable = false)
    private BigDecimal importe;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    /**
     * Muestra la cita con el nombre del cliente, no el cliente entero, para no entrar en bucle con Cliente.
     */
    @Override
    public String toString() {
        return "Cita{id=" + id + ", fecha=" + fecha + ", motivo='" + motivo + "', importe=" + importe
                + ", cliente=" + cliente.getNombre() + "}";
    }
}
