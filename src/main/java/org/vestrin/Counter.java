package org.vestrin;

import javafx.application.Platform;
import javafx.scene.control.Label;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
    private final AtomicInteger atomicInteger = new AtomicInteger(0);
    private boolean isRunning;
    private Thread counterThread;

    public Counter(){
    }

    public void startTimer(Label timerLabel) {
        atomicInteger.set(0);
        isRunning = true;
        counterThread = new Thread(() -> {
            try {
                while (isRunning) {
                    int currentSec = atomicInteger.incrementAndGet();
                    Thread.sleep(1000);

                    Platform.runLater(() -> timerLabel.setText(formatTime(currentSec)));
                }
            } catch (InterruptedException e) {
                System.out.println("Timer tråd avbruten.");
            }
        });
        counterThread.setDaemon(true);
        counterThread.start();
    }

    private String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public void stop(){
        isRunning = false;
        if (counterThread != null){
            counterThread.interrupt();
        }
    }

    public boolean getIsRunning(){
        return isRunning;
    }
}
