package com.example.whackamole;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameLogic {
    private final List<Mole> moles;
    private int score;
    private final Random random;

    public GameLogic(int moleCount) {
        moles = new ArrayList<>();
        for (int i = 0; i < moleCount; i++) {
            moles.add(new Mole(i));
        }
        score = 0;
        random = new Random();
    }

    public void randomMoleUp() {
        for (Mole m : moles) {
            m.setUp(false);
        }
        int idx = random.nextInt(moles.size());
        moles.get(idx).setUp(true);
    }

    public boolean whackMole(int position) {
        Mole target = moles.get(position);
        if (target.isUp()) {
            score += 1;
            target.setUp(false);
            return true;
        }
        return false;
    }

    public int getScore() {
        return score;
    }

    public List<Mole> getMoles() {
        return moles;
    }
}
