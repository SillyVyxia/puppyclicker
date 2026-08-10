package net.vyxia.puppyclicker.tweens;

import java.util.function.Function;

public enum Ease {
    LINEAR((t) -> t),

    QUAD_IN((t) -> t*t),
    QUAD_OUT(net.minecraft.util.Ease::outQuad),
    QUAD_INOUT(net.minecraft.util.Ease::inOutQuad),

    CUBIC_IN(net.minecraft.util.Ease::inCubic),
    CUBIC_OUT(net.minecraft.util.Ease::outCubic),
    CUBIC_INOUT(net.minecraft.util.Ease::inOutCubic),

    QUART_IN(net.minecraft.util.Ease::inQuart),
    QUART_OUT(net.minecraft.util.Ease::outQuart),
    QUART_INOUT(net.minecraft.util.Ease::inOutQuart),

    QUINT_IN(net.minecraft.util.Ease::inQuint),
    QUINT_OUT(net.minecraft.util.Ease::outQuint),
    QUINT_INOUT(net.minecraft.util.Ease::inOutQuint),

    SINE_IN(net.minecraft.util.Ease::inSine),
    SINE_OUT(net.minecraft.util.Ease::outSine),
    SINE_INOUT(net.minecraft.util.Ease::inOutSine),

    EXPO_IN(net.minecraft.util.Ease::inExpo),
    EXPO_OUT(net.minecraft.util.Ease::outExpo),
    EXPO_INOUT(net.minecraft.util.Ease::inOutExpo),

    CIRC_IN(net.minecraft.util.Ease::inCirc),
    CIRC_OUT(net.minecraft.util.Ease::outCirc),
    CIRC_INOUT(net.minecraft.util.Ease::inOutCirc),

    BACK_IN(net.minecraft.util.Ease::inBack),
    BACK_OUT(net.minecraft.util.Ease::outBack),
    BACK_INOUT(net.minecraft.util.Ease::inOutBack),

    ELASTIC_IN(net.minecraft.util.Ease::inElastic),
    ELASTIC_OUT(net.minecraft.util.Ease::outElastic),
    ELASTIC_INOUT(net.minecraft.util.Ease::inOutElastic),

    BOUNCE_IN(net.minecraft.util.Ease::inBounce),
    BOUNCE_OUT(net.minecraft.util.Ease::outBounce),
    BOUNCE_INOUT(net.minecraft.util.Ease::inOutBounce);

    final private Function<Float, Float> formula;

    Ease(Function<Float, Float> formula) {
        this.formula = formula;
    }

    /**
     * Gets the result of `t` using the given ease.
     * @param t The number (ranging from 0 to 1)
     * @return Result
     */
    public float result(float t) {
        return this.formula.apply(t);
    }
}
