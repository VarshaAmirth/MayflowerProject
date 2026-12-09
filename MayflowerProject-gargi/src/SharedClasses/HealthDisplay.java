package SharedClasses;

import mayflower.*;

public class HealthDisplay extends Actor {

    private static final int TEXT_X = 30;
    private static final int TEXT_Y = 38;

    private int shownHealth;

    public HealthDisplay() {
        MayflowerImage img = new MayflowerImage("MayflowerProject-gargi/imgs/TextBoxes/TextBox.png");
        img.crop(184, 105, 842, 425);
        img.scale(200, 80);
        setImage(img);
        shownHealth = -1;
    }

    public void act() {

        if (Mayflower.isKeyDown(Keyboard.KEY_H) && PlayerStats.health > 0) {
            PlayerStats.health--;
        }

        World w = getWorld();
        if (w != null && PlayerStats.health != shownHealth) {
            shownHealth = PlayerStats.health;
            w.showText("", TEXT_X, TEXT_Y);
            w.showText("Health: " + shownHealth + " / " + PlayerStats.MAX_HEALTH,
                    TEXT_X, TEXT_Y);
        }
    }
}