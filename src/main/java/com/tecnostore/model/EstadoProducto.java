package com.tecnostore.model;

// Lista cerrada de estados en orden estricto
public enum EstadoProducto {
    REGISTRADO("Registrado"),
    EN_PREPARACION("En Preparación"),
    LISTO_RETIRO("Listo para Retiro"),
    ENTREGADO("Entregado");

    private final String etiqueta;

    EstadoProducto(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public EstadoProducto siguienteEstado() {
        int nextIndex = this.ordinal() + 1;
        EstadoProducto[] valores = EstadoProducto.values();
        return (nextIndex < valores.length) ? valores[nextIndex] : this;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
