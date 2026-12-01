package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes3.dex */
public class BmAnimationSet extends BmAnimation {
    public BmAnimationSet() {
        super(86, nativeCreate());
    }

    private static native boolean nativeAddAnimation(long j10, long j11, int i10);

    private static native long nativeCreate();

    /* JADX INFO: renamed from: a */
    public boolean m40544a(BmAnimation bmAnimation, int i10) {
        if (bmAnimation == null) {
            return false;
        }
        return nativeAddAnimation(this.nativeInstance, bmAnimation.getNativeInstance(), i10);
    }
}
