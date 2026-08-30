package com.realestate.model;

public class Property {
    private int id;
    private String title, location, type;
    private double price;

    public Property(int id, String title, String location, double price, String type) {
        this.id=id; this.title=title; this.location=location; this.price=price; this.type=type;
    }
    public int getId(){return id;}
    public String getTitle(){return title;}
    public String getLocation(){return location;}
    public double getPrice(){return price;}
    public String getType(){return type;}

    @Override public String toString(){
        return id+" | "+title+" | "+location+" | ₹"+price+" | "+type;
    }
}
