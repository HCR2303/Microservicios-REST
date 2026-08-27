package com.ebac.microservicios.renderizado.component;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;


@Slf4j
public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request=(HttpServletRequest) servletRequest;
        HttpServletResponse response= (HttpServletResponse) servletResponse;

        HttpSession session=request.getSession(false); //Se añade FALSE para evitar la creación de una sesion por default

        //Sección añadida para el manejo de nulos en la función "request.getAttribute"
        String username = Optional.ofNullable(session)
                .map(s -> (String) s.getAttribute("username"))
                .orElse(null);

        if (filter(request.getRequestURI(),"/css", "/js", "/login", "/Acceso","/guardar-acceso") && Objects.isNull(username)){
            RequestDispatcher dispatcher= request.getRequestDispatcher("/Login-Page");
            dispatcher.forward(request,response);
        }else{
            chain.doFilter(request,response);
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }

    private boolean filter(String requestURI, String ... resources){
        for (String resource:resources){
            if (requestURI.contains(resource)){
                return false;
            }
        }
        return true;
    }
}
