package storeapp.domain;

import java.util.ArrayList; // Importación necesaria para manejar listas
import java.util.List;

public class Person {

    // Atributos protegidos para que las clases hijas (Customer/Admin) puedan acceder
    protected int id;
    protected String name;
    protected String lastName;
    protected String email;
    protected String password;
    protected boolean status;

    // Constructor vacío
    public Person() {}

    // Constructor para inicializar con email
    public Person(String email) {
        this.email = email;
    }

    // Constructores de la clase Person
    public Person(int id, String name, String lastName, String email, String password, boolean status) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.status = status;
    }

    // Getters y Setters de la clase Person
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    // Métodos propios de la clase Person

    public Person createPerson(Person person) { // Lógica para añadir a una lista o DB
        return person;
    }

    public Person updatePerson(Person person) {
        return person;
    }

    public List<Person> getAllPersons() { // Retornar lista vacía en lugar de null para evitar errores
        return new ArrayList<>();
    }

    public Person getPersonById(int id) {
        return null;
    }

    public void deletePerson(int id) { // Lógica para cambiar status a false (eliminación lógica)
        this.status = false;
    }
}