package org.example;

import org.example.Paquete;

import java.util.Stack;

public class PilaPaquete {

    private Stack<Paquete> pila;

    public PilaPaquete() {
        pila = new Stack<>();
    }

    // Añadir paquete a la pila
    public void push(Paquete paquete) {
        pila.push(paquete);
    }

    // Sacar el último paquete
    public Paquete pop() {
        if (pila.isEmpty()) {
            return null;
        }
        return pila.pop();
    }

    // Ver el paquete superior
    public Paquete peek() {
        if (pila.isEmpty()) {
            return null;
        }
        return pila.peek();
    }

    // ¿Está vacía?
    public boolean isEmpty() {
        return pila.isEmpty();
    }

    // Número de paquetes
    public int size() {
        return pila.size();
    }
}