package tacos;

import java.util.Date;
import java.util.List;
import java.util.UUID;

//import javax.persistence.Entity;			For Spring Data JPA
//import javax.persistence.GeneratedValue;	For Spring Data JPA
//import javax.persistence.GenerationType;	For Spring Data JPA
//import javax.persistence.Id;				For Spring Data JPA
//import javax.persistence.ManyToMany;		For Spring Data JPA
//import javax.persistence.OneToMany;		For Spring Data JPA
//import javax.persistence.PrePersist;		For Spring Data JPA
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.datastax.oss.driver.api.core.uuid.Uuids;
import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;
import org.springframework.data.rest.core.annotation.RestResource;

import lombok.Data;

@Data
//@Entity	For Spring Data JPA
@RestResource(rel="tacos", path="tacos")
@Table("tacos")
public class Taco {
	
//	@Id													For Spring Data JPA
//	@GeneratedValue(strategy = GenerationType.AUTO)		For Spring Data JPA
//	private Long id;									For Spring Data JPA
	@PrimaryKeyColumn(type = PrimaryKeyType.PARTITIONED)
	private UUID id = Uuids.timeBased();
	
	@NotNull
	@Size(min = 5, message = "Nazwa musi składać się z przynajmniej pięciu znaków.")
	private String name;

	@PrimaryKeyColumn(type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
	private Date createdAt = new Date();
	
//	@ManyToMany(targetEntity = Ingredient.class)		For Spring Data JPA
	@Size(min = 1, message = "Musisz wybrać przynajmniej jeden składnik.")
	@Column("ingredients")
	private List<IngredientUDT> ingredients;

//	@PrePersist											For Spring Data JPA
//	void createdAt() {									For Spring Data JPA
//		this.createdAt = new Date();
//	}
}