package tacos.web.api.reactive;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import tacos.Ingredient;
import tacos.data.reactive.IngredientRepository;


@RestController
@RequestMapping(path = "/ingredients", produces = "application/json")
public class IngredientController {
    @Autowired
    IngredientRepository repo;

    @GetMapping
    public Flux<Ingredient> allIngredients() {
        return repo.findAll();
    }
}
