//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class Floor extends Actor {
   
    public Floor(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        setImage("imgs/img/features/" + currentWorld + "/Section" + currentSection + "/Floor.png");
    }
    public void act(){}
}

