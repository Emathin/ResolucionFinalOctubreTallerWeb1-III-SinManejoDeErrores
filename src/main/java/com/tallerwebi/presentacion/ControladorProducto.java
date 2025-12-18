package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/productos")
public class ControladorProducto {

    private ServicioProducto servicioProducto;

    @Autowired
    public  ControladorProducto(ServicioProducto servicioProducto){
        this.servicioProducto = servicioProducto;
    }

    @GetMapping("/stock/mayor/a/{cantidad}")
    public ModelAndView mostrarProductosConStockMayorA(@PathVariable("cantidad")Integer stock){
        ModelAndView mav=new ModelAndView("lista");
        mav.addObject("productos",servicioProducto.obtenerProductosConStockMayorA(stock));
        mav.addObject("cantidad",stock);
        return mav;
    }
}
