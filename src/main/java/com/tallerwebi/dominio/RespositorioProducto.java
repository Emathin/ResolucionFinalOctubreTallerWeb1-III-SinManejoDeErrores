package com.tallerwebi.dominio;

import java.util.List;

public interface RespositorioProducto {
    List<Producto> obtenerProductosConStockMayorA(Integer stock);
}
