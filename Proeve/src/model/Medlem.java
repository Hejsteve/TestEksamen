package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Medlem {
    private String navn;
    private LocalDate fødselsDato;
    private final ArrayList<Deltagelse> deltagelser = new ArrayList<>();

    public Medlem(String navn, LocalDate fødselsDato) {
        this.navn = navn;
        this.fødselsDato = fødselsDato;
    }

    public String getNavn() {
        return navn;
    }
    public LocalDate getFødselsDato() {
        return fødselsDato;
    }
    public ArrayList<Deltagelse> getDeltagelser() {
        return new ArrayList<>(deltagelser);
    }

}
