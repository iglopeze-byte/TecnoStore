package com.tecnostore.dao;

import com.tecnostore.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements IProductoDAO {

    @Override
    public boolean guardar(ProductoElectronico p) throws SQLException {
        String sql = "INSERT INTO producto_electronico (codigo_producto, rut_cliente, tipo_producto, " +
                "marca, modelo, precio_base, estado, ram_gb, tipo_computador, " +
                "almacenamiento_gb, tiene_5g, tipo_conexion, meses_garantia) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getCodigoProducto());
            ps.setString(2, p.getCliente().getRut());
            ps.setString(3, p.getTipoProducto().toUpperCase());
            ps.setString(4, p.getMarca());
            ps.setString(5, p.getModelo());
            ps.setDouble(6, p.getPrecioBase());
            ps.setString(7, p.getEstado().name());
            cargarParametrosEspecificos(ps, p, 8);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<ProductoElectronico> listarTodos() throws SQLException, ValidacionNegocioException {
        List<ProductoElectronico> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre_completo, c.telefono, c.correo " +
                "FROM producto_electronico p JOIN cliente c ON p.rut_cliente = c.rut";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cli = new Cliente(
                        rs.getString("rut_cliente"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );
                String tipo = rs.getString("tipo_producto");
                String cod = rs.getString("codigo_producto");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                double precio = rs.getDouble("precio_base");
                EstadoProducto estado = EstadoProducto.valueOf(rs.getString("estado"));

                if ("COMPUTADOR".equalsIgnoreCase(tipo)) {
                    lista.add(new Computador(cod, marca, modelo, precio, estado, cli,
                            rs.getInt("ram_gb"), rs.getString("tipo_computador")));
                } else if ("SMARTPHONE".equalsIgnoreCase(tipo)) {
                    lista.add(new Smartphone(cod, marca, modelo, precio, estado, cli,
                            rs.getInt("almacenamiento_gb"), rs.getBoolean("tiene_5g")));
                } else if ("ACCESORIO".equalsIgnoreCase(tipo)) {
                    lista.add(new Accesorio(cod, marca, modelo, precio, estado, cli,
                            rs.getString("tipo_conexion"), rs.getInt("meses_garantia")));
                }
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(ProductoElectronico p) throws SQLException {
        String sql = "UPDATE producto_electronico SET rut_cliente=?, tipo_producto=?, marca=?, modelo=?, " +
                "precio_base=?, estado=?, ram_gb=?, tipo_computador=?, almacenamiento_gb=?, " +
                "tiene_5g=?, tipo_conexion=?, meses_garantia=? WHERE codigo_producto=?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getCliente().getRut());
            ps.setString(2, p.getTipoProducto().toUpperCase());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getModelo());
            ps.setDouble(5, p.getPrecioBase());
            ps.setString(6, p.getEstado().name());
            cargarParametrosEspecificos(ps, p, 7);
            ps.setString(13, p.getCodigoProducto());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(String codigoProducto) throws SQLException {
        String sql = "DELETE FROM producto_electronico WHERE codigo_producto = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoProducto);
            return ps.executeUpdate() > 0;
        }
    }

    private void cargarParametrosEspecificos(PreparedStatement ps, ProductoElectronico p, int offset) throws SQLException {
        if (p instanceof Computador c) {
            ps.setInt(offset, c.getRamGb());
            ps.setString(offset + 1, c.getTipoComputador());
            ps.setNull(offset + 2, Types.INTEGER);
            ps.setNull(offset + 3, Types.BOOLEAN);
            ps.setNull(offset + 4, Types.VARCHAR);
            ps.setNull(offset + 5, Types.INTEGER);
        } else if (p instanceof Smartphone s) {
            ps.setNull(offset, Types.INTEGER);
            ps.setNull(offset + 1, Types.VARCHAR);
            ps.setInt(offset + 2, s.getAlmacenamientoGb());
            ps.setBoolean(offset + 3, s.isTiene5g());
            ps.setNull(offset + 4, Types.VARCHAR);
            ps.setNull(offset + 5, Types.INTEGER);
        } else if (p instanceof Accesorio a) {
            ps.setNull(offset, Types.INTEGER);
            ps.setNull(offset + 1, Types.VARCHAR);
            ps.setNull(offset + 2, Types.INTEGER);
            ps.setNull(offset + 3, Types.BOOLEAN);
            ps.setString(offset + 4, a.getTipoConexion());
            ps.setInt(offset + 5, a.getMesesGarantia());
        }
    }
}