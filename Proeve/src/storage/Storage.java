package storage;

import model.Deltagelse;
import model.LøbeGruppe;
import model.Medlem;
import model.Træning;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<LøbeGruppe> løbeGrupper = new ArrayList<>();
    private static ArrayList<Medlem> medlemmer = new ArrayList<>();
    private static ArrayList<Træning> træninger = new ArrayList<>();
    private static ArrayList<Deltagelse> deltagelser = new ArrayList<>();

    public static ArrayList<Deltagelse> getDeltagelser() {
        return deltagelser;
    }

    public static ArrayList<LøbeGruppe> getLøbeGruppeer() {
        return løbeGrupper;
    }

    public static ArrayList<Medlem> getMedlemmer() {
        return medlemmer;
    }

    public static ArrayList<Træning> getTræninger() {
        return træninger;
    }

    public static void addLøbeGruppe(LøbeGruppe løbeGruppe) {
        if(!løbeGrupper.contains(løbeGruppe)) {
            løbeGrupper.add(løbeGruppe);
        }
    }

    public static void addMedlem(Medlem medlem) {
        if(!medlemmer.contains(medlem)) {
            medlemmer.add(medlem);
        }
    }

    public static void addTræning(Træning træning) {
        if(!træninger.contains(træning)) {
            træninger.add(træning);
        }
    }

    public static void addDeltagelse(Deltagelse deltagelse) {
        if(!deltagelser.contains(deltagelse)) {
            deltagelser.add(deltagelse);
        }
    }
}
