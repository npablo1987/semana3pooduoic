package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private Direccion direccion;
    private List<Producto> carrito = new ArrayList<>();


    public Cliente(String nombre, Direccion direccion){
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void agregarProductoAlCarrito(Producto p){
        carrito.add(p);
    }

    public void listarCarrito(){
        System.out.println("Carrito de: " + nombre + "[ "+direccion+" ]");
        for(Producto p : carrito){
            System.out.println(" - " + p.getDescripcion());
        }
    }




}
