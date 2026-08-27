package com.ebac.microservicios.renderizado.controller;

import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.renderizado.client.dto.UserAccess;
import com.ebac.microservicios.renderizado.client.dto.feign.FeignServiceAccess;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;

@Slf4j
@RestController
public class AccesoController {

    @Autowired
    FeignServiceAccess accessService;

    @RequestMapping(value="/Acceso",method = RequestMethod.GET)
    public Object renderAccess(){
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("Acceso");
        return modelAndView;
    }

    @RequestMapping(value="/guardar-acceso",method = RequestMethod.POST)
    public Object register (HttpServletRequest request) throws IOException {

        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("Acceso");

        String userName=request.getParameter("nombre");
        String password1=request.getParameter("password1");
        String password2=request.getParameter("password2");

        if (!password1.equals(password2)){
            modelAndView.addObject("alertSaveAccess",true);
            modelAndView.addObject("alerta1","Inconsistencia de contraseñas!! ");
            modelAndView.addObject("alerta2","Las contraseñas deben coincidir");
            return modelAndView;
        }

        UserAccess userAccess= UserAccess.builder()
                .username(userName)
                .password(password1)
                .build();

        ResponseWrapperJava<UserAccess> userSignedIn=accessService.createUsAccess(userAccess);
        if (userSignedIn.isSuccess()) {
            modelAndView.setViewName("redirect:/?exito=true");
        }else{
            modelAndView.addObject("alertSaveAccess",true);
            modelAndView.addObject("alerta1","Usuario: " + userName.toUpperCase());
            modelAndView.addObject("alerta2"," Ya existe en la base de datos");
        }

        return modelAndView;
    }
}
