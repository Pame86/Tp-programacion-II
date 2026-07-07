import java.text.DecimalFormat;

public abstract class Vehiculo implements Comparable<Vehiculo> {
    protected String marca;
    protected String modelo;
    protected double precio;
    
    // Constructor: crea un vehículo con sus datos
    public Vehiculo(String marca, String modelo, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }
    
    // métodos para obtener los datos
    public String getMarca() {
        return marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    // Método abstracto: cada tipo de vehículo lo implementa diferente
    public abstract String getTipoCaracteristica();
    
    // define cómo ordenar vehículos (por precio, de mayor a menor)
    public int compareTo(Vehiculo otro) {
        return Double.compare(otro.precio, this.precio);
    }
    
    // Método para formatear el precio en formato argentino ($200.000,00)
    protected String formatearPrecio() {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        String temp = df.format(precio);
        return "$" + temp.replace(",", "X").replace(".", ",").replace("X", ".");
    }
}