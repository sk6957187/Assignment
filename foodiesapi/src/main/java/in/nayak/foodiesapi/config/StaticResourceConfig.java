package in.nayak.foodiesapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.FileNotFoundException;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

    private final ReadExternalFile readExternalFile;

    public StaticResourceConfig(ReadExternalFile readExternalFile) {
        this.readExternalFile = readExternalFile;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations(readExternalFile.getImageFilePath());
    }
}
