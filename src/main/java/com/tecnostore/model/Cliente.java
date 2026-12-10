package com.tecnostore.model;

// Entidad relacionada en relación 1 a muchos con ProductoElectronico
public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correo;

    public Cliente(String rut, String nombreCompleto, String telefono, String correo) throws ValidacionNegocioException {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getRut() { return rut; }
    public void setRut(String rut) throws ValidacionNegocioException {
        if (rut == null || !rut.trim().matches("^\\d{7,8}-[\\dkK]$")) {
            throw new ValidacionNegocioException("RUT inválido. Use formato sin puntos y con guion (Ej: 12345678-9).");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) throws ValidacionNegocioException {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new ValidacionNegocioException("El nombre del cliente es obligatorio.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) throws ValidacionNegocioException {
        if (telefono == null || !telefono.trim().matches("^\\d{9}$")) {
            throw new ValidacionNegocioException("El teléfono debe tener exactamente 9 dígitos numéricos.");
        }
        this.telefono = telefono.trim();
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) throws ValidacionNegocioException {
        if (correo == null || !correo.trim().contains("@")) {
            throw new ValidacionNegocioException("Ingrese un correo electrónico válido.");
        }
        this.correo = correo.trim();
    }

    @Override
    public String toString() {
        return rut + " - " + nombreCompleto;
    }
}
