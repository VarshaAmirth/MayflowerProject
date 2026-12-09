package Enums;

/**
 * Each constant is one page of dialogue: a text box image that belongs to a
 * world.
 * Pages play in the order they are declared. To add a page, add a constant.
 */
public enum Dialogue {
    FROZEN_1(World.FROZEN, "imgs/TextBoxes/TextBoxesFrozen/Frozen1.png"),
    FROZEN_2(World.FROZEN, "imgs/TextBoxes/TextBoxesFrozen/Frozen2.png"),

    JUNGLE_1(World.JUNGLE, "imgs/TextBoxes/TextBoxesJungle/Jungle1.png"),
    JUNGLE_2(World.JUNGLE, "imgs/TextBoxes/TextBoxesJungle/Jungle2.png"),
    JUNGLE_3(World.JUNGLE, "imgs/TextBoxes/TextBoxesJungle/Jungle3.png"),
    JUNGLE_4(World.JUNGLE, "imgs/TextBoxes/TextBoxesJungle/Jungle4.png"),

    SPACE_1(World.SPACE, "imgs/TextBoxes/TextBoxesSpace/Space1.png"),
    SPACE_2(World.SPACE, "imgs/TextBoxes/TextBoxesSpace/Space2.png");

    private final World world;
    private final String imagePath;

    Dialogue(World world, String imagePath) {
        this.world = world;
        this.imagePath = imagePath;
    }

    public World getWorld() {
        return world;
    }

    public String getImagePath() {
        return imagePath;
    }

    /** All the pages for one world, in order. */
    public static Dialogue[] forWorld(World w) {
        int count = 0;
        for (Dialogue d : values()) {
            if (d.world == w) {
                count++;
            }
        }
        Dialogue[] pages = new Dialogue[count];
        int i = 0;
        for (Dialogue d : values()) {
            if (d.world == w) {
                pages[i] = d;
                i++;
            }
        }
        return pages;
    }
}
