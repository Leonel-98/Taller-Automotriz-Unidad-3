package org.example;

public class Vehiculo {

    private String placa;
    private String propietario;
    private String marca;
    private String modelo;
    private String tipoServicio;
    private String estado;

    public Vehiculo(String placa, String propietario, String marca,
                    String modelo, String tipoServicio, String estado) {
        this.placa = placa;
        this.propietario = propietario;
        this.marca = marca;
        this.modelo = modelo;
        this.tipoServicio = tipoServicio;
        this.estado = estado;
    }

    public String getPlaca() {
        return placa;
    }

    public String getPropietario() {
        return propietario;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "placa='" + placa + '\'' +
                ", propietario='" + propietario + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", tipoServicio='" + tipoServicio + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vehiculo)) return false;

        Vehiculo otro = (Vehiculo) obj;
        return placa.equalsIgnoreCase(otro.placa);
    }

    @Override
    public int hashCode() {
        return placa.toUpperCase().hashCode();
    }
}