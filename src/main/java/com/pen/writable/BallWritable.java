package  com.pen.writable;

public class BallWritable implements Writable {

    private String color;

    public BallWritable(String color) {
        this.color = color;
    }

    @Override
    public void write(String text) {
        System.out.println("Writing with Ball Pen in " + color + ": " + text);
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