// i didn't do anything for a game over, win/lose, transition screens yet
// because i need spaceship pieces in order to keep track of that and then move o
//but when that is added it can be changed later? it's the same logic hopefully

package MayflowerReferenced;
import mayflower.*;
import SharedClasses.Astronaut;

public class MyWorld extends World {
   public static Enums.World currentWorld;
    private Astronaut astronaut;
    private String[][] tiles;
    private boolean leftAvail;
    private boolean rightAvail;
    private boolean upAvail;
    private boolean downAvail;
    private static int count;
   // initializees MyWorld and makes the opening title
    public MyWorld() 
    {
      tiles = new String[6][8];
      leftAvail = true;
      rightAvail = true;
      upAvail = true;
      downAvail = true;

      Mayflower.showBounds(true);
      while (count < 1) {
          TitleScreen title = new TitleScreen();
        addObject(title, 0,0);
        count++;
      }
     Mayflower.showBounds(true);
    }


    // this is here to prevent errors 
    public void act() {}
    //adds world specific transitions
// __________________________________________________________

public void createTiles() {
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                tiles[i][j] = " ";
            }
        }
    }
    
    public void buildWorld(){}

  /*
 * createObjects sets world-specific backgrounds?
 * move BuildWorld() to Section.java instead?
 */


    public void createObjects() {
      //sets world specific background
      if (currentWorld == Enums.World.FROZEN) {
        MayflowerImage frozenBG = new MayflowerImage("MayflowerProject-gargi/imgs/img/BG/frozen.png");
        frozenBG.scale(800,600);
        setBackground(frozenBG);


        //adds the respective 
      }
      //sets world specific background
      else if (currentWorld == Enums.World.JUNGLE) {
        MayflowerImage jungleBG = new MayflowerImage("MayflowerProject-gargi/imgs/img/BG/jungle.png");
        jungleBG.scale(800,600);
        setBackground(jungleBG);


      }
      //sets world specific background
      else if (currentWorld == Enums.World.SPACE) {
        MayflowerImage spaceBG = new MayflowerImage("MayflowerProject-gargi/imgs/img/BG/space.png");
        spaceBG.scale(800,600);
        setBackground(spaceBG);
    
      }
  }

  // i'm not qutie sure what these do?
  public boolean isLeftAvailable() {
        return leftAvail;
    }

    public boolean isRightAvailable() {
        return rightAvail;
    }

    public boolean isUpAvailable() {
        return upAvail;
    }

    public boolean isDownAvailable() {
        return downAvail;
    }

    public void updateAstronaut(Astronaut a) {
        astronaut = a;
    }
}