package com.ebac.microservicios.renderizado.controller;

import com.ebac.microservicios.renderizado.client.dto.feign.FeignServiceAccess;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    FeignServiceAccess accessService;

    @RequestMapping(value="/login",method= RequestMethod.POST)
    public Object login(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ModelAndView modelAndView= new ModelAndView();
        modelAndView.setViewName("Login-Page");

        String username= request.getParameter("username");
        String password= request.getParameter("password");

        Boolean access=accessService.validUser(username,password);
        if (access){
            log.info("Inicio de sesión exitoso");
            request.getSession().setAttribute("username",username);
            response.sendRedirect("/");
        }else {

            log.warn("Intento de acceso de Usuario sin privilegios");
            if (accessService.getUsAccessByName(username).isSuccess()){
                modelAndView.addObject("alerta1","Contraseña incorrecta");
                modelAndView.addObject("alerta2","Verifique su contraseña");
            }else{
                modelAndView.addObject("alerta1","Usuario sin registro");
                modelAndView.addObject("alerta2","Regístrese antes de continuar");
            }
            modelAndView.addObject("alertSesion",true);
            return modelAndView;
        }
        return modelAndView;
    }

    @RequestMapping(value="/logout",method= RequestMethod.GET)
    public Object logout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ModelAndView modelAndView= new ModelAndView();
        modelAndView.setViewName("Login-Page");

        request.getSession().setAttribute("username",null);

        return modelAndView;
    }
}
