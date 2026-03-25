package Main.Entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "coins")
@Data
public class Coin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String symbol;

    private String name;
}
