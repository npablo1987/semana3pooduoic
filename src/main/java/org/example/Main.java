package org.example;

import org.example.models.Cliente;
import org.example.models.Direccion;
import org.example.models.Producto;
import org.example.models.Proveedor;


public class Main {
    public static void main(String[] args) {

        Direccion dirProv = new Direccion("Calle 1", "Santiago", "Chile");
        Direccion dirCli = new Direccion("Calle 2", "Santiago", "Chile");

        Proveedor prov = new Proveedor("Apple Store", dirProv);
        Proveedor prov2 = new Proveedor("Apple Store 2", dirCli);


        Producto prod = new Producto(1, "iPhone 13", 1000000);
        Producto prod2 = new Producto(2, "iPhone 14", 2000000);
        Producto prod3 = new Producto(3, "iPhone 15", 3000000);

        prov.agregarProducto(prod);
        prov.agregarProducto(prod2);
        prov.agregarProducto(prod3);

        prov2.agregarProducto(prod);

        prov.listartProductos();
        prov2.listartProductos();

        Cliente cliente1 = new Cliente("Javier Gonzalez", dirCli);

        cliente1.agregarProductoAlCarrito(prod);
        cliente1.agregarProductoAlCarrito(prod2);
        cliente1.agregarProductoAlCarrito(prod3);

        cliente1.listarCarrito();

    }
}