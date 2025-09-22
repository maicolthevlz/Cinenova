package org.example;

import org.example.Cliente.Cliente;
import org.example.Pelicula.Pelicula;
import org.example.Sala.Sala;
import org.example.Asiento.Asiento;
import org.example.Reserva.Reserva;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("Juanca", 10409050, "juanca@gmail.com", 18,
                "Medellín", 32064090, "Colombia", "circular 4 #70 80");

        Cliente cliente2 = new Cliente();
        cliente2.setNombre("samuel");
        cliente2.setDocumento(1033183423);
        cliente2.setCorreo("samuelxrt@gmail.com");
        cliente2.setEdad(19);
        cliente2.setCiudad("Medellín");
        cliente2.setTelefono(304070071);
        cliente2.setPais("Colombia");
        cliente2.setDireccion("carrera 77 #48 63");


        Pelicula pelicula1 = new Pelicula("Inception", "Ciencia ficción", 148,
                "PG-13", "Christopher Nolan", "Sueños dentro de sueños.");

        Pelicula pelicula2 = new Pelicula();
        pelicula2.setTitulo("Avengers: Endgame");
        pelicula2.setGenero("Acción");
        pelicula2.setDuracion(181);
        pelicula2.setClasificacion("PG-13");
        pelicula2.setDirector("Russo Brothers");
        pelicula2.setSinopsis("La batalla final contra Thanos.");


        Sala sala1 = new Sala(1, 120, "IMAX", "Dolby Atmos", true);

        Sala sala2 = new Sala();
        sala2.setNumero(2);
        sala2.setCapacidad(80);
        sala2.setTipo("3D");
        sala2.setTecnologiaSonido("Surround 7.1");
        sala2.setAccesible(false);


        Asiento asiento1 = new Asiento("A", 10, true, true, "Centro");

        Asiento asiento2 = new Asiento();
        asiento2.setFila("B");
        asiento2.setNumero(15);
        asiento2.setEsVIP(false);
        asiento2.setDisponible(true);
        asiento2.setUbicacion("Pasillo");


        Reserva reserva1 = new Reserva("R001", cliente1, pelicula1, asiento1,
                LocalDateTime.of(2025, 9, 25, 18, 0), 25000, "Confirmada");

        Reserva reserva2 = new Reserva();
        reserva2.setIdReserva("R002");
        reserva2.setCliente(cliente2);
        reserva2.setPelicula(pelicula2);
        reserva2.setAsiento(asiento2);
        reserva2.setFechaHora(LocalDateTime.of(2025, 9, 26, 20, 30));
        reserva2.setTotalPagado(30000);
        reserva2.setEstado("Pendiente");


        System.out.println("====== CLIENTES ======");
        System.out.println(cliente1);
        System.out.println(cliente2);

        System.out.println("\n====== PELÍCULAS ======");
        System.out.println(pelicula1);
        System.out.println(pelicula2);

        System.out.println("\n====== SALAS ======");
        System.out.println(sala1);
        System.out.println(sala2);

        System.out.println("\n====== ASIENTOS ======");
        System.out.println(asiento1);
        System.out.println(asiento2);

        System.out.println("\n====== RESERVAS ======");
        System.out.println(reserva1);
        System.out.println(reserva2);
    }
}
