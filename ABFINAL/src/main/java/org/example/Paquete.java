package org.example;

public class Paquete {

    private String claveCobertura;
    private String descripcion;
    private long timestamp;

    public Paquete(String claveCobertura, String descripcion) {
        this.claveCobertura = claveCobertura;
        this.descripcion = descripcion;
        this.timestamp = System.currentTimeMillis();
    }

    public String getClaveCobertura() {
        return claveCobertura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "claveCobertura='" + claveCobertura + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}