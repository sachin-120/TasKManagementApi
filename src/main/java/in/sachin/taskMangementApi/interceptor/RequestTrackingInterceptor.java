package in.sachin.taskMangementApi.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;

public class RequestTrackingInterceptor implements org.springframework.web.servlet.HandlerInterceptor {


    @Override
    public boolean preHandle(
                          HttpServletRequest request,
                          HttpServletResponse response,
                          Object Handle){

        long startTime=System.currentTimeMillis();
        request.setAttribute("StartTIme",startTime);

        return true;

    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView){
        System.out.println("Controller Exceuted");
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {

        long startTime=(long)request.getAttribute("StartTime");

        long endTime=System.currentTimeMillis();

        long executionDuration=endTime-startTime;

        System.out.println("Controller execution time: " + executionDuration + " ms");

    }


}