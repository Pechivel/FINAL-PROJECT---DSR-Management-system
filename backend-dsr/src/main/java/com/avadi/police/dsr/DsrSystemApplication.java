package com.avadi.police.dsr;

import com.avadi.police.dsr.entity.Location;
import com.avadi.police.dsr.entity.LocationType;
import com.avadi.police.dsr.entity.Role;
import com.avadi.police.dsr.entity.User;
import com.avadi.police.dsr.repository.LocationRepository;
import com.avadi.police.dsr.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;

@SpringBootApplication
public class DsrSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsrSystemApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(UserRepository userRepository, LocationRepository locationRepository,
			PasswordEncoder encoder) {
		return args -> {
			if (locationRepository.count() == 0) {
				System.out.println("SEEDING AVADI HIERARCHY MANUALLY...");

				Location cop = locationRepository
						.save(new Location(null, "Avadi Police Commissionerate", LocationType.CITY, null));

				Location distAvadi = locationRepository
						.save(new Location(null, "Avadi District", LocationType.DISTRICT, cop));
				Location distRedhills = locationRepository
						.save(new Location(null, "Redhills District", LocationType.DISTRICT, cop));

				Location rangeAvadi = locationRepository
						.save(new Location(null, "Avadi Range", LocationType.RANGE, distAvadi));
				Location rangeSrmc = locationRepository
						.save(new Location(null, "SRMC Range", LocationType.RANGE, distAvadi));
				Location rangePnm = locationRepository
						.save(new Location(null, "Poonamallee Range", LocationType.RANGE, distAvadi));
				Location rangePbm = locationRepository
						.save(new Location(null, "Pattabiram Range", LocationType.RANGE, distAvadi));

				Location rangeAmb = locationRepository
						.save(new Location(null, "Ambattur Range", LocationType.RANGE, distRedhills));
				Location rangeRed = locationRepository
						.save(new Location(null, "Redhills Range", LocationType.RANGE, distRedhills));
				Location rangeMan = locationRepository
						.save(new Location(null, "Manali Range", LocationType.RANGE, distRedhills));
				Location rangeEnn = locationRepository
						.save(new Location(null, "Ennore Range", LocationType.RANGE, distRedhills));

				// Avadi Range
				locationRepository.save(new Location(null, "T6 Avadi PS (L&O)", LocationType.STATION, rangeAvadi));
				locationRepository.save(new Location(null, "T6 Avadi PS (Crime)", LocationType.STATION, rangeAvadi));
				locationRepository
						.save(new Location(null, "T7 Avadi Tank Factory PS (L&O)", LocationType.STATION, rangeAvadi));
				locationRepository
						.save(new Location(null, "T7 Avadi Tank Factory PS (Crime)", LocationType.STATION, rangeAvadi));
				locationRepository
						.save(new Location(null, "T10 Thirumullaivoyal PS (L&O)", LocationType.STATION, rangeAvadi));
				locationRepository
						.save(new Location(null, "T10 Thirumullaivoyal PS (Crime)", LocationType.STATION, rangeAvadi));
				locationRepository.save(new Location(null, "W29 Avadi AWPS", LocationType.STATION, rangeAvadi));

				// SRMC Range
				locationRepository
						.save(new Location(null, "T5 Thiruverkadu PS (L&O)", LocationType.STATION, rangeSrmc));
				locationRepository
						.save(new Location(null, "T5 Thiruverkadu PS (Crime)", LocationType.STATION, rangeSrmc));
				locationRepository.save(new Location(null, "T14 Mangadu PS (L&O)", LocationType.STATION, rangeSrmc));
				locationRepository.save(new Location(null, "T14 Mangadu PS (Crime)", LocationType.STATION, rangeSrmc));
				locationRepository.save(new Location(null, "T15 SRMC PS (L&O)", LocationType.STATION, rangeSrmc));
				locationRepository.save(new Location(null, "T15 SRMC PS (Crime)", LocationType.STATION, rangeSrmc));
				locationRepository
						.save(new Location(null, "T17 Moulivakkam PS (L&O)", LocationType.STATION, rangeSrmc));
				locationRepository
						.save(new Location(null, "T17 Moulivakkam PS (Crime)", LocationType.STATION, rangeSrmc));
				locationRepository.save(new Location(null, "W34 SRMC AWPS", LocationType.STATION, rangeSrmc));

				// Poonamallee Range
				locationRepository.save(new Location(null, "B4 Sevvapet PS (L&O)", LocationType.STATION, rangePnm));
				locationRepository.save(new Location(null, "B4 Sevvapet PS (Crime)", LocationType.STATION, rangePnm));
				locationRepository.save(new Location(null, "B7 Vellavedu PS (L&O)", LocationType.STATION, rangePnm));
				locationRepository.save(new Location(null, "B7 Vellavedu PS (Crime)", LocationType.STATION, rangePnm));
				locationRepository.save(new Location(null, "T12 Poonamallee PS (L&O)", LocationType.STATION, rangePnm));
				locationRepository
						.save(new Location(null, "T12 Poonamallee PS (Crime)", LocationType.STATION, rangePnm));
				locationRepository.save(new Location(null, "T16 Nazarathpet PS (L&O)", LocationType.STATION, rangePnm));
				locationRepository
						.save(new Location(null, "T16 Nazarathpet PS (Crime)", LocationType.STATION, rangePnm));
				locationRepository.save(new Location(null, "W30 Poonamallee AWPS", LocationType.STATION, rangePnm));

				// Pattabiram Range
				locationRepository.save(new Location(null, "T8 Muthapudupet PS (L&O)", LocationType.STATION, rangePbm));
				locationRepository
						.save(new Location(null, "T8 Muthapudupet PS (Crime)", LocationType.STATION, rangePbm));
				locationRepository.save(new Location(null, "T9 Pattabiram PS (L&O)", LocationType.STATION, rangePbm));
				locationRepository.save(new Location(null, "T9 Pattabiram PS (Crime)", LocationType.STATION, rangePbm));
				locationRepository
						.save(new Location(null, "T11 Thiruninravur PS (L&O)", LocationType.STATION, rangePbm));
				locationRepository
						.save(new Location(null, "T11 Thiruninravur PS (Crime)", LocationType.STATION, rangePbm));
				locationRepository.save(new Location(null, "W37 Pattabiram AWPS", LocationType.STATION, rangePbm));

				// Ambattur Range
				locationRepository.save(new Location(null, "T1 Ambattur PS (L&O)", LocationType.STATION, rangeAmb));
				locationRepository.save(new Location(null, "T1 Ambattur PS (Crime)", LocationType.STATION, rangeAmb));
				locationRepository
						.save(new Location(null, "T2 Ambattur Estate PS (L&O)", LocationType.STATION, rangeAmb));
				Location t2Crime = locationRepository
						.save(new Location(null, "T2 Ambattur Estate PS (Crime)", LocationType.STATION, rangeAmb));
				locationRepository.save(new Location(null, "T3 Korattur PS (L&O)", LocationType.STATION, rangeAmb));
				locationRepository.save(new Location(null, "T3 Korattur PS (Crime)", LocationType.STATION, rangeAmb));
				locationRepository.save(new Location(null, "T4 Puthur PS (L&O)", LocationType.STATION, rangeAmb));
				locationRepository.save(new Location(null, "T4 Puthur PS (Crime)", LocationType.STATION, rangeAmb));
				locationRepository.save(new Location(null, "W28 Ambattur AWPS", LocationType.STATION, rangeAmb));

				// Redhills Range
				locationRepository.save(new Location(null, "E3 Minjur PS (L&O)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "E3 Minjur PS (Crime)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "E4 Kattur PS (L&O)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "E4 Kattur PS (Crime)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "E5 Sholavaram PS (L&O)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "E5 Sholavaram PS (Crime)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "M4 Redhills PS (L&O)", LocationType.STATION, rangeRed));
				locationRepository.save(new Location(null, "M4 Redhills PS (Crime)", LocationType.STATION, rangeRed));

				// Manali Range
				locationRepository.save(new Location(null, "M2 MM Colony PS (L&O)", LocationType.STATION, rangeMan));
				locationRepository.save(new Location(null, "M2 MM Colony PS (Crime)", LocationType.STATION, rangeMan));
				locationRepository.save(new Location(null, "M6 Manali PS (L&O)", LocationType.STATION, rangeMan));
				locationRepository.save(new Location(null, "M6 Manali PS (Crime)", LocationType.STATION, rangeMan));
				locationRepository.save(new Location(null, "M7 Manali New Town (L&O)", LocationType.STATION, rangeMan));
				locationRepository
						.save(new Location(null, "M7 Manali New Town (Crime)", LocationType.STATION, rangeMan));
				locationRepository.save(new Location(null, "W34 Ennore AWPS", LocationType.STATION, rangeMan));

				// Ennore Range
				locationRepository.save(new Location(null, "M5 Ennore PS (L&O)", LocationType.STATION, rangeEnn));
				locationRepository.save(new Location(null, "M5 Ennore PS (Crime)", LocationType.STATION, rangeEnn));
				locationRepository.save(new Location(null, "M8 Santhankadu PS (L&O)", LocationType.STATION, rangeEnn));
				locationRepository
						.save(new Location(null, "M8 Santhankadu PS (Crime)", LocationType.STATION, rangeEnn));

				User admin = new User();
				admin.setUsername("dgp_admin");
				admin.setPasswordHash(encoder.encode("password"));
				admin.setRole(Role.DGP);
				admin.setFullName("Commissioner of Police Avadi");
				admin.setLocation(cop);
				userRepository.save(admin);

				User crb = new User();
				crb.setUsername("crb_avadi");
				crb.setPasswordHash(encoder.encode("password"));
				crb.setRole(Role.CRB);
				crb.setFullName("Crime Record Bureau");
				crb.setLocation(cop);
				userRepository.save(crb);

				User sho = new User();
				sho.setUsername("sho_t2");
				sho.setPasswordHash(encoder.encode("password"));
				sho.setRole(Role.PS);
				sho.setFullName("Inspector T2 PS");
				sho.setLocation(t2Crime);
				userRepository.save(sho);

				System.out.println("FULL DATA SEEDED. Admin Password is 'password'");
			}
		};
	}
}
