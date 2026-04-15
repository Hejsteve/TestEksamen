package model;

import java.util.ArrayList;

public class LøbeGruppe {
    private String betegnelse;
    private int antalTræningerPrUge;
    private Distance distance;
    private double minutterPrKm;
    private ArrayList<Medlem> medlemmer = new ArrayList<>();
    private ArrayList<Træning> træninger = new ArrayList<>();

    public LøbeGruppe(String betegnelse, int antalTræningerPrUge, Distance distance, double minutterPrKm) {
        this.betegnelse = betegnelse;
        this.antalTræningerPrUge = antalTræningerPrUge;
        this.distance = distance;
        this.minutterPrKm = minutterPrKm;
    }

    public String getBetegnelse() {
        return betegnelse;
    }

    public int getAntalTræningerPrUge() {
        return antalTræningerPrUge;
    }

    public Distance getDistance() {
        return distance;
    }

    public double getMinutterPrKm() {
        return minutterPrKm;
    }
    public ArrayList<Medlem> getMedlemmer() {
        return new ArrayList<>(medlemmer);
    }
    public ArrayList<Træning> getTræninger() {
        return new ArrayList<>(træninger);
    }
}
