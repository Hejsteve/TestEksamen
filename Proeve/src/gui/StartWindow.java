package gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.LøbeGruppe;

public class StartWindow extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Sønderhøj Løbeklub");
        GridPane grid = new GridPane();
        this.initContent(grid);
        Scene scene = new Scene(grid);
        stage.setScene(scene);
        stage.show();
    }
    private void initContent(GridPane pane) {
        LøbeGruppePane løbeGruppePane = new LøbeGruppePane();
        pane.add(løbeGruppePane,0,0);

        MedlemsPane medlemsPane = new MedlemsPane();
        pane.add(medlemsPane, 1,0);

        TræningsPane træningsPane = new TræningsPane();
        pane.add(træningsPane, 2,0);
    }

}
