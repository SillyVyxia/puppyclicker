package net.vyxia.puppyclicker.tweens;

import net.minecraft.client.Minecraft;
import net.minecraft.world.clock.WorldClocks;

import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Level;

public class Tween {

    public boolean paused = true;
    public boolean finished = false;
    private float elapsed = 0;
    private float duration = 0;
    private Ease easeType = Ease.LINEAR;
    private float start = 0;
    private float end = 0;
    public float total = 0;
    public Consumer<Float> onUpdate = null;
    public Consumer<Float> onFinish = null;

    /**
     * Starts a tween object, restarts it if its already running or paused mid-tween.
     */
    public void start() {
        this.paused = false;
        this.elapsed = 0;
        this.total = 0;
        this.finished = false;
    }

    /**
     * Pauses a tween (alias for tween.paused = true)
     */
    public void pause() {
        this.paused = true;
    }

    /**
     * Resumes a tween (alias for tween.paused = false)
     */
    public void resume() {
        this.paused = false;
    }

    /**
     * Finishes a tween without calling its onFinish function (alias for tween.finished = true)
     */
    public void cancel() {
        this.finished = true;
    }

    /**
     * Creates a new tween object, it is suggested to NOT use this. Instead, use TweenManager.
     * @param startNum The starting number to tween
     * @param endNum The ending number to end the tween on
     * @param duration How long the tween takes in seconds
     * @param ease How the tween moves
     * @param onUpdate Function to run every time the number is updated
     */
    public Tween(float startNum, float endNum, float duration, Ease ease, Consumer<Float> onUpdate) {
        this.start = startNum;
        this.end = endNum;
        this.total = startNum;
        this.duration = duration;
        this.easeType = ease;
        this.onUpdate = onUpdate;
    }

    public void update(long trueDelta) {
        if (this.paused || this.finished) return;
        float delta = (float)trueDelta / 1000F;
        this.elapsed += delta;
        this.total = this.start + ((this.end-this.start) * easeType.result(this.elapsed/this.duration));
        this.onUpdate.accept(this.total);
        if (this.elapsed >= this.duration) {
            this.finished = true;
            this.total = this.end;
            if (this.onFinish != null) this.onFinish.accept(this.end);
        }
    }

    @Override
    public String toString() {
        return "Tween { Duration = "+this.duration+" | Paused = "+this.paused+" | Elapsed = "+this.elapsed+" | Start = "+this.start+" | End = "+this.end+" | Total = "+this.total+" | Finished = "+this.finished+" }";
    }
}
