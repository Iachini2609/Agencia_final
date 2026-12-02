package Modelo;

public class Empleado {

    private int id;
    private String nombre;
    private String apellido;
    private String dni;
    private String contrasena;
    private boolean sueldoFijo;

    public Empleado() {
    }

    // Constructor sin ID (compatibilidad)
    public Empleado(String nombre, String apellido, String dni, String contrasena) {
        this(nombre, apellido, dni, contrasena, false);
    }

    // Constructor sin ID con sueldoFijo
    public Empleado(String nombre, String apellido, String dni, String contrasena, boolean sueldoFijo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.contrasena = contrasena;
        this.sueldoFijo = sueldoFijo;
    }

    // Constructor con ID (compatibilidad)
    public Empleado(int id, String nombre, String apellido, String dni, String contrasena) {
        this(id, nombre, apellido, dni, contrasena, false);
    }

    // Constructor completo con ID y sueldoFijo
    public Empleado(int id, String nombre, String apellido, String dni, String contrasena, boolean sueldoFijo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.contrasena = contrasena;
        this.sueldoFijo = sueldoFijo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public boolean isSueldoFijo() {
        return sueldoFijo;
    }

    public void setSueldoFijo(boolean sueldoFijo) {
        this.sueldoFijo = sueldoFijo;
    }
}