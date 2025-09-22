package org.example.Asiento;

public class Asiento {
    // Atributos
    private String fila; // "A", "B", "C"...
    private int numero; // 1, 2, 3...
    private boolean esVIP;
    private boolean disponible;
    private String ubicacion; // "Centro", "Pasillo"


    public Asiento() {
    }


    public Asiento(String fila, int numero, boolean esVIP, boolean disponible, String ubicacion) {
        this.fila = fila;
        this.numero = numero;
        this.esVIP = esVIP;
        this.disponible = disponible;
        this.ubicacion = ubicacion;
    }


    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isEsVIP() {
        return esVIP;
    }

    public void setEsVIP(boolean esVIP) {
        this.esVIP = esVIP;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    // Método toString
    @Override
    public String toString() {
        return "Asiento{" +
                "fila='" + fila + '\'' +
                ", numero=" + numero +
                ", esVIP=" + esVIP +
                ", disponible=" + disponible +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}
