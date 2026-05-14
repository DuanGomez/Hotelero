public class Servicio {
    public int codigo;
    public String nombre;
    public double precio;
    // Para servicios con cantidad (lavanderia=prendas, restaurante=platos, vehiculo=dias)
    public int cantidad;

    public Servicio(int codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double getTotal() {
        return precio * cantidad;
    }

    public String toString() {
        return nombre + " x" + cantidad + " = $" + getTotal();
    }
}
