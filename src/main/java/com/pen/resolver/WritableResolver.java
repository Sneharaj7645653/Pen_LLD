package com.pen.resolver;

import com.pen.writable.*;

public class WritableResolver {

    public Writable resolve(String type, String color) {

        switch (type.toLowerCase()) {
            case "ink":
                return new InkWritable(color);
            case "gel":
                return new GelWritable(color);
            case "ball":
                return new BallWritable(color);
            default:
                throw new IllegalArgumentException("Unknown writable type");
        }
    }
}
