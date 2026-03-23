package com.pen.cover;

public class RollCover implements Cover {

    @Override
    public void open() {
        System.out.println("Rolling pen open");
    }

    @Override
    public void close() {
        System.out.println("Rolling pen closed");
    }
}