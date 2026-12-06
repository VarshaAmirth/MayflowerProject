//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class HarmsPlayer extends Actor {
    
    public HarmsPlayer(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        MayflowerImage img = new MayflowerImage("imgs/img/features/" + currentWorld + "/Section" + currentSection + "/HarmsPlayer.png");
        img.scale(100, 100);
        setImage(img);
    }
    public void act(){}
}

