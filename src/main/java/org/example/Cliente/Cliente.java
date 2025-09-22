package org.example.Cliente;

public class Cliente {
    // Atributos
    private String nombre;
    private int documento;
    private String correo;
    private int telefono;
    private int edad;
    private String ciudad;
    private String pais;
    private String direccion;


    public Cliente() {
    }


    public Cliente(String nombre, int documento, String correo, int edad,
                   String ciudad, int telefono, String pais, String direccion) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
        this.edad = edad;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.pais = pais;
        this.direccion = direccion;
    }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getDocumento() { return documento; }
    public void setDocumento(int documento) { this.documento = documento; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public int getTelefono() { return telefono; }
    public void setTelefono(int telefono) { this.telefono = telefono; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    // Método toString
    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", documento=" + documento +
                ", correo='" + correo + '\'' +
                ", edad=" + edad +
                ", ciudad='" + ciudad + '\'' +
                ", telefono=" + telefono +
                ", pais='" + pais + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}

