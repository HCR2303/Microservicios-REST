package com.ebac.microservicios.renderizado.controller;

import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.renderizado.client.dto.Usuario;
import com.ebac.microservicios.renderizado.client.dto.feign.FeinServiceUser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.List;


@Slf4j
@RestController
public class IndexController {

    @Autowired
    FeinServiceUser userService;

    @RequestMapping(value="/",method= RequestMethod.GET)
    public Object index(HttpServletRequest request, HttpServletResponse response, Model model) throws IOException {
        ModelAndView modelAndView= new ModelAndView();
        String usuario = (String) request.getSession().getAttribute("username");
        modelAndView.addObject("usuario",usuario);
        modelAndView.addObject("resultados",false);
        log.info("Inicio de sesión con perfil de {}",usuario.toUpperCase());
        modelAndView.setViewName("index");

        return modelAndView;
    }

    @RequestMapping(value="/directorio",method= RequestMethod.GET)
    public Object obtenerUsuarios(HttpServletRequest request) throws IOException {
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("index");
        String usuario = (String) request.getSession().getAttribute("username");
        modelAndView.addObject("usuario",usuario);
        modelAndView.addObject("resultados",false);
        log.info("Obteniendo directorio ...");
        ResponseWrapperJava<List<Usuario>> obtencionLista=userService.getUserList();
        if (obtencionLista.isSuccess()) {
            List<Usuario> lista=obtencionLista.getResponse().getBody();
            modelAndView.addObject("resultados",true);
            modelAndView.addObject("usuarios",lista);
        }else{
            modelAndView.addObject("resultados",false);
            log.warn("No logró obtener el directorio");
        }
        return modelAndView;
    }
}
