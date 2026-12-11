package cesur.dam.g1.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String tipo;

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    @Column(name = "persona_contacto", nullable = false)
    private String personaContacto;

    @Column(name = "telefono_contacto")
    private String telefonoContacto;

    @Column(name = "ultima_cita")
    private LocalDate ultimaCita;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<Cita> citas = new ArrayList<>();

    /**
     * Añade la cita a la lista y le pone este cliente, para mantener los dos lados de la relación.
     */
    public void añadirCita(Cita cita) {
        cita.setCliente(this);
        citas.add(cita);
    }

    public void eliminarCita(Cita cita) {
        citas.remove(cita);
        cita.setCliente(null);
    }

    /**
     * Compara dos clientes sin la lista de citas, para no entrar en bucle con Cita.
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id) && Objects.equals(nombre, cliente.nombre)
                && Objects.equals(personaContacto, cliente.personaContacto);
    }
}
