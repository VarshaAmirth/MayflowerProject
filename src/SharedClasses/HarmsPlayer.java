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
    // an issue i ran into: health just keeps constantly decrementing
    boolean hurt = false;
    public void act(){
        isHarmed();
        if (PlayerStats.health <= 0) {
            Section currentSection = (Section) getWorld();
            currentSection.addObject(new LoseScreen(), 0, 0);
            }
         }

         
         public void isHarmed() {
            if (!isTouching(Astronaut.class)) {
                hurt = false;
            }
           if (isTouching(Astronaut.class) && hurt == false) {
           Astronaut a = getOneIntersectingObject(Astronaut.class);
           PlayerStats.decreaseHealth();
           hurt = true;
        }
         }
    }

    
