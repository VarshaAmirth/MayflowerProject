//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class Climable extends Actor {
    
    public Climable(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        setImage("imgs/img/features/" + currentWorld + "/Section" + currentSection + "/Climable.png");
    }
    public void act(){}
}

