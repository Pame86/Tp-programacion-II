public class Auto extends Vehiculo {
    private int puertas;
    
    // Constructor del Auto
    public Auto(String marca, String modelo, int puertas, double precio) {
        super(marca, modelo, precio); // Llama al constructor de Vehiculo
        this.puertas = puertas;
    }
    
    // Implementa el método abstracto de Vehiculo
    
    public String getTipoCaracteristica() {
        return "Puertas: " + puertas;
    }
    

    public String toString() {
        return "Marca: " + marca + "// Modelo: " + modelo + "// Puertas: " + puertas + "// Precio:" + formatearPrecio();
    }
}