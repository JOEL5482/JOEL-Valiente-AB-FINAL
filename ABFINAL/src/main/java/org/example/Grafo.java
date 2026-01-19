package org.example;

import java.util.*;

public class Grafo {
    // Mapa de Adyacencia:
    // ClaveOrigen -> (ClaveDestino -> Distancia)
    private Map<String, Map<String, Integer>> adyacencia = new HashMap<>();

    // Método para agregar una conexión (ruta/cable) entre dos direcciones
    public void agregarRuta(String origen, String destino, int distancia) {
        // Agregamos ruta de A -> B
        adyacencia.putIfAbsent(origen, new HashMap<>());
        adyacencia.get(origen).put(destino, distancia);

        // Agregamos ruta de B -> A (bidireccional, como una calle de doble sentido)
        adyacencia.putIfAbsent(destino, new HashMap<>());
        adyacencia.get(destino).put(origen, distancia);
    }

    // ALGORITMO DE DIJKSTRA
    public List<String> obtenerRutaMasCorta(String inicio, String fin) {
        // Estructuras para el algoritmo
        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> anteriores = new HashMap<>(); // Para reconstruir el camino
        PriorityQueue<Nodo> colaPrioridad = new PriorityQueue<>(Comparator.comparingInt(n -> n.distancia));
        Set<String> visitados = new HashSet<>();

        // Inicialización
        for (String vertice : adyacencia.keySet()) {
            distancias.put(vertice, Integer.MAX_VALUE); // Distancia infinita al principio
        }
        distancias.put(inicio, 0); // Distancia 0 al origen
        colaPrioridad.add(new Nodo(inicio, 0));

        while (!colaPrioridad.isEmpty()) {
            Nodo actual = colaPrioridad.poll();
            String idActual = actual.id;

            if (idActual.equals(fin)) break; // Llegamos al destino
            if (visitados.contains(idActual)) continue;
            visitados.add(idActual);

            // Revisar vecinos
            Map<String, Integer> vecinos = adyacencia.get(idActual);
            if (vecinos == null) continue;

            for (Map.Entry<String, Integer> vecino : vecinos.entrySet()) {
                String idVecino = vecino.getKey();
                int pesoArista = vecino.getValue();
                int nuevaDistancia = distancias.get(idActual) + pesoArista;

                if (nuevaDistancia < distancias.get(idVecino)) {
                    distancias.put(idVecino, nuevaDistancia);
                    anteriores.put(idVecino, idActual); // Guardamos de dónde venimos
                    colaPrioridad.add(new Nodo(idVecino, nuevaDistancia));
                }
            }
        }

        return reconstruirCamino(anteriores, fin);
    }

    // Método auxiliar para dar la vuelta al camino y devolver la lista ordenada
    private List<String> reconstruirCamino(Map<String, String> anteriores, String fin) {
        LinkedList<String> camino = new LinkedList<>();
        String paso = fin;

        // Si no llegamos al destino, devolvemos lista vacía
        if (!anteriores.containsKey(paso)) return camino;

        camino.add(paso);
        while (anteriores.containsKey(paso)) {
            paso = anteriores.get(paso);
            camino.addFirst(paso);
        }
        return camino;
    }

    // Clase interna auxiliar para la cola de prioridad
    private static class Nodo {
        String id;
        int distancia;
        public Nodo(String id, int distancia) {
            this.id = id;
            this.distancia = distancia;
        }
    }





}