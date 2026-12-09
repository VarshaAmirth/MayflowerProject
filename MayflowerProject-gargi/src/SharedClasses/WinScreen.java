package SharedClasses;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class WinScreen extends Actor {

    public WinScreen() {
        MayflowerImage title = new MayflowerImage("MayflowerProject-gargi/imgs/img/BG/WinScreen.png");
        title.scale(800, 600);
        setImage(title);
    }

    public void act() {
        
        if (Mayflower.mouseClicked(this)) {
            MyWorld.currentWorld = Enums.World.JUNGLE;
            SharedClasses.Section firstSection = new SharedClasses.Section(0);
            Astronaut a = new Astronaut();
            firstSection.updateAstronaut(a);
            firstSection.addObject(a, 300, 400);
            Mayflower.setWorld(firstSection);

        }
    }
}