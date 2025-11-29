package tacos.data.reactive;

//import org.springframework.data.cassandra.repository.ReactiveCassandraRepository;     // For Spring Data Cassandra
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;             // For Spring Data MongoDB
import org.springframework.stereotype.Repository;
import tacos.Order;

//import java.util.UUID;                                                                // For Spring Data Cassandra

@Repository
//public interface OrderRepository extends ReactiveCassandraRepository<Order, UUID> {   // For Spring Data Cassandra
public interface OrderRepository extends ReactiveMongoRepository<Order, String> {       // For Spring Data MongoDB
}
