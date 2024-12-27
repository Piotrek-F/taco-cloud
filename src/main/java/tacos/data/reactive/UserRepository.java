package tacos.data.reactive;

import org.springframework.data.cassandra.repository.AllowFiltering;                // For Spring Data Cassandra
import org.springframework.data.cassandra.repository.ReactiveCassandraRepository;   // For Spring Data Cassandra
import reactor.core.publisher.Mono;
import tacos.User;

import java.util.UUID;

public interface UserRepository extends ReactiveCassandraRepository<User, UUID> {   // For Spring Data Cassandra
    @AllowFiltering       // For Spring Data Cassandra
    Mono<User> findByUsername(String username);
}