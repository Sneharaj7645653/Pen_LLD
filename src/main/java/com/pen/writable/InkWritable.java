package com.pen.writable;

public class InkWritable implements Writable {

    private String color;

    public InkWritable(String color) {
        this.color = color;
    }

    @Override
    public void write(String text) {
        System.out.println("Writing with Ink Pen in " + color + ": " + text);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }
}