package com.example.functional.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.VersionResourceResolver;

/**
 * Web configuration for static resources and other MVC settings.
 *
 * Static resources are files served to the client as-is without
 * server-side processing:
 * - Images
 * - CSS stylesheets
 * - JavaScript files
 * - Static HTML files
 *
 * This configuration demonstrates:
 * - Default static resource handling
 * - Custom resource locations
 * - Resource versioning for cache busting
 * - External resource serving
 *
 * Best Practices:
 * - Host on CDNs for geographically closer delivery
 * - Enable HTTP caching with cache control headers
 * - Use compression and optimize images
 * - Implement resource versioning
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configures resource handlers for serving static files.
     *
     * By default, Spring Boot serves static resources from:
     * - classpath:/static/
     * - classpath:/public/
     * - classpath:/resources/
     * - classpath:/META-INF/resources/
     *
     * This method adds additional configurations:
     * - Resource versioning (cache busting)
     * - External resource locations
     * - Custom URL patterns
     *
     * @param registry The resource handler registry to configure
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Static resources from classpath with versioning
        // Files accessible at: /css/style.css, /js/script.js
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/")
                // Enable resource chain for versioning
                .resourceChain(true)
                // Add content-based version strategy (hash in URL)
                // Prevents browser caching old versions after updates
                .addResolver(new VersionResourceResolver()
                        .addContentVersionStrategy("/**"));

        // CSS files with 1 hour cache
        registry.addResourceHandler("/css/**")
                .addResourceLocations("classpath:/static/css/")
                .setCachePeriod(3600); // Cache for 1 hour

        // JavaScript files with 1 hour cache
        registry.addResourceHandler("/js/**")
                .addResourceLocations("classpath:/static/js/")
                .setCachePeriod(3600);

        // Images with longer cache (24 hours)
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/")
                .setCachePeriod(86400); // Cache for 24 hours

        // External resources (uncomment to use)
        // Serves files from a directory outside the application
        // Example: Files at /path/to/external/resources/sample.png
        // Would be accessible at: /external/sample.png
        /*
        registry.addResourceHandler("/external/**")
                .addResourceLocations("file:/path/to/external/resources/");
        */
    }
}
