package tacos;

//import javax.persistence.Entity;	// For Spring Data JPA
//import javax.persistence.Id;		// For Spring Data JPA

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


//import org.springframework.data.cassandra.core.mapping.PrimaryKey;	// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.Table;			// For Spring Data Cassandra
import org.springframework.data.annotation.Id;							// For Spring Data MongoDB
import org.springframework.data.mongodb.core.mapping.Document;			// For Spring Data MongoDB

@Data
@RequiredArgsConstructor
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
//@Entity								// For Spring Data JPA
//@Table("ingredients")					// For Spring Data Cassandra
@Document(collection = "ingredients")	// For Spring Data MongoDB
public class Ingredient {
	
//	@Id				// For Spring Data JPA
//	@PrimaryKey		// For Spring Data Cassandra
	@Id				// For Spring Data MongoDB
	private final String id;
	private final String name;
	private final Type type;

	public static enum Type {
		WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE
	}
}