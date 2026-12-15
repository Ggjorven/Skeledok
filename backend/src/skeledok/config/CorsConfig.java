package skeledok.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final String[] mAllowedOrigins;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	// NOTE: Set SKELEDOK_CORS_ALLOWED_ORIGINS to a comma-separated list when deployed.
	public CorsConfig(@Value("${skeledok.cors.allowed-origins:http://localhost:5173}") String allowedOrigins) {
		mAllowedOrigins = Arrays.stream(allowedOrigins.split(","))
				.map(String::trim).filter(origin -> !origin.isEmpty()).toArray(String[]::new);
	}

	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/api/**")
				.allowedOrigins(mAllowedOrigins)
				.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
				.allowedHeaders("*");
	}
}
