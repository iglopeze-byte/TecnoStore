package com.tecnostore.model;

// Clase abstracta base del modelo
public abstract class ProductoElectronico {
    private String codigoProducto;
    private String marca;
    private String modelo;
    private double precioBase;
    private EstadoProducto estado;
    private Cliente cliente;

    public ProductoElectronico(String codigoProducto, String marca, String modelo,
                               double precioBase, EstadoProducto estado, Cliente cliente)
            throws ValidacionNegocioException {
        setCodigoProducto(codigoProducto);
        setMarca(marca);
        setModelo(modelo);
        setPrecioBase(precioBase);
        this.estado = (estado != null) ? estado : EstadoProducto.REGISTRADO;
        setCliente(cliente);
    }

    // Polimorfismo: cada subtipo calcula su propio precio final
    public abstract double calcularPrecioFinal();

    // Sobrecarga de método: aplica descuento porcentual
    public double calcularPrecioFinal(double porcentajeDescuento) {
        double precioNormal = calcularPrecioFinal();
        return precioNormal - (precioNormal * (porcentajeDescuento / 100.0));
    }

    public abstract String getTipoProducto();

    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) throws ValidacionNegocioException {
        if (codigoProducto == null || !codigoProducto.trim().matches("^[A-Z]{3}-\\d{4}$")) {
            throw new ValidacionNegocioException("El código debe tener 3 letras mayúsculas, guion y 4 números (Ej: PRD-1042).");
        }
        this.codigoProducto = codigoProducto.trim();
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) throws ValidacionNegocioException {
        if (marca == null || marca.trim().isEmpty()) {
            throw new ValidacionNegocioException("La marca del producto es obligatoria.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) throws ValidacionNegocioException {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new ValidacionNegocioException("El modelo del producto es obligatorio.");
        }
        this.modelo = modelo.trim();
    }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) throws ValidacionNegocioException {
        if (precioBase <= 0 || precioBase > 5000000) {
            throw new ValidacionNegocioException("El precio base debe ser mayor a $0 y hasta $5.000.000.");
        }
        this.precioBase = precioBase;
    }

    public EstadoProducto getEstado() { return estado; }
    public void setEstado(EstadoProducto estado) { this.estado = estado; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) throws ValidacionNegocioException {
        if (cliente == null) {
            throw new ValidacionNegocioException("Debe asociar un cliente al producto.");
        }
        this.cliente = cliente;
    }
}