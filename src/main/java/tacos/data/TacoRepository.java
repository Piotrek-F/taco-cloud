package tacos.data;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import tacos.Taco;

public interface TacoRepository extends ReactiveCrudRepository<Taco, Long> {
	// Below code is for non-reactive version of repository. In that case the repository extends CrudRepository<>.
	// Iterable<Taco> findAll(Pageable pageable);
}