package sample.macro;

import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import sample.micro.Spusonosech;

import java.util.LinkedList;

public class KrusaFortress extends Fortness
{
    public static LinkedList<Spusonosech> krusa;
    public KrusaFortress()
    {
        krusa=new LinkedList<>();
        this.setHp(1000);
        this.setDamage(40);
        this.setNameKrusa("Фортеця Лорда Криси");
        this.chordX=500;
        this.chordY=500;
        this.activeZone=new Rectangle(550,650);
        this.activeZone.setFill(Color.GREY);
        this.activeZone.setOpacity(0.3);
        this.Fort_Image=new ImageView(new Image("image/castle_right.png"));
        this.Fort_Image.setPreserveRatio(true);
        this.Fort_Image.setFitHeight(450);
        this.FortName1=new Text("Фортеця Лорда Криси");
        this.FortName=new Text("Фортеця Лорда Криси");
        this.FortName.setFont(new Font("Monaco", 30));
        this.FortName.setFill(Color.WHITE);



        this.lineHealth=new Line();
        this.lineHealth.setStroke(Color.GREEN);
        this.lineHealth.setStrokeWidth(20);

        this.lineDamage = new Line();
        this.lineDamage.setStroke(Color.RED);
        this.lineDamage.setStrokeWidth(20);

        counterText = new Text("Всередині: ");
        counterText.setFont(new Font("Monaco", 30));
        counterText.setFill(Color.WHITE);



        this.group=new Group(activeZone,Fort_Image,this.FortName,lineHealth,lineDamage,counterText);
    }

    @Override
    public void set_FortChord()
    {
        this.Fort_Image.setX(this.chordX);
        this.Fort_Image.setY(this.chordY);

        this.FortName.setX(this.chordX-20);
        this.FortName.setY(this.chordY-80);

        this.activeZone.setLayoutX(this.chordX-20);
        this.activeZone.setLayoutY(this.chordY-120) ;

        this.lineHealth.setStartX(this.chordX);
        this.lineHealth.setStartY(this.chordY-50);
        this.lineHealth.setEndX(this.chordX+this.getHp()/2);
        this.lineHealth.setEndY(this.chordY-50);

        this.lineDamage.setStartX(this.chordX-10);
        this.lineDamage.setStartY(this.chordY-20);
        this.lineDamage.setEndX(this.chordX + this.getDamage()*10);
        this.lineDamage.setEndY(this.chordY-20);
        counterText.setX(this.chordX-20);
        counterText.setY(this.chordY + 40);

    }


}