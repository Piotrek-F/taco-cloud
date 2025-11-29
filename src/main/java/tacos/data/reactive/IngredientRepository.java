package tacos.data.reactive;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;                     // For Spring Data MongoDB
import tacos.Ingredient;

@Repository
@CrossOrigin(origins = "*")     // For Spring Data MongoDB
public interface IngredientRepository extends ReactiveCrudRepository<Ingredient, String> {
}
