public class Huesped {
    public String documento;
    public String nombre;
    public int edad;
    public String genero; // "Masculino" o "Femenino"

    public Huesped(String documento, String nombre, int edad, String genero) {
        this.documento = documento;
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
    }

    public String toString() {
        return "Identificacion: " + documento + " | Nombre: " + nombre + " | Edad: " + edad + " | Genero: " + genero;
    }
}
