package net.vyxia.puppyclicker.tweens;

import net.minecraft.world.Stopwatch;
import net.vyxia.puppyclicker.PuppyclickerMod;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class TweenManager {
    private static ArrayList<Tween> activeTweens = new ArrayList<Tween>();
    private static boolean watch = false;
    private static long startTime = 0L;

    /**
     * Creates a new tween.
     * @param startNum The starting number to tween
     * @param endNum The ending number to end the tween on
     * @param duration How long the tween takes in seconds
     * @param ease How the tween moves
     * @param onUpdate Function to run every time the number is updated
     * @return Tween
     */
    public static Tween create(float startNum, float endNum, float duration, Ease ease, Consumer<Float> onUpdate) {
        Tween twn = new Tween(startNum, endNum, duration, ease, onUpdate);
        activeTweens.add(twn);
        return twn;
    }

    public static void update() {
        long curTime = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
        if (!watch) {
            watch = true;
            startTime = curTime;
        }
        ArrayList<Tween> queuedDeletion = new ArrayList<Tween>();
        if (!activeTweens.isEmpty()) {
            for (Tween activeTween : activeTweens) {
                if (activeTween.finished) {
                    queuedDeletion.add(activeTween);
                    //PuppyclickerMod.LOGGER.info(activeTween.toString());
                } else {
                    activeTween.update(curTime - startTime);
                }
            }
        }
        //PuppyclickerMod.LOGGER.info(activeTweens.size());
        for (Tween tween : queuedDeletion) {
            activeTweens.remove(tween);
        }
        queuedDeletion.clear();
        startTime = curTime;
    }
}
