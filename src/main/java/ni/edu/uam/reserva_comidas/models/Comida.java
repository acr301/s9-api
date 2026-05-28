package ni.edu.uam.reserva_comidas.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "comidas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Comida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comida")
    private Long id;

    @Column(name = "nombre_comida", nullable = false, length = 255)
    private String nombre;

    @Column(name = "descripcion_comida", nullable = false, length = 500)
    private String descripcion;

    @Column(name = "costo_comida", nullable = false)
    private double costo;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;
}
