package tacos.web.api.client;

import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tacos.Ingredient;

public class WebClientClient {

    // Get

    public void getIngredientById(String ingredientId) {
        Mono<Ingredient> ingredient = WebClient.create()
                .get()
                .uri("http://localhost:8080/ingredients/{id}", ingredientId)
                .retrieve()
                .bodyToMono(Ingredient.class);

        ingredient.subscribe(i -> {});  // The body of the lambda method should contain instructions to process
                                        // ingredient contained in the Mono object.
    }

    public void getIngredients() {
        Flux<Ingredient> ingredients = WebClient.create()
                .get()
                .uri("http://localhost:8080/ingredients")
                .retrieve()
                .bodyToFlux(Ingredient.class);

        ingredients.subscribe(i -> {});
    }
}
