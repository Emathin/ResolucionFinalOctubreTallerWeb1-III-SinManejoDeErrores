package com.tallerwebi.dominio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ServicioProductoTest {

    @Mock
    private RespositorioProducto repositorioProducto;

    @InjectMocks
    private ServicioProductoImpl servicioProducto;

    @Test
    public void queSePuedanObtenerProductoConStockMayorAUnaCantidadDada(){
        //Preparación
        Producto producto1=new Producto("Mesa",10);
        Producto producto2=new Producto("Silla",5);
        Producto producto3=new Producto("Lámpara",15);

        List<Producto> productos=new ArrayList<>();

        productos.add(producto1);
        productos.add(producto3);

        when(repositorioProducto.obtenerProductosConStockMayorA(8)).thenReturn(productos);

        //Ejecución
        List<Producto> productosObtenidos=servicioProducto.obtenerProductosConStockMayorA(8);

        //Contrastación
        assertThat(productosObtenidos,hasSize(2));
        assertThat(productosObtenidos.contains(producto1),equalTo(true));
        assertThat(productosObtenidos.contains(producto3),equalTo(true));

    }


}
