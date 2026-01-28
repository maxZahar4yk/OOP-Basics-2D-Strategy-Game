package sample;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.input.InputEvent;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class StanController implements Initializable {

    @FXML
    private Label name;
    @FXML
    private Label team;
    @FXML
    private Label active;
    @FXML
    private Label level;
    @FXML
    private Label health;
    @FXML
    private Label damage;
    @FXML
    private Label speed;
    @FXML
    private Label x;
    @FXML
    private Label y;




    @Override



    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.name.setText(Main.getSpusConfig().getnAme().getText());
        this.team.setText(Main.getSpusConfig().getTeam());
        this.active.setText(String.valueOf(Main.getSpusConfig().getIsActive()));
        this.level.setText(Main.getSpusConfig().getLevel());
        this.health.setText(String.valueOf(Main.getSpusConfig().getHp()));
        this.damage.setText(String.valueOf(Main.getSpusConfig().getDamage()));
        this.speed.setText(String.valueOf(Main.getSpusConfig().getSpeed()));
        this.x.setText(String.valueOf(Main.getSpusConfig().getChordX()));
        this.y.setText(String.valueOf(Main.getSpusConfig().getChordY()));
    }

    @FXML
    public void closeWindow(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
}
