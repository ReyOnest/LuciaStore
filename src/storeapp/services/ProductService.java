package storeapp.services;

import storeapp.domain.Product;
import java.util.List;

public interface ProductService {
    void createProduct();
    List<Product> getAllProducts();
}