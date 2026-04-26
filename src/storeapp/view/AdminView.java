package storeapp.view;

import storeapp.domain.Admin;
import storeapp.services.AdminServiceImplement;

public class AdminView {

    private final AdminServiceImplement adminService;
    private final Admin admin;


    public AdminView(AdminServiceImplement adminService , Admin admin){
        this.adminService = adminService;
        this.admin = admin;
    }

    public void createAdmin(){
        adminService.createAdmin(admin);
    }


    public void getAllCustomers(){
        adminService.getAllCustomers().forEach(System.out::println);
    }


}