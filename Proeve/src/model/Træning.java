package model;

import java.time.LocalDateTime;

public class Træning {
    private LocalDateTime tidspunkt;
    private double antalKm;
    private String rute;
    private LøbeGruppe løbeGruppe;


    public Træning(LocalDateTime tidspunkt, double antalKm, String rute, LøbeGruppe løbeGruppe) {
        this.tidspunkt = tidspunkt;
        this.antalKm = antalKm;
        this.rute = rute;
        this.løbeGruppe = løbeGruppe;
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
        return løbeGruppe;
    }

}
