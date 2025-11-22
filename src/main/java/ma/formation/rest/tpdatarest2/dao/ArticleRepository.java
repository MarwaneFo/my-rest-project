package ma.formation.rest.tpdatarest2.dao;

import ma.formation.rest.tpdatarest2.domaine.ArticleDTO;
import ma.formation.rest.tpdatarest2.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "articles",path = "ecommerce",excerptProjection =  ArticleDTO.class)
public interface ArticleRepository extends JpaRepository<Article,Integer> {}