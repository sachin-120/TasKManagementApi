package in.sachin.taskMangementApi.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

public class RequestLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request1 = (HttpServletRequest) request;

        String uri = request1.getRequestURI();
        String methodName = request1.getMethod();
        String localName = request1.getLocalName();

        System.out.println("URI: " + uri);
        System.out.println("Method Name: " + methodName);
        System.out.println("Local Name: " + localName);

        chain.doFilter(request, response);
    }
}