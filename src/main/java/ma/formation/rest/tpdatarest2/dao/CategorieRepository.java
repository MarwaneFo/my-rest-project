package ma.formation.rest.tpdatarest2.dao;

import ma.formation.rest.tpdatarest2.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Collection;
@RepositoryRestResource(collectionResourceRel ="categories" ,path = "categorie")
public interface CategorieRepository extends JpaRepository<Categorie,Long>{

}