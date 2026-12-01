package in.sachin.taskMangementApi.appConfig;

import in.sachin.taskMangementApi.interceptor.RequestTrackingInterceptor;
import org.hibernate.Interceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(new RequestTrackingInterceptor());
    }
}