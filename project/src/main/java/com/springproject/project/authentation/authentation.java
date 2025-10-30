package com.springproject.project.authentation;

import com.springproject.project.token.token;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;

public class authentation implements Filter{
@Autowired
private token token;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletResponse resp=(HttpServletResponse) servletResponse;
        HttpServletRequest req=(HttpServletRequest) servletRequest;


        String path=req.getRequestURI();


        if(path.contains("/login") || path.contains("/register")){

            filterChain.doFilter(req,resp);
        }

        String authheader=req.getHeader("Authorization");
        if(authheader!=null && authheader.startsWith("Bearer")){

            String username=token.extractusername(authheader);
            String headertoken=authheader.substring(7);
           if(token.verify(headertoken)){
               String extractusername=token.extractusername(headertoken);
               req.setAttribute("username",extractusername);
           }

            filterChain.doFilter(req,resp);




        }
        resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        resp.getWriter().write("unauthorized token or invalid token");



    }
}



