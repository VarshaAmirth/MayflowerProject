package SharedClasses;

import mayflower.*;

public class Textbox extends Actor {
    private static final int MAX_WIDTH = 780;
    private static final int MAX_HEIGHT = 360;

    public void showImage(String path) {
        java.io.File f = new java.io.File(path);
        System.out.println("Looking for: " + f.getAbsolutePath() + "  exists=" + f.exists());
        MayflowerImage img = new MayflowerImage(path);
        double w = img.getWidth();
        double h = img.getHeight();
        double scale = Math.min(MAX_WIDTH / w, MAX_HEIGHT / h);
        img.scale((int) (w * scale), (int) (h * scale));
        setImage(img);
    }

    public void act() {
    }
}
