package tacos.data.reactive;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import tacos.Ingredient;

public interface IngredientRepository extends ReactiveCrudRepository<Ingredient, String> {

}
