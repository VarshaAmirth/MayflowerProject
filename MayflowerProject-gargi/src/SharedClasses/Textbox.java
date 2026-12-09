package SharedClasses;

import mayflower.*;

public class Textbox extends Actor {
    public Textbox() {
        MayflowerImage img = new MayflowerImage("MayflowerProject-gargi/imgs/TextBoxes/TextBox.png");
        img.crop(184, 105, 842, 425);
        img.scale(400, 202);
        setImage(img);
    }

    public void act() {
    }
}