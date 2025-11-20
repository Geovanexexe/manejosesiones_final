/*
 * Estudiante: Geovany
 * Clase: ProductoServiceJdbcImpl
 * Descripción: Servicio que contiene la lógica de negocio para trabajar con los datos del modelo.
 */

package org.geovany.webapp.manejosesion.services;

import org.geovany.webapp.manejosesion.models.Producto;
import org.geovany.webapp.manejosesion.repositorio.ProductoRepositoryJdbcImplment;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductoServiceJdbcImpl implements ProductoService {
    //Declaramos una variable de tipo ProductoRepositoryJdbcImplemen
    private ProductoRepositoryJdbcImplment repositoryJdbc;
    //Implementamos un constuctor paa traer la conexion
    public ProductoServiceJdbcImpl(Connection connection) {
        this.repositoryJdbc = new ProductoRepositoryJdbcImplment(connection);
    }
    @Override
    public List<Producto> listar() {
        try{
            return repositoryJdbc.listar();
        }catch(SQLException throwables){
            throw new ServiceJbdcException(throwables.getMessage(), throwables.getCause());
        }
    }

    @Override
    public Optional<Producto> porId(Long id) {
        try{
            return Optional.ofNullable(repositoryJdbc.porId(id));
        }catch (SQLException throwables){
            throw new ServiceJbdcException(throwables.getMessage(), throwables.getCause());

        }
    }
}
