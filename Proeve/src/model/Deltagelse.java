package model;

public class Deltagelse {
    private boolean isTræner;
    private boolean isFremmødt;
    private Træning træninger;

    public Deltagelse(boolean isTræner, boolean isFremmødt) {
        this.isTræner = isTræner;
        this.isFremmødt = isFremmødt;
    }

    public boolean isTræner() {
        return isTræner;
    }

    public boolean isFremmødt() {
        return isFremmødt;
    }

    public Træning getTræninger() {
        return træninger;
    }

//    public void addTræning(Træning træning) {
//        if(!træninger.contains(træning)) {
//            træninger.add(træning);
//        }
//    }
//    public void removeTræning(Træning træning) {
//        if(træninger.contains(træning)) {
//            træninger.remove(træning);
//        }
//    }
}
