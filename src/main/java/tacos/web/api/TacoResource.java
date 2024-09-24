package tacos.web.api;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.hateoas.RepresentationModel; // ResourceSupport 
import org.springframework.hateoas.server.core.Relation;

import lombok.Getter;
import tacos.Taco;

@Relation(value="taco", collectionRelation="tacos")
public class TacoResource extends RepresentationModel<RepresentationModel<?>> /* ResourceSupport */ {
	private static final IngredientResourceAssembler ingredientAssembler = new IngredientResourceAssembler();
	@Getter
	private final String name;
	@Getter
	private final Date createdAt;
	@Getter
	private final List<IngredientResource> ingredients = new ArrayList<>();

	public TacoResource(Taco taco) {
		this.name = taco.getName();
		this.createdAt = taco.getCreatedAt();
		ingredientAssembler.toCollectionModel(taco.getIngredients()).iterator().forEachRemaining(this.ingredients::add);
	}
}