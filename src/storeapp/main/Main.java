package storeapp.main;

import storeapp.domain.*; // Importa todo el dominio (Person, Customer, Admin, Product, Category, Order)
import storeapp.view.MenuApp;

import java.util.ArrayList;
import java.util.List; // Fundamental para que 'List<Product>' funcione

public class Main {

    public static void main(String[] args) { // new link to clase utilitaria

        MenuApp.showMainMenu();  // relación con nueva clase utilitaria MenuApp

        // 1. Probando la clase Person
        Person user = new Person();
        user.setId(100);
        user.setName("Andrey");

        Person user2 = new Person(1, "Pepe", "Perez", "pp@mail.com", "1234", true);

        // 2. Probando la herencia con Customer, **lista vacía por el momento**
        Customer cliente = new Customer(2, "Marta", "Gomez", "marta@mail.com", "pass456", true, 500000.0, "Frecuente");
        System.out.println("Cliente registrado: " + cliente.getName() + " con un cupo de: $" + cliente.getQuote());

        // 3. Probando Product y el stock
        Category dama = new Category(1, "Damas", "Ropa para mujer", true);
        Product camisa = new Product(10, "Blusa Seda", 85000.0, "Talla M, Color Azul", dama, 20, true);
        System.out.println("Producto: " + camisa.getName() + " | Stock inicial: " + camisa.getQuantity());
        camisa.updateStock(2); // Simulando una venta

        // 4. Probando la clase Admin
        Admin lucia = new Admin(1, "Lucía", "Estrada", "lucia@store.com", "admin123", true, "Gerente", "TOTAL");
        System.out.println("\n--- Acceso Administrativo ---");
        System.out.println("Bienvenida, " + lucia.getName() + " [Rol: " + lucia.getRole() + "]");

        // 5. Probando la clase Order, creamos la lista de productos para la orden de venta
        List<Product> productosVenta = new ArrayList<>();
        productosVenta.add(camisa);
        Order pedidoMarta = new Order(501, productosVenta, cliente, 10000.0, "Crédito", "Pendiente");

        System.out.println("\n--- Resumen de Venta ---"); // Simulación de orden de venta
        System.out.println("Orden ID: " + pedidoMarta.getOrderId());
        System.out.println("Cliente: " + pedidoMarta.getCustomer().getName());
        System.out.println("Total a pagar (con envío): $" + pedidoMarta.calculateTotalPrice());

        // 6. Probando la adición de nuevo cliente en consola
        System.out.println("\n--- Registro Manual de Cliente ---");
        Customer nuevoCliente = new Customer();
        nuevoCliente.createPerson(nuevoCliente); // **Este método usa el Scanner interno**
    }
}