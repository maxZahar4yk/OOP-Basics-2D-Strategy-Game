package sample;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.InputEvent;
import javafx.stage.Stage;
import sample.micro.Luchar;
import sample.micro.Lychnik;
import sample.micro.Spusonosech;


import java.net.URL;
import java.util.ResourceBundle;

import static sample.Main.random;

public class CreateNewUnitCOntroller implements Initializable {
    @FXML
    public TextField textName;
    public TextField food;
    public TextField posY;
    public TextField posX;
    public CheckBox active;
    public RadioButton krusaTeam;
    public RadioButton lordTeam;
    public Button closeButton;
    public ComboBox level;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        level.getItems().addAll("Списоносець", "Лучник", "Лицар");
    }
    @FXML
    public void closeWindow(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
    @FXML
    public void print(InputEvent event){


        String name = textName.getText();
        String Y = posY.getText();
        String X = posX.getText();
        String fd = food.getText();
        int positionX, positionY, food;
        String team = null;
        boolean isactive;
        //+++++++++++++++++++++++++++
        try{
            positionX = Integer.parseInt(X);
        }catch (NumberFormatException e){
            positionX = random.nextInt(4000);
        }
        //+++++++++++++++++++++++++++
        try{
            positionY = Integer.parseInt(Y);
        }catch (NumberFormatException e){
            positionY = random.nextInt(2000);
        }
        //+++++++++++++++++++++++++++
        try{
            food = Integer.parseInt(fd);
        }catch (NumberFormatException e){
            food = 50;
        }
        //+++++++++++++++++++++++++++
        if (krusaTeam.isSelected() && lordTeam.isSelected()){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Помилка!!!");

            alert.setHeaderText(null);
            alert.setContentText("Оберіть тільки одну команду!!!");

            alert.showAndWait();
        }
        if (krusaTeam.isSelected()){
            team = "Криси";
        }
        if (lordTeam.isSelected()){
            team = "Лорда";
        }

        if (active.isSelected()){
            isactive = true;
        }else{
            isactive = false;
        }
        if(textName.getText().isEmpty()){
            name = Main.getNamesArray()[random.nextInt(Main.getNamesArray().length)];
        }
        for (int i = 0; i<1; ++i){
            switch (level.getValue().toString()){
                case "Списоносець":
                    Main.getMap().addNewUnit(new Spusonosech(name,team,food,isactive,positionX,positionY),false);
                    Main.getMap().miniMapInFront();
                    break;
                case "Лучник":
                    Main.getMap().addNewUnit(new Lychnik(name,team,food,isactive,positionX,positionY),false);
                    Main.getMap().miniMapInFront();break;
                case "Лицар":
                    Main.getMap().addNewUnit(new Luchar(name,team,food,isactive,positionX,positionY),false);
                    Main.getMap().miniMapInFront();break;
            }
        }

        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();

    }
}
