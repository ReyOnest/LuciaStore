package storeapp.domain;

import java.util.ArrayList;
import java.util.List;

public class Category {
    private int id;
    private String name;
    private String description;
    private boolean status;
    private List<Product> products;

    // Constructor vacío
    public Category() {
        this.products = new ArrayList<>(); // **Inicializamos la lista para evitar NullPointerException**
    }

    // Constructores de la clase Category
    public Category(int id, String name, String description, boolean status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.products = new ArrayList<>();
    }

    // Getters y Setters de la clase Category

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }

    // Métodos Propios de la clase Category

    public List<Product> getProductsByCategory(int categoryId) { // **Permite filtrar por categoría y arroja un lista**
        if (this.id == categoryId) {
            return this.products;
        }
        return new ArrayList<>();
    }

    public void addProduct(Product product) { // ** Permite añadir un producto individual a la categoría.
        this.products.add(product);
    }
}