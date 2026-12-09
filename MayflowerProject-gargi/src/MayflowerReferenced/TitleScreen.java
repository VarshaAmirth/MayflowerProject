package MayflowerReferenced;

import mayflower.*;

public class TitleScreen extends Actor {

    public TitleScreen() {
        MayflowerImage title = new MayflowerImage("MayflowerProject-gargi/imgs/img/BG/BG.png");
        title.scale(800, 600);
        setImage(title);
    }

    public void act() {
        // issue here
        // section extends world, world initializes title

        if (Mayflower.mouseClicked(this)) {
            MyWorld.currentWorld = Enums.World.JUNGLE;
            SharedClasses.Section firstSection = new SharedClasses.Section(0);

            // this part works
            SharedClasses.Astronaut astronaut = new SharedClasses.Astronaut();
            firstSection.startIntro(astronaut); // replaces addObject(...) and updateAstronaut(...)
            firstSection.createObjects();
            Mayflower.setWorld(firstSection);
            firstSection.createObjects();
            Mayflower.setWorld(firstSection);

        }
    }
}