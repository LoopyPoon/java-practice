package com.iholin.patterns.adapter;

public class MediaAdapter implements MediaPlayer {
    private AdvancedVideoPlayer videoPlayer = new AdvancedVideoPlayer();

    @Override
    public void play(String filename) {
        if (filename.endsWith(".mp4")) {
            videoPlayer.playMp4(filename);
        } else if (filename.endsWith(".avi")) {
            videoPlayer.playAvi(filename);
        } else {
            System.out.println("Format is not supported");
        }
    }
}
