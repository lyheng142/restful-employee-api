package kh.edu.istad.restfulemployeeapi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${media.client-url}")
    private String clientUrl;

    @Value("${media.location}")
    private String mediaLocation;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String normalizedClientUrl = clientUrl.endsWith("/") ? clientUrl : clientUrl + "/";
        String normalizedLocation = mediaLocation.endsWith("/") ? mediaLocation : mediaLocation + "/";

        registry.addResourceHandler(normalizedClientUrl + "**")
                .addResourceLocations("file:" + normalizedLocation);
    }
}
