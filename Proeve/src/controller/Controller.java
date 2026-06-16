package controller;

import model.*;
import storage.Storage;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Controller {

    public static LøbeGruppe createLøbeGruppe(String betegnelse, int antalTræningerPrUge, Distance distance, double minutterPrKm) {
        LøbeGruppe løbeGrupper = new LøbeGruppe(betegnelse, antalTræningerPrUge, distance, minutterPrKm);
        Storage.addLøbeGruppe(løbeGrupper);
        return løbeGrupper;
    }

    public static Medlem createMedlem(String navn, LocalDate fødselsDato) {
        Medlem medlem = new Medlem(navn, fødselsDato);
        Storage.addMedlem(medlem);
        return medlem;
    }

    public static Træning createTræning(LocalDateTime tidspunkt, double antalKm, String rute, LøbeGruppe løbeGruppe) {
        Træning træning = new Træning(tidspunkt, antalKm, rute, løbeGruppe);
        Storage.addTræning(træning);
        return træning;
    }

    public static Deltagelse createDeltagelse(boolean isTræner, boolean isFremmødt, Træning træning) {
        Deltagelse deltagelse = new Deltagelse(isTræner, isFremmødt, træning);
        Storage.addDeltagelse(deltagelse);
        return deltagelse;
    }
}
