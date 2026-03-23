package com.pen.model;

import com.pen.cover.Cover;
import com.pen.writable.Writable;

public class Pen {

    private String inkColor;
    private boolean isOpen;

    private Writable writer;
    private Cover cover;

    public Pen(Writable writer, Cover cover) {
        this.writer = writer;
        this.cover = cover;
        this.isOpen = false;
    }

    public void start() {
        cover.open();
        isOpen = true;
    }

    public void write(String text) {
        if (!isOpen) {
            System.out.println("Pen is closed!");
            return;
        }
        writer.write(text);
    }

    public void refill(String color) {
        this.writer.setColor(color);
        System.out.println("Pen refilled");
    }

    public void close() {
        cover.close();
        isOpen = false;
    }
}
