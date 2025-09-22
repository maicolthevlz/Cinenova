package org.example.Sala;

public class Sala {

    private int numero;
    private int capacidad;
    private String tipo; // "2D", "3D", "IMAX"
    private String tecnologiaSonido; // "Dolby Atmos", "Surround 7.1"
    private boolean accesible; // Para personas con movilidad reducida


    public Sala() {
    }


    public Sala(int numero, int capacidad, String tipo, String tecnologiaSonido, boolean accesible) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.tecnologiaSonido = tecnologiaSonido;
        this.accesible = accesible;
    }


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTecnologiaSonido() {
        return tecnologiaSonido;
    }

    public void setTecnologiaSonido(String tecnologiaSonido) {
        this.tecnologiaSonido = tecnologiaSonido;
    }

    public boolean isAccesible() {
        return accesible;
    }

    public void setAccesible(boolean accesible) {
        this.accesible = accesible;
    }

    // Método toString
    @Override
    public String toString() {
        return "Sala{" +
                "numero=" + numero +
                ", capacidad=" + capacidad +
                ", tipo='" + tipo + '\'' +
                ", tecnologiaSonido='" + tecnologiaSonido + '\'' +
                ", accesible=" + accesible +
                '}';
    }
}