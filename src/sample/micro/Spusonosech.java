package sample.micro;

import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import sample.Main;
import sample.Map;
import sample.macro.Fortness;
import sample.macro.KrusaFortress;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.Scanner;

import static sample.Main.*;


public class Spusonosech implements Comparable<Spusonosech>,Cloneable
{
    //variables
    private String name;
    private String team;
    private String level;
    private double hp;
    private int speed;
    private double damage;
    private int strong;
    private int armor;
    private int food;
    private double[] salary;
    private boolean alive;
    protected boolean isActive;

    protected double chordX;
    protected double chordY;

    protected  ImageView microImage;
    protected  Group microGroup;
    protected Rectangle rectActive;
    protected Line lineHealth;
    protected Line lineDamage;
    protected Text nAme;
    protected int homeX;
    protected int homeY;

    protected byte auto_move;

    protected boolean isLord= false;

    protected boolean isCatch = false;

    protected static int numberOfmicro_obj = 0;

    //******************************getters and setters*************************************************//
    public String getName(){return name;} public void setName(String nm){name=nm;}
    public String getTeam(){return team;} public void setTeam(String tem){team=tem;}
    public String getLevel(){return level;} public void setLevel(String lvl){level=lvl;}
    public double getDamage(){return damage;} public void setDamage(double dmg){damage=dmg;}
    public double getHp(){return hp;} public void setHp(double h){hp=h;}
    public int getSpeed(){return speed;} public void setSpeed(int spd){this.speed=spd;}
    public int getStrong(){return strong;} public void setStrong(int s){strong=s;}
    public int getArmor(){return armor;} public void setArmor(int ar){armor=ar;}
    public int getFood(){return food;} public void setFood(int f){food=f;}
    public boolean getAlive(){return alive;} public void setAlive(boolean al){alive=al;}
    public  Group getmicroGroup() { return microGroup; }
    public double getChordX() { return chordX; } public void setChordX(double x){this.chordX=x;}
    public double getChordY() {
        return chordY;
    } public void setChordY(double y){this.chordY=y;}
    public boolean getIsActive(){return isActive;} public void setActive() {this.isActive = !this.isActive; }
    public  ImageView getMicroImage(){return microImage;}
    public static int getNumberOfmicro_obj(){return numberOfmicro_obj;}
    public Text getnAme(){return nAme;}
    public static void setNumberOfmicro_obj(int number) { Spusonosech.numberOfmicro_obj = number;}
    public int getHomeX(){return homeX;} public void setHomeX(int x){this.homeX=x;}
    public int getHomeY(){return homeY;} public void setHomeY(int y){this.homeY=y;}
    public boolean isCatch() {
        return isCatch;
    }
    public boolean isLord() {
        return isLord;
    }
    public void setLord(boolean l) {
        isLord = l;
    }


    {
        speed=4;
    }

    //*****************************methods****************************************************//
    //1.
    public void setSalaryhistory(double itm)
    {
        if (salary == null) salary = new double[1];
        else salary = Arrays.copyOf(salary, salary.length + 1);
        salary[salary.length - 1] = itm;
    }
    public double equalSalary()
    {
        if (salary == null) return 0;
        else{
            double sum=0,c=salary.length;
            for (int i=0;i<salary.length;i++)
            {
                sum+=salary[i];
            }
            return sum/c;
        }
    }
    /*2.*/public void training(){this.strong+=5;}
    /*3.*/public void eat(){this.food+=10;}
    /*4.*/public static void fight(Spusonosech sp1,Spusonosech sp2) throws InterruptedException
    {
        if(!sp1.alive)
        {
            System.out.printf("Бійка не можлива! Персонаж мертвий!\n",sp1);
            return;
        }
        if(!sp2.alive)
        {
            System.out.printf("Бійка не можлива! Персонаж мертвий!\n",sp2);
            return;
        }
        System.out.println("Здоров'я "+sp1.getName()+" = "+sp1.getHp()+"," +
                "Здоров'я "+sp2.getName()+" = "+sp2.getHp());
        while (true)
        {
            Thread.sleep(135);
            sp1.hp-=sp2.damage-sp1.armor*0.1;
            if(sp1.hp<=0)
            {
                System.out.printf("%s наніс %s - %7.2f шкод\n%s загинув! %s переміг!\n\n",sp2.name,sp1.name,sp2.damage-sp1.armor*0.1,sp1.name,sp2.name);
                sp1.alive=false;
                sp1.hp=0;
                break;
            }
            else {
                System.out.printf("%s наніс %s - %7.2f урон DMG\n в %s залишається %7.2f\n",sp2.name,sp1.name,sp2.damage-sp1.armor*0.1,sp1.name,sp1.hp);
            }
            System.out.println();
            Thread.sleep(135);
            sp2.hp-=sp1.damage-sp2.armor*0.1;
            if(sp2.hp<=0)
            {
                System.out.printf("%s наніс %s - %7.2f шкоду\n%s загинув! %s переміг!\n\n",sp1.name,sp2.name,sp1.damage-sp2.armor*0.1,sp2.name,sp1.name);
                sp2.alive=false;
                sp2.hp=0;
                break;
            }
            else {
                System.out.printf("%s наніс %s - %7.2f урон DMG\n в %s залишається %7.2f\n",sp1.name,sp2.name,sp1.damage-sp2.armor*0.1,sp2.name,sp2.hp);
            }
        }
    }
    public String setRandteam()
    {
        String s1="Криси",s2="Лорда";
        int v=Main.random.nextInt(2);
        if(v==1){return s1;}
        else return s2;
    }
    //*****************************constructors**********************************************//
    //constructor without arguments
    public Spusonosech()
    {
        numberOfmicro_obj++;
        this.name=Main.getNamesArray()[Main.random.nextInt(Main.getNamesArray().length)];
        this.team=setRandteam();
        this.alive=true;
        this.food=67;
        salary=new double[0];
        //this.speed=4;
        this.isActive=false;
        Main.setParam(this);
        if(this.team.equals("Криси"))
        {this.homeX=500;this.homeY=4100;}
        else {this.homeX=4100;this.homeY=270;}

        try{this.microImage=new ImageView("image/spus.png");}catch (Exception e){ System.out.println("Eror with load spus_img");}
        this.microImage.setFitHeight(100);
        this.microImage.setPreserveRatio(true);

        this.nAme=new Text(name);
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
        } )
        ;
    }
    //constructor
    public Spusonosech(String nm, String team, int fd, boolean isActive)
    {
        numberOfmicro_obj++;
        this.name=nm;
        this.team=team;
        this.alive=true;
        this.food=fd;
        salary=new double[0];
        this.isActive=isActive;
        Main.setParam(this);

        if(this.getTeam().equals("Криси"))
        {this.homeX=500;this.homeY=4100;}
        else {this.homeX=4100;this.homeY=270;}
        try{this.microImage=new ImageView("image/spus.png");}catch (Exception e){ System.out.println("Eror with load spus_img");}
        this.microImage.setFitHeight(100);
        this.microImage.setPreserveRatio(true);

        this.nAme=new Text(name);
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

        } );
    }
    //делегування конструкторів
    public Spusonosech(String nm, String team, int fd, boolean isActive, double chordX, double chordY)
    {
        this(nm, team, fd, isActive);
        this.chordY=chordY;
        this.chordX=chordX;
        Main.setParam(this);
    }

    public void setXY(double x,double y)
    {
        this.chordX=x;
        this.chordY=y;
    }
    //********************************move ang graphic***************************************//
    public void setmicroChord(){
        this.microImage.setX(this.chordX);
        this.microImage.setY(this.chordY);
        this.lineHealth.setStartX(this.chordX);
        this.lineHealth.setStartY(this.chordY-20);
        this.lineHealth.setEndX(this.chordX+this.hp);
        this.lineHealth.setEndY(this.chordY-20);
        this.lineDamage.setStartX(this.chordX);
        this.lineDamage.setStartY(this.chordY-10);
        this.lineDamage.setEndX(this.chordX + (this.damage));
        this.lineDamage.setEndY(this.chordY-10);
        this.nAme.setX(this.chordX);
        this.nAme.setY(this.chordY-30);
        this.rectActive.setX(this.chordX);
        this.rectActive.setY(this.chordY);
        if (this.isActive){
            rectActive.setOpacity(1);
        }
        else {
            rectActive.setOpacity(0);
        }
    }


    public void up(int delta){
        this.chordY -= speed + delta;
        this.setmicroChord();
    }
    public void down(int delta){
        this.chordY += speed + delta;
        this.setmicroChord();
    }
    public void left(int delta){
        this.chordX -= speed + delta;
        this.setmicroChord();
    }
    public void right(int delta){
        this.chordX += speed + delta;
        this.setmicroChord();
    }
    public void moveToFort(){
        if (!this.isActive){
            if(this.getTeam().equals("Криси")){this.setHomeX(500);this.setHomeY(3100);}
            else{this.setHomeX(4100);this.setHomeY(270);}
            if (homeX + 40 < this.chordX){
                this.chordX -= this.speed + Main.getMoveSpeed();
            }
            if (homeX + 40 > this.chordX){
                this.chordX += this.speed + Main.getMoveSpeed();
            }
            if (homeX + 40 > this.chordY){
                this.chordY += this.speed + Main.getMoveSpeed();
            }
            if (homeX + 40 < this.chordY){
                this.chordY -= this.speed + Main.getMoveSpeed();
            }
        }
    }
    public void healthUpLord(){
        if (this.team.equals("Лорда")){
            this.microGroup.setOpacity(0);
            if (this.hp  < 10){
                this.hp+=4;
            }
        }
    }
    public void healthUpKrusa(){
        if (this.team.equals("Криси")){
            this.microGroup.setOpacity(0);
            if (this.hp  <10){
                this.hp+=4;
            }
        }
    }
    public void auto_move(){
        this.microGroup.setOpacity(1);
        if (!this.isActive){
            switch (this.auto_move){
                case 0:
                    this.chordY -= this.speed + Main.getMoveSpeed();
                    break;
                case 1:
                    this.chordY -= this.speed + Main.getMoveSpeed();
                    this.chordX += this.speed + Main.getMoveSpeed();
                    break;
                case 2:
                    this.chordX += this.speed + Main.getMoveSpeed();
                    break;
                case 3:
                    this.chordX += this.speed + Main.getMoveSpeed();
                    this.chordY += this.speed + Main.getMoveSpeed();
                    break;
                case 4:
                    this.chordY += this.speed + Main.getMoveSpeed();
                    break;
                case 5:
                    this.chordY += this.speed + Main.getMoveSpeed();
                    this.chordX -= this.speed + Main.getMoveSpeed();
                    break;
                case 6:
                    this.chordX -= this.speed + Main.getMoveSpeed();
                    break;
                case 7:
                    this.chordX -= this.speed + Main.getMoveSpeed();
                    this.chordY -= this.speed + Main.getMoveSpeed();
                    break;
            }
            if (this.microImage.getX() + this.microImage.getFitWidth() + 100 >= Map.getRoot().getWidth() - this.microImage.getFitWidth()){
                this.auto_move = (byte) (Main.random.nextInt(3) + 5);
            }else if (this.microImage.getX() <= 0){
                this.auto_move = (byte) (Main.random.nextInt(3) + 1);
            }else if (this.microImage.getY() <= 0){
                this.auto_move = (byte) (Main.random.nextInt(3) + 3);
            }else if (this.microImage.getY() + this.microImage.getFitHeight() >= Map.getRoot().getHeight()){
                this.auto_move = (byte)  (Main.random.nextInt(2));
            }
        }
    }
    //functions
    //print obj
    public void print(){ System.out.println(this); }
    //dinamic polim

    public static void say_to_child() { System.out.println("Я можу говорити"); }

    public static void inetactive_spus_fort(Fortness fort, Spusonosech s) {
        if (s.getHp() >= 0 && fort.getHp() >= 0) {
            s.setHp(s.getHp() - fort.getDamage());
        }
        if (fort.getHp() >= 0 && s.getHp() >= 0) {
            fort.setHp(fort.getHp() - (int) s.getDamage());
        }
        fort.set_FortChord();
        Main.getMap().deleteUnit(s);

    }

    public static void inetactive_spus(Spusonosech s1, Spusonosech s2){

            if (!s1.getTeam().equals(s2.getTeam())){
            if (s1.getHp() >= 0 && s2.getHp() >= 0){
                s1.setHp(s1.getHp() - s2.getDamage());
            }
            if (s2.getHp() >= 0 && s1.getHp() >= 0){
                s2.setHp(s2.getHp() - s1.getDamage());
            }
        }
            if(s1.getHp()<=0){s1.setHp(0);return;}
            if(s2.getHp()<=0){s2.setHp(0);return;}
    }

    public void moveLeft(double x, double y, Spusonosech s){
        this.chordX = x;
        this.chordY = y;
        //this.shipImage.setRotate(270);

        for (int i = 0; i<Main.getMap().getUnits().size(); i++){
            if (Main.getMap().getUnits().get(i) == s){
                Main.getMap().getUnits().remove(i);
            }
        }
        lychCounter++;
    }
    public void moveDown(double x, double y, Spusonosech s){
        this.chordX = x;
        this.chordY = y;
        //this.shipImage.setRotate(180);

        for (int i = 0; i<Main.getMap().getUnits().size(); i++){
            if (Main.getMap().getUnits().get(i) == s){
                Main.getMap().getUnits().remove(i);
            }
        }
        spusCounter++;
    }
    public void moveUP(double x, double y, Spusonosech s){
        this.chordX = x;
        this.chordY = y;

        for (int i = 0; i<Main.getMap().getUnits().size(); i++){
            if (Main.getMap().getUnits().get(i) == s){
                Main.getMap().getUnits().remove(i);
            }
        }
        luchCounter++;
    }
    @Override
    public String toString() {
        return "Мікрооб'єкт{" +
                "Ім'я='" + name + '\'' +
                //", Команда ='" + team + '\'' +
                ", Рівень='" + level + '\'' +
                ", Здоров'я=" + hp +
                ", Урон=" + damage +
                ", Сила=" + strong +
                ", Броня=" + armor +
                ", Ситність=" + food +
                ", Сер.зар.= " + this.equalSalary() +
                " Array:" + Arrays.toString(salary) +
                //", Існує =" + alive +
                '}';
    }
    public void setParametersforSpusonosech(){this.armor=2;this.damage=10.0;this.hp=50;this.level="Списоносець";this.setSalaryhistory(50);this.strong=30;}
    public void setParametersforLychnik(){this.armor=3;this.damage=20.0;this.hp=75;this.level="Лучник";this.setSalaryhistory(100);this.strong=60;}
    public void setParametersforLuchar(){this.armor=8;this.damage=30.0;this.hp=100;this.level="Лицар";this.setSalaryhistory(150);this.strong=90;}

    public static Comparator <Spusonosech> SulaComparator=new Comparator<Spusonosech>() {
        @Override
        public int compare(Spusonosech o1, Spusonosech o2) {
            if(o1.strong<o2.strong) return 1;
            if(o1.strong>o2.strong) return -1;
            return 0;
        }
    };
    public static Comparator<Spusonosech> HPComparator = new Comparator<Spusonosech>() {
        @Override
        public int compare(Spusonosech o1, Spusonosech o2) {
            if (o1.hp < o2.hp) return -1;
            if (o1.hp > o2.hp) return 1;
            return 0;
        }
    };
    @Override
    public Spusonosech clone() throws CloneNotSupportedException
    {
        Spusonosech tmp=(Spusonosech)super.clone();
        if(this.level.equals("Списоносець"))
        {
            Spusonosech spusonosech=new Spusonosech(tmp.getName()+"_clone", tmp.getTeam(),tmp.getFood(),tmp.getIsActive());spusonosech.chordX=tmp.getChordX()+10;spusonosech.chordY=tmp.getChordY();
            if(this.salary==null){tmp.salary=new double[0];}
            else tmp.salary=Arrays.copyOf(this.salary,this.salary.length);
            this.setActive();spusonosech.setActive();
            return spusonosech;
        }
        else if (this.level.equals("Лучник"))
        {
            Lychnik lychnik=new Lychnik(tmp.getName()+"_clone", tmp.getTeam(),tmp.getFood(),tmp.getIsActive());lychnik.chordX=tmp.getChordX()+10;lychnik.chordY=tmp.getChordY();
            if(this.salary==null){tmp.salary=new double[0];}
            else tmp.salary=Arrays.copyOf(this.salary,this.salary.length);
            this.setActive();lychnik.setActive();
            return lychnik;
        }
        else { Luchar luchar=new Luchar(tmp.getName()+"_clone", tmp.getTeam(),tmp.getFood(),tmp.getIsActive());luchar.chordX=tmp.getChordX()+10;luchar.chordY=tmp.getChordY();
            if(this.salary==null){tmp.salary=new double[0];}
            else tmp.salary=Arrays.copyOf(this.salary,this.salary.length);
            this.setActive();luchar.setActive();
            return luchar;
        }
    }
    @Override
    public int compareTo(Spusonosech s){return this.name.compareTo(s.name);}
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Spusonosech s = (Spusonosech) o;
        return speed == s.speed &&
                hp == s.hp &&
                damage == s.damage;
    }


}