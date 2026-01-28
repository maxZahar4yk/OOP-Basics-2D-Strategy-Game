package sample;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import sample.macro.Fortness;
import sample.macro.KrusaFortress;
import sample.macro.LordFortress;
import sample.micro.Spusonosech;
import sun.misc.FpUtils;

import java.util.ArrayList;

public class Map {
    private final static int rootHeight = 5000;
    private final static int rootWidth = 5000;

    private static final Pane root = new Pane();

    private final ArrayList<Spusonosech> units;
    private final ArrayList<Fortness> fortness;

    private final Text krusaCounterText;
    private final Text lordCounterText;

    private final  Text stayFortressText;
    private final  Text removeFromMapText;
    private final  Text closeFortText;


    private final MiniMap miniMap;




    //getters
    public static Pane getRoot() {
        return root;
    }
    public ArrayList<Spusonosech> getUnits() {
        return units;
    }
    public ArrayList<Fortness> getFortness() {return fortness;}
    public static int getRootHeight() {
        return rootHeight;
    }
    public static int getRootWidth() {
        return rootWidth;
    }
    public MiniMap getMiniMap() {return miniMap;}
    public Text getKrusaCounterText() {
        return krusaCounterText;
    }
    public Text getLordCounterText() {
        return lordCounterText;
    }
    public Text getCloseFortText() {
        return closeFortText;
    }
    public Text getRemoveFromMapText() {
        return removeFromMapText;
    }
    public Text getStayFortressText() {
        return stayFortressText;
    }

    public Map(){
        root.setMinWidth(rootWidth);
        root.setMinHeight(rootHeight);

        Rectangle rectangle = new Rectangle(rootWidth, rootHeight);
        Image img = new Image("image/map.png");
        rectangle.setFill(new ImagePattern(img));
        root.getChildren().add(rectangle);

        krusaCounterText = new Text();
        krusaCounterText.setFill(Color.WHITE);
        krusaCounterText.setFont(new Font("Monaco", 24));
        root.getChildren().add(krusaCounterText);

        lordCounterText = new Text();
        lordCounterText.setFill(Color.WHITE);
        lordCounterText.setFont(new Font("Monaco", 24));
        root.getChildren().add(lordCounterText);



        stayFortressText = new Text();
        stayFortressText.setFill(Color.WHITE);
        stayFortressText.setFont(new Font("Monaco", 24));
        root.getChildren().add(stayFortressText);

        removeFromMapText = new Text();
        removeFromMapText.setFill(Color.WHITE);
        removeFromMapText.setFont(new Font("Monaco", 24));
        root.getChildren().add(removeFromMapText);

        //closePlanetsText
        closeFortText = new Text();
        closeFortText.setFill(Color.WHITE);
        closeFortText.setFont(new Font("Monaco", 24));
        root.getChildren().add(closeFortText);


        this.units = new ArrayList<>();
        this.fortness = new ArrayList<>();

        this.miniMap = new MiniMap();
        root.getChildren().addAll(miniMap.getPane());
    }



    public void addNewUnit(Spusonosech spusonosech, boolean rand){
        this.units.add(spusonosech);
        if (rand){
            spusonosech.setChordX(Main.random.nextInt(Map.rootWidth));
            spusonosech.setChordY(Main.random.nextInt (Map.rootHeight));
        }
        spusonosech.setmicroChord();
        root.getChildren().add(spusonosech.getmicroGroup());
        miniMap.addUnit(spusonosech);
    }

    public void deleteUnit(Spusonosech spusonosech){
        this.miniMap.deleteUnit(spusonosech);
        root.getChildren().remove(spusonosech.getmicroGroup());
        this.units.remove(spusonosech);
        Spusonosech.setNumberOfmicro_obj(Spusonosech.getNumberOfmicro_obj() - 1);
    }


        public void deleteFortness(Fortness f){
        this.miniMap.deleteFort(f);
        root.getChildren().remove(f.getGroup());
        this.fortness.remove(f);
    }
    public void addFort(Fortness fort)
    {
        this.fortness.add(fort);
        fort.set_FortChord();
        root.getChildren().add(fort.getGroup());
        miniMap.addFort(fort);
    }


    public void  miniMapInFront(){
        root.getChildren().remove(miniMap.getPane());
        root.getChildren().add(miniMap.getPane());
    }

}
