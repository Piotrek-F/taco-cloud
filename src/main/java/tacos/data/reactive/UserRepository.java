package tacos.data.reactive;

//import org.springframework.data.cassandra.repository.AllowFiltering;              // For Spring Data Cassandra
//import org.springframework.data.cassandra.repository.ReactiveCassandraRepository; // For Spring Data Cassandra
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;         // For Spring Data MongoDB
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import tacos.User;

//import java.util.UUID;                                                            // For Spring Data Cassandra

@Repository
//public interface UserRepository extends ReactiveCassandraRepository<User, UUID> { // For Spring Data Cassandra
public interface UserRepository extends ReactiveMongoRepository<User, String> {     // For Spring Data MongoDB
//    @AllowFiltering       // For Spring Data Cassandra
    Mono<User> findByUsername(String username);
}