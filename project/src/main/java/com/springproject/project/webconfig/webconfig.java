package com.springproject.project.webconfig;

import com.springproject.project.authentation.authentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

public class webconfig {
    @Autowired
    private authentation authentation;


    @Bean
    public FilterRegistrationBean<authentation> filterRegistrationBean(){
        FilterRegistrationBean<authentation>registrationBean= new FilterRegistrationBean<>();
        registrationBean.setFilter(authentation);
        registrationBean.addUrlPatterns("/*");
        return registrationBean;




    }




}
