package proyectolistas;

public class Contact {
    String nombre;
    String direccion;
    String telefono;

    public Contact(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " (" + telefono + ") - " + direccion;
    }
}
