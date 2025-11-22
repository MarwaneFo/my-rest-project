package ma.formation.rest.tpdatarest2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class Article {
    @Id
    @GeneratedValue
    Long id;
    @Column(nullable = false)
    String description;
    Double price;
    Double quantite;
    @ManyToOne
    @JoinColumn(name="categorie_id")
    Categorie categorie;

}
