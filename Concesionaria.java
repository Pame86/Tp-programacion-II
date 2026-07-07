import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Concesionaria {

    public static void main(String[] args) {
        // Cargo los vehículos
        List<Vehiculo> vehiculos = cargarVehiculos();

        // 1) Muestro todos los vehículos
        for (Vehiculo v : vehiculos) {
            System.out.println(v);
        }

        System.out.println("=============================");

        // 2) Busco el más caro y el más barato
        Vehiculo masCaro = vehiculos.get(0);
        Vehiculo masBarato = vehiculos.get(0);

        for (Vehiculo v : vehiculos) {
            if (v.getPrecio() > masCaro.getPrecio()) {
                masCaro = v;
            }
            if (v.getPrecio() < masBarato.getPrecio()) {
                masBarato = v;
            }
        }

        System.out.println("Vehículo más caro: " + masCaro.getMarca() + " " + masCaro.getModelo());
        System.out.println("Vehículo más barato: " + masBarato.getMarca() + " " + masBarato.getModelo());

        // 3) Busco vehículos con 'Y' en el modelo
        System.out.print("Vehículo que contiene en el modelo la letra 'Y': ");
        for (Vehiculo v : vehiculos) {
            if (v.getModelo().contains("Y")) {
                System.out.println(v.getMarca() + " " + v.getModelo() + v.formatearPrecio());
            }
        }

        System.out.println("=============================");

        // 4) Ordeno por precio (mayor a menor)
        List<Vehiculo> ordenadosPorPrecio = new ArrayList<>(vehiculos);
        Collections.sort(ordenadosPorPrecio); // Usa el compareTo que definimos

        System.out.println("Vehículos ordenados por precio de mayor a menor:");
        for (Vehiculo v : ordenadosPorPrecio) {
            System.out.println(v.getMarca() + " " + v.getModelo());
        }

        System.out.println("=============================");

        // 5) Orden natural: marca → modelo → precio
        List<Vehiculo> ordenNatural = new ArrayList<>(vehiculos);
        Collections.sort(ordenNatural, (v1, v2) -> {
            int comparacion = v1.getMarca().compareTo(v2.getMarca());
            if (comparacion != 0)
                return comparacion;

            comparacion = v1.getModelo().compareTo(v2.getModelo());
            if (comparacion != 0)
                return comparacion;

            return Double.compare(v1.getPrecio(), v2.getPrecio());
        });

        System.out.println("Vehículos ordenados por orden natural(marca, modelo, precio):");
        for (Vehiculo v : ordenNatural) {
            System.out.println(v);
        }
    }

    // Método que carga todos los vehículos
    public static List<Vehiculo> cargarVehiculos() {
        List<Vehiculo> lista = new ArrayList<>();
        lista.add(new Auto("Peugeot", "206", 4, 200000.00));
        lista.add(new Moto("Honda", "Titan", 125, 60000.00));
        lista.add(new Auto("Peugeot", "208", 5, 250000.00));
        lista.add(new Moto("Yamaha", "YBR", 160, 80500.50));
        return lista;
    }
}