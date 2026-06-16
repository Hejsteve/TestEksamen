package model;

public class Deltagelse {
    private boolean isTræner;
    private boolean isFremmødt;
    private Træning træning;

    public Deltagelse(boolean isTræner, boolean isFremmødt, Træning træning) {
        this.isTræner = isTræner;
        this.isFremmødt = isFremmødt;
        this.træning = træning;
    }

    public boolean isTræner() {
        return isTræner;
    }

    public boolean isFremmødt() {
        return isFremmødt;
    }

    public Træning getTræninger() {
        return træning;
    }

    public void setTræning(Træning træning) {
        if (this.træning != træning) {
            this.træning = træning;
        }
    }
}
