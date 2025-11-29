package tacos.data.reactive;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;         // For Spring Data MongoDB
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import tacos.Taco;

@Repository
public interface TacoRepository extends ReactiveMongoRepository<Taco, String> {     // For Spring Data MongoDB
    Flux<Taco> findByOrderByCreatedAtDesc();
}
