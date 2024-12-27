package tacos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
//import java.util.UUID;					// For Spring Data Cassandra

//import javax.persistence.Entity;			// For Spring Data JPA
//import javax.persistence.GeneratedValue;	// For Spring Data JPA
//import javax.persistence.GenerationType;	// For Spring Data JPA
//import javax.persistence.Id;				// For Spring Data JPA
//import javax.persistence.ManyToMany;		// For Spring Data JPA
//import javax.persistence.ManyToOne;		// For Spring Data JPA
//import javax.persistence.PrePersist;		// For Spring Data JPA
//import javax.persistence.Table;			// For Spring Data JPA
import javax.validation.constraints.Digits;
import javax.validation.constraints.Pattern;

//import com.datastax.oss.driver.api.core.uuid.Uuids;					// For Spring Data Cassandra
import org.hibernate.validator.constraints.CreditCardNumber;
import org.hibernate.validator.constraints.NotBlank;

import lombok.Data;
import org.springframework.data.annotation.Id;							// For Spring Data MongoDB
import org.springframework.data.mongodb.core.mapping.Document;			// For Spring Data MongoDB
import org.springframework.data.mongodb.core.mapping.Field;				// For Spring Data MongoDB
//import org.springframework.data.cassandra.core.mapping.Column;		// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.PrimaryKey;	// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.Table;			// For Spring Data Cassandra

@Data
//@Entity						// For Spring Data JPA
//@Table(name = "Taco_Order")	// For Spring Data JPA
//@Table("tacoorders")			// For Spring Data Cassandra
@Document
public class Order implements Serializable {

	private static final long serialVersionUID = 1L;

//	@Id													// For Spring Data JPA
//	@GeneratedValue(strategy = GenerationType.AUTO)		// For Spring Data JPA
//	private Long id;									// For Spring Data JPA
//	@PrimaryKey											// For Spring Data Cassandra
//	private UUID id = Uuids.timeBased();				// For Spring Data Cassandra
	@Id													// For Spring Data MongoDB
	private String id;									// For Spring Data MongoDB

	private Date placedAt = new Date();
//	@ManyToOne											// For Spring Data JPA
//	@Column("user")										// For Spring Data Cassandra
//	private UserUDT user;								// For Spring Data Cassandra
	@Field("customer")									// For Spring Data MongoDB
	private User user;									// For Spring Data JPA and MongoDB

	@NotBlank(message = "Podanie imienia i nazwiska jest obowiązkowe.")
	private String name;

	@NotBlank(message = "Podanie ulicy jest obowiązkowe.")
	private String street;

	@NotBlank(message = "Podanie miejscowości jest obowiązkowe.")
	private String city;

	@NotBlank(message = "Podanie województwa jest obowiązkowe.")
	private String state;

	@NotBlank(message = "Podanie kodu pocztowego jest obowiązkowe.")
	private String zip;

	@CreditCardNumber(message = "To nie jest prawidłowy numer karty kredytowej.")
	private String ccNumber;

	@Pattern(regexp = "^(0[1-9]|1[0-2])([\\/])([1-9][0-9])$", message = "Wartość musi być w formacie MM/RR.")
	private String ccExpiration;

	@Digits(integer = 3, fraction = 0, message = "Nieprawidłowy kod CVV.")
	private String ccCVV;

//	@ManyToMany(targetEntity = Taco.class)				// For Spring Data JPA
	List<Taco> tacos = new ArrayList<>();				// For Spring Data JPA and MongoDB
//	@Column("tacos")									// For Spring Data Cassandra
//	private List<TacoUDT> tacos = new ArrayList<>();	// For Spring Data Cassandra

	public void addDesign(Taco design) {				// For Spring Data JPA and MongoDB
		this.tacos.add(design);
	}

//	public void addDesign(TacoUDT design) {				// For Spring Data Cassandra
//		this.tacos.add(design);
//	}

//	@PrePersist											// For Spring Data JPA
//	void placedAt() {									// For Spring Data JPA
//		this.placedAt = new Date();
//	}
}