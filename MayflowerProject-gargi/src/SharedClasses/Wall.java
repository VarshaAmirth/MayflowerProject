//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class Wall extends Actor {
    
    public Wall(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        setImage("MayflowerProject-gargi/imgs/img/features/" + currentWorld + "/Section" + currentSection + "/Wall.png");
    }
    public void act(){}
}

