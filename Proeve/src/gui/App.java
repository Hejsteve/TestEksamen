package gui;

import controller.Controller;
import javafx.application.Application;
import model.Distance;
import model.LøbeGruppe;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static model.Distance.LANG;
import static model.Distance.MELLEM;

public class App {

    public static void main(String[] args) {
        initStorage();
        Application.launch(StartWindow.class);

    }
    public static void initStorage() {
        Controller.createLøbeGruppe("De Hurtige: ", 3, MELLEM, 4.30);
        Controller.createLøbeGruppe("Seniorer", 2, LANG, 6.30);

        Controller.createMedlem("Emma Glad", LocalDate.ofEpochDay(12-5-2001));
        Controller.createMedlem("Asta Lippert", LocalDate.ofEpochDay(16-3-2003));
        Controller.createMedlem("Ellen Jensen", LocalDate.ofEpochDay(20-10-2002));

        Controller.createTræning(LocalDateTime.of(2023, 6,4, 17,30), 24, "De tre bakker");
    }
}
