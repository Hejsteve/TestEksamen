package model;

import java.time.LocalDateTime;

public class Træning {
    private LocalDateTime tidspunkt;
    private double antalKm;
    private String rute;
    private LøbeGruppe løbeGrupper;


    public Træning(LocalDateTime tidspunkt, double antalKm, String rute) {
        this.tidspunkt = tidspunkt;
        this.antalKm = antalKm;
        this.rute = rute;
    }

    public LocalDateTime getTidspunkt() {
        return tidspunkt;
    }

    public double getAntalKm() {
        return antalKm;
    }

    public String getRute() {
        return rute;
    }

    public LøbeGruppe getLøbeGruppe() {
        return løbeGrupper;
    }
}
