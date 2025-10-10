package cat.itacademy.s04.t02.n01.S04T02N01.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class Fruit {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @Positive(message = "La cantida tiene que ser mayor a 0")
    private int quantityKilos;
}
