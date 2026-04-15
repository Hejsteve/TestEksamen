package gui;

import javafx.geometry.Insets;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import model.LøbeGruppe;
import model.Træning;

public class TræningsPane extends GridPane {
    private ListView<Træning> lvwTræning;
    private TextField txfBetegnelse;

    public TræningsPane() {
        this.setPadding(new Insets(20));
        this.setHgap(10);
        this.setVgap(10);
    }
}
