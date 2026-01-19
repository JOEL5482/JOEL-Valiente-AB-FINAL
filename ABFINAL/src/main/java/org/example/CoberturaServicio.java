package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;

public class CoberturaServicio {

    private List<Cobertura> tramosCubiertos;
    private PilaPaquete pila;

    // Constructor
    public CoberturaServicio(PilaPaquete pila) {
        this.pila = pila;
        cargarCobertura();
    }

    // Cargar JSON de cobertura
    private void cargarCobertura() {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("cobertura.json");
            if (is == null) {
                System.out.println("⚠️ ERROR: No se encontró el archivo cobertura.json en resources.");
                return;
            }
            Gson gson = new Gson();
            Type listType = new TypeToken<List<Cobertura>>() {}.getType();
            tramosCubiertos = gson.fromJson(new InputStreamReader(is), listType);

            // --- CHIVATO DE CONTROL ---
            if (tramosCubiertos != null) {
                System.out.println(" DEBUG: Se han cargado " + tramosCubiertos.size() + " líneas de cobertura correctamente.");
            } else {
                System.out.println("⚠ DEBUG: El archivo se leyó pero la lista está vacía o es nula.");
            }

        } catch (Exception e) {
            System.out.println(" Error CRÍTICO al leer cobertura.json: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Procesar direcciones y generar paquetes si hay cobertura
    public void procesarDirecciones(String archivoDirecciones) {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("direcciones.json");
            // Si el nombre no funciona directo, intentamos cargarlo tal cual
            if (is == null) is = getClass().getClassLoader().getResourceAsStream(archivoDirecciones);

            if (is == null) {
                System.out.println("No se encontró el archivo direcciones.json");
                return;
            }

            Gson gson = new Gson();
            Type listType = new TypeToken<List<Direccion>>() {}.getType();
            List<Direccion> direcciones = gson.fromJson(new InputStreamReader(is), listType);

            if (direcciones != null) {
                for (Direccion d : direcciones) {
                    if (estaEnCobertura(d)) {
                        Paquete paquete = new Paquete(d.getClave(),
                                "Cobertura disponible para " + d.getDireccion());
                        pila.push(paquete);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al procesar direcciones: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- CORRECCIÓN IMPORTANTE: Método blindado contra espacios ---
    public boolean estaEnCobertura(Direccion d) {
        if (tramosCubiertos == null || d == null || d.getClave() == null) return false;

        String claveBuscada = d.getClave().trim(); // Quitamos espacios invisibles

        for (Cobertura c : tramosCubiertos) {
            if (c.getClave() != null) {
                // Comparamos limpiando espacios en ambos lados
                if (c.getClave().trim().equals(claveBuscada)) {
                    return true;
                }
            }
        }
        return false;
    }

    // --- CORRECCIÓN IMPORTANTE: Nombres coinciden con el JSON ---
    public static class Cobertura {
        private String clave;
        private String direccion; // ANTES ERA 'descripcion', AHORA ES 'direccion'

        public String getClave() { return clave; }
        public String getDireccion() { return direccion; }
    }
}
