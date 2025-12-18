package com.tallerwebi.infraestructura;

import com.tallerwebi.config.HibernateConfig;
import com.tallerwebi.config.SpringWebConfig;
import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.RespositorioProducto;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static net.bytebuddy.matcher.ElementMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.internal.verification.VerificationModeFactory.times;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes={HibernateConfig.class, SpringWebConfig.class})
@WebAppConfiguration
@Transactional
public class RepositorioProductoTest {

    @Autowired
    private RespositorioProducto repositorioProducto;

    @Autowired
    private SessionFactory sessionFactory;

    @Test
    public void queSePuedanObtenerProductoConStockMayorAUnaCantidadDada(){
        //Preparación
        Producto producto1=new Producto("Mesa",10);
        Producto producto2=new Producto("Silla",5);
        Producto producto3=new Producto("Lámpara",15);

        sessionFactory.getCurrentSession().save(producto1);
        sessionFactory.getCurrentSession().save(producto2);
        sessionFactory.getCurrentSession().save(producto3);

        //Ejecución
        List<Producto> productosObtenidos=repositorioProducto.obtenerProductosConStockMayorA(8);

        //Contrastación
        assertThat(productosObtenidos,hasSize(2));
        assertTrue(productosObtenidos.contains(producto1));
        assertTrue(productosObtenidos.contains(producto3));

    }
}
