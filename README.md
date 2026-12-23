[README.md](https://github.com/user-attachments/files/36769164/README.md)
# Ghost Net Fishing

Dieses Projekt ist im Rahmen meiner Fallstudie im Kurs IPWA02-01 (Programmierung von industriellen Informationssystemen mit Java EE) an der IU entstanden. Es ist ein Prototyp für eine Web-App, mit der Geisternetze gemeldet und geborgen werden können. Geisternetze sind herrenlose Fischernetze, die im Meer treiben und für Tiere zur Falle werden.

## Verwendete Technik

Java 17, JSF 4.0 (Mojarra), CDI (Weld), JPA mit Hibernate 6.6, MySQL, Apache Tomcat 10.1 und Maven

## Was kann die App?

- Geisternetze mit Standort und Größe melden, auf Wunsch auch anonym
- Alle Netze anzeigen, die noch geborgen werden müssen
- Sich für die Bergung eines Netzes eintragen
- Ein Netz als geborgen melden
- Ein Netz als verschollen melden (nur mit Anmeldung)

## App starten

Benötigt werden ein JDK ab Version 17, Maven und eine laufende MySQL-Datenbank auf Port 3306 (Benutzer `root` ohne Passwort). Andere Zugangsdaten können in `src/main/resources/META-INF/persistence.xml` eingetragen werden. Datenbank und Tabellen werden automatisch angelegt.

```
git clone https://github.com/Karlitoo13/ghotnet-fishing.git
cd ghotnet-fishing
mvn package cargo:run
```

Danach im Browser öffnen: http://localhost:8080/ghostnet/
