package sample;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import sample.macro.Fortness;
import sample.macro.KrusaFortress;
import sample.macro.LordFortress;
import sample.micro.Luchar;
import sample.micro.Lychnik;
import sample.micro.Spusonosech;

import javax.xml.crypto.dom.DOMCryptoContext;
import java.security.Key;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;


public class Main extends Application{

    public static void setParam(Spusonosech s)
    {
        if(s instanceof Spusonosech)
        {
            s.setParametersforSpusonosech();
        }
        if(s instanceof Lychnik)
        {
            s.setParametersforLychnik();
        }
        if (s instanceof Luchar)
        {
            s.setParametersforLuchar();
        }
    }
    private static final int sceneWidth;
    private static final int sceneHeight ;

    static {                //статичний блок ініціалізації
        sceneHeight=1080;
        sceneWidth=1920;
    }

    private static final Map map = new Map();
        private static final ScrollPane scrollPane = new ScrollPane(Map.getRoot());
    private static final Scene scene = new Scene(scrollPane,  sceneWidth, sceneHeight);

    private static double scrollX;
    private static double scrollY;

    public static Random random = new Random(new Date().getTime());
    private static int moveSpeed = 0;

    private  int ckrusaFort;
    private  int clordFort;


    private static boolean stayFortness = false;
    private static boolean removeFromMap = false;
    private static boolean closeFortness = false;
    private static boolean infoOpacity = false;


    public static LinkedList <Spusonosech> ArrayHealth =new LinkedList<>();
    public static LinkedList <Spusonosech> ArrayCopy=new LinkedList<>();

    private static Stage pStage;
    private static Spusonosech spusConfig;

    public static  boolean isCheack = false;
    public static Spusonosech buffSpus;
    public static double nextX;
    public static double nextY;

    public static int spusX = 140;
    public static int spusY = 2800;
    public static double lychX = 10;
    public static double lychY = 2800;
    public static double luchX = 10;
    public static double luchY = 100;

    public static int spusCounter=0;
    public static int lychCounter=0;
    public static int luchCounter=0;

    public static boolean buttonZ = false;

    private static final String[] namesArray = {"Ben", "Ivan", "Stepan", "Mukola","Platon","Jane","Mike","Steaven","ANdriy",
            "Luke","Comaha","Aleg","Oleg","Nurse","Sag","Nile","Octavia",
            "Roma","Rey","Bogban","Travis","Mukola","Liza","Gamura","Vinston","Alex"};


    //getters

    protected AnimationTimer timer;
    public AnimationTimer getTimer(){return timer;}
    public static String[] getNamesArray() {
        return namesArray;
    }
    public static int getSceneHeight() {
        return sceneHeight;
    }
    public static int getSceneWidth() {
        return sceneWidth;
    }
    public static ScrollPane getScrollPane() {
        return scrollPane;
    }
    public static Map getMap() {
        return map;
    }
    public static int getMoveSpeed() {return moveSpeed;}
    public static Scene getScene() {
        return scene;
    }
    public static Spusonosech getSpusConfig() {
        return spusConfig;
    }

    //setters
    private void setPrimaryStage(Stage pStage){
        Main.pStage = pStage;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        setPrimaryStage(primaryStage);
        scrollPane.setFitToHeight(true);
        scrollPane.setFitToWidth(true);

        map.addFort(new LordFortress());
        map.addFort(new KrusaFortress());

        map.addNewUnit(new Spusonosech(),true);
        map.addNewUnit(new Luchar(),true);
        map.addNewUnit(new Lychnik(),true);
        map.addNewUnit(new Lychnik(),true);

        map.miniMapInFront();

        Parent parent = FXMLLoader.load(getClass().getResource("sample.fxml"));
        Map.getRoot().getChildren().add(parent);

        scene.addEventHandler(KeyEvent.KEY_PRESSED, event ->{
            for (Spusonosech s : map.getUnits()){
                if (s.getIsActive()){
                    if (event.getCode() == KeyCode.W){
                        if (s.getMicroImage().getY() >=0)
                            s.up(moveSpeed);
                    }
                    if (event.getCode() == KeyCode.S){
                        if (s.getMicroImage().getY() + s.getMicroImage().getFitHeight()
                                <= Map.getRoot().getHeight())
                            s.down(moveSpeed);
                    }
                    if (event.getCode() == KeyCode.A){
                        if (s.getMicroImage().getX() >=0)
                            s.left(moveSpeed);
                    }
                    if (event.getCode() == KeyCode.D){
                        if (s.getMicroImage().getX() + s.getMicroImage().getFitWidth() + 100
                                <= Map.getRoot().getWidth())
                            s.right(moveSpeed);
                    }
                }
            }
            if (event.isShiftDown()){
                ++moveSpeed;
            }
            if (event.isControlDown()){
                if (moveSpeed >0)
                    --moveSpeed;
            }
            if (event.getCode() == KeyCode.DIGIT1){
                map.addNewUnit(new Spusonosech(), true);
                map.miniMapInFront();
            }
            if (event.getCode() == KeyCode.DIGIT2){
                map.addNewUnit(new Lychnik(), true);
                map.miniMapInFront();
            }
            if (event.getCode() == KeyCode.DIGIT3){
                map.addNewUnit(new Luchar(), true);
                map.miniMapInFront();
            }
            if (event.getCode() == KeyCode.DIGIT4){
                map.addNewUnit(new Spusonosech(namesArray[Main.random.nextInt(namesArray.length)], "Криси",78,false), true);
                map.miniMapInFront();
            }
            if (event.getCode() == KeyCode.DIGIT5){
                map.addNewUnit(new Lychnik(namesArray[Main.random.nextInt(namesArray.length)],"Лорда",78,false), true);
                map.miniMapInFront();
            }
            if (event.getCode() == KeyCode.DIGIT6){
                map.addNewUnit(new Luchar(namesArray[Main.random.nextInt(namesArray.length)], "Криси",78,false), true);
                map.miniMapInFront();
            }

            if (event.getCode() == KeyCode.DELETE){
                for (int i = 0; i < map.getUnits().size(); ++i){
                    Spusonosech s = map.getUnits().get(i);
                    if (s.getIsActive()){
                        map.deleteUnit(s);
                    }
                }
            }
            if (event.getCode() == KeyCode.ESCAPE){
                for (Spusonosech s : map.getUnits()){
                    if (s.getIsActive()){
                        s.setActive();
                    }
                }
            }
            if (event.getCode() == KeyCode.ENTER){
                for (Spusonosech s : map.getUnits()){
                    if (!s.getIsActive()){
                        s.setActive();
                    }
                }
            }
            if (event.getCode() == KeyCode.C){
                LinkedList<Spusonosech> arr=new LinkedList<>();
                int c=0;
                for (int i = 0; i < map.getUnits().size(); ++i)
                {
                    if (map.getUnits().get(i).getIsActive())
                    {
                      arr.add(map.getUnits().get(i));
                      c++;
                    }
                }
                if(c>=2)
                {
                    try {
                        newWindOw(primaryStage);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                else {
                    LinkedList<Spusonosech> clone_arr = new LinkedList<>();
                    for (int i = 0; i < arr.size(); ++i) {
                        try {
                            clone_arr.add((Spusonosech) arr.get(i).clone());
                        } catch (CloneNotSupportedException e) {
                            e.printStackTrace();
                        }
                    }
                    for (int i = 0; i < arr.size(); ++i)
                        map.addNewUnit(clone_arr.get(i), false);
                }
            }
            if (event.getCode() == KeyCode.H){
                stayFortness = !stayFortness;
            }
            if (event.getCode() == KeyCode.J){
                removeFromMap = !removeFromMap;
            }
            if (event.getCode() == KeyCode.I ||
                    event.getCode() == KeyCode.INSERT ){
                try {
                    newWindow(primaryStage);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (event.getCode() == KeyCode.K){
                closeFortness = !closeFortness;
            }
            if (event.getCode() == KeyCode.DIGIT0){

                for (int i = 0; i<map.getUnits().size(); ++i){
                    ArrayHealth.add(map.getUnits().get(i));
                }

                System.out.println("*********************************************");
                System.out.println("Масив до використання інтерфейсу Сomparable");
                System.out.println("*********************************************");
                for (int i = 0; i<ArrayHealth.size(); ++i){
                    System.out.print( "Level: " + map.getUnits().get(i).getLevel() + "   Name: "
                            + map.getUnits().get(i).getnAme().getText() + "   Health: ");
                    System.out.println(ArrayHealth.get(i).getHp());
                }

                ArrayHealth.sort(Spusonosech.HPComparator);

                System.out.println("*********************************************");
                System.out.println("Масив після використання java.utils.Arrays;");
                System.out.println("*********************************************");
                for (int i = 0; i<ArrayHealth.size(); ++i){
                    System.out.print( "Level: " + map.getUnits().get(i).getLevel() + "   Name: "
                            + map.getUnits().get(i).getnAme().getText() + "   Health: ");
                    System.out.println(ArrayHealth.get(i).getHp());
                }
                System.out.println("*********************************************");
                System.out.println("Три персонажі з найнижчим рівнем життя");
                System.out.println("*********************************************");
                for (int i = 0; i<3; ++i)
                {
                    ArrayCopy.add(ArrayHealth.get(i));
                }
                for (int i = 0; i<ArrayCopy.size(); ++i){
                    System.out.print( "Level: " + map.getUnits().get(i).getLevel() + "   Name: "
                            + map.getUnits().get(i).getnAme().getText() + "   Health: ");
                    System.out.println(ArrayCopy.get(i).getHp());
                }
                ArrayCopy.clear();
                ArrayHealth.clear();
            }
            if (event.getCode() == KeyCode.TAB){
                infoOpacity = !infoOpacity;
                if (infoOpacity){
                    map.getKrusaCounterText().setOpacity(1);
                    map.getLordCounterText().setOpacity(1);
                    map.getCloseFortText().setOpacity(1);
                    map.getRemoveFromMapText().setOpacity(1);
                    map.getStayFortressText().setOpacity(1);
                }else{
                    map.getKrusaCounterText().setOpacity(0);
                    map.getLordCounterText().setOpacity(0);
                    map.getCloseFortText().setOpacity(0);
                    map.getRemoveFromMapText().setOpacity(0);
                    map.getStayFortressText().setOpacity(0);
                }
            }

            if (event.getCode() == KeyCode.DIGIT8){
                System.out.println("Використання статичного поліморфізму:");
                sum(10,10);
                sum(10,10,10);
                System.out.println("Використання динамічного поліморфізму:");
                Spusonosech.say_to_child();
                Lychnik.say_to_child();
                Luchar.say_to_child();
            }

        } );

        scene.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
            if (mouseEvent.getButton() == MouseButton.SECONDARY){
                int counter = 0;
                for (Spusonosech s : map.getUnits())
                {
                    if (s.getIsActive()){
                        counter++;
                    }
                }
                if (counter == 1){
                    for (Spusonosech sc : map.getUnits()){
                        if (sc.getIsActive()){
                            spusConfig = sc;
                            try {
                                unitConfig(primaryStage);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                else
                {
                    try {
                        newWindw(primaryStage);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        scrollPane.viewportBoundsProperty().addListener((observable, oldBounds, bounds) -> {

            Main.scrollX = -1 * (int) bounds.getMinX();
            Main.scrollY = -1 * (int) bounds.getMinY();

            parent.setLayoutX(scrollX);
            parent.setLayoutY(scrollY);

            updateChordINFO();


            if (map.getUnits().size() == 0){
                currentStatusINFO();
            }

            map.getMiniMap().getPane().setLayoutX(scrollX + 1430);
            map.getMiniMap().getPane().setLayoutY(scrollY + scene.getHeight() - map.getMiniMap().getPane().getHeight() - 500);
            map.getMiniMap().getMap().setLayoutX(scrollX*MiniMap.getSCALE());
            map.getMiniMap().getMap().setLayoutY(scrollY*MiniMap.getSCALE());
        });


        primaryStage.setMaximized(true);
        primaryStage.setScene(scene);
        primaryStage.setTitle("**Stronghold Crusaider**");



        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {

                ckrusaFort = 0;
                clordFort = 0;
                for (Spusonosech s : map.getUnits()){
                    for (Fortness p : map.getFortness()){
                        switch (p.getName()){
                            case "Фортеця Лорда Криси":
                                p.setCounterKrusa(ckrusaFort);
                                break;
                            case "Фортеця Лорда Христоносця":
                                p.setCounterLord(clordFort);
                                break;
                            default:
                                break;
                        }
                        if(s.getMicroImage().getBoundsInParent().intersects(p.getFort_Image().getBoundsInParent())){
                            switch (p.getName()){
                                case "Фортеця Лорда Криси":
                                    if (s.getTeam().equals("Криси")){
                                        ++ckrusaFort;
                                        s.healthUpKrusa();
                                        KrusaFortress.krusa.add(s);
                                        p.setCounterKrusa(ckrusaFort);
                                    }else {
                                        Spusonosech.inetactive_spus_fort(p, s);
                                        if (p.getHp() <= 0) {
                                            if (p.getName().equals("Фортеця Лорда Криси")) {
                                                try {
                                                    setKrusawin(primaryStage);
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                            } else
                                                try {
                                                    setLordwin(primaryStage);
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                        }
                                    }
                                    if(!stayFortness)
                                    {
                                        KrusaFortress.krusa.clear();
                                    }

                                    break;
                                case "Фортеця Лорда Христоносця":
                                    if (s.getTeam().equals("Лорда")) {
                                        ++clordFort;
                                        s.healthUpLord();
                                        LordFortress.lord.add(s);
                                        p.setCounterLord(clordFort);
                                    } else {
                                        Spusonosech.inetactive_spus_fort(p,s);
                                        if (p.getHp()<=0)
                                        {
                                            if (p.getName().equals("Фортеця Лорда Криси"))
                                            {
                                                try {
                                                    setKrusawin(primaryStage);
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                            else
                                                try {
                                                    setLordwin(primaryStage);
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                        }
                                    }
                                    if(!stayFortness)
                                    {
                                        LordFortress.lord.clear();
                                    }
                                    break;
                                default:
                                    break;
                            }
                        }
                    }
                    for (Spusonosech sp : map.getUnits())
                    {
                        if (s != sp && s.getMicroImage().getBoundsInParent().intersects(sp.getMicroImage().getBoundsInParent())){
                            if(removeFromMap){Spusonosech.inetactive_spus(s, sp);}
                            if (s.getHp() <= 0){
                                map.deleteUnit(s);
                            }
                        }
                    }
                            if (closeFortness){
                                s.auto_move();
                            }else{
                                if (s.getHp() < 10  || stayFortness){
                                    s.moveToFort();
                                }else{
                                    s.auto_move();
                                }
                            }

                    s.setmicroChord();
                    currentStatusINFO();
                    }
                map.getMiniMap().updateMap();
                for(Fortness i: Main.getMap().getFortness())
                {
                    if(i.getHp()<=0)
                    {
                        timer.stop();
                    }
                }
                }
        };

        timer.start();
        primaryStage.show();

    }


    public void newWindow(Stage primaryStage) throws Exception{
        Pane root1 = FXMLLoader.load(getClass().getResource("CreateNewUnit.fxml"));
        Scene scene1 = new Scene(root1);
        Stage window = new Stage();
        window.setTitle("**Створення нового юніта**");
        window.setScene(scene1);
        window.show();
    }

    public void newWindOw(Stage primaryStage) throws Exception{
        Pane root1 = FXMLLoader.load(getClass().getResource("Alert.fxml"));
        Scene scene1 = new Scene(root1);
        Stage window = new Stage();
        window.setTitle("**Попередження**");
        window.setScene(scene1);
        window.show();
    }
    public void newWindw(Stage primaryStage) throws Exception{
        Pane root1 = FXMLLoader.load(getClass().getResource("ActiveAlert.fxml"));
        Scene scene1 = new Scene(root1);
        Stage window = new Stage();
        window.setTitle("**Попередження**");
        window.setScene(scene1);
        window.show();
    }

    public void unitConfig(Stage primaryStage) throws Exception{
        Pane root2 = FXMLLoader.load(getClass().getResource("StanSpus.fxml"));
        Scene scene1 = new Scene(root2);
        Stage window1 = new Stage();
        window1.setTitle("Стан об'єкту");
        window1.setScene(scene1);
        window1.show();
    }

     public void setLordwin(Stage primaryStage) throws Exception{
        primaryStage.close();
        Pane root3 = FXMLLoader.load(getClass().getResource("Winner.fxml"));
        Scene scene2 = new Scene(root3);
        Stage window2 = new Stage();
        window2.setTitle("Перемога");
        window2.setScene(scene2);
        window2.show();
    }
    public  void setKrusawin(Stage primaryStage) throws Exception{
        primaryStage.close();
        Pane root3 = FXMLLoader.load(getClass().getResource("Winner_krusa.fxml"));
        Scene scene2 = new Scene(root3);
        Stage window2 = new Stage();
        window2.setTitle("Перемога");
        window2.setScene(scene2);
        window2.show();
    }

    public void currentStatusINFO(){
        int krusaCounter = 0;
        int lordCounter = 0;
        for (Spusonosech s : map.getUnits()){
            if (s.getTeam().equals("Криси")){
                krusaCounter++;
            }
            else{
                lordCounter++;
            }
        }
        if (closeFortness){
            map.getCloseFortText().setText("Фортеці замкнені");
        }else{
            map.getCloseFortText().setText("Фортеці відчинені");
        }

        if (!removeFromMap){
            map.getRemoveFromMapText().setText("Функція смерті вимкнена");
        }else{
            map.getRemoveFromMapText().setText("Функція смерті ввімкнена");
        }

        if (stayFortness){
            map.getStayFortressText().setText("Залишатися у фортецях");
        }else{
            map.getStayFortressText().setText("Не залишатися у фортецях");
        }

        map.getKrusaCounterText().setText("Юніти криси : " + krusaCounter);
        map.getLordCounterText().setText("Юніти лорда : " + lordCounter);
    }

    public void updateChordINFO(){
        map.getKrusaCounterText().setX(scrollX + 20);
        map.getKrusaCounterText().setY(scrollY + 60);

        map.getLordCounterText().setX(scrollX + 20);
        map.getLordCounterText().setY(scrollY + 90);

        map.getCloseFortText().setX(scrollX + 20);
        map.getCloseFortText().setY(scrollY + 120);

        map.getRemoveFromMapText().setX(scrollX + 20);
        map.getRemoveFromMapText().setY(scrollY + 150);

        map.getStayFortressText().setX(scrollX + 20);
        map.getStayFortressText().setY(scrollY + 180);
    }

    public int sum(int a,int b)
    {
        int sum=a+b;
        return sum;
    }
    public int sum(int a,int b,int c)
    {
        int sum=a+b+c;
        return sum;
    }




    public static void main(String[] args) {
        launch(args);
    }

}
