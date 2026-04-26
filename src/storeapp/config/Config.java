package storeapp.config;

import storeapp.domain.Admin;
import storeapp.repository.CustomerRepository;
import storeapp.services.AdminServiceImplement;
import storeapp.services.CustomerService;
import storeapp.services.CustomerServiceImplement;
import storeapp.userInterface.MenuApp;
import storeapp.view.AdminView;
import storeapp.view.CustomerView;
import storeapp.repository.ProductRepository;
import storeapp.services.ProductService;
import storeapp.services.ProductServiceImplement;
import storeapp.view.ProductView;

public class Config {

    public static MenuApp createMenuApp() {

        // esto es un patron Simple Factory, se encarga de crear los objetos necesarios para la aplicacion, y devolver un objeto MenuApp con todos los objetos necesarios para la aplicacion,
        // esto es para evitar tener que crear los objetos en el main, y tener
        // todo el codigo de creacion de objetos en un solo lugar, y asi poder cambiar la implementacion de los objetos sin tener que cambiar el codigo del main,
        //  por ejemplo si queremos cambiar la implementacion de CustomerServiceImpl por otra implementacion, solo tenemos que cambiar el codigo de esta clase,
        //  y no tenemos que cambiar el codigo del main, esto es una buena practica de programacion, ya que nos permite tener un codigo mas limpio y mantenible.

        Admin admin = new Admin();
        CustomerRepository customerRepository = new CustomerRepository();
        CustomerService customerService = new CustomerServiceImplement(customerRepository);
        CustomerView customerView = new CustomerView(customerService);
        ProductRepository productRepository = new ProductRepository();
        ProductView productView = new ProductView(); // Aquí podrías inyectar el servicio luego si es necesario
        ProductService productService = new ProductServiceImplement(productRepository, productView);
        AdminServiceImplement adminService = new AdminServiceImplement(admin, customerRepository, productService);
        AdminView adminView = new AdminView(adminService, admin);


        return new MenuApp(customerView, adminView);

    }

}
