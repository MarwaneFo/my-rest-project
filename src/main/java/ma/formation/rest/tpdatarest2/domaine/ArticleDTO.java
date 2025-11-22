package ma.formation.rest.tpdatarest2.domaine;

import ma.formation.rest.tpdatarest2.model.Article;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "ArticleDTO", types = {Article.class})
public interface ArticleDTO {

    @Value("#{target.price}")
    Double getPrice();

    @Value("#{target.description}")
 String getDesc();
    @Value("#{target.quantite}")
 String getquantite();

}
