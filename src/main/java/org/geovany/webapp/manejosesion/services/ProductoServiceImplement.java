/*
 * Estudiante: Geovany
 * Clase: ProductoServiceImplement
 * Descripción: Servicio que contiene la lógica de negocio para trabajar con los datos del modelo.
 */

package org.geovany.webapp.manejosesion.services;

import org.geovany.webapp.manejosesion.models.Producto;

import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService{
    @Override
    public List<Producto> listar() {
        return List.of();
    }

    // @Override
   /* public List<Producto> listar() {
        return Arrays.asList(new Producto(1L, "notebook", "computacion", 750.30),
                new Producto(2L, "mesa escritorio", "oficina", 150.35),
                new Producto(3L, "teclado mecanico", "computacion", 25.30));
    }*/




    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }
}
