public class Habitacion {
    public int numero;
    public String tipo;   // "Sencilla", "Doble", "Familiar"
    public String estado; // "Disponible", "Ocupada"

    public Habitacion(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
        this.estado = "Disponible";
    }

    public double getPrecioPorNoche() {
        if (tipo.equalsIgnoreCase("Sencilla")){
            return 155000;
        }
        if (tipo.equalsIgnoreCase("Doble")){
            return 80000;
        }
        return 55000; // Familiar
    }

    public String toString() {
        return "Hab#" + numero + " | Tipo: " + tipo + " | Estado: " + estado;
    }
}
