package com.iholin.patterns.adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        MediaPlayer player = new MediaAdapter();
        player.play("movie.mp4");
        player.play("clip.avi");
    }
}
