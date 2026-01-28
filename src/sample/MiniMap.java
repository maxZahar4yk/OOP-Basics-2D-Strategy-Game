package sample;

import javafx.scene.Group;
import sample.macro.KrusaFortress;
import sample.macro.LordFortress;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import sample.macro.Fortness;
import sample.micro.Spusonosech;


import java.util.HashMap;

public class MiniMap {
    final static private double SCALE = 0.091;
    private final Pane pane;
    private final HashMap<Spusonosech, ImageView> unitsMap;
    private final HashMap<Fortness, Group> fortMap;


    private final Rectangle map;
    private boolean mapOpacity;


    private Image miniMap;



    //getters
    public Pane getPane() {
        return pane;
    }
    public Rectangle getMap() {
        return map;
    }
    public static double getSCALE() {
        return SCALE;
    }

    public MiniMap() {
        this.pane = new Pane();

        this.pane.setMinWidth(Map.getRootWidth() * MiniMap.SCALE);
        this.pane.setMinHeight(Map.getRootHeight() * MiniMap.SCALE);


        unitsMap = new HashMap<>();
        fortMap = new HashMap<>();

        try {
            miniMap = new Image("image/map.png");
        } catch (Exception e) {
            System.out.println("Не удалось загрузить изображение!");
        }

        this.mapOpacity = false;
        Rectangle rectangle = new Rectangle(0, 0, pane.getMinWidth(), pane.getMinHeight());
        rectangle.setFill(new ImagePattern(miniMap));
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(5);


        map = new Rectangle(0, 0, Main.getSceneWidth() * MiniMap.SCALE, Main.getSceneHeight() * MiniMap.SCALE);
        map.setFill(Color.TRANSPARENT);
        map.setStrokeWidth(2);
        map.setStroke(Color.YELLOW);

        this.pane.getChildren().addAll(rectangle, map);

        pane.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                if (!mapOpacity)
                    moveTo(event.getX(), event.getY());
            }
            if (event.getButton() == MouseButton.SECONDARY){
                mapOpacity=!mapOpacity;
                if (mapOpacity){
                    this.pane.setOpacity(0);
                }else {
                    this.pane.setOpacity(1);
                }
            }
        });
    }

    public void moveTo(double x, double y) {
        if (x < map.getWidth() / 2) {
            Main.getScrollPane().setHvalue(0);
        } else if (x > pane.getWidth() - map.getWidth() / 2) {
            Main.getScrollPane().setHvalue(1);
        } else Main.getScrollPane().setHvalue(x / pane.getWidth());

        if (y < map.getHeight() / 2) {
            Main.getScrollPane().setVvalue(0);
        } else if (y > pane.getHeight() - map.getHeight() / 2) {
            Main.getScrollPane().setVvalue(1);
        } else Main.getScrollPane().setVvalue(y / pane.getHeight());
    }



    public void addUnit(Spusonosech spusonosech) {
        ImageView imageView;

        switch (spusonosech.getLevel()) {
            case "Списоносець":
                imageView = new ImageView(new Image("image/spus.png"));
                break;
            case "Лучник":
                imageView = new ImageView(new Image("image/lych.png"));
                break;
            default:
                imageView = new ImageView(new Image("image/luch.png"));
                break;
        }

        imageView.setLayoutX(spusonosech.getChordX() * SCALE);
        imageView.setLayoutY(spusonosech.getChordY() * SCALE);
        imageView.setPreserveRatio(true);
        imageView.setFitHeight(200 * SCALE);
        unitsMap.put(spusonosech, imageView);
        pane.getChildren().add(imageView);
    }

    public void deleteUnit(Spusonosech s){
        pane.getChildren().remove(unitsMap.get(s));
    }

    public void addFort(Fortness f){
        ImageView imageView;
        Group group;
        Rectangle rectangle = new Rectangle(550 * MiniMap.SCALE,650*MiniMap.SCALE);
        if ("Фортеця Лорда Криси".equals(f.getName())) {
            imageView = new ImageView(new Image("image/castle_right.png"));
            imageView.setPreserveRatio(true);
            rectangle.setFill(Color.GREY);
            rectangle.setOpacity(0.4);
            imageView.setFitHeight(f.getFort_Image().getFitHeight() * MiniMap.SCALE);
        } else {
            imageView = new ImageView(new Image("image/castle.png"));
            imageView.setPreserveRatio(true);
            rectangle.setFill(Color.GREY);
            rectangle.setOpacity(0.4);
            imageView.setFitHeight(f.getFort_Image().getFitHeight() * MiniMap.SCALE);
        }
        imageView.setLayoutX(f.getX() * MiniMap.SCALE);
        imageView.setLayoutY(f.getY() * MiniMap.SCALE);
        rectangle.setLayoutX((f.getX()) * MiniMap.SCALE);
        rectangle.setLayoutY((f.getY()) * MiniMap.SCALE);
        group = new Group(imageView, rectangle);

        fortMap.put(f, group);
        pane.getChildren().addAll(imageView, rectangle);
    }

    public void deleteFort(Fortness f){
        pane.getChildren().remove(fortMap.get(f));
        fortMap.remove(f);
    }

    public void updateMap() {
        for (Spusonosech s : Main.getMap().getUnits()) {
            ImageView imageView = unitsMap.get(s);
            imageView.setLayoutX(s.getChordX() * MiniMap.SCALE);
            imageView.setLayoutY(s.getChordY() * MiniMap.SCALE);
        }
    }
}