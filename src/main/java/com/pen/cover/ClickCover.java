package com.pen.cover;

public class ClickCover implements Cover {

    @Override
    public void open() {
        System.out.println("Clicking pen open");
    }

    @Override
    public void close() {
        System.out.println("Clicking pen closed");
    }
}