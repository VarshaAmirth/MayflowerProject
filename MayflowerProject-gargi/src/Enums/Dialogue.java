package Enums;

public enum Dialogue {
    FIRST("You crashed in the jungle planet!"),
    CRASH("You died");

    private final String text;

    Dialogue(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

}