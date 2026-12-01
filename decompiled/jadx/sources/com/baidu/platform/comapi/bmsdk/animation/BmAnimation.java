package com.baidu.platform.comapi.bmsdk.animation;

import com.baidu.mapapi.animation.Animation;
import com.baidu.platform.comapi.bmsdk.BmObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmAnimation extends BmObject {
    private static final int ABSOLUTE = 0;
    private static final int END = 2;
    public static final int FILL_AFTER = 2;
    public static final int FILL_BEFORE = 0;
    public static final int FILL_FIRST = 1;
    public static final int INFINITE = -1;
    private static final int RELATIVE_TO_SELF = 1;
    private static final int REPEAT = 3;
    public static final int RESTART = 1;
    public static final int REVERSE = 2;
    private static final int START = 1;
    private static final int START_ON_FIRST_FRAME = -1;
    private static Object sync = new Object();
    private static List<WeakReference<BmAnimation>> wkListenerAnimations = new ArrayList();
    public Animation.AnimationListener animationListener;
    long mDuration;
    private String mExtParam;
    int mFillMode;
    private AbstractC7590a mInterpolator;
    private InterfaceC7588a mListener;
    int mRepeatCount;
    long mRepeatDelay;
    int mRepeatMode;
    long mStartDelay;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.animation.BmAnimation$a */
    public interface InterfaceC7588a {
        /* JADX INFO: renamed from: a */
        void mo16502a(BmAnimation bmAnimation);

        /* JADX INFO: renamed from: b */
        void mo16503b(BmAnimation bmAnimation);

        /* JADX INFO: renamed from: c */
        void mo16504c(BmAnimation bmAnimation);
    }

    private BmAnimation() {
        super(80, 0L);
        this.mFillMode = 0;
        this.mRepeatCount = 0;
        this.mRepeatMode = 1;
        this.mExtParam = "";
    }

    private static void addAnimation(BmAnimation bmAnimation) {
        if (bmAnimation == null) {
            return;
        }
        synchronized (sync) {
            try {
                for (int size = wkListenerAnimations.size() - 1; size >= 0; size--) {
                    BmAnimation bmAnimation2 = wkListenerAnimations.get(size).get();
                    if (bmAnimation2 == null || bmAnimation2 != bmAnimation) {
                    }
                }
                wkListenerAnimations.add(new WeakReference<>(bmAnimation));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean dispatchAnimationListener(long j10, int i10) {
        InterfaceC7588a interfaceC7588a;
        synchronized (sync) {
            try {
                for (int size = wkListenerAnimations.size() - 1; size >= 0; size--) {
                    BmAnimation bmAnimation = wkListenerAnimations.get(size).get();
                    if (bmAnimation == null) {
                        wkListenerAnimations.remove(size);
                    } else if (bmAnimation.nativeInstance == j10 && (interfaceC7588a = bmAnimation.mListener) != null) {
                        if (i10 == 1) {
                            interfaceC7588a.mo16502a(bmAnimation);
                        } else if (i10 == 2) {
                            interfaceC7588a.mo16503b(bmAnimation);
                        } else if (i10 == 3) {
                            interfaceC7588a.mo16504c(bmAnimation);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    private static native boolean nativeCancel(long j10);

    private static native boolean nativePause(long j10);

    private static native boolean nativeReset(long j10);

    private static native boolean nativeResume(long j10);

    private static native boolean nativeSetDuration(long j10, long j11);

    private static native boolean nativeSetFillMode(long j10, int i10);

    private static native boolean nativeSetInterpolator(long j10, long j11);

    private static native boolean nativeSetListener(long j10, boolean z10);

    private static native boolean nativeSetRepeatCount(long j10, int i10);

    private static native boolean nativeSetRepeatDelay(long j10, long j11);

    private static native boolean nativeSetRepeatMode(long j10, int i10);

    private static native boolean nativeSetStartDelay(long j10, long j11);

    private static native boolean nativeSetStartTime(long j10, long j11);

    private static void removeAnimation(BmAnimation bmAnimation) {
    }

    public boolean cancel() {
        return nativeCancel(this.nativeInstance);
    }

    public String getExtParam() {
        return this.mExtParam;
    }

    public boolean pause() {
        return nativePause(this.nativeInstance);
    }

    public boolean reset() {
        return nativeReset(this.nativeInstance);
    }

    public boolean resume() {
        return nativeResume(this.nativeInstance);
    }

    public boolean setAnimationListener(InterfaceC7588a interfaceC7588a) {
        this.mListener = interfaceC7588a;
        if (interfaceC7588a != null) {
            addAnimation(this);
        } else {
            removeAnimation(this);
        }
        return nativeSetListener(this.nativeInstance, interfaceC7588a != null);
    }

    public boolean setDuration(long j10) {
        if (j10 >= 0) {
            this.mDuration = j10;
            return nativeSetDuration(this.nativeInstance, j10);
        }
        C16412h0.m82600a("Animation duration cannot be negative");
        return false;
    }

    public void setExtParam(String str) {
        this.mExtParam = str;
    }

    public boolean setFillMode(int i10) {
        this.mFillMode = i10;
        return nativeSetFillMode(this.nativeInstance, i10);
    }

    public boolean setInterpolator(AbstractC7590a abstractC7590a) {
        this.mInterpolator = abstractC7590a;
        return nativeSetInterpolator(this.nativeInstance, abstractC7590a == null ? 0L : abstractC7590a.getNativeInstance());
    }

    public boolean setRepeatCount(int i10) {
        if (i10 < 0) {
            i10 = -1;
        }
        this.mRepeatCount = i10;
        return nativeSetRepeatCount(this.nativeInstance, i10);
    }

    public boolean setRepeatDelay(long j10) {
        this.mRepeatDelay = j10;
        return nativeSetRepeatDelay(this.nativeInstance, j10);
    }

    public boolean setRepeatMode(int i10) {
        this.mRepeatMode = i10;
        return nativeSetRepeatMode(this.nativeInstance, i10);
    }

    public boolean setStartDelay(long j10) {
        this.mStartDelay = j10;
        return nativeSetStartDelay(this.nativeInstance, j10);
    }

    public boolean setStartTime(long j10) {
        return nativeSetStartTime(this.nativeInstance, j10);
    }

    public boolean start() {
        return setStartTime(-1L);
    }

    public BmAnimation(int i10, long j10) {
        super(i10, j10);
        this.mFillMode = 0;
        this.mRepeatCount = 0;
        this.mRepeatMode = 1;
        this.mExtParam = "";
    }

    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.animationListener = animationListener;
    }
}
