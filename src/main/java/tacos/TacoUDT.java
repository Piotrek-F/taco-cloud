package tacos;

import lombok.Data;
//import org.springframework.data.cassandra.core.mapping.UserDefinedType;     // For Spring Data Cassandra

import java.util.List;

/**
 * The below class is created just for Cassandra database.
 */
@Data
//@UserDefinedType("taco")    // For Spring Data Cassandra
public class TacoUDT {
    private final String name;
    private final List<IngredientUDT> ingredients;
}
