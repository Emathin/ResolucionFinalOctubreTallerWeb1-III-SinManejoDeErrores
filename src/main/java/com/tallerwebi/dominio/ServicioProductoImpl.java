package com.tallerwebi.dominio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
@Service
@Transactional
public class ServicioProductoImpl implements ServicioProducto {

    @Autowired
    private RespositorioProducto repositorioProducto;

    @Override
    public List<Producto> obtenerProductosConStockMayorA(Integer stock) {
        return repositorioProducto.obtenerProductosConStockMayorA(stock);
    }
}
