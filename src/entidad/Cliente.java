
package entidad;

import java.sql.Date;

public class Cliente {
    private int idCliente, dni, telefono, estado;
    private String nombre, apellido, direccion, nacionalidad, provincia, genero, email;
    private Date fechaNacimiento;

    public Cliente() {}

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int v) { idCliente = v; }
    public int getDni() { return dni; }
    public void setDni(int v) { dni = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { nombre = v; }
    public String getApellido() { return apellido; }
    public void setApellido(String v) { apellido = v; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date v) { fechaNacimiento = v; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String v) { direccion = v; }
    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String v) { nacionalidad = v; }
    public String getProvincia() { return provincia; }
    public void setProvincia(String v) { provincia = v; }
    public String getGenero() { return genero; }
    public void setGenero(String v) { genero = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public int getTelefono() { return telefono; }
    public void setTelefono(int v) { telefono = v; }
    public int getEstado() { return estado; }
    public void setEstado(int v) { estado = v; }
}
