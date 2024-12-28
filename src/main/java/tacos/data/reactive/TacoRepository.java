package tacos.data.reactive;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;         // For Spring Data MongoDB
import reactor.core.publisher.Flux;
import tacos.Taco;

public interface TacoRepository extends ReactiveMongoRepository<Taco, String> {     // For Spring Data MongoDB
    Flux<Taco> findByOrderByCreatedAtDesc();
}
