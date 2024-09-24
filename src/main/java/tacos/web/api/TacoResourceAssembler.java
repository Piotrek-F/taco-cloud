package tacos.web.api;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;

//import org.springframework.hateoas.mvc.ResourceAssemblerSupport;
import tacos.Taco;

public class TacoResourceAssembler
		extends RepresentationModelAssemblerSupport<Taco, TacoResource> /* ResourceAssemblerSupport */ {
	public TacoResourceAssembler() {
		super(DesignTacoController.class, TacoResource.class);
	}

	@Override
	protected TacoResource instantiateModel(Taco taco) /* instantiateResource() */ {
		return new TacoResource(taco);
	}

	@Override
	public TacoResource toModel(Taco taco) /* toResource() */ {
		return createModelWithId(taco.getId(), taco); // createResourceWithId()
	}
}