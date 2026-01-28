package sample.micro;

import javafx.scene.Group;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import sample.Main;

public class Luchar extends Lychnik
{

    public Luchar(String nm, String team, int fd, boolean isAct)
    { super(nm, team,fd,isAct);
        numberOfmicro_obj++;
        Main.setParam(this);
        if(this.getTeam().equals("Криси"))
        {this.homeX=500;this.homeY=4100;}
        else {this.homeX=4100;this.homeY=270;}
        try{this.microImage=new ImageView("image/luch.png");}catch (Exception e){ System.out.println("Eror with load spus_img");}
        this.microImage.setFitHeight(100);
        this.microImage.setPreserveRatio(true);

        this.nAme=new Text(this.getName());
        this.nAme.setFont(new Font("Muna", 20));
        this.nAme.setFill(Color.WHITE);

        this.rectActive = new Rectangle(75,100);
        this.rectActive.setStrokeWidth(3);
        this.rectActive.setStroke(Color.YELLOW);
        this.rectActive.setFill(Color.TRANSPARENT);

        this.lineHealth = new Line();
        this.lineHealth.setStroke(Color.GREEN);
        this.lineHealth.setStrokeWidth(5);

        this.lineDamage = new Line();
        this.lineDamage.setStroke(Color.RED);
        this.lineDamage.setStrokeWidth(5);

        this.auto_move = (byte) Main.random.nextInt(8);

        this.microGroup=new Group(microImage,this.nAme,rectActive,lineHealth,lineDamage);

        microGroup.addEventHandler(MouseEvent.MOUSE_CLICKED, event ->{
            if (event.getButton() == MouseButton.PRIMARY){
                this.isActive = !this.isActive;

            }
            if(event.getButton() == MouseButton.SECONDARY){
                System.out.println("Ім'я: " + this.getnAme().getText());
                System.out.println("Рівень" + this.getLevel());
                System.out.println("Сторона: " + this.getTeam());
                System.out.println("Активований: " + this.getIsActive());
                System.out.println("Рівень життя: " + this.getHp());
                System.out.println("Рівень сили: " + this.getDamage());
                System.out.println("Поточна швидкість: " + this.getSpeed());
                System.out.println("Координати по Х" + this.getChordX());
                System.out.println("Координати по Y" + this.getChordY());
            }
        } );}

    {
        this.setSpeed(6);
    }
    public Luchar()
    {
        numberOfmicro_obj++;
        this.setName(Main.getNamesArray()[Main.random.nextInt(Main.getNamesArray().length)]);
        this.setTeam(setRandteam());
        this.setAlive(true);
        this.setFood(67);
        this.isActive=false;
        Main.setParam(this);

        if (this.getTeam().equals("Криси")){
            this.setHomeX(500);
            this.setHomeY(4100);
        }else{
            this.setHomeX(270);
            this.setHomeY(4100);
        }
        try{this.microImage=new ImageView("image/luch.png");}catch (Exception e){ System.out.println("Eror with load luch_img");}
        this.microImage.setFitHeight(100);
        this.microImage.setPreserveRatio(true);

        this.nAme=new Text(this.getName());
        this.nAme.setFont(new Font("Muna", 20));
        this.nAme.setFill(Color.WHITE);

        this.rectActive = new Rectangle(75,100);
        this.rectActive.setStrokeWidth(3);
        this.rectActive.setStroke(Color.YELLOW);
        this.rectActive.setFill(Color.TRANSPARENT);

        this.lineHealth = new Line();
        this.lineHealth.setStroke(Color.GREEN);
        this.lineHealth.setStrokeWidth(5);

        this.lineDamage = new Line();
        this.lineDamage.setStroke(Color.RED);
        this.lineDamage.setStrokeWidth(5);

        this.auto_move = (byte) Main.random.nextInt(8);

        this.microGroup=new Group(microImage,this.nAme,rectActive,lineHealth,lineDamage);

        microGroup.addEventHandler(MouseEvent.MOUSE_CLICKED, event ->{
            if (event.getButton() == MouseButton.PRIMARY){
                this.isActive = !this.isActive;

            }
//            if(event.getButton() == MouseButton.SECONDARY){
//                System.out.println("Ім'я: " + this.getnAme().getText());
//                System.out.println("Рівень" + this.getLevel());
//                System.out.println("Сторона: " + this.getTeam());
//                System.out.println("Активований: " + this.getIsActive());
//                System.out.println("Рівень життя: " + this.getHp());
//                System.out.println("Рівень сили: " + this.getDamage());
//                System.out.println("Поточна швидкість: " + this.getSpeed());
//                System.out.println("Координати по Х" + this.getChordX());
//                System.out.println("Координати по Y" + this.getChordY());
//            }
        } );
    }
    public Luchar(String nm, String team, int fd, boolean isActive, double chordX, double chordY)
    {
        this(nm, team, fd, isActive);
        this.chordY=chordY;
        this.chordX=chordX;
        try{this.microImage=new ImageView("image/luch.png");}catch (Exception e){ System.out.println("Eror with load luch_img");}
        this.microImage.setFitHeight(100);
        this.microImage.setPreserveRatio(true);
    }
    public void print()
    { System.out.println(this); }

    @Override
    public double equalSalary()
    {
        return super.equalSalary()*3;
    }

    //динамічний поліморфізм
    //клас Лицар
    public static void say_to_child()
    {
        System.out.println("Лицар може говорити");
    }
}
