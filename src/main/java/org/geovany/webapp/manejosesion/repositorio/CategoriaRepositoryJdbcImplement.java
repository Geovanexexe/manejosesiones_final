/*
 * Estudiante: Geovany
 * Clase: CategoriaRepositoryJdbcImplement
 * Descripción: Repositorio JDBC que se encarga de acceder a la tabla correspondiente en la base de datos.
 */

package org.geovany.webapp.manejosesion.repositorio;

import org.geovany.webapp.manejosesion.models.Categoria;

import java.sql.SQLException;
import java.util.List;

public class CategoriaRepositoryJdbcImplement implements Repository<Categoria>{

    @Override
    public List<Categoria> listar() throws SQLException {
        return List.of();
    }

    @Override
    public Categoria porId(Long id) throws SQLException {
        return null;
    }

    @Override
    public void guardar(Categoria categoria) throws SQLException {

    }

    @Override
    public void eliminar(Long id) throws SQLException {

    }
}
