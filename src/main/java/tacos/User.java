package tacos;

import java.util.Arrays;
import java.util.Collection;
//import java.util.UUID;					// For Spring Data Cassandra

//import javax.persistence.Entity;			// For Spring Data JPA
//import javax.persistence.GeneratedValue;	// For Spring Data JPA
//import javax.persistence.GenerationType;	// For Spring Data JPA
//import javax.persistence.Id;				// For Spring Data JPA

//import com.datastax.oss.driver.api.core.uuid.Uuids;					// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.PrimaryKey;	// For Spring Data Cassandra
//import org.springframework.data.cassandra.core.mapping.Table;			// For Spring Data Cassandra
import org.springframework.data.annotation.Id;							// For Spring Data MongoDB
import org.springframework.data.mongodb.core.mapping.Document;			// For Spring Data MongoDB
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

//@Entity				// For Spring Data JPA
@Data
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
@RequiredArgsConstructor
//@Table("users")		// For Spring Data Cassandra
@Document				// For Spring Data MongoDB
public class User implements UserDetails {
	private static final long serialVersionUID = 1L;

//	@Id													// For Spring Data JPA
//	@GeneratedValue(strategy = GenerationType.AUTO)		// For Spring Data JPA
//	private Long id;									// For Spring Data JPA
//	@PrimaryKey											// For Spring Data Cassandra
//	private UUID id = Uuids.timeBased();				// For Spring Data Cassandra
	@Id													// For Spring Data MongoDB
	private String id;									// For Spring Data MongoDB

	private final String username;

	private final String password;
	private final String fullname;
	private final String street;
	private final String city;
	private final String state;
	private final String zip;
	private final String phoneNumber;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"));
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}
