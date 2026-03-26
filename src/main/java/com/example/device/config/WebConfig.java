package com.example.device.config;

import com.example.device.security.AuthInterceptor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
@EnableConfigurationProperties({StorageProperties.class, JwtProperties.class})
public class WebConfig implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;
    private final StorageProperties storageProperties;

    public WebConfig(AuthInterceptor authInterceptor, StorageProperties storageProperties) {
        this.authInterceptor = authInterceptor;
        this.storageProperties = storageProperties;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
            .addPathPatterns("/api/**")
            .excludePathPatterns(
                "/api/common/login",
                "/api/files/**"
            );
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path rootPath = Paths.get(storageProperties.getRootDir()).toAbsolutePath().normalize();
        registry.addResourceHandler("/api/files/**")
            .addResourceLocations(rootPath.toUri().toString() + "/");
    }
}
