package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {
    private static Leaderboard instance;
    private final List<Player> topPlayers;
    private static final int MAX_SIZE = 5;

    private Leaderboard() {
        topPlayers = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (instance == null) {
            instance = new Leaderboard();
        }
        return instance;
    }

    public void addPlayer(Player player) {
        topPlayers.add(player);
        Collections.sort(topPlayers, Comparator.comparingInt(Player::getScore).reversed());
        if (topPlayers.size() > MAX_SIZE) {
            topPlayers.remove(topPlayers.size() - 1);
        }
    }

    public List<Player> getTopPlayers() {
        return new ArrayList<>(topPlayers);
    }
}
