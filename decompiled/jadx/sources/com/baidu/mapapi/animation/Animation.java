package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapsdkplatform.comapi.animation.BDAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Animation {

    /* JADX INFO: renamed from: a */
    RepeatMode f17941a;

    /* JADX INFO: renamed from: b */
    int f17942b;
    public BDAnimation bdAnimation;
    public BmAnimation bmAnimation;

    /* JADX INFO: renamed from: c */
    long f17943c;

    public interface AnimationListener {
        void onAnimationCancel();

        void onAnimationEnd();

        void onAnimationRepeat();

        void onAnimationStart();
    }

    public enum RepeatMode {
        RESTART,
        REVERSE
    }

    public abstract void cancel();

    public long getDuration() {
        return this.f17943c;
    }

    public int getRepeatCount() {
        return this.f17942b;
    }

    public RepeatMode getRepeatMode() {
        return this.f17941a;
    }

    public abstract void setAnimationListener(AnimationListener animationListener);

    public abstract void setDuration(long j10);

    public abstract void setInterpolator(Interpolator interpolator);
}
