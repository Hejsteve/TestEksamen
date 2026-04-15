package gui;

import javafx.geometry.Insets;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import model.LøbeGruppe;
import model.Medlem;

public class LøbeGruppePane extends GridPane {
    private ListView<LøbeGruppe> lvwLøbeGruppe;
    private TextField txfBetegnelse;

    public LøbeGruppePane() {
        this.setPadding(new Insets(20));
        this.setHgap(10);
        this.setVgap(10);
    }
}
