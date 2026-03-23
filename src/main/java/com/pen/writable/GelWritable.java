package  com.pen.writable;

import com.pen.writable.Writable;

public class GelWritable implements Writable {

    private String color;

    public GelWritable(String color) {
        this.color = color;
    }

    @Override
    public void write(String text) {
        System.out.println("Writing with Gel Pen in " + color + ": " + text);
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