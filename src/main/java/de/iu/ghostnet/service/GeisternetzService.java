package de.iu.ghostnet.service;

import de.iu.ghostnet.dao.GeisternetzDAO;
import de.iu.ghostnet.dao.PersonDAO;
import de.iu.ghostnet.model.Geisternetz;
import de.iu.ghostnet.model.NetzStatus;
import de.iu.ghostnet.model.Person;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

//Geschäftslogik für die Entität Geisternetz. Enthält Methoden zum Anlegen, Aktualisieren und Abfragen von Geisternetzen.
//Wird ein Regelverstoss erkannt, wird eine IllegalStateException mit einer verständlichen Meldung geworfen.
@ApplicationScoped
public class GeisternetzService {
    @Inject
    private GeisternetzDAO geisternetzDAO;

    @Inject
    private PersonDAO personDAO;

   //Sucht eine Person oder legt sie neu an
   public Person personErmitteln(String name, String email, String telefonnummer){
    if (email == null || email.isBlank()){
        email = null; // leere Email wird als null gespeichert
    } else { email = email.trim(); }
    Person vorhanden = personDAO.suchen(name, email, telefonnummer);
    if (vorhanden != null){
        return vorhanden;
    }
    return personDAO.speichern(new Person(name,email,telefonnummer));
   }
   //Geisternetz (optional anonym) erfassen.
   public void netzMelden(Geisternetz netz, Person meldendePerson){
    netz.setMeldendePerson(meldendePerson); // null, wenn anonym
    netz.setStatus(NetzStatus.GEMELDET);
    netz.setGemeldetAm(LocalDateTime.now());
    geisternetzDAO.speichern(netz); 
   }
//Liste der noch zu bergenden Netze (Gemeldet oder Bergung bevorstehend) liefern.
   public List<Geisternetz> findeNochZuBergendeNetze(){
    return geisternetzDAO.findeNochZuBergende();
   }
   //Als bergende Person für ein Geisternetz eintragen.
   public void bergungUebernehmen(Long netzId, Person bergendePerson){
    Geisternetz netz = ladenOderFehler(netzId);
    if (netz.getStatus() != NetzStatus.GEMELDET || netz.getBergendePerson() != null){
        throw new IllegalStateException("Für dieses Netz hat sich bereits jemand zur Bergung eingetragen oder es ist nicht mehr gemeldet.");
    }
    netz.setBergendePerson(bergendePerson);
    netz.setStatus(NetzStatus.BERGUNG_BEVORSTEHEND);
    geisternetzDAO.aktualisieren(netz);
   }   
   //Netz als geborgen markieren.(Nur durch die bergende Person möglich)
    public void netzAlsGeborgenMelden(Long netzId, Person person) {
        Geisternetz netz = ladenOderFehler(netzId);
        if (netz.getStatus() != NetzStatus.BERGUNG_BEVORSTEHEND || netz.getBergendePerson() == null || !Objects.equals(netz.getBergendePerson().getId(), person.getId())){
            throw new IllegalStateException("Nur die bergende Person kann das Netz als geborgen melden.");
        }
        netz.setStatus(NetzStatus.GEBORGEN);
        geisternetzDAO.aktualisieren(netz);
    }
    //Netz als verschollen melden (anonym nicht möglich)
    public void alsVerschollenMelden(Long netzId, Person person) {
        if (person == null) {
            throw new IllegalStateException("Anonyme Meldungen sind nicht erlaubt.");
        }
        Geisternetz netz = ladenOderFehler(netzId);
        if (netz.getStatus() == NetzStatus.GEBORGEN || netz.getStatus() == NetzStatus.VERSCHOLLEN) {
            throw new IllegalStateException("Dieses Netz ist bereits geborgen oder als verschollen gemeldet.");
        }
        netz.setStatus(NetzStatus.VERSCHOLLEN);
        netz.setVerschollenGemeldetVon(person);
        geisternetzDAO.aktualisieren(netz);
    }
    private Geisternetz ladenOderFehler(Long netzId) {
        Geisternetz netz = geisternetzDAO.findeNachId(netzId);
        if (netz == null) {
            throw new IllegalStateException("Kein Geisternetz mit der ID " + netzId + " gefunden.");
        }
        return netz;
    }
}