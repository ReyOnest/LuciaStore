package storeapp.services;

import storeapp.utils.ProductState;

import java.util.Scanner;

public class StateSelector {
    Scanner sc = new Scanner(System.in);
    public boolean ProductState(){

        System.out.println("Seleccione el estado del producto");
        System.out.println("1. Disponible 2. Sin Stock 3. Descontinuado");
        int choice = sc.nextInt(); // option en el ejercicio del profe
        if(choice==1){
            System.out.println("Estado: " + ProductState.AVAILABLE);
            return true;

        }else if(choice==2 || choice==3){
            System.out.println("Estado: " +(choice == 2 ? ProductState.OUT_OF_STOCK : ProductState.DISCONTINUED));
            return false;
        } else{
            System.out.println("Opcion no válida, se asignará el estado del producto por defecto: Disponible");
            return false;
        }
    }
}
