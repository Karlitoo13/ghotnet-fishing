package de.iu.ghostnet.controller;

import de.iu.ghostnet.model.Person;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

//Merkt sich für die Dauer der Sitzung, welche Person gerade die App nutzt (vereinfachte Anmeldung ohne Passwort - Prototyp).
@Named
@SessionScoped
public class AnmeldungBean implements Serializable {
    @Inject
    private GeisternetzService service;

    private String name;
    private String telefonnummer;
    private String email;
    private Person person;

    //Action-Methode des Formulars auf anmelden.xhtml 
    public String anmelden(){
        person = service.personErmitteln(name.trim(), telefonnummer.trim(), email);
        return "netze?faces-redirect=true"; // Weiterleitung auf netze.xhtml
    }

    public String abmelden(){
        person = null;
        name = null;
        telefonnummer = null;
        email = null;
        return "index?faces-redirect=true"; // Weiterleitung auf index.xhtml
    }
    public boolean istAngemeldet(){
        return person != null;
    }
    public Person getPerson() {
        return person;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name; 
    }
    public String getTelefonnummer() {
        return telefonnummer;
    }
    public void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    
}
