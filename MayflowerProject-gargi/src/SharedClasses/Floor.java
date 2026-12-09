//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;

public class Floor extends Actor {
   
    public Floor(Enums.World currentWorld, Enums.SectionEnum currentSection) {
    MayflowerImage img = new MayflowerImage("MayflowerProject-gargi/imgs/img/features/" + currentWorld + "/Section" + currentSection + "/Floor.png");
        img.scale(100, 100);
        setImage(img);
    }
    public void act(){}
}

