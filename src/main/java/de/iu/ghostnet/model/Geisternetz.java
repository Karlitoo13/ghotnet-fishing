package de.iu.ghostnet.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Version;
import java.io.Serializable;
import java.time.LocalDateTime;

//Ein Netz was im Meeresgebiet gefunden wurde. Es kann gemeldet, geborgen oder verschollen sein.
@Entity
public class Geisternetz implements Serializable {
@Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
private double breitengrad; //GPS-Koordinate: Breitengrad (-90 bis 90).
@Column(nullable = false)
private double laengengrad; // GPS-Koordinate: Längengrad (-180 bis 180).
@Column(nullable = false)
private double geschaetzteGroesse; // Geschätzte Grösse in Quadratmetern.
@Enumerated(EnumType.STRING)
@Column(nullable = false, length = 30)
private NetzStatus status = NetzStatus.GEMELDET;
@Column(nullable = false)
private LocalDateTime gemeldetAm;
@ManyToOne
@JoinColumn(name = "meldende_person_id")
private Person meldendePerson;
@ManyToOne
@JoinColumn(name = "bergende_person_id")
private Person bergendePerson;// Höchstens EINE bergende Person pro Netz (ManyToOne).
@ManyToOne
@JoinColumn(name = "verschollen_gemeldet_von_id") // Person, die das Netz als verschollen gemeldet hat (nie anonym).
private Person verschollenGemeldetVon;
@Version 
private int version; // Versionsnummer für optimistisches Sperren (verhindert Doppel-Zuordnung).
public Geisternetz() {
} 
//Hilfsmethode für Oberfläche: wurde anonym gemeldet?
public boolean isAnonymGemeldet() {
    return meldendePerson == null;
}
public Long getId() {
    return id;  
}
public void setId(Long id) {
    this.id = id;
}
public double getBreitengrad() {
    return breitengrad;
}
public void setBreitengrad(double breitengrad) {
    this.breitengrad = breitengrad;
}
public double getLaengengrad() {
    return laengengrad;
}
public void setLaengengrad(double laengengrad) {
    this.laengengrad = laengengrad;
}
public double getGeschaetzteGroesse() {
    return geschaetzteGroesse;
}
public void setGeschaetzteGroesse(double geschaetzteGroesse) {
    this.geschaetzteGroesse = geschaetzteGroesse;
}
public NetzStatus getStatus() {
    return status;
}
public void setStatus(NetzStatus status) {
    this.status = status;
}
public LocalDateTime getGemeldetAm() {
    return gemeldetAm;
}
public void setGemeldetAm(LocalDateTime gemeldetAm) {
    this.gemeldetAm = gemeldetAm;
}
public Person getMeldendePerson() {
    return meldendePerson;
}
public void setMeldendePerson(Person meldendePerson) {
    this.meldendePerson = meldendePerson;
}
public Person getBergendePerson() {
    return bergendePerson;
}
public void setBergendePerson(Person bergendePerson) {
    this.bergendePerson = bergendePerson;
}
public Person getVerschollenGemeldetVon() {
    return verschollenGemeldetVon;
}
public void setVerschollenGemeldetVon(Person verschollenGemeldetVon) {
    this.verschollenGemeldetVon = verschollenGemeldetVon;
}
public int getVersion() {
    return version;
}
public void setVersion(int version) {
    this.version = version;
}   
}
