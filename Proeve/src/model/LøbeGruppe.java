package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class LøbeGruppe {
    private String betegnelse;
    private int antalTræningerPrUge;
    private Distance distance;
    private double minutterPrKm;
    private final ArrayList<Medlem> medlemmer = new ArrayList<>();
    private final ArrayList<Træning> træninger = new ArrayList<>();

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

    public void removeTræning(Træning træning) {
        if(træninger.contains(træning)) {
            træninger.remove(træning);
        }
    }

    public void addMedlem(Medlem medlem) {
        if(!medlemmer.contains(medlem)) {
            medlemmer.add(medlem);
        }
    }

    public void removeMedlem(Medlem medlem) {
        if(medlemmer.contains(medlem)) {
            medlemmer.remove(medlem);
        }
    }

    public String yngsteMedlem() {
        Medlem yngst = medlemmer.get(0);
        for (Medlem m : medlemmer) {
            if (m.getFødselsDato().isAfter(yngst.getFødselsDato())) {
                yngst = m;
            }
        }
        return yngst.getNavn();
    }
}
