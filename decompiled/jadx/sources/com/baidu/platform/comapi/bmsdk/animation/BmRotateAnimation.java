package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes3.dex */
public class BmRotateAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a */
    private float f36617a;

    /* JADX INFO: renamed from: b */
    private float f36618b;

    public BmRotateAnimation(float f10, float f11) {
        super(84, nativeCreate());
        this.f36617a = f10;
        this.f36618b = f11;
        nativeBuildAnimation(this.nativeInstance, f10, f11);
    }

    private static native boolean nativeBuildAnimation(long j10, float f10, float f11);

    private static native long nativeCreate();
}
