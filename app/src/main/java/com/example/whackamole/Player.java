package com.example.whackamole;

public class Player {
    private String name;
    private int avatarColour;
    private int score;

    public Player(String name, int avatarColour, int score) {
        this.name = name;
        this.avatarColour = avatarColour;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getAvatarColour() {
        return avatarColour;
    }

    public int getScore() {
        return score;
    }
}
