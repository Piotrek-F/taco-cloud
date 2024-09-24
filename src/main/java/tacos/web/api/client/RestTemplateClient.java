package tacos.web.api.client;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import lombok.extern.slf4j.Slf4j;
import tacos.Ingredient;

/**
 * 
 * @author piotr
 * 
 * Class that does not exist in the book but is created to contain methods using RestTemplate class presented
 * in section 7.1 of the book.
 * 
 */
@Slf4j
public class RestTemplateClient {
	RestTemplate rest = new RestTemplate();

	// Get

	public Ingredient getIngredientById01(String ingredientId) {
		return rest.getForObject("http://localhost:8080/ingredients/{id}", Ingredient.class, ingredientId);
	}

	public Ingredient getIngredientById02(String ingredientId) {
		Map<String, String> urlVariables = new HashMap<>();
		urlVariables.put("id", ingredientId);
		return rest.getForObject("http://localhost:8080/ingredients/{id}", Ingredient.class, urlVariables);
	}

	public Ingredient getIngredientById03(String ingredientId) {
		Map<String, String> urlVariables = new HashMap<>();
		urlVariables.put("id", ingredientId);
		URI url = UriComponentsBuilder
				.fromHttpUrl("http://localhost:8080/ingredients/{id}")
				.build(urlVariables);
		return rest.getForObject(url, Ingredient.class);
	}

	public Ingredient getIngredientById04(String ingredientId) {
		ResponseEntity<Ingredient> responseEntity = rest.getForEntity("http://localhost:8080/ingredients/{id}",
				Ingredient.class, ingredientId);
		log.info("Data i godzina pobrania zasobu: " + responseEntity.getHeaders().getDate());

		return responseEntity.getBody();
	}

	// Put

	public void updateIngredient(Ingredient ingredient) {
		rest.put("http://localhost:8080/ingredients/{id}", ingredient, ingredient.getId());
	}

	// Delete

	public void deleteIngredient(Ingredient ingredient) {
		rest.delete("http://localhost:8080/ingredients/{id}", ingredient.getId());
	}

	// Post

	public Ingredient createIngredient01(Ingredient ingredient) {
		return rest.postForObject("http://localhost:8080/ingredients", ingredient, Ingredient.class);
	}

	public URI createIngredient02(Ingredient ingredient) {
		return rest.postForLocation("http://localhost:8080/ingredients", ingredient);
	}

	public Ingredient createIngredient03(Ingredient ingredient) {
		ResponseEntity<Ingredient> responseEntity = rest.postForEntity("http://localhost:8080/ingredients", ingredient,
				Ingredient.class);
		log.info("Nowy zasób został utworzony pod adresem " + responseEntity.getHeaders().getLocation());
		return responseEntity.getBody();
	}
}
