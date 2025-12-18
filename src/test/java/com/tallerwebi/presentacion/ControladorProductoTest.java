package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.ServicioProducto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ControladorProductoTest {

    @Mock
    private ServicioProducto  servicioProducto;

    @InjectMocks
    private ControladorProducto controladorProducto;

    @Test
    public void queSePuedaMostrarLaListaDeProductosConStockMayorAUnaCantidadDada(){
        //Preparación
        Producto producto1=new Producto("Mesa",10);
        Producto producto2=new Producto("Silla",5);
        Producto producto3=new Producto("Lámpara",15);

        List<Producto> productos=new ArrayList<>();

        productos.add(producto1);
        productos.add(producto3);

        when(servicioProducto.obtenerProductosConStockMayorA(8)).thenReturn(productos);

        ModelAndView mav=new ModelAndView();
        //Ejecución
        mav.addObject("productos",controladorProducto.mostrarProductosConStockMayorA(8));

        //Contrastación
        verify(servicioProducto).obtenerProductosConStockMayorA(8);
        assertThat(productos.size(),org.hamcrest.Matchers.equalTo(2));
        assertThat(productos.contains(producto1),org.hamcrest.Matchers.equalTo(true));
        assertThat(productos.contains(producto3),org.hamcrest.Matchers.equalTo(true));
        //Verificar que se haya llamado al servicio con el parámetro correcto
    }

}
