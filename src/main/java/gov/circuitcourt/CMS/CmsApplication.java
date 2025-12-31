package gov.circuitcourt.CMS;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableMethodSecurity
public class CmsApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(CmsApplication.class, args);
	}

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(CmsApplication.class);
	}

//	@Bean
//	public CommandLineRunner checkPassword(PasswordEncoder encoder) {
//		return args -> {
//			String rawPassword = "Trolleybus1958"; // the password you entered
//			String storedHash = "$2a$10$pyN9OB4kfqGF3Clsv2mGn.2VHXg7dHYf6HjnYdG4pMa2MnToc.XKW"; // hash in DB
//
//			boolean matches = encoder.matches(rawPassword, storedHash);
//			System.out.println("Password matches: " + matches);
//		};
//	}

}
