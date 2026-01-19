package org.example;

import com.google.gson.Gson; // Necesario para el truco de crear direcciones
import java.util.List;
import org.jgrapht.Graph;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleWeightedGraph;

public class Main {

    public static void main(String[] args) {

        // =========================================================
        // 1. LÓGICA ORIGINAL (Pilas y Cobertura)
        // =========================================================
        PilaPaquete pila = new PilaPaquete();
        CoberturaServicio servicio = new CoberturaServicio(pila);

        // Procesamos el JSON de direcciones
        servicio.procesarDirecciones("src/main/resources/direcciones.json");

        System.out.println("Paquetes generados: " + pila.size());
        System.out.println("Listado de paquetes (del último al primero):");
        while (!pila.isEmpty()) {
            System.out.println(pila.pop());
        }

        // =========================================================
        // 2. PRUEBAS MANUALES DE COBERTURA
        // =========================================================
        System.out.println("\n---------------------------------------------------");
        System.out.println("--- PRUEBAS DE VERIFICACIÓN DE SERVICIO ---");
        System.out.println("---------------------------------------------------");

        // Probamos una clave que SÍ existe
        testarDireccion(servicio, "1814003004", "LOTERIA");

        // Probamos una clave que NO existe (o que añadiste al json pero no a cobertura)
        testarDireccion(servicio, "0702703005", "PAU CASASNOVES");


        // =========================================================
        // 3. NUEVA SECCIÓN: GRAFO Y RUTAS (Dijkstra)
        // =========================================================
        System.out.println("\n---------------------------------------------------");
        System.out.println("--- CÁLCULO DE RUTA ÓPTIMA (ALGORITMO DIJKSTRA) ---");
        System.out.println("---------------------------------------------------");

        // 1. Instanciamos el grafo
        Grafo redFibra = new Grafo();

        // 2. Definimos las conexiones (Simulamos distancias en metros entre las claves de Sevilla)
        // Ruta paso a paso: A -> B -> C -> D
        redFibra.agregarRuta("4109111010", "4109111012", 10); // 10 metros
        redFibra.agregarRuta("4109111012", "4109111019", 15); // 15 metros
        redFibra.agregarRuta("4109111019", "4109111018", 20); // 20 metros

        // Un "cable directo" pero muy largo (para probar que Dijkstra NO lo elige)
        redFibra.agregarRuta("4109111010", "4109111018", 100); // 100 metros (muy lejos)

        // 3. Definimos origen y destino
        String origen = "4109111010"; // Inicio
        String destino = "4109111018"; // Fin

        System.out.println(" Calculando la mejor ruta entre:");
        System.out.println("   Origen: " + origen);
        System.out.println("   Destino: " + destino);
        System.out.println("...");

        // 4. Ejecutamos el algoritmo
        List<String> ruta = redFibra.obtenerRutaMasCorta(origen, destino);

        // 5. Imprimimos el resultado
        if (ruta.isEmpty()) {
            System.out.println(" No hay conexión posible entre estas dos direcciones.");
        } else {
            System.out.println(" RUTA ENCONTRADA (La más rápida):");
            for (int i = 0; i < ruta.size(); i++) {
                System.out.print(ruta.get(i));
                if (i < ruta.size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println("\n   (El algoritmo ha evitado el camino largo de 100m)");
        }
    }

    // =========================================================
    // MÉTODOS AUXILIARES
    // =========================================================

    public static void testarDireccion(CoberturaServicio servicio, String clave, String nombre) {
        // TRUCO: Usamos Gson para crear la dirección sin modificar Direccion.java
        Gson gson = new Gson();
        String jsonSimulado = "{\"clave\":\"" + clave + "\", \"direccion\":\"" + nombre + "\"}";
        Direccion dirPrueba = gson.fromJson(jsonSimulado, Direccion.class);

        // Llamamos al servicio
        if (servicio.estaEnCobertura(dirPrueba)) {
            System.out.println(" SI DAMOS SERVICIO a: " + nombre + " [Clave: " + clave + "]");
        } else {
            System.out.println(" NO DAMOS SERVICIO a: " + nombre + " [Clave: " + clave + "]");
        }
    }

}