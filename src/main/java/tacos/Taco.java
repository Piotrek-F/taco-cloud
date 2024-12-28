package tacos;

import java.util.Date;
import java.util.List;
//import java.util.UUID;					// For Spring Data Cassandra

//import javax.persistence.Entity;			// For Spring Data JPA
//import javax.persistence.GeneratedValue;	// For Spring Data JPA
//import javax.persistence.GenerationType;	// For Spring Data JPA
//import javax.persistence.Id;				// For Spring Data JPA
//import javax.persistence.ManyToMany;		// For Spring Data JPA
//import javax.persistence.OneToMany;		// For Spring Data JPA
//import javax.persistence.PrePersist;		// For Spring Data JPA
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

//import com.datastax.oss.driver.api.core.uuid.Uuids;							// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.cql.Ordering;					// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.cql.PrimaryKeyType;			// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.Column;				// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;		// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.Table;					// For Spring Data Cassandra
import org.springframework.data.annotation.Id;									// For Spring Data MongoDB
import org.springframework.data.mongodb.core.mapping.Document;					// For Spring Data MongoDB
import org.springframework.data.rest.core.annotation.RestResource;

import lombok.Data;

@Data
//@Entity				// For Spring Data JPA
@RestResource(rel="tacos", path="tacos")
//@Table("tacos")		// For Spring Data Cassandra
@Document				// For Spring Data MongoDB
public class Taco {
	
//	@Id														// For Spring Data JPA
//	@GeneratedValue(strategy = GenerationType.AUTO)			// For Spring Data JPA
//	private Long id;										// For Spring Data JPA
//	@PrimaryKeyColumn(type = PrimaryKeyType.PARTITIONED)	// For Spring Data Cassandra
//	private UUID id = Uuids.timeBased();					// For Spring Data Cassandra
	@Id														// For Spring Data MongoDB
	private String id;										// For Spring Data MongoDB

	@NotNull
	@Size(min = 5, message = "Nazwa musi składać się z przynajmniej pięciu znaków.")
	private String name;

//	@PrimaryKeyColumn(type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)	// For Spring Data Cassandra
	private Date createdAt = new Date();
	
//	@ManyToMany(targetEntity = Ingredient.class)			// For Spring Data JPA
	@Size(min = 1, message = "Musisz wybrać przynajmniej jeden składnik.")
//	@Column("ingredients")									// For Spring Data Cassandra
//	private List<IngredientUDT> ingredients;				// For Spring Data Cassandra
	private List<Ingredient> ingredients;					// For Spring Data JPA and MongoDB

//	@PrePersist												// For Spring Data JPA
//	void createdAt() {										// For Spring Data JPA
//		this.createdAt = new Date();
//	}
}