//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class HarmsPlayer extends Actor {
    
    public HarmsPlayer(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        setImage("imgs/img/features/" + currentWorld + "/Section" + currentSection + "/HarmsPlayer.png");
    }
    public void act(){}
}

