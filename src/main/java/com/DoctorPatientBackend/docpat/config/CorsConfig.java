package com.DoctorPatientBackend.docpat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Global configuration to enable CORS for the React development server.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 1. Apply this configuration to all endpoints that start with /api/
        registry.addMapping("/api/**")

                // 2. IMPORTANT: Specify the exact origin of your React frontend
                // This is the server that is trying to access your API (http://localhost:5173)
                .allowedOrigins("http://localhost:5173")

                // 3. Allow the specific HTTP methods your frontend will use
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS","PATCH")

                // 4. Allow all headers
                .allowedHeaders("*")

                // 5. Allow cookies/credentials to be sent (if your app uses session management)
                .allowCredentials(true);
    }
}
