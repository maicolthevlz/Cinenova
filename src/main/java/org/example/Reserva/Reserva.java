package org.example.Reserva;

import org.example.Asiento.Asiento;
import org.example.Cliente.Cliente;
import org.example.Pelicula.Pelicula;

import java.time.LocalDateTime;

public class Reserva {
    private String idReserva;
    private Cliente cliente;
    private Pelicula pelicula;
    private Asiento asiento;
    private LocalDateTime fechaHora;
    private double totalPagado;
    private String estado;


    public Reserva() {
    }


    public Reserva(String idReserva, Cliente cliente, Pelicula pelicula, Asiento asiento,
                   LocalDateTime fechaHora, double totalPagado, String estado) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.pelicula = pelicula;
        this.asiento = asiento;
        this.fechaHora = fechaHora;
        this.totalPagado = totalPagado;
        this.estado = estado;
    }


    public String getIdReserva() { return idReserva; }
    public void setIdReserva(String idReserva) { this.idReserva = idReserva; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Pelicula getPelicula() { return pelicula; }
    public void setPelicula(Pelicula pelicula) { this.pelicula = pelicula; }

    public Asiento getAsiento() { return asiento; }
    public void setAsiento(Asiento asiento) { this.asiento = asiento; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public double getTotalPagado() { return totalPagado; }
    public void setTotalPagado(double totalPagado) { this.totalPagado = totalPagado; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }


    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva='" + idReserva + '\'' +
                ", cliente=" + cliente +
                ", pelicula=" + pelicula +
                ", asiento=" + asiento +
                ", fechaHora=" + fechaHora +
                ", totalPagado=" + totalPagado +
                ", estado='" + estado + '\'' +
                '}';
    }
}
