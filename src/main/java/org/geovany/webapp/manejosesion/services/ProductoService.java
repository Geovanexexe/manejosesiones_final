package org.geovany.webapp.manejosesion.services;

import org.geovany.webapp.manejosesion.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Long id);
}
