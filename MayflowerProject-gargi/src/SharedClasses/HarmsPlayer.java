//BEHAVIOR IS STILL NOT FINISHED

package SharedClasses;
import Enums.World;
import MayflowerReferenced.MyWorld;
import mayflower.*;


public class HarmsPlayer extends Actor {
    
    private int yminus;
    public HarmsPlayer(Enums.World currentWorld, Enums.SectionEnum currentSection) {
        yminus = 0;
        MayflowerImage img = new MayflowerImage("MayflowerProject-gargi/imgs/img/features/" + currentWorld + "/Section" + currentSection + "/HarmsPlayer.png");
        img.scale(100, 100);
        if (currentWorld == Enums.World.JUNGLE) {
            img.crop(6, 8, 90, 87);
            yminus = 13;
        }
        if(currentWorld == Enums.World.FROZEN)
        {
            img.crop(11, 15, 76, 73);
            yminus = 27;
        }
        if (currentWorld == Enums.World.SPACE) {
            img.crop(11, 0, 78, 92);
            yminus=8;
        }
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
         public int ryminus() {
             return yminus;
         }
         
    }

    
