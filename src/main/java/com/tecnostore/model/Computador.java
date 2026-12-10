package com.tecnostore.model;

import java.util.List;

public class Computador extends ProductoElectronico implements Garantizable {
    private int ramGb;
    private String tipoComputador;

    public Computador(String codigo, String marca, String modelo, double precioBase,
                      EstadoProducto estado, Cliente cliente, int ramGb, String tipoComputador)
            throws ValidacionNegocioException {
        super(codigo, marca, modelo, precioBase, estado, cliente);
        setRamGb(ramGb);
        setTipoComputador(tipoComputador);
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase();
        if (ramGb == 32 || ramGb == 64) total += 40000;
        if ("Notebook".equalsIgnoreCase(tipoComputador)) total += 25000;
        return total;
    }

    @Override
    public String generarPolizaGarantia() {
        return "PÓLIZA COMPUTADOR [" + getCodigoProducto() + "]\n" +
                "Equipo: " + getMarca() + " " + getModelo() + " (" + tipoComputador + " - " + ramGb + " GB RAM)\n" +
                "Cobertura: 12 meses de garantía técnica en tienda.";
    }

    @Override
    public String getTipoProducto() { return "Computador"; }

    public int getRamGb() { return ramGb; }
    public void setRamGb(int ramGb) throws ValidacionNegocioException {
        if (!List.of(8, 16, 32, 64).contains(ramGb)) {
            throw new ValidacionNegocioException("La RAM debe ser 8, 16, 32 o 64 GB.");
        }
        this.ramGb = ramGb;
    }

    public String getTipoComputador() { return tipoComputador; }
    public void setTipoComputador(String tipoComputador) throws ValidacionNegocioException {
        if (!List.of("Notebook", "Escritorio").contains(tipoComputador)) {
            throw new ValidacionNegocioException("El tipo de computador debe ser Notebook o Escritorio.");
        }
        this.tipoComputador = tipoComputador;
    }
}