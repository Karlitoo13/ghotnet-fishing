package de.iu.ghostnet.controller;

import de.iu.ghostnet.model.Geisternetz;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.PersistenceException;
import java.io.Serializable;
import java.util.List;

// Controller für die Seite netze.xhtml 
@Named
@ViewScoped
public class NetzListeBean implements Serializable {
    @Inject
    private GeisternetzService service;
    @Inject
    private AnmeldungBean anmeldung;
    
    private List<Geisternetz> netze;

    @PostConstruct
    public void laden() {
        netze = service.findeNochZuBergendeNetze();
    }
    public List<Geisternetz> getNetze() {
        return netze;
    }
    //Darf die angemleldete Person das Netz als geborgen melden) 
    public boolean istMeinNetz(Geisternetz netz){
        return anmeldung.istAngemeldet() && netz.getBergendePerson() != null && netz.getBergendePerson().getId().equals(anmeldung.getPerson().getId());
    }
    public String bergungUebernehmen(Geisternetz netz){
        return ausfuehren(() -> 
            service.bergungUebernehmen(netz.getId(), anmeldung.getPerson()),
            "Du bist jetzt für die Bergung von Netz " + netz.getId() + " eingetragen. Bitte melde die Bergung als abgeschlossen, sobald du das Netz geborgen hast.");
    }
        public String alsGeborgenMelden(Geisternetz netz) {
            return ausfuehren (() -> 
                service.netzAlsGeborgenMelden(netz.getId(), anmeldung.getPerson()),
                "Vielen Dank für deine Meldung. Das Netz " + netz.getId() + " wurde als geborgen markiert.");
            }
        public String alsVerschollenMelden(Geisternetz netz) {
            return ausfuehren(() -> service.alsVerschollenMelden(netz.getId(), anmeldung.getPerson()),
                "Vielen Dank für deine Meldung. Das Netz " + netz.getId() + " wurde als verschollen markiert.");
        }

        //Gemeinsamer Ablauf aller Aktionen: Anmeldung prüfen, Aktion ausführen, Erfolg oder Fehler als Message in der Seite anzeigen ud Liste neu laden.
        private String ausfuehren(Runnable aktion, String erfolgsText){
            FacesContext ctx = FacesContext.getCurrentInstance();
            if (!anmeldung.istAngemeldet()){
                ctx.getExternalContext().getFlash().setKeepMessages(true);
                ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Bitte melde dich zuerst nit Name und Telefonnummer an.", null));
                return "index?faces-redirect=true"; // Weiterleitung auf index.xhtml
            }
            try{
                aktion.run();
                ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, erfolgsText, null));
            } catch (IllegalStateException e){
                ctx.addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
            } catch (PersistenceException e){
                ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Das Netz wurde gerade von einer anderen Person geändert. Bitte erneut versuchen.", null));
            }
            laden(); // Liste neu laden
            return null; // auf der Seite bleiben
          
        }
}
