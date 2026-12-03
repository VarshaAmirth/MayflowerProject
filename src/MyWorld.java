import mayflower.*;

public class MyWorld extends World {
    private Astronaut astronaut;
    private Block block;
    private Block block2;
    private Textbox box;

    private GameState state;
    private Dialogue[] lines;
    private int lineIndex;
    private boolean mouseWasDown;

    private static final int TEXT_X = 200;
    private static final int TEXT_Y = 510;

    public MyWorld() {
        setBackground("imgs/img/BG/BG.png");

        astronaut = new Astronaut();
        block = new Block();
        block2 = new Block();
        box = new Textbox();

        // addObject(astronaut, 400, 100);
        addObject(block, 400, 500);
        addObject(block2, 528, 372);
        addObject(box, 180, 450);

        lines = Dialogue.values();
        lineIndex = 0;
        mouseWasDown = false;

        state = GameState.DIALOGUE;
        drawText(lines[lineIndex].getText());

        Mayflower.showBounds(true);
    }

    public void act() {
        if (state == GameState.DIALOGUE) {
            boolean down = isMouseDown();
            if (down && !mouseWasDown) {
                nextLine();
            }
            mouseWasDown = down;
        }
    }

    private void nextLine() {
        lineIndex++;
        if (lineIndex < lines.length) {
            drawText(lines[lineIndex].getText());
        } else {
            endDialogue();
        }
    }

    private void endDialogue() {
        drawText("");
        removeObject(box);
        addObject(astronaut, 400, 100);
        state = GameState.PLAYING;
    }

    private boolean isMouseDown() {
        return Mayflower.mouseClicked(null);
    }

    private void drawText(String text) {
        setFont("SansSerif", 80);
        showText("", TEXT_X, TEXT_Y);
        showText(text, TEXT_X, TEXT_Y);
    }

    public GameState gameState() {
        return state;
    }

}