package Multiplayer;

public class Player {
    private String getN;

    public Player(String name) {
        this.getN = name;
    }

    public Player() {
    }

    public String getName() {
        return getN;
    }

    public void setName(String name) {
        this.getN = name;
    }
}
