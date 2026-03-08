package storeapp.domain;

import java.util.List;

public class Admin extends Person {
    private String role;
    private String permit;

    // Constructor vacío
    public Admin() {
        super();
    }

    // Constructores de la clase Admin
    public Admin(int id, String name, String lastName, String email, String password, boolean status, String role, String permit) {
        super(id, name, lastName, email, password, status);
        this.role = role;
        this.permit = permit;
    }

    // Constructor para búsqueda o login
    public Admin(String email, String role, String permit) {
        super(email); // Requiere que Person tenga el constructor Person(String email)
        this.role = role;
        this.permit = permit;
    }

    // Getters y Setters de la clase Admin

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPermit() { return permit; }
    public void setPermit(String permit) { this.permit = permit; }

    // Métodos Propios de la clase Admin

    public Admin(String email) {
        super(email);
    }

    public Admin(int id, String name, String lastName, String email, String password, boolean status) {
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
    public Person getPersonById(int id) {
        return super.getPersonById(id);
    }

    @Override
    public Person createPerson(Person person) { // Sólo el Admin con permiso 'TOTAL' o 'WRITE' puede crear otros usuarios
        if (this.permit.equals("TOTAL")) {
            System.out.println("Admin " + this.name + " está registrando un nuevo usuario.");
            return super.createPerson(person);
        } else {
            System.out.println("Error: No tienes permisos para realizar esta acción.");
            return null;
        }
    }

    @Override
    public void deletePerson(int id) { // **Un Admin no borra físicamente, desactiva el estado**
        System.out.println("Desactivando acceso para el ID: " + id);
        super.deletePerson(id);
    }

    @Override
    public List<Person> getAllPersons() {
        return super.getAllPersons();
    }
}