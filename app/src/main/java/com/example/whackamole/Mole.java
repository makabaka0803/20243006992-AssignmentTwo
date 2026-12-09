package com.example.whackamole;

public class Mole {
    private boolean isUp;
    private int position;

    public Mole(int position) {
        this.position = position;
        this.isUp = false;
    }

    public boolean isUp() {
        return isUp;
    }

    public void setUp(boolean up) {
        isUp = up;
    }

    public int getPosition() {
        return position;
    }
}
