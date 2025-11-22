package ma.formation.rest.tpdatarest2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Categorie {
    @Id
    @GeneratedValue
 private Long id;
private String description;
    @OneToMany(mappedBy = "categorie",cascade = CascadeType.ALL)
private List<Article> articles=new ArrayList<>();
private void addArticle(Article article){
    article.setCategorie(this);
    articles.add(article);
}


}
