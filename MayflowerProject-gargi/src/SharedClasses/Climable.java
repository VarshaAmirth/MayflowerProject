//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class Climable extends Actor {
    
    public Climable(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        MayflowerImage img = new MayflowerImage("MayflowerProject-gargi/imgs/img/features/" + currentWorld + "/Section" + currentSection + "/Climable.png");
        img.scale(100, 100);
        setImage(img);
    }
    public void act(){}
}

