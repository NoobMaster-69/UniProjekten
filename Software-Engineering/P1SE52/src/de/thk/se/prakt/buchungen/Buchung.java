package de.thk.se.prakt.buchungen;

import de.thk.se.prakt.hotel.Zimmer;

public class Buchung {
    private int anzahlTage;
    private Kunde kunde; //Azossitaion Buchung zur Kunde durch kunde (1 -> *)
    private Zimmer zimmer; //Azossiation Buchung zur Zimmer durch zimmer (1 -> *)

    public Buchung(int anzahlTage, Kunde kunde, Zimmer zimmer ) {
        this.anzahlTage = anzahlTage;
        this.kunde = kunde;
        this.zimmer = zimmer;

        //beideseiten von Assoziationen
        kunde.addBuchung(this);
        zimmer.addBuchung(this);
    }

    //GETTER & SETTER
    public int getAnzahlTage() {
        return anzahlTage;
    }
    public void setAnzahlTage(int anzahlTage) {
        this.anzahlTage = anzahlTage;
    }

    public Zimmer getZimmer() {
        return zimmer;
    }
    public void setZimmer(Zimmer zimmer) {
        this.zimmer = zimmer;
    }

    public Kunde getKunde() {
        return kunde;
    }
    public void setKunde(Kunde kunde) {
        this.kunde = kunde;
    }

}
