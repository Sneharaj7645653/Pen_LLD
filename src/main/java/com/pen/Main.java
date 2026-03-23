package com.pen;

import com.pen.factory.PenFactory;
import com.pen.model.Pen;

public class Main {

    public static void main(String[] args) {

        PenFactory factory = new PenFactory();

        Pen pen = factory.createPen("gel", "click", "blue");

        pen.start();
        pen.write("Hello, world!");
        pen.close();

        // refill
        pen.refill("black");

        pen.start();
        pen.write("Now writing with ink!");
        pen.close();
    }
}