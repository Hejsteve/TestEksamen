package storage;

import model.LøbeGruppe;
import model.Medlem;
import model.Træning;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<LøbeGruppe> løbegrupper = new ArrayList<>();
    private static ArrayList<Medlem> medlemmer = new ArrayList<>();
    private static ArrayList<Træning> træninger = new ArrayList<>();


    public static ArrayList<LøbeGruppe> getLøbegrupper() {
        return new ArrayList<>(løbegrupper);
    }
    public static void addLøbeGrupper(LøbeGruppe løbeGruppe) {
        if(!løbegrupper.contains(løbeGruppe)) {
            løbegrupper.add(løbeGruppe);
        }
    }

    public static ArrayList<Medlem> getMedlemmer() {
        return new ArrayList<>(medlemmer);
    }
    public static void addMedlemmer(Medlem medlem) {
        if(!medlemmer.contains(medlem)) {
            medlemmer.add(medlem);
        }
    }

    public static ArrayList<Træning> getTræninger() {
        return new ArrayList<>(træninger);
    }
    public static void addTræninger(Træning træning) {
        if(!træninger.contains(træning)) {
            træninger.add(træning);
        }
    }
}
