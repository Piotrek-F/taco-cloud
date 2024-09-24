package tacos.web.api.client;

import java.net.URI;
import java.util.Collection;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.hateoas.client.Traverson;
import org.springframework.web.client.RestTemplate;

import tacos.Ingredient;
import tacos.Taco;

public class TraversonClient {
	Traverson traverson = new Traverson(URI.create("http://localhost:8080/api"), MediaTypes.HAL_JSON);
	RestTemplate rest = new RestTemplate();

//	public void traverse01() {
//		ParameterizedTypeReference<Resources<Ingredient>> ingredientType =
//				new ParameterizedTypeReference<Resources<Ingredient>>() {};
//				Resources<Ingredient> ingredientRes =
//				traverson
//				.follow("ingredients")
//				.toObject(ingredientType);
//				Collection<Ingredient> ingredients = ingredientRes.getContent();
//	}

	public void traverse01() {
		ParameterizedTypeReference<CollectionModel<Ingredient>> ingredientType = new ParameterizedTypeReference<CollectionModel<Ingredient>>() {
		};
		CollectionModel<Ingredient> ingredientRes = traverson
				.follow("ingredients")
				.toObject(ingredientType);
		Collection<Ingredient> ingredients = ingredientRes.getContent();
	}

//	public void traverse02() {
//		ParameterizedTypeReference<Resources<Taco>> tacoType =
//				new ParameterizedTypeReference<Resources<Taco>>() {};
//				Resources<Taco> tacoRes =
//				traverson
//				.follow("tacos")
//				.follow("recents")
//				.toObject(tacoType);
//				Collection<Taco> tacos = tacoRes.getContent();
//	}

	public void traverse02() {
		ParameterizedTypeReference<CollectionModel<Taco>> tacoType = new ParameterizedTypeReference<CollectionModel<Taco>>() {
		};
		CollectionModel<Taco> tacoRes = traverson
				.follow("tacos")
				.follow("recents") // .follow("tacos", "recents")
				.toObject(tacoType);
		Collection<Taco> tacos = tacoRes.getContent();
	}

	private Ingredient addIngredient(Ingredient ingredient) {
		String ingredientsUrl = traverson
				.follow("ingredients")
				.asLink()
				.getHref();

		return rest.postForObject(ingredientsUrl, ingredient, Ingredient.class);
	}
}
