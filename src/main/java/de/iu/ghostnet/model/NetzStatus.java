package de.iu.ghostnet.model;
/**mögliche Zustände des Netzes */
public enum NetzStatus {
    GEMELDET ("Gemeldet"), // Netz ist gemeldet
    BERGUNG_BEVORSTEHEND ("Bergung bevorstehend"), // Netz wird geborgen
    GEBORGEN ("Geborgen"), // Netz ist geborgen
    VERSCHOLLEN ("Verschollen"); // Netz ist verschollen

    private final String bezeichnung;
    NetzStatus(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }
    /** Text für die Oberfläche */
    public String getBezeichnung() {
        return bezeichnung;
    }
}
