package com.tecnostore.dao;

import com.tecnostore.model.ProductoElectronico;
import com.tecnostore.model.ValidacionNegocioException;
import java.sql.SQLException;
import java.util.List;

public interface IProductoDAO {
    boolean guardar(ProductoElectronico producto) throws SQLException;
    List<ProductoElectronico> listarTodos() throws SQLException, ValidacionNegocioException;
    boolean actualizar(ProductoElectronico producto) throws SQLException;
    boolean eliminar(String codigoProducto) throws SQLException;
}
