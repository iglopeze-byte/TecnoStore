package com.tecnostore.repository;

import com.tecnostore.dao.IProductoDAO;
import com.tecnostore.model.ProductoElectronico;
import com.tecnostore.model.ValidacionNegocioException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository {
    private final IProductoDAO productoDAO;
    private final List<ProductoElectronico> productos;

    public ProductoRepository(IProductoDAO productoDAO) throws SQLException, ValidacionNegocioException {
        this.productoDAO = productoDAO;
        this.productos = new ArrayList<>(productoDAO.listarTodos());
    }

    public List<ProductoElectronico> obtenerTodos() {
        return new ArrayList<>(productos);
    }

    public void registrar(ProductoElectronico nuevo) throws ValidacionNegocioException, SQLException {
        for (ProductoElectronico p : productos) {
            if (p.getCodigoProducto().equalsIgnoreCase(nuevo.getCodigoProducto())) {
                throw new ValidacionNegocioException("El código " + nuevo.getCodigoProducto() + " ya está registrado.");
            }
        }
        if (productoDAO.guardar(nuevo)) {
            productos.add(nuevo);
        }
    }

    public void actualizar(ProductoElectronico editado) throws SQLException {
        if (productoDAO.actualizar(editado)) {
            for (int i = 0; i < productos.size(); i++) {
                if (productos.get(i).getCodigoProducto().equalsIgnoreCase(editado.getCodigoProducto())) {
                    productos.set(i, editado);
                    break;
                }
            }
        }
    }

    public void eliminar(ProductoElectronico seleccionado) throws SQLException {
        if (productoDAO.eliminar(seleccionado.getCodigoProducto())) {
            productos.remove(seleccionado);
        }
    }
}