package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes3.dex */
public class BmAlphaAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a */
    private float f36615a;

    /* JADX INFO: renamed from: b */
    private float f36616b;

    public BmAlphaAnimation(float f10, float f11) {
        super(83, nativeCreate());
        this.f36615a = f10;
        this.f36616b = f11;
        nativeBuildAnimation(this.nativeInstance, f10, f11);
    }

    private static native boolean nativeBuildAnimation(long j10, float f10, float f11);

    private static native long nativeCreate();
}
