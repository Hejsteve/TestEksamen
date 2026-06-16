package gui;

import controller.Controller;
import model.LøbeGruppe;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static model.Distance.LANG;
import static model.Distance.MELLEM;

public class App {
    static void main(String[] args) {
        initStorage();
    }

    public static void initStorage() {
        LøbeGruppe hurtige = Controller.createLøbeGruppe("De hurtige", 3, MELLEM, 4.30);
        LøbeGruppe seniorerne = Controller.createLøbeGruppe("Seniorerne", 2, LANG, 6.30);

        Controller.createMedlem("Emma GLad", LocalDate.of(2001, 5, 12));
        Controller.createMedlem("Asta Lippert", LocalDate.of(2003, 3, 16));
        Controller.createMedlem("Emma GLad", LocalDate.of(2002, 10, 20));
        Controller.createMedlem("Emma GLad", LocalDate.of(2002, 9, 18));
        Controller.createMedlem("Emma GLad", LocalDate.of(1954, 1, 23));
        Controller.createMedlem("Emma GLad", LocalDate.of(1956, 6, 12));

        Controller.createTræning(LocalDateTime.of(2023, 6, 4,17,30), 24, "De tre bakker", seniorerne);
        Controller.createTræning(LocalDateTime.of(2023, 6, 6,10,30), 12, "Store søen rundt", seniorerne);
        Controller.createTræning(LocalDateTime.of(2024, 1, 5,17,30), 8, "Lille søen rundt", hurtige);
        Controller.createTræning(LocalDateTime.of(2023, 6, 4,17,30), 24, "De tre bakker", hurtige);
        Controller.createTræning(LocalDateTime.of(2023, 6, 4,17,30), 24, "De tre bakker", seniorerne);
        Controller.createTræning(LocalDateTime.of(2023, 6, 4,17,30), 24, "De tre bakker", seniorerne);
    }
}
