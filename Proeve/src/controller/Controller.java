package controller;

import model.Distance;
import model.LøbeGruppe;
import model.Medlem;
import model.Træning;
import storage.Storage;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Controller {
    public static LøbeGruppe createLøbeGruppe(String betegnelse, int antalTræningerPrUge, Distance distance, double minutterPrKm) {
        LøbeGruppe løbeGrupper = new LøbeGruppe(betegnelse, antalTræningerPrUge, distance, minutterPrKm);
        Storage.addLøbeGrupper(løbeGrupper);
        return løbeGrupper;
    }
    public static Medlem createMedlem(String navn, LocalDate fødselsDato) {
        Medlem medlemmer = new Medlem(navn, fødselsDato);
        Storage.addMedlemmer(medlemmer);
        return medlemmer;
    }
    public static Træning createTræning(LocalDateTime tidspunkt, double antalKm, String rute) {
        Træning træninger = new Træning(tidspunkt,antalKm,rute);
        Storage.addTræninger(træninger);
        return træninger;
    }
}
