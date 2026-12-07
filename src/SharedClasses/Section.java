package SharedClasses;

import MayflowerReferenced.MyWorld;
import Enums.SectionEnum;
import SharedClasses.Astronaut;
import mayflower.Mayflower;
import mayflower.MayflowerImage;

import java.util.concurrent.ThreadLocalRandom;
import Enums.Dialogue;
import Enums.GameState;

//different "section" per planet, makes panels of a map
//it's kinda hard to read sorry
public class Section extends MyWorld {
    public static SectionEnum currentSection;
    private Astronaut astronaut;
    private String[][] tiles;
    // each panel has vars if next world is available
    private boolean leftAvail;
    private boolean rightAvail;
    private boolean upAvail;
    private boolean downAvail;
    // the number for the panel next to it
    private int lWorld;
    private int rWorld;
    private int uWorld;
    private int dWorld;
    String generic = "imgs/img/BG/back1.jfif";
    String generic2 = "imgs/img/BG/back2.jfif";
    String generic3 = "imgs/img/BG/back3.jfif";
    String generic4 = "imgs/img/BG/back4.jfif";
    String generic5 = "imgs/img/BG/back5.png";
    String generic6 = "imgs/img/BG/back6.jfif";

    private GameState state = GameState.PLAYING;
    private Dialogue[] lines;
    private int lineIndex;
    private int clickDelay;
    private Textbox box;
    private static final int TEXT_X = 230;
    private static final int TEXT_Y = 440;

    // climable, wall, floor, space pieces string image file path

    // original constructor, only used to create the first world in mymayflower
    // won't update this constructor to have memory, so probably don't put anything
    // collectable in spawn
    public Section() {
        setBackground(generic);
        tiles = new String[6][8];

        astronaut = new Astronaut();
        leftAvail = true;
        rightAvail = true;
        upAvail = false;
        downAvail = false;
        lWorld = 4;
        rWorld = 1;
        uWorld = 0;
        dWorld = 0;

        addObject(astronaut, 300, 400);

        Mayflower.showBounds(true);
        createTiles();
        addFloor();
        buildWorld();
    }
    // constructor used every other time
    // there is an amount of panels for the planet
    // make an if statement for each numbered panel and inside that add the unique
    // changes to the panel
    // make different private methods for each if statement
    // memory would be in here somehow, it is a faux memory

    // memory would be making methods for each individual thing, but whenever it is
    // collected it no longer will spawn in
    // will have to make lots of ifs and booleans
    // ex: the act of animatedActor
    public Section(int s) {
        setBackground(generic);
        tiles = new String[6][8];
        createTiles();

        if (currentWorld == Enums.World.JUNGLE) {
            setUpJungle(s);
            Mayflower.showBounds(true);
            buildWorld();
            return;
        }
        if (currentWorld == Enums.World.FROZEN) {
            setUpFrozen(s);
            Mayflower.showBounds(true);
            buildWorld();
            return;
        }
        if (currentWorld == Enums.World.SPACE) {
            setUpSpace(s);
            Mayflower.showBounds(true);
            buildWorld();
            return;
        }

        if (s == 1) {
            currentSection = SectionEnum.ONE;
            // empty section + random space ship piece
            setBackground(generic);
            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 2;
            uWorld = 0;
            dWorld = 0;

            addFloor();
        } else if (s == 2) {
            currentSection = SectionEnum.TWO;
            // mountain wall + parkour
            setBackground(generic2);
            leftAvail = true;
            rightAvail = false;
            upAvail = true;
            downAvail = false;
            lWorld = 1;
            rWorld = 0;
            uWorld = 3;
            dWorld = 0;

            addFloor();

        } else if (s == 3) {
            currentSection = SectionEnum.THREE;
            // remove ground pieces, add new ground piece, igloo, space ship piece
            // maybe npc, maybe snowball launcher
            setBackground(generic3);

            leftAvail = false;
            rightAvail = false;
            upAvail = false;
            downAvail = true;
            lWorld = 0;
            rWorld = 0;
            uWorld = 0;
            dWorld = 2;


        } else if (s == 4) {
            currentSection = SectionEnum.FOUR;
            // cave entrance
            setBackground(generic4);

            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 5;
            rWorld = 0;
            uWorld = 0;
            dWorld = 0;

            addFloor();
        } else if (s == 5) {
            currentSection = SectionEnum.FIVE;
            // spike floor, parkour, random space ship piece, placed piece, cave background
            setBackground(generic5);

            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 6;
            rWorld = 4;
            uWorld = 0;
            dWorld = 0;

            addFloor();
        } else if (s == 6) {
            currentSection = SectionEnum.SIX;
            setBackground(generic6);

            leftAvail = false;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            rWorld = 5;
            lWorld = 0;
            uWorld = 0;
            dWorld = 0;

            addFloor();
        } else if (s == 0) {
            currentSection = SectionEnum.ZERO;
            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 4;
            rWorld = 1;
            uWorld = 0;
            dWorld = 0;

            addFloor();
        }

        Mayflower.showBounds(true);
        buildWorld();
    }

    // used in movable animated actor
    public int getLeft() {
        return lWorld;
    }

    public int getRight() {
        return rWorld;
    }

    public int getUp() {
        return uWorld;
    }

    public int getDown() {
        return dWorld;
    }

    // used in movable animated actor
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

    // probably should be used for whenever we get to more memory things
    // i don't have health/harm so idk how to implement it yet
    public void updateAstronaut(Astronaut a) {
        astronaut = a;
    }

    public Astronaut getAstronaut() {
        return astronaut;
    }

    // helper classes are inside of MyWorld at the bottom

    public void act() {
        if (state == GameState.DIALOGUE) {
            if (clickDelay > 0) {
                clickDelay--; // ignore the click that left the title screen
            } else if (Mayflower.mouseClicked(box)) {
                nextLine();
            }
        }
    }

    public void startIntro(Astronaut a) {
        astronaut = a; // held back; added when the dialogue ends
        lines = new Dialogue[] { Dialogue.FIRST, Dialogue.CRASH }; // add more intro lines here
        lineIndex = 0;
        clickDelay = 15;
        box = new Textbox();
        addObject(box, 200, 388);
        showText(lines[0].getText(), TEXT_X, TEXT_Y);
        state = GameState.DIALOGUE;
    }

    private void nextLine() {
        lineIndex++;
        showText("", TEXT_X, TEXT_Y);
        if (lineIndex < lines.length) {
            showText(lines[lineIndex].getText(), TEXT_X, TEXT_Y);
        } else {
            removeObject(box);
            addObject(astronaut, 400, 300); // the astronaut only starts falling now
            state = GameState.PLAYING;
        }
    }

    // Setting values for climable, floor, wall depending on enum & section number

    // createTiles method
    public void createTiles() {
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                tiles[i][j] = " ";
            }
        }
    }
    // buildWorld method

    // addFloor method
    public void addFloor() {
        for (int r = 0; r < 8; r++) {
            tiles[5][r] = "ground";
        }
    }

    // addWall method
    public void addWall() {
        for (int r = 0; r < tiles.length; r++) {
            tiles[r][0] = "wall"; // Left wall
            tiles[r][tiles[0].length - 1] = "wall"; // Right wall
        }
    }

    // addClimable method (idk what to do here, depending on whether you want
    // multiple or one climable?)
    // go over this in class, guessed on the value here
    // you can personalize this in individual sections, but this is generic
    public void addClimable() {
        for (int r = 0; r < tiles.length; r++) {
            tiles[r][3] = "climbable";
        }
    }

    private void addHarmsPlayer(int section) {
        for (int row = 0; row < tiles.length; row++) {
            for (int col = 0; col < tiles[row].length; col++) {
                int rand = (int) (Math.random() * (tiles[row].length + 1));
                if (rand < 3 && !tiles[row][col].equals("ground")
                        && !tiles[row][col].equals("floor")
                        && !tiles[row][col].equals("wall")
                        && !tiles[row][col].equals("climbable")
                        && !tiles[row][col].equals("ssp")) {
                    tiles[row][col] = "harm";
                    return;
                }
            }
        }
    }

    public void buildWorld() {
        for (int row = 0; row < tiles.length; row++) {
            for (int col = 0; col < tiles[row].length; col++) {
                if (tiles[row][col].equals("ground")) {
                    addObject(new Floor(currentWorld, currentSection), col * 100, row * 100);
                }
                if (tiles[row][col].equals("wall")) {
                    addObject(new Wall(currentWorld, currentSection), col * 100, row * 100);
                }
                if (tiles[row][col].equals("climbable")) {
                    addObject(new Climable(currentWorld, currentSection), col * 100, row * 100);
                }
                if (tiles[row][col].equals("ssp")) {
                    addObject(new SpacePieces(), col * 100, row * 100);
                }
                if (tiles[row][col].equals("harm")) {
                    addObject(new HarmsPlayer(currentWorld, currentSection), col * 100, row * 100);
                }
            }
        }
        addObject(new HealthDisplay(), 10, 10);
    }
    private void setUpSpace(int s) {
        MayflowerImage bg = new MayflowerImage("imgs/img/BG/space.png");
        bg.scale(800, 600);
        setBackground(bg);

        if (s == 0) {
            currentSection = SectionEnum.ZERO;
            leftAvail = false;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 1;
            uWorld = 0;
            dWorld = 0;
            tiles[3][5] = "ssp";
            tiles[4][3] = "ssp";
            tiles[4][5] = "harm";
            addFloor();
            
        } else if (s == 1) {
            currentSection = SectionEnum.ONE;
            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 2;
            uWorld = 0;
            dWorld = 0;
            addFloor();

            tiles[4][2] = "ground";
            tiles[2][1] ="ground";

            tiles[2][1] = "ssp";
            tiles[3][4] = "ssp";
            tiles[4][6] = "ssp";  
            tiles[4][5] = "harm";          
            
        }
    }



    private void setUpFrozen(int s) {
        MayflowerImage bg = new MayflowerImage("imgs/img/BG/frozen.png");
        bg.scale(800, 600);
        setBackground(bg);

        if (s == 0) {
            currentSection = SectionEnum.ZERO;
            leftAvail = false;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 1;
            uWorld = 0;
            dWorld = 0;
            tiles[3][5] = "ssp";
            tiles[4][3] = "ssp";
            tiles[4][5] = "harm";
            addFloor();
            
        } else if (s == 1) {
            currentSection = SectionEnum.ONE;
            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 2;
            uWorld = 0;
            dWorld = 0;
            addFloor();

            tiles[4][2] = "ground";
            tiles[2][1] ="ground";

            tiles[2][1] = "ssp";
            tiles[3][4] = "ssp";
            tiles[4][6] = "ssp";  
            tiles[4][5] = "harm";          
            
        }
    }

    private void setUpJungle(int s) {
        MayflowerImage bg = new MayflowerImage("imgs/img/BG/jungle.png");
        bg.scale(800, 600);
        setBackground(bg);

        if (s == 0) {
            currentSection = SectionEnum.ZERO;
            leftAvail = false;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 1;
            uWorld = 0;
            dWorld = 0;
            tiles[3][5] = "ssp";
            tiles[3][3] = "ssp";
            tiles[4][5] = "harm";
            addFloor();
            
        } else if (s == 1) {
            currentSection = SectionEnum.ONE;
            leftAvail = true;
            rightAvail = true;
            upAvail = false;
            downAvail = false;
            lWorld = 0;
            rWorld = 2;
            uWorld = 0;
            dWorld = 0;
            addFloor();

            tiles[4][2] = "ground";
            tiles[3][4] = "ground";
            tiles[3][5] = "ground";
            tiles[2][7] = "ground";

            for (int r = 1; r < 5; r++) {
                tiles[r][5] = "climbable";

            }
            tiles[1][1] = "ssp";
            tiles[0][4] = "ssp";
            tiles[4][6] = "ssp";  
            tiles[4][5] = "harm";          
            
        }
    }
    public void changeWorld(Astronaut astronaut) {
        //if the score is greater than 5
        if (PlayerStats.score >= 5) {
            //set the next world
            if (currentWorld == Enums.World.JUNGLE) {
                currentWorld = Enums.World.FROZEN;
            }
            else if (currentWorld == Enums.World.FROZEN) {
                currentWorld = Enums.World.SPACE;
            }
            else {
                addObject(new WinScreen(), 0, 0);
                return;
            }
        }
        //create a new section so it runs setupjungle, frozen, etc
        //update astronaut location
        Section s = new Section(0);
        s.updateAstronaut(astronaut);
        s.addObject(astronaut, 300, 400);
        Mayflower.setWorld(s);
    
    }
    }

