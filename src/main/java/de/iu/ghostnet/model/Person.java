package de.iu.ghostnet.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;

// Eine Person, die Geisternetze meldet und/oder birgt.  Meldende und bergende Personen haben dieselben Eigenschaften, deshalb gibt es nur eine Entität. 
@Entity //Hibernate macht daraus die Tabelle Person

public class Person implements Serializable {
    @Id // Primärschlüssel der Tabelle Person
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Hibernate generiert automatisch eine eindeutige ID für jede Person
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(length = 30)
    private String telefonnummer;

    public Person() {
        // Standardkonstruktor für JPA (vorgeschrieben)
    }

    public Person(String name, String email, String telefonnummer) {
        this.name = name;
        this.email = email;
        this.telefonnummer = telefonnummer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }

    public void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
    }

    
}
