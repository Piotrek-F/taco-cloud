package tacos;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
//import org.springframework.data.cassandra.core.mapping.UserDefinedType;     // For Spring Data Cassandra

/**
 * The below class is created just for Cassandra database.
 */
@Data
@RequiredArgsConstructor
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
//@UserDefinedType("ingredient")      // For Spring Data Cassandra
public class IngredientUDT {
    private final String name;
    private final Ingredient.Type type;
}
