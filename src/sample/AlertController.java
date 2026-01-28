package sample;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.input.InputEvent;
import javafx.stage.Stage;
import sample.micro.Luchar;
import sample.micro.Lychnik;
import sample.micro.Spusonosech;

import java.util.LinkedList;

import static sample.Main.random;

public class AlertController
{
    @FXML
    public void closeWindow(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
    @FXML
    public void print(InputEvent event){

        LinkedList<Spusonosech> arr=new LinkedList<>();
        int c=0;
        for (int i = 0; i < Main.getMap().getUnits().size(); ++i)
        {
            if (Main.getMap().getUnits().get(i).getIsActive())
            {
                arr.add(Main.getMap().getUnits().get(i));
                c++;
            }
        }
        LinkedList<Spusonosech> clone_arr = new LinkedList<>();
        for (int i = 0; i < arr.size(); ++i) {
            try {
                clone_arr.add((Spusonosech) arr.get(i).clone());
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
            }
        }
        for (int i = 0; i < arr.size(); ++i)
            Main.getMap().addNewUnit(clone_arr.get(i), false);
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();

    }
}
