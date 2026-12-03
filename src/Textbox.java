import mayflower.*;

public class Textbox extends Actor {
    public Textbox() {
        MayflowerImage img = new MayflowerImage("imgs/TextBoxes/TextBox.png");
        img.crop(184, 105, 842, 425);
        img.scale(400, 102);
        setImage(img);
    }

    public void act() {
    }
}