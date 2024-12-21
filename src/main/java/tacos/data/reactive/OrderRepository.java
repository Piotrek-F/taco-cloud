package tacos.data.reactive;

import org.springframework.data.cassandra.repository.ReactiveCassandraRepository;
import tacos.Order;

import java.util.UUID;

public interface OrderRepository extends ReactiveCassandraRepository<Order, UUID> {

}
