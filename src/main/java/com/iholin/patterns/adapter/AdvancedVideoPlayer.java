package com.iholin.patterns.adapter;

public class AdvancedVideoPlayer {
    public void playMp4(String filename) {
        System.out.println("MP4: " + filename);
    }

    public void playAvi(String filename) {
        System.out.println("AVI: " + filename);
    }
}
