package com.tecnostore.model;

import java.util.List;

public class Smartphone extends ProductoElectronico implements Garantizable {
    private int almacenamientoGb;
    private boolean tiene5g;

    public Smartphone(String codigo, String marca, String modelo, double precioBase,
                      EstadoProducto estado, Cliente cliente, int almacenamientoGb, boolean tiene5g)
            throws ValidacionNegocioException {
        super(codigo, marca, modelo, precioBase, estado, cliente);
        setAlmacenamientoGb(almacenamientoGb);
        this.tiene5g = tiene5g;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase();
        if (almacenamientoGb == 256 || almacenamientoGb == 512) total += 30000;
        if (tiene5g) total += 20000;
        return total;
    }

    @Override
    public String generarPolizaGarantia() {
        return "PÓLIZA SMARTPHONE [" + getCodigoProducto() + "]\n" +
                "Equipo: " + getMarca() + " " + getModelo() + " (" + almacenamientoGb + " GB, 5G: " + (tiene5g ? "Sí" : "No") + ")\n" +
                "Cobertura: 12 meses contra fallas de fábrica.";
    }

    @Override
    public String getTipoProducto() { return "Smartphone"; }

    public int getAlmacenamientoGb() { return almacenamientoGb; }
    public void setAlmacenamientoGb(int almacenamientoGb) throws ValidacionNegocioException {
        if (!List.of(64, 128, 256, 512).contains(almacenamientoGb)) {
            throw new ValidacionNegocioException("El almacenamiento debe ser 64, 128, 256 o 512 GB.");
        }
        this.almacenamientoGb = almacenamientoGb;
    }

    public boolean isTiene5g() { return tiene5g; }
    public void setTiene5g(boolean tiene5g) { this.tiene5g = tiene5g; }
}