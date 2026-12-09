package SharedClasses;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class LoseScreen extends Actor {

    public LoseScreen() {
        MayflowerImage title = new MayflowerImage("MayflowerProject-gargi/imgs/img/BG/LoseScreen.png");
        title.scale(800, 600);
        setImage(title);
    }

    public void act() {
        
        if (Mayflower.mouseClicked(this)) {
            MyWorld.currentWorld = Enums.World.JUNGLE;
            SharedClasses.Section firstSection = new SharedClasses.Section(0);
            Astronaut a = new Astronaut();
            firstSection.addObject(a, 300, 400);
            PlayerStats.health = PlayerStats.MAX_HEALTH;
            PlayerStats.score = 0;
            Mayflower.setWorld(firstSection);


        }
    }
}