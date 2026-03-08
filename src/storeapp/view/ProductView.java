package storeapp.view;

import storeapp.domain.Category;
import storeapp.domain.Product;
import storeapp.services.StateSelector;
import java.util.Scanner;

public class ProductView {

    Scanner scanner = new Scanner(System.in); // new inicializados 3 lineas
    StateSelector stateSelector = new StateSelector();
    Category category = new Category();


    public Product createProduct(Product product) {
        System.out.println("Creating product...");
        System.out.println("Ingrese el id del producto");
        int idProduct = scanner.nextInt();
        scanner.nextLine();
        product.setIdProduct(idProduct);
        System.out.println("Ingrese el nombre del producto"); //**diferencia con el del profe, el mio posee nombre y descripción del producto**
        String name = scanner.nextLine();
        product.setName(name);
        System.out.println("Ingrese la descripción del producto"); //**diferencia con el del profe, el mio posee nombre y descripción del producto**
        String description = scanner.nextLine();
        product.setDescription(description);
        System.out.println("Ingrese el precio del producto");
        double price = scanner.nextDouble();
        product.setPrice(price);
        System.out.println("Ingrese la cantidad del producto (Stock)"); // Stock en el ejercicio del profe
        int quantity = scanner.nextInt();
        product.setQuantity(quantity);
        System.out.println("Ingrese el estado del producto"); //state en el ejercicio del profe
        boolean status = scanner.nextBoolean();
        product.setStatus(status);
        System.out.println("Ingrese el id de la categoría del producto");
        int categoryId = scanner.nextInt(); // String CategoryName = category.getDescription();
        Category tempCategory = new Category();// product.setCategory(category)
        tempCategory.setId(categoryId);// return product; **según lo hizo el profe en clase, revisar****
        product.setCategory(tempCategory); // lo hice yo, lo corregí con ayuda de la IA, para revisar con el profe
        System.out.println("Producto creado exitosamente");
        return product;

    }
}
