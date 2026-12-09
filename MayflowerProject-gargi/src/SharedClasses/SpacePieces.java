//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;


public class SpacePieces extends Actor {
    public SpacePieces() {
        MayflowerImage img = new MayflowerImage("MayflowerProject-gargi/imgs/img/features/SpacePieces.png");
        img.scale(100, 100);
        setImage(img);
        
    }
    public void act(){
        if (isTouching(Astronaut.class)) {
            Astronaut a = getOneIntersectingObject(Astronaut.class);
            Section s = (Section) getWorld();
            s.removeObject(this);
            PlayerStats.increaseScore();
            // world transition
            if (PlayerStats.score >= 5) {
                s.changeWorld(a);
                PlayerStats.score = 0;
            }

        }
    }
}

