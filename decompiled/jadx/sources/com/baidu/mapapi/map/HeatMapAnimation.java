package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public class HeatMapAnimation {

    /* JADX INFO: renamed from: a */
    private int f18474a;

    /* JADX INFO: renamed from: b */
    private AnimationType f18475b;

    /* JADX INFO: renamed from: c */
    private boolean f18476c;

    public enum AnimationType {
        Linear,
        InQuad,
        OutQuad,
        InOutQuad,
        OutInQuad,
        InCubic,
        OutCubic,
        InOutCubic,
        OutInCubic,
        InQuart,
        OutQuart,
        InOutQuart,
        OutInQuart,
        InQuint,
        OutQuint,
        InOutQuint,
        OutInQuint,
        InSine,
        OutSine,
        InOutSine,
        OutInSine,
        InExpo,
        OutExpo,
        InOutExpo,
        OutInExpo,
        InCirc,
        OutCirc,
        InOutCirc,
        OutInCirc,
        InElastic,
        OutElastic,
        InOutElastic,
        OutInElastic,
        InBack,
        OutBack,
        InOutBack,
        OutInBack,
        InBounce,
        OutBounce,
        InOutBounce,
        OutInBounce,
        InCurve,
        OutCurve,
        SineCurve,
        CosineCurve
    }

    public HeatMapAnimation(boolean z10, int i10, AnimationType animationType) {
        this.f18474a = 100;
        this.f18475b = AnimationType.Linear;
        if (i10 >= 0) {
            this.f18474a = i10;
        }
        this.f18475b = animationType;
        this.f18476c = z10;
    }

    public int getAnimationType() {
        return this.f18475b.ordinal();
    }

    public int getDuration() {
        return this.f18474a;
    }

    public boolean getIsAnimation() {
        return this.f18476c;
    }

    public void setAnimation(boolean z10) {
        this.f18476c = z10;
    }

    public void setAnimationType(AnimationType animationType) {
        this.f18475b = animationType;
    }

    public void setDuration(int i10) {
        this.f18474a = i10;
    }
}
