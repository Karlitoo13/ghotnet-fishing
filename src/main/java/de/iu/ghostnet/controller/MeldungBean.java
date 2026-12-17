package de.iu.ghostnet.controller;

import de.iu.ghostnet.model.Geisternetz;
import de.iu.ghostnet.model.Person;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

//Controller für die Seite melden.xhtml.

@Named
@ViewScoped
public class MeldungBean implements Serializable {
    @Inject
    private GeisternetzService service;
    private Double breitengrad;
    private Double laengengrad;
    private Double geschaetzteGroesse;
    private boolean anonym;
    private String name;
    private String telefonnummer;
    private String email;
    
    // Action-Methode: speichert die Meldung
    public String melden(){
        FacesContext ctx = FacesContext.getCurrentInstance();
        Person meldendePerson = null;
        if (!anonym){
            if (istLeer(name) || istLeer(telefonnummer)){
                ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Bitte Name und Telefonnummer angeben oder anonym melden.", null));
                return null; // auf der Seite bleiben
            }
            meldendePerson = service.personErmitteln(name.trim(), email, telefonnummer.trim());
            }
        Geisternetz netz = new Geisternetz();
        netz.setBreitengrad(breitengrad);
        netz.setLaengengrad(laengengrad);
        netz.setGeschaetzteGroesse(geschaetzteGroesse);
        service.netzMelden(netz, meldendePerson);
        //Meldung soll auch nach dem Redirect noch angezeigt werden.
        ctx.getExternalContext().getFlash().setKeepMessages(true);
        ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Vielen Dank für Ihre Meldung. Wir kümmern uns darum.", null));
        return "index?faces-redirect=true"; // Weiterleitung auf index.xhtml
    }
    private boolean istLeer(String s){
        return s == null || s.isBlank();
    }
    public Double getBreitengrad() {
        return breitengrad;
    }
    public void setBreitengrad(Double breitengrad) {
        this.breitengrad = breitengrad;
    }
    public Double getLaengengrad() {
        return laengengrad;
    }
    public void setLaengengrad(Double laengengrad) {
        this.laengengrad = laengengrad;
    }
    public Double getGeschaetzteGroesse() {
        return geschaetzteGroesse;
    }
    public void setGeschaetzteGroesse(Double geschaetzteGroesse) {
        this.geschaetzteGroesse = geschaetzteGroesse;
    }
    public boolean isAnonym() {
        return anonym;
    }
    public void setAnonym(boolean anonym) {
        this.anonym = anonym;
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
