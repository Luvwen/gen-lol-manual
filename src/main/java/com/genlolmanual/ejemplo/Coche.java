package com.genlolmanual.ejemplo;

public class Coche {
    public String model;
    public int year;

    public Coche(String model, int year){
        this.model = model;
        this.year = year;
    };

    public int obtenerAño(){
        return this.year;
    }
}
