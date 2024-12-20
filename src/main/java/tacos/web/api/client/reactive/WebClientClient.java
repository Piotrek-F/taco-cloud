package tacos.web.api.client.reactive;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tacos.Ingredient;
import tacos.web.api.client.UknownIngredientException;

import java.time.Duration;

public class WebClientClient {

    @Autowired
    WebClient webClient;

    // Get

    public Mono<Ingredient> getIngredientById01(String ingredientId) {
        Mono<Ingredient> ingredient = WebClient.create()
                .get()
                .uri("http://localhost:8080/ingredients/{id}", ingredientId)
                .retrieve()
                .bodyToMono(Ingredient.class);

        ingredient.subscribe(i -> {
        });  // The body of the lambda method should contain instructions to process
        // ingredient contained in the Mono object.
        // Subscription is done before return. Maybe it's an error. Maybe it should be done after return by the client
        // of this method. It's done just like in the code in the book.
        return ingredient;
    }

    public Mono<Ingredient> getIngredientById02(String ingredientId) {
        Mono<Ingredient> ingredient = webClient
                .get()
                .uri("/ingredients/{id}", ingredientId)
                .retrieve()
                .bodyToMono(Ingredient.class);

        ingredient.subscribe(i -> {
        }); // See the comment in this place in the getIngredientById01() method.
        return ingredient;
    }

    public Mono<Ingredient> getIngredientById03(String ingredientId) {
        Mono<Ingredient> ingredientMono = webClient
                .get()
                .uri("/ingredients/{id}", ingredientId)
                .retrieve()
                .bodyToMono(Ingredient.class);

        ingredientMono.subscribe(
                ingredient -> {
                    // Taco ingredient handling
                },
                error -> {
                    // Error handling
                }); // See the comment in this place in the getIngredientById01() method.
        return ingredientMono;
    }

    public Mono<Ingredient> getIngredientById04(String ingredientId) {
        Mono<Ingredient> ingredientMono = webClient
                .get()
                .uri("/ingredients/{id}", ingredientId)
                .retrieve()
                .onStatus(HttpStatus::is4xxClientError,
                        response -> Mono.just(new UknownIngredientException()))
                .bodyToMono(Ingredient.class);

        ingredientMono.subscribe(
                ingredient -> {
                    // Taco ingredient handling
                },
                error -> {
                    // Error handling
                }); // See the comment in this place in the getIngredientById01() method.
        return ingredientMono;
    }

    public Mono<Ingredient> getIngredientById05(String ingredientId) {
        Mono<Ingredient> ingredientMono = webClient
                .get()
                .uri("/ingredients/{id}", ingredientId)
                .retrieve()
                .onStatus(status -> status == HttpStatus.NOT_FOUND,
                        response -> Mono.just(new UknownIngredientException()))
                .bodyToMono(Ingredient.class);

        ingredientMono.subscribe(
                ingredient -> {
                    // Taco ingredient handling
                },
                error -> {
                    // Error handling
                }); // See the comment in this place in the getIngredientById01() method.
        return ingredientMono;
    }

    public Mono<Ingredient> getIngredientById06(String ingredientId) {
        Mono<Ingredient> ingredientMono = webClient
                .get()
                .uri("/ingredients/{id}", ingredientId)
                .exchange()
                .flatMap(cr -> cr.bodyToMono(Ingredient.class));

        ingredientMono.subscribe(
                ingredient -> {
                    // Taco ingredient handling
                },
                error -> {
                    // Error handling
                }); // See the comment in this place in the getIngredientById01() method.
        return ingredientMono;
    }

    public Mono<Ingredient> getIngredientById07(String ingredientId) {
        Mono<Ingredient> ingredientMono = webClient
                .get()
                .uri("/ingredients/{id}", ingredientId)
                .exchange()
                .flatMap(cr -> {
                    if (cr.headers().header("X_UNAVAILABLE").contains("true")) {
                        return Mono.empty();
                    }
                    return Mono.just(cr);
                })
                .flatMap(cr -> cr.bodyToMono(Ingredient.class));

        ingredientMono.subscribe(
                ingredient -> {
                    // Taco ingredient handling
                },
                error -> {
                    // Error handling
                }); // See the comment in this place in the getIngredientById01() method.
        return ingredientMono;
    }

    public Flux<Ingredient> getIngredients01() {
        Flux<Ingredient> ingredients = WebClient.create()
                .get()
                .uri("http://localhost:8080/ingredients")
                .retrieve()
                .bodyToFlux(Ingredient.class);

        ingredients.subscribe(i -> {
        }); // See the comment in this place in the getIngredientById01() method.
        return ingredients;
    }

    public Flux<Ingredient> getIngredients02() {
        Flux<Ingredient> ingredients = WebClient.create()
                .get()
                .uri("http://localhost:8080/ingredients")
                .retrieve()
                .bodyToFlux(Ingredient.class);

        ingredients
                .timeout(Duration.ofSeconds(1))
                .subscribe(
                        i -> {
                        },
                        e -> {
                            // Error handling after the specified time has elapsed.
                        }); // See the comment in this place in the getIngredientById01() method.
        return ingredients;
    }

    // Post

    Mono<Ingredient> createIngredient(Mono<Ingredient> ingredientMono) {
        Mono<Ingredient> result = webClient
                .post()
                .uri("/ingredients")
                .body(ingredientMono, Ingredient.class)
                .retrieve()
                .bodyToMono(Ingredient.class);

        result.subscribe(i -> {
        }); // See the comment in this place in the getIngredientById01() method.
        return result;
    }

    Mono<Ingredient> createIngredient(Ingredient ingredient) {
        Mono<Ingredient> result = webClient
                .post()
                .uri("/ingredients")
                .syncBody(ingredient)
                .retrieve()
                .bodyToMono(Ingredient.class);

        result.subscribe(i -> {
        }); // See the comment in this place in the getIngredientById01() method.
        return result;
    }

    // Put

    void updateIngredient(Ingredient ingredient) {
        Mono<Void> result = webClient
                .put()
                .uri("/ingredients/{id}", ingredient.getId())
                .syncBody(ingredient)
                .retrieve()
                .bodyToMono(Void.class);

        result.subscribe(); // See the comment in this place in the getIngredientById01() method.
    }

    // Delete

    void deleteIngredient(String ingredientId) {
        Mono<Void> result = webClient
                .delete()
                .uri("/ingredients/{id}", ingredientId)
                .retrieve()
                .bodyToMono(Void.class);

        result.subscribe(); // See the comment in this place in the getIngredientById01() method.
    }
}
