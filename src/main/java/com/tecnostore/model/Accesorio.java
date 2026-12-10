package com.tecnostore.model;

import java.util.List;

public class Accesorio extends ProductoElectronico {
    private String tipoConexion;
    private int mesesGarantia;

    public Accesorio(String codigo, String marca, String modelo, double precioBase,
                     EstadoProducto estado, Cliente cliente, String tipoConexion, int mesesGarantia)
            throws ValidacionNegocioException {
        super(codigo, marca, modelo, precioBase, estado, cliente);
        setTipoConexion(tipoConexion);
        setMesesGarantia(mesesGarantia);
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase();
        if ("Inalámbrico".equalsIgnoreCase(tipoConexion) || "Bluetooth".equalsIgnoreCase(tipoConexion)) {
            total += 5000;
        }
        total += (mesesGarantia * 1500);
        return total;
    }

    @Override
    public String getTipoProducto() { return "Accesorio"; }

    public String getTipoConexion() { return tipoConexion; }
    public void setTipoConexion(String tipoConexion) throws ValidacionNegocioException {
        if (!List.of("Inalámbrico", "USB", "Bluetooth").contains(tipoConexion)) {
            throw new ValidacionNegocioException("La conexión debe ser Inalámbrico, USB o Bluetooth.");
        }
        this.tipoConexion = tipoConexion;
    }

    public int getMesesGarantia() { return mesesGarantia; }
    public void setMesesGarantia(int mesesGarantia) throws ValidacionNegocioException {
        if (mesesGarantia < 0 || mesesGarantia > 24) {
            throw new ValidacionNegocioException("La garantía extendida debe estar entre 0 y 24 meses.");
        }
        this.mesesGarantia = mesesGarantia;
    }
}
