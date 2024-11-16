package tacos;

import static org.mockito.Mockito.*;

import java.util.*;

import org.junit.jupiter.api.Test;
//import org.junit.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import tacos.Ingredient.Type;
import tacos.data.OrderRepository;
import tacos.data.TacoRepository;
import tacos.web.api.DesignTacoController;

public class DesignTacoControllerTest {
    @Test
    public void shouldReturnRecentTacos() {
        Taco[] tacos = {
                testTaco(1L), testTaco(2L),
                testTaco(3L), testTaco(4L),
                testTaco(5L), testTaco(6L),
                testTaco(7L), testTaco(8L),
                testTaco(9L), testTaco(10L),
                testTaco(11L), testTaco(12L),
                testTaco(13L), testTaco(14L),
                testTaco(15L), testTaco(16L)};
        Flux<Taco> tacoFlux = Flux.just(tacos);

        TacoRepository tacoRepo = Mockito.mock(TacoRepository.class);
        when(tacoRepo.findAll()).thenReturn(tacoFlux);

        OrderRepository orderRepository = Mockito.mock(OrderRepository.class);

        WebTestClient testClient = WebTestClient.bindToController(
                new DesignTacoController(tacoRepo, orderRepository)).build();

        testClient.get().uri("/design/recent")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                    .jsonPath("$").isArray()
                    .jsonPath("$").isNotEmpty()
                    .jsonPath("$[0].id").isEqualTo(tacos[0].getId().toString())
                    .jsonPath("$[0].name").isEqualTo("Taco 1")
                    .jsonPath("$[1].id").isEqualTo(tacos[1].getId().toString())
                    .jsonPath("$[1].name").isEqualTo("Taco 2")
                    .jsonPath("$[11].id").isEqualTo(tacos[11].getId().toString())
                    .jsonPath("$[11].name").isEqualTo("Taco 12")
                    .jsonPath("$[12]").doesNotExist();

        testClient.get().uri("/design/recent")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Taco.class)
                .contains(Arrays.copyOf(tacos, 12));
    }

    private Taco testTaco(Long number) {
        Taco taco = new Taco();
        taco.setId(Long.parseLong(UUID.randomUUID().toString()));
        taco.setName("Taco " + number);
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("INGA", "Ingredient A", Type.WRAP));
        ingredients.add(new Ingredient("INGB", "Ingredient B", Type.PROTEIN));
        taco.setIngredients(ingredients);
        return taco;
    }
}
