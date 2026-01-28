package sample.macro;

import javafx.scene.Group;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public abstract class Fortness
{
    private int hp;
    private int damage;
    private static String name_lord;
    private static String name_krusa;

    protected double chordX;
    protected double chordY;

    protected  ImageView Fort_Image;

    protected Text FortName;
    protected Text FortName1;
    protected Rectangle activeZone;
    protected Group group;

    protected Line lineHealth;
    protected Line lineDamage;

    protected Text counterText;



    public double getX(){return chordX;}
    public double getY(){return chordY;}
    public int getDamage(){return damage;}
    public void setDamage(int damage){this.damage=damage;}
    public void setNameKrusa(String name){this.name_krusa=name;}
    public void setNameLOrd(String name){this.name_lord=name;}
    public String getName_lord(){return name_lord;}
    public String getName_krusa(){return name_krusa;}
    public void setHp(int h){hp=h;}
    public ImageView getFort_Image(){return Fort_Image;}
    public int getHp(){return hp;}
    public Text getFortName1(){return this.FortName1;}
    public String  getName(){
        String s=String.valueOf(this.getFortName1());
        if(s.equals("Text[text=\"Фортеця Лорда Христоносця\", x=0.0, y=0.0, alignment=LEFT, origin=BASELINE, boundsType=LOGICAL, font=Font[name=System Regular, family=System, style=Regular, size=15.0], fontSmoothingType=GRAY, fill=0x000000ff]"))return "Фортеця Лорда Христоносця";
        else return "Фортеця Лорда Криси";
    }
    public Group getGroup() {
        return group;
    }
    public void setCounterKrusa(int counter) {this.counterText.setText("Всередині: " + counter); }
    public void setCounterLord(int counter) {
        this.counterText.setText("Всередині: " + counter);
    }




    public abstract void set_FortChord();


}
