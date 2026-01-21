package com.example.seeders;

import com.example.models.Pedido;
import com.example.models.Producto;
import com.example.models.Usuario;
import com.example.services.ProductoService;
import com.example.services.UsuarioService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class DatabaseSeeder {
    public static void main(String[] args) {
        UsuarioService usuarioService = new UsuarioService();
        ProductoService productoService = new ProductoService();

        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("FIFA 24", 70));
        productos.add(new Producto("GTA VI", 90));
        productos.add(new Producto("Zelda", 60));
        productos.add(new Producto("Mario Kart", 55));
        productos.add(new Producto("Call of Duty", 80));
        productos.add(new Producto("Minecraft", 30));
        productos.add(new Producto("Elden Ring", 75));
        productos.add(new Producto("Forza Horizon", 65));
        productos.add(new Producto("Cyberpunk 2077", 50));
        productos.add(new Producto("Red Dead Redemption 2", 45));


        for (Producto p : productos) {
            productoService.crear(p);
        }

        for (int i = 1; i <= 10; i++) {
            Usuario usuario = new Usuario("Usuario" + i, "usuario" + i + "@mail.com");

            Pedido pedido = new Pedido(0);

            Collections.shuffle(productos);
            Producto p1 = productos.get(0);
            Producto p2 = productos.get(1);
            pedido.agregarProducto(p1);
            pedido.agregarProducto(p2);


            double total = p1.getPrecio() + p2.getPrecio();
            pedido.setTotal(total);


            usuario.agregarPedido(pedido);
            usuarioService.crear(usuario);
        }


        System.out.println("Seeder completado: ");
        System.out.println("- 10 usuarios creados");
        System.out.println("- 10 productos creados");
        System.out.println("- 10 pedidos creados (1 por usuario)");
        System.out.println("Datos sembrados correctamente 🌱");
    }
}