package SharedClasses;

import mayflower.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Astronaut extends MayflowerReferenced.MovableAnimatedActor {
    private MayflowerReferenced.Animation walk;
    private MayflowerReferenced.Animation idle;
    private MayflowerReferenced.Animation leftwalk;
    private MayflowerReferenced.Animation idleL;
    private MayflowerReferenced.Animation fallingR;
    private MayflowerReferenced.Animation fallingL;
    private MayflowerReferenced.Animation jumpingR;
    private MayflowerReferenced.Animation jumpingL;
    private MayflowerReferenced.Animation jumpFallingR;
    private MayflowerReferenced.Animation jumpFallingL;

    public Astronaut() {

        String[] walkR = new String[6];
        for (int i = 0; i < 6; i++) {
            walkR[i] = "imgs/AstronautFrames/AWalk/AWalk" + (i) + ".png";
        }
        walk = new MayflowerReferenced.Animation(10, walkR);
        walk.scale(100, 87);
        walk.setBounds(0, 8, 88, 76);
        setWalkRightAnimation(walk);

        String[] left = new String[6];
        for (int i = 0; i < 6; i++) {
            left[i] = "imgs/AstronautFrames/AWalk/AWalk" + (i) + ".png";
        }
        leftwalk = new MayflowerReferenced.Animation(50, left);
        leftwalk.scale(100, 87);
        leftwalk.mirrorHorizontally();
        leftwalk.setBounds(12, 8, 88, 76);
        setWalkLeftAnimation(leftwalk);

        String[] ide = new String[4];
        for (int i = 0; i < 4; i++) {
            ide[i] = "imgs/AstronautFrames/AIdle/AIdle" + (i) + ".png";
        }
        idle = new MayflowerReferenced.Animation(50, ide);
        idle.scale(100, 87);
        idle.setBounds(0, 8, 88, 76);
        setIdleAnimation(idle);

        String[] ideL = new String[4];
        for (int i = 0; i < 4; i++) {
            ideL[i] = "imgs/AstronautFrames/AIdle/AIdle" + (i) + ".png";
        }
        idleL = new MayflowerReferenced.Animation(50, ideL);
        idleL.scale(100, 87);
        idleL.mirrorHorizontally();
        idleL.setBounds(12, 8, 88, 76);
        setIdleLeftAnimation(idleL);

        String[] fallR = new String[6];
        for (int i = 0; i < 6; i++) {
            fallR[i] = "imgs/AstronautFrames/AFall/AFall" + (i) + ".png";
        }
        fallingR = new MayflowerReferenced.Animation(50, fallR);
        fallingR.scale(100, 87);
        fallingR.setBounds(0, 8, 88, 76);
        setFallingRightAnimation(fallingR);

        String[] fallL = new String[6];
        for (int i = 0; i < 6; i++) {
            fallL[i] = "imgs/AstronautFrames/AFall/AFall" + (i) + ".png";
        }
        fallingL = new MayflowerReferenced.Animation(50, fallL);
        fallingL.scale(100, 87);
        fallingL.mirrorHorizontally();
        fallingL.setBounds(12, 8, 88, 76);
        setFallingLeftAnimation(fallingL);

        String[] jumpR = new String[6];
        for (int i = 0; i < 6; i++) {
            jumpR[i] = "imgs/AstronautFrames/AJump/AJump" + (i) + ".png";

        }
        jumpingR = new MayflowerReferenced.Animation(50, jumpR);
        jumpingR.scale(100, 87);
        jumpingR.setBounds(0, 8, 88, 76);
        setJumpingRightAnimation(jumpingR);

        String[] jumpL = new String[6];
        for (int i = 0; i < 6; i++) {
            jumpL[i] = "imgs/AstronautFrames/AJump/AJump" + (i) + ".png";

        }
        jumpingL = new MayflowerReferenced.Animation(50, jumpL);
        jumpingL.scale(100, 87);
        jumpingL.mirrorHorizontally();
        jumpingL.setBounds(12, 8, 88, 76);
        setJumpingLeftAnimation(jumpingL);
        setImage(idle.getNextFrame());

    }

    public void act() {
        super.act();
    }
}
