package sample;

import sample.macro.Fortness;
import sample.micro.Luchar;
import sample.micro.Lychnik;
import sample.micro.Spusonosech;

import java.awt.*;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Serialization {

    public static void serializeNow(File file) {
        XMLEncoder encoder;
        try {
            encoder = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(file)));
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("units", Main.getMap().getUnits());
            hashMap.put("fortness",Main.getMap().getFortness());
            encoder.writeObject(hashMap);
            encoder.close();
        } catch (FileNotFoundException e) {
            System.out.println("Помилка відкриття файлу");
        }
    }
    public static void deserializeNow(File file){
        XMLDecoder decoder;
        try {
            decoder=new XMLDecoder(new BufferedInputStream(new FileInputStream(file)));

            for (int i = 0; i<Main.getMap().getUnits().size(); i++){
                Spusonosech s = Main.getMap().getUnits().get(i--);
                Main.getMap().deleteUnit(s);
            }
            for (int i = 0; i<Main.getMap().getFortness().size(); i++){
                Fortness fort = Main.getMap().getFortness().get(i--);
                Main.getMap().deleteFortness(fort);
            }
            HashMap<String, Object> hashMap = (HashMap<String, Object>)decoder.readObject();

            for (Fortness f: (ArrayList<Fortness>)hashMap.get("fortness")){
                Main.getMap().addFort(f);
            }
            for (Spusonosech s:(ArrayList<Spusonosech>)hashMap.get("units")){
                if (s.getTeam().equals("Лорда")){
                    Main.getMap().addNewUnit(s, false);
                }
                if (s.getTeam().equals("Криси")){
                    Main.getMap().addNewUnit(s,false);
                }
                Main.getMap().miniMapInFront();

            }
            decoder.close();
        } catch (FileNotFoundException e) {
            System.out.println("Помилка відкриття файлу");
        }
    }
}
