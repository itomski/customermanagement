package de.gfn.customermanagement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Customer implements Entity {

    private int id;

    private String firstname;

    private String lastname;

    private LocalDate birthDate;

    public Customer() {
    }

    public Customer(String firstname, String lastname, LocalDate birthDate) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthDate = birthDate;
    }

    public Customer(int id, String firstname, String lastname, LocalDate birthDate) {
        this(firstname, lastname, birthDate);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getFormatedBirthDate() {
        return birthDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}
