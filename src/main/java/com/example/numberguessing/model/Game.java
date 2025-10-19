package com.example.numberguessing.model;

import java.util.Random;

public class Game {
    private int answer;
    private int maxAnswer;
    private int maxCount;
    private int currentTry;
    private boolean finished;

    public Game(int maxAnswer, int maxCount) {
        this.maxAnswer = maxAnswer;
        this.maxCount = maxCount;
        this.answer = new Random().nextInt(maxAnswer) + 1;
        this.currentTry = 0;
        this.finished = false;
    }

    public String guess(int num) {
        currentTry++;
        if (num == answer) {
            finished = true;
            return "あたり！ 正解は " + answer + " です！";
        }
        if (currentTry >= maxCount) {
            finished = true;
            return "残念！ 正解は " + answer + " でした";
        }
        return num < answer ? "はずれ！ それより大きいよ" : "はずれ！ それより小さいよ";
    }

    public boolean isFinished() {
        return finished;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public int getCurrentTry() {
        return currentTry;
    }

    public int getMaxAnswer() {
        return maxAnswer;
    }
}
