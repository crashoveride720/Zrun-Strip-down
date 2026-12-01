package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes3.dex */
public class BmScaleAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a */
    private float f36619a;

    /* JADX INFO: renamed from: b */
    private float f36620b;

    /* JADX INFO: renamed from: c */
    private float f36621c;

    /* JADX INFO: renamed from: d */
    private float f36622d;

    public BmScaleAnimation(float f10, float f11, float f12, float f13) {
        super(81, nativeCreate());
        this.f36619a = f10;
        this.f36620b = f11;
        this.f36621c = f12;
        this.f36622d = f13;
        nativeBuildAnimation(this.nativeInstance, f10, f11, f12, f13);
    }

    private static native boolean nativeBuildAnimation(long j10, float f10, float f11, float f12, float f13);

    private static native long nativeCreate();

    public BmScaleAnimation(float f10, float f11) {
        super(81, nativeCreate());
        this.f36619a = f10;
        this.f36620b = f11;
        this.f36621c = f10;
        this.f36622d = f11;
        nativeBuildAnimation(this.nativeInstance, f10, f11, f10, f11);
    }
}
