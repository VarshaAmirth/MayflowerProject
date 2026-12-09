package MayflowerReferenced;

import SharedClasses.Floor;
import mayflower.*;
import SharedClasses.Climable;

public class GravityActor extends Actor {
    private int jumpFramesLeft;
    private int jumpSpeed;
    private int jumpDuration;
    private boolean climbing;

    public GravityActor() {
        jumpFramesLeft = 0;
        jumpSpeed = 4;
        jumpDuration = 25;
    }

    public void act() {
        int startY = getY();
        int lift = 0;
        while (isBlocked() && lift < 10) {
            setLocation(getX(), getY() - 1);
            lift++;
        }

        if (isBlocked()) {
            setLocation(getX(), startY);
        }

        if (climbing) {
            // no grav while climbing
        } else if (isJumping()) {
            setLocation(getX(), getY() - jumpSpeed);
            if (isBlocked()) {
                setLocation(getX(), getY() + jumpSpeed);
                jumpFramesLeft = 0;
            } else {
                jumpFramesLeft--;
            }
        } else {
            setLocation(getX(), getY() + 1);
            if (isBlocked()) {
                setLocation(getX(), getY() - 1);
            }
        }
    }

    public boolean isTouchingClimbable() {
        return isTouching(Climable.class);
    }

    public void setClimbing(boolean c) {
        climbing = c;
    }

    public boolean isClimbing() {
        return climbing;
    }

    public boolean isBlocked() {
        return isTouching(Floor.class);
    }

    public void changeJumpSpeed(int newSpeed) {
        jumpSpeed = newSpeed;
    }

    public void changeJumpDuration(int newDuration) {
        jumpDuration = newDuration;
    }

    public void jump() {
        if (!isJumping()) {
            jumpFramesLeft = jumpDuration;
        }
    }

    public boolean isFalling() {
        boolean ret;
        // move the actor down and see if it touches a block
        setLocation(getX(), getY() + 1);
        ret = isTouching(Floor.class);
        setLocation(getX(), getY() - 1);
        return !ret;
    }

    public boolean isJumping() {
        return jumpFramesLeft > 0;
    }
}