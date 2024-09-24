package tacos.web.api;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport; // ResourceAssemblerSupport

import tacos.Ingredient;

class IngredientResourceAssembler
		extends RepresentationModelAssemblerSupport<Ingredient, IngredientResource> /* ResourceAssemblerSupport */ {

	public IngredientResourceAssembler() {
		super(IngredientController2.class, IngredientResource.class);
	}

	@Override
	public IngredientResource toModel(Ingredient ingredient) /* toResource */ {
		return createModelWithId(ingredient.getId(), ingredient); // createResourceWithId()
	}

	@Override
	protected IngredientResource instantiateModel(Ingredient ingredient) /* instantiateResource */ {
		return new IngredientResource(ingredient);
	}
}