public class CheckIn {
    public Huesped huesped;
    public Habitacion habitacion;
    public int noches;
    public String medioPago;
    public double totalPagado;

    // Lista enlazada de servicios adquiridos por este huesped
    public ListaEnlazada servicios;

    public CheckIn(Huesped huesped, Habitacion habitacion, int noches) {
        this.huesped = huesped;
        this.habitacion = habitacion;
        this.noches = noches;
        this.servicios = new ListaEnlazada();
        this.medioPago = "";
        this.totalPagado = 0;
    }

    // Calcula el total antes de descuento
    public double calcularSubtotal() {
        double total = habitacion.getPrecioPorNoche() * noches;
        Nodo actual = servicios.cabeza;
        while (actual != null) {
            Servicio s = (Servicio) actual.dato;
            total += s.getTotal();
            actual = actual.siguiente;
        }
        return total;
    }

    public double getDescuento() {
        int edad = huesped.edad;
        if (edad < 5){
            return 0.15;
        }
        if (edad > 60){
            return 0.25;
        }
        return 0.05;
    }

    public double calcularTotal() {
        double subtotal = calcularSubtotal();
        return subtotal - (subtotal * getDescuento());
    }
}
