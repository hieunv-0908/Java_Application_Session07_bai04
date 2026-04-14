package re.demo.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer  {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{WebConfig.class}; // nếu có
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    protected void customizeRegistration(@NonNull ServletRegistration.Dynamic registration) {

        String uploadDir = "C:/RikkeiFood_Temp/";

        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                uploadDir,
                2 * 1024 * 1024, // maxFileSize = 2MB
                2 * 1024 * 1024, // maxRequestSize = 2MB
                0
        );

        registration.setMultipartConfig(multipartConfig);
    }
}
