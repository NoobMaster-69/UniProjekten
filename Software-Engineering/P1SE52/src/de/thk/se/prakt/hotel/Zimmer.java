package de.thk.se.prakt.hotel;

import de.thk.se.prakt.buchungen.Buchung;
import java.util.ArrayList;

public class Zimmer {
    private int tagesPreis;
    private int zimmerNr;

    //Assoziation 1 Zimmer kann viele Buchungen haben  (Zimmer 1-> * Buchungen durch buchungen)
    private ArrayList<Buchung> buchungen = new ArrayList<>();

    //KONSTRUKTOR  der Klasse Zimmer
    public Zimmer(int tagesPreis, int zimmerNr) {
        this.tagesPreis = tagesPreis;
        this.zimmerNr = zimmerNr;
    }

    //REMOVE & ADD für die Azossiationen
    public void addBuchung(Buchung b){
        buchungen.add(b);
    }

    public void removeBuchung(Buchung b){
        buchungen.remove(b);
    }

    //GETTER & SETTER
    public int getTagespreis() {
        return tagesPreis;
    }
    public void setTagespreis(int tagespreis) {
        this.tagesPreis = tagespreis;
    }

    public int getZimmerNr() {
        return zimmerNr;
    }
    public void setZimmerNr(int zimmerNr) {
        this.zimmerNr = zimmerNr;
    }

}
