package tacos;

import lombok.Data;
//import org.springframework.data.cassandra.core.mapping.UserDefinedType;     // For Spring Data Cassandra

/**
 * The below class is created just for Cassandra database.
 */
//@UserDefinedType("user")    // For Spring Data Cassandra
@Data
public class UserUDT {
    private final String username;
    private final String fullname;
    private final String phoneNumber;
}
