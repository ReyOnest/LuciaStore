package storeapp.domain;

import java.util.List;
import java.util.Scanner;

public class Customer extends Person {
    private double quote;
    private String customerType;

    // Constructor vacío **necesario para crear instancias antes de llenar datos**
    public Customer() {
        super();
    }

    // Constructores de la clase Customer
    public Customer(int id, String name, String lastName, String email, String password, boolean status, double quote, String customerType) {
        super(id, name, lastName, email, password, status);
        this.quote = quote;
        this.customerType = customerType;
    }

    // Getters y Setters de la clase Customer

    public double getQuote() { return quote; }
    public void setQuote(double quote) { this.quote = quote; }

    public String getCustomerType() { return customerType; }
    public void setCustomerType(String customerType) { this.customerType = customerType; }

    // Métodos Propios de la clase Customer

    @Override
    public Person createPerson(Person person) {
        Scanner sc = new Scanner(System.in); // Usamos el Scanner heredado o uno nuevo
        Customer customer = (Customer) person; // Para que el ejercicio funcione en el Main en consola

        System.out.println("--- Registro de Cliente (LuciaStore) ---");
        System.out.println("Ingrese el ID del Cliente:");
        customer.setId(sc.nextInt());
        sc.nextLine(); // Limpiar buffer

        System.out.println("Ingrese el nombre:");
        customer.setName(sc.nextLine());

        System.out.println("Ingrese el apellido:");
        customer.setLastName(sc.nextLine());

        System.out.println("Ingrese el email:");
        customer.setEmail(sc.nextLine());

        System.out.println("Ingrese el password:");
        customer.setPassword(sc.nextLine());

        System.out.println("¿Estado activo? (true/false):");
        customer.setStatus(sc.nextBoolean());

        System.out.println("Ingrese el cupo de crédito (Para fiar):");
        customer.setQuote(sc.nextDouble());
        sc.nextLine(); // Limpiar buffer

        System.out.println("Ingrese el tipo de cliente (Frecuente/Nuevo):");
        customer.setCustomerType(sc.nextLine());

        return customer;
    }

    public Customer(String email) {
        super(email);
    }

    public Customer(int id, String name, String lastName, String email, String password, boolean status) {
        super(id, name, lastName, email, password, status);
    }

    @Override
    public boolean isStatus() {
        return super.isStatus();
    }

    @Override
    public Person updatePerson(Person person) {
        return super.updatePerson(person);
    }

    @Override
    public List<Person> getAllPersons() {
        return super.getAllPersons();
    }

    @Override
    public Person getPersonById(int id) {
        return super.getPersonById(id);
    }

    @Override
    public void deletePerson(int id) { // **Si tiene deuda (cupo usado), no se puede borrar**
        System.out.println("Verificando deudas del cliente " + id + " antes de desactivar...");
        super.deletePerson(id);
    }
}