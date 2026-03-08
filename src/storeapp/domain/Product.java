package storeapp.domain;

public class Product {
    private int idProduct; // renombrado de id a idProduct
    private String name;
    private double price;
    private String description;
    private Category category; // Asociación con la clase Category
    private int quantity;  // **stock en el ejercicio del profe**
    private boolean status; // **state en el ejercicio del profe

    // Constructor vacío
    public Product() {}

    // Constructores de la clase Product
    public Product(int idProduct, String name, double price, String description, Category category, int quantity, boolean status) {
        this.idProduct = idProduct; //rename idProduct
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.quantity = quantity;
        this.status = status;
    }

    // Getters y Setters de la clase Product

    public int getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(int idProduct) {
        this.idProduct = idProduct;
    }

    public int getId() { return idProduct; }
    public void setId(int idProduct) { this.idProduct = idProduct; } //rename idProduct

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    // Métodos propios de la clase Product

    @Override
    public String toString() { // *new override toString* añadido por el profe en la clase de hoy
        return "Product{" +
                "idProduct=" + idProduct +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", status=" + status +
                ", category=" + category +
                '}';
    }

    // ***Métodos propios **no se van a crear desde ahora dentro de la clase***

    public void updateStock(int quantity) { // Actualiza el stock de la tienda
        if (this.quantity >= quantity) {
            this.quantity -= quantity;
            System.out.println("Stock actualizado. Quedan " + this.quantity + " unidades de " + this.name);
        } else {
            System.out.println("Error: No hay suficiente stock de " + this.name + " para realizar la venta.");
        }
    }
}
