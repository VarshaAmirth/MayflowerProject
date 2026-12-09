package MayflowerReferenced;

import mayflower.*;

public class MovableAnimatedActor extends AnimatedActor {
    private Animation walkRight;
    private Animation idle;
    private String currentAction;
    private Animation walkLeft;
    private Animation idleLeft;
    private String direction;
    private Animation fallingRight;
    private Animation fallingLeft;
    private Animation jumpRight;
    private Animation jumpLeft;
    private Animation jumpFallingRight;
    private Animation jumpFallingLeft;
    private boolean fallFromJump;

    private int jumpsUsed;
    private int maxJumps;
    private boolean jumpKeyWasDown;

    // Anika changes for frames down at ~140

    public MovableAnimatedActor() {
        direction = "right";
        fallFromJump = false;
        jumpsUsed = 0;
        maxJumps = 2;
        jumpKeyWasDown = false;

    }

    public void act() {
        super.act();
        // getting components of actor
        int x = getX();
        int y = getY();
        int w = getWidth();
        int h = getHeight();

        // if no input action is idle
        String newAction = null;
        if (currentAction == null) {
            newAction = "idle";
        }

        // keyboard input to movement
        if (Mayflower.isKeyDown(Keyboard.KEY_RIGHT)) {
            setLocation(x + 1, y);
            if (isBlocked()) {
                setLocation(x, y);
            }
            newAction = "walkRight";
            direction = "right";
        } else if (Mayflower.isKeyDown(Keyboard.KEY_LEFT)) {
            setLocation(x - 1, y);
            if (isBlocked()) {
                setLocation(x, y);
            }
            newAction = "walkLeft";
            direction = "left";
        } else {
            newAction = "idle";
            if (direction != null && direction.equals("left")) {
                newAction = "idleLeft";
            }

        }

        // check if the fall is a result from a jump
        boolean falling = isFalling();

        // climbing: hold C while touching a climbable tile
        boolean climbing = Mayflower.isKeyDown(Keyboard.KEY_UP) && isTouchingClimbable() && !isJumping();
        setClimbing(climbing);
        if (climbing) {
            int climbSpeed = 2;
            setLocation(getX(), getY() - climbSpeed);
            if (isBlocked()) {
                setLocation(getX(), getY() + climbSpeed);
            }
            falling = false;
            if (direction.equals("left")) {
                newAction = "walkLeft";
            } else {
                newAction = "walkRight";
            }
        }

        boolean onGround = !falling || getY() + h >= 600;

        if (onGround && !isJumping()) {
            jumpsUsed = 0;
            fallFromJump = false;
        } else if (falling && !isJumping() && jumpsUsed == 0) {
            jumpsUsed = 1;

        }

        boolean jumpKeyDown = Mayflower.isKeyDown(Keyboard.KEY_SPACE);
        if (jumpKeyDown && !jumpKeyWasDown && !isJumping() && jumpsUsed < maxJumps) {
            jump();
            jumpsUsed++;
        }
        jumpKeyWasDown = jumpKeyDown;

        if (isJumping()) {
            fallFromJump = true;
        } else if (!falling || getY() + h >= 600) {
            fallFromJump = false;
        }

        if (falling && !isJumping()) {
            if (fallFromJump) {
                if (direction.equals("left")) {
                    newAction = "jumpFallingLeft";
                } else {
                    newAction = "jumpFallingRight";
                }
            } else {
                if (direction.equals("left")) {
                    newAction = "fallingLeft";
                } else {
                    newAction = "fallingRight";
                }
            }
        }

        // actually codes the animaion + if on edge, stops from moving
        int xright = getX() + w;
        int ydown = getY() + h;

        SharedClasses.Section world = getWorld() instanceof SharedClasses.Section
                ? (SharedClasses.Section) getWorld()
                : null;
        int next = 0;

        // if it is at the left edge and a border
        if (xright >= 800 && !world.isRightAvailable()) {
            setLocation(x - 1, y);
        } else if (ydown >= 600) {
            setLocation(x, y - 1);
            if (Mayflower.isKeyDown(Keyboard.KEY_RIGHT)) {
                setLocation(x + 1, y - 1);
                if (isBlocked()) {
                    setLocation(x, y);
                }
                newAction = "walkRight";
                direction = "right";
            } else if (Mayflower.isKeyDown(Keyboard.KEY_LEFT)) {
                setLocation(x - 1, y - 1);
                if (isBlocked()) {
                    setLocation(x, y);
                }
                newAction = "walkLeft";
                direction = "left";
            } else {
                newAction = "idle";
                if (direction != null && direction.equals("left")) {
                    newAction = "idleLeft";
                }
            }
        } else if (x <= 0 && !world.isLeftAvailable()) {
            setLocation(x + 1, y);
        } else if (y < 0) {
            setLocation(x, y + 1);
        }
        // right edge but available
        else if (xright >= 800 && world.isRightAvailable()) {
            // gets the number for the panel next to it
            // makes a new section based off of that number
            // re adds the astronaut to that world
            // changes the world to the next one
            // sets location?? probably redundant

            next = world.getRight();
            SharedClasses.Section nextWorld = new SharedClasses.Section(next);
            nextWorld.addObject(this, 1, y);
            Mayflower.setWorld(nextWorld);
            setLocation(1, y);

        } else if (x <= 0 && world.isLeftAvailable()) {
            next = world.getLeft();
            SharedClasses.Section nextWorld = new SharedClasses.Section(next);
            nextWorld.addObject(this, 799 - w, y);
            Mayflower.setWorld(nextWorld);
            setLocation(799 - w, y);
        }
        if (y <= 0 && world.isUpAvailable()) {
            next = world.getUp();
            SharedClasses.Section nextWorld = new SharedClasses.Section(next);
            nextWorld.addObject(this, x, 599 - h);
            Mayflower.setWorld(nextWorld);
            setLocation(x, 599 - h);
        } else if (y + h >= 599 && world.isDownAvailable()) {
            next = world.getDown();
            SharedClasses.Section nextWorld = new SharedClasses.Section(next);
            nextWorld.addObject(this, x, 1);
            Mayflower.setWorld(nextWorld);
            setLocation(x, 1);
        }

        // change each animation
        if (isJumping()) {
            if (direction.equals("left")) {
                newAction = "jumpLeft";
            } else {
                newAction = "jumpRight";
            }
        }
        if (!newAction.equals(currentAction) && (newAction != null)) {
            if (newAction.equals("idle")) {
                setAnimation(idle);
            }
            if (newAction.equals("walkRight")) {
                setAnimation(walkRight);
            }
            if (newAction.equals("walkLeft")) {
                setAnimation(walkLeft);
            }
            if (newAction.equals("idleLeft")) {
                setAnimation(idleLeft);
            }
            if (newAction.equals("fallingRight")) {
                setAnimation(fallingRight);
            }
            if (newAction.equals("fallingLeft")) {
                setAnimation(fallingLeft);
            }
            if (newAction.equals("jumpRight")) {
                setAnimation(jumpRight);
            }
            if (newAction.equals("jumpLeft")) {
                setAnimation(jumpLeft);
            }
            if (newAction.equals("jumpFallingRight")) {
                setAnimation(jumpRight);
            }
            if (newAction.equals("jumpFallingLeft")) {
                setAnimation(jumpLeft);
            }
            currentAction = newAction;
        }
    }

    // set each animation
    public void setAnimation(Animation a) {
        super.setAnimation(a);
    }

    public void setWalkRightAnimation(Animation ani) {
        walkRight = ani;
    }

    public void setWalkLeftAnimation(Animation ani) {
        walkLeft = ani;
    }

    public void setIdleAnimation(Animation ani) {
        idle = ani;
    }

    public void setIdleLeftAnimation(Animation ani) {
        idleLeft = ani;
    }

    public void setFallingRightAnimation(Animation ani) {
        fallingRight = ani;
    }

    public void setFallingLeftAnimation(Animation ani) {
        fallingLeft = ani;
    }

    public void setJumpingRightAnimation(Animation ani) {
        jumpRight = ani;
    }

    public void setJumpingLeftAnimation(Animation ani) {
        jumpLeft = ani;
    }

    public void setJumpFallingRightAnimation(Animation ani) {
        jumpFallingRight = ani;
    }

    public void setJumpFallingLeftAnimation(Animation ani) {
        jumpFallingLeft = ani;
    }

}