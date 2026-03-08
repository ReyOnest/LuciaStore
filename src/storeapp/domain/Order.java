package storeapp.domain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private int orderId;
    private Date date;
    private List<Product> products; // Agregación de productos (Muchos a Muchos)
    private Customer customer;     // Asociación con la clase Customer
    private double shippingPrice;
    private String orderType;      // Tipo de pago Crédito o Contado
    private String orderStatus;    // Estado de la orden "Pendiente", "Entregado", "Pagado"

    // Constructor vacío
    public Order() {
        this.date = new Date();
        this.products = new ArrayList<>();
    }

    // Constructores de la clase Order
    public Order(int orderId, List<Product> products, Customer customer, double shippingPrice, String orderType, String orderStatus) {
        this.orderId = orderId;
        this.date = new Date();
        this.products = products;
        this.customer = customer;
        this.shippingPrice = shippingPrice;
        this.orderType = orderType;
        this.orderStatus = orderStatus;
    }

    // Getters y Setters de la clase Order

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public double getShippingPrice() { return shippingPrice; }
    public void setShippingPrice(double shippingPrice) { this.shippingPrice = shippingPrice; }

    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }

    // Métodos propios de la clase Order

    public double calculateTotalPrice() { // Calcula el total de la venta
        double total = 0;
        if (products != null && !products.isEmpty()) {
            for (Product p : products) {
                total += p.getPrice();
            }
        }
        return total + shippingPrice;
    }

    public void addProductToOrder(Product p, int qty) { // Añade un producto a la orden y actualiza el stock automáticamente
        this.products.add(p);
        p.updateStock(qty);
    }
}