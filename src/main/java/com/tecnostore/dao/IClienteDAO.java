package com.tecnostore.dao;

import com.tecnostore.model.Cliente;
import com.tecnostore.model.ValidacionNegocioException;
import java.sql.SQLException;
import java.util.List;

public interface IClienteDAO {
    boolean guardar(Cliente cliente) throws SQLException;
    Cliente buscarPorRut(String rut) throws SQLException, ValidacionNegocioException;
    List<Cliente> listarTodos() throws SQLException, ValidacionNegocioException;
}
