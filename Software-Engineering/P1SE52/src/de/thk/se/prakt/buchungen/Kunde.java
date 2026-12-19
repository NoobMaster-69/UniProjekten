package de.thk.se.prakt.buchungen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Klasse Kunde
 *
 * @author Heberto Aguilar (1157280)
 * @author Saoud Al Khabour (11158303)
 * @version 1.0
 */
public class Kunde {
    private String name;
    private int kundenNr;

    //Assoziation 1 Kunde kann viele Buchungen haben (Kunde 1-> * Buchungen durch buchungen)
    private ArrayList<Buchung> buchungen = new ArrayList<>();

    public Kunde(String kName, int kNr) {
        this.name = kName;
        this.kundenNr = kNr;
    }

    /**
     * Zur berechnung der Kosten
     *
     * @return gesamte Kosten der Buchungen
     */
    public int gesamtKosten() {
        int sum = 0;
        for (Buchung b : buchungen) {
            int anzahlTage = b.getAnzahlTage();  //td "Tage der Buchung"
            int tagesPreis = b.getZimmer().getTagespreis();  //dp "Tagespreis des Zimmers"
            sum += anzahlTage * tagesPreis;
        }
        return sum;
    }

    //GETTER & SETTER
    public int getKundenNr() {
        return kundenNr;
    }
    public void setKundenNr(int kundenNr) {
        this.kundenNr = kundenNr;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    //ADD & REMOVE für die Assoziationen

    /**
     * fuegt eine Buchung zur Liste hinzu
     *
     * @param b Buchung, die hinzuzufügende Buchung
     */
    public void addBuchung(Buchung b) {
        buchungen.add(b);
    }

    /**
     * entfernt eine Buchung (wenn vorhanden)
     *
     * @param b Buchung, die entfernt werden soll
     * @return true, wenn entfernt wurde
     */
    public boolean removeBuchung(Buchung b) {
        return buchungen.remove(b);
    }

}