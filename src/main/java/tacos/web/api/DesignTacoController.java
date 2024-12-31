package tacos.web.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.hateoas.CollectionModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*; // ControllerLinkBuilder
//import org.springframework.hateoas.EntityLinks;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tacos.Order;
import tacos.Taco;
import tacos.data.OrderRepository;
import tacos.data.reactive.TacoRepository;

@RestController
@RequestMapping(path = "/design", produces = "application/json")
@CrossOrigin(origins = "*")
public class DesignTacoController {

	private TacoRepository tacoRepo;
	private OrderRepository repo;

	@Autowired
//	EntityLinks entityLinks;

	public DesignTacoController(TacoRepository tacoRepo, OrderRepository orderRepo) {
		this.tacoRepo = tacoRepo;
		this.repo = orderRepo;
	}

	/*
	 @GetMapping("/recent") 
	 public Iterable<Taco> recentTacos() { 
		 PageRequest page = PageRequest.of(0, 12, Sort.by("createdAt").descending()); 
		 return tacoRepo.findAll(page); 
	 }
	 */

	/*
	@GetMapping("/recent")
	public Resources<Resource<Taco>> recentTacos() {
		PageRequest page = PageRequest.of(0, 12, Sort.by("createdAt").descending());
		List<Taco> tacos = tacoRepo.findAll(page).getContent();
		Resources<Resource<Taco>> recentResources = Resources.wrap(tacos);
		recentResources.add(new Link("http://localhost:8080/design/recent", "recents"));
		return recentResources;
	}
	*/
	
	/*
	@GetMapping("/recent")
	public Resources<TacoResource> recentTacos() {
		PageRequest page = PageRequest.of(0, 12, Sort.by("createdAt").descending());
		List<Taco> tacos = tacoRepo.findAll(page).getContent();
		List<TacoResource> tacoResources = new TacoResourceAssembler().toResources(tacos);
		Resources<TacoResource> recentResources = new Resources<TacoResource>(tacoResources);
		recentResources.add(linkTo(methodOn(DesignTacoController.class).recentTacos())
			.withRel("recents"));
		return recentResources;
	}
	*/

	/*
	 * The last version of the method for non-reactive version of controller.
	 *
	@GetMapping("/recent")
	// Resources<>
	public CollectionModel<TacoResource>  recentTacos() {
		PageRequest page = PageRequest.of(0, 12, Sort.by("createdAt").descending());
		Iterable<Taco> tacos = tacoRepo.findAll(page);
		// Resources<>
		CollectionModel<TacoResource>  recentResources = new TacoResourceAssembler()
				.toCollectionModel(tacos);
		recentResources.add(linkTo(methodOn(DesignTacoController.class).recentTacos())
				.withRel("recents"));
		return recentResources;
	}
	*/

	@GetMapping("/recent")
	public Flux<Taco> recentTacos() {
		return tacoRepo.findAll().take(12);
	}

	/*
	 * The last version of the method for non-reactive version of controller.
	 *
	@GetMapping("/{id}")
	public ResponseEntity<Taco> tacoById(@PathVariable("id") Long id) {
		Optional<Taco> optTaco = tacoRepo.findById(id);
		if (optTaco.isPresent()) {
			return new ResponseEntity<>(optTaco.get(), HttpStatus.OK);
		}
		return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
	}
	 */

	@GetMapping("/{id}")
	public Mono<Taco> tacoById(@PathVariable("id") String id) {
		return tacoRepo.findById(id);
	}

	/*
	 * The last version of the method for non-reactive version of controller.
	 *
	@PostMapping(consumes = "application/json")
	@ResponseStatus(HttpStatus.CREATED)
	public Taco postTaco(@RequestBody Taco taco) {
		return tacoRepo.save(taco);
	}
	 */

	@PostMapping(consumes="application/json")
	@ResponseStatus(HttpStatus.CREATED)
	public Mono<Taco> postTaco(@RequestBody Mono<Taco> tacoMono) {
		return tacoRepo.saveAll(tacoMono).next();
	}

	/*
	 * The non-reactive version of the method.
	 */
	@PutMapping("/{orderId}")
	public Order putOrder(@RequestBody Order order) {
		return repo.save(order);
	}

	/*
	 * The non-reactive version of the method.
	 */
	@PatchMapping(path = "/{orderId}", consumes = "application/json")
	public Order patchOrder(@PathVariable("orderId") Long orderId, @RequestBody Order patch) {
		Order order = repo.findById(orderId).get();
		if (patch.getName() != null) {
			order.setName(patch.getName());
		}
		if (patch.getStreet() != null) {
			order.setStreet(patch.getStreet());
		}
		if (patch.getCity() != null) {
			order.setCity(patch.getCity());
		}
		if (patch.getState() != null) {
			order.setState(patch.getState());
		}
		if (patch.getZip() != null) {
			order.setZip(patch.getZip());
		}
		if (patch.getCcNumber() != null) {
			order.setCcNumber(patch.getCcNumber());
		}
		if (patch.getCcExpiration() != null) {
			order.setCcExpiration(patch.getCcExpiration());
		}
		if (patch.getCcCVV() != null) {
			order.setCcCVV(patch.getCcCVV());
		}
		return repo.save(order);
	}

	/*
	 * The non-reactive version of the method.
	 */
	@DeleteMapping("/{orderId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void deleteOrder(@PathVariable("orderId") Long orderId) {
		try {
			repo.deleteById(orderId);
		} catch (EmptyResultDataAccessException e) {
		}
	}
}
