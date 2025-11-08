package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Proveedor {
    private String nombre;
    private Direccion direccion;
    private List<Producto> productos = new ArrayList<>();

    public Proveedor(String nombre, Direccion direccion){
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void agregarProducto(Producto p){
        productos.add(p);
    }


    public void listartProductos(){
        System.out.println("Productos de : "+nombre+ "( "+ direccion +")");
        for(Producto p : productos){
            System.out.println(" - "+ p.getDescripcion());
        }

    }

}
