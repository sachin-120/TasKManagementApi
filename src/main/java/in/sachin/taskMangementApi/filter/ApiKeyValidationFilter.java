package in.sachin.taskMangementApi.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

public class ApiKeyValidationFilter implements Filter{

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request1=(HttpServletRequest) request;
        HttpServletResponse response1=(HttpServletResponse) response;


        String key="sachin123";
        String token=request1.getHeader("X-API-KEY");

        if(key.equals(token)){
            chain.doFilter(request, response);
        }else {
            response1.setStatus(401);
        }

    }
}
