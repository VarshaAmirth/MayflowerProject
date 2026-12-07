package SharedClasses;
import MayflowerReferenced.MyMayflower;
import mayflower.*;

public class PlayerStats {
    public static final int MAX_HEALTH = 15;
    public static int health = MAX_HEALTH;
    public static int score = 0;

    public PlayerStats() {

    }
    public static void increaseScore() {
        score++;
    }
    public static void decreaseHealth() {
        health--;
    }

}