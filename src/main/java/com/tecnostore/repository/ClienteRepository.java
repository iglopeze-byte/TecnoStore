package com.tecnostore.repository;

import com.tecnostore.dao.IClienteDAO;
import com.tecnostore.model.Cliente;
import com.tecnostore.model.ValidacionNegocioException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {
    private final IClienteDAO clienteDAO;
    private final List<Cliente> clientes;

    public ClienteRepository(IClienteDAO clienteDAO) throws SQLException, ValidacionNegocioException {
        this.clienteDAO = clienteDAO;
        this.clientes = new ArrayList<>(clienteDAO.listarTodos());
    }

    public List<Cliente> obtenerTodos() {
        return new ArrayList<>(clientes);
    }

    public void registrarSiNoExiste(Cliente cliente) throws SQLException, ValidacionNegocioException {
        Cliente existente = clienteDAO.buscarPorRut(cliente.getRut());
        if (existente == null && clienteDAO.guardar(cliente)) {
            clientes.add(cliente);
        }
    }
}