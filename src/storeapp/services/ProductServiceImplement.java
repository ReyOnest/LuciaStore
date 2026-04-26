package storeapp.services;

import storeapp.domain.Product;
import storeapp.repository.ProductRepository;
import storeapp.view.ProductView;
import java.util.List;

public class ProductServiceImplement implements ProductService {
    private final ProductRepository productRepository;
    private final ProductView productView;

    public ProductServiceImplement(ProductRepository productRepository, ProductView productView) {
        this.productRepository = productRepository;
        this.productView = productView;
    }

    @Override
    public void createProduct() {
        Product newProduct = new Product();
        // Llamamos a la vista para llenar los datos del objeto
        productView.createProduct(newProduct);
        // Lo guardamos en el repositorio
        productRepository.save(newProduct);
        System.out.println("Producto guardado exitosamente.");
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}