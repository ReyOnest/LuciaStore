package storeapp.view;

import storeapp.domain.Customer;
import storeapp.services.CustomerService;
import storeapp.services.CustomerServiceImplement;
import storeapp.utils.CustomerFormValidation;

public class CustomerView {

    private final CustomerService customerService;


    public CustomerView(CustomerService customerService){
        this.customerService = customerService;
    }

    public void createCustomer(){

        customerService.createCustomer();


    }


    public void getCustomerById(int id){

        customerService.getCustomerById(id);
    }


    public void updateCustomer(){
        System.out.println("Estoy en la Vista");
        customerService.updateCustomer(CustomerFormValidation.validateInt("Ingrese el ID"));

    }

    public void deleteCustomer(){
        customerService.deleteCustomer(CustomerFormValidation.validateInt("Ingrese el id del CLiente a eliminar"));
    }


}