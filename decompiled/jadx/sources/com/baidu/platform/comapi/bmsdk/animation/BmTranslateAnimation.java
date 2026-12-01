package com.baidu.platform.comapi.bmsdk.animation;

import com.baidu.platform.comapi.bmsdk.C7591b;

/* JADX INFO: loaded from: classes3.dex */
public class BmTranslateAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a */
    private double f36623a;

    /* JADX INFO: renamed from: b */
    private double f36624b;

    /* JADX INFO: renamed from: c */
    private double f36625c;

    /* JADX INFO: renamed from: d */
    private double f36626d;

    public BmTranslateAnimation(C7591b c7591b, C7591b c7591b2) {
        super(82, nativeCreate());
        double d10 = c7591b.f36627a;
        this.f36623a = d10;
        double d11 = c7591b2.f36627a;
        this.f36624b = d11;
        double d12 = c7591b.f36628b;
        this.f36625c = d12;
        double d13 = c7591b2.f36628b;
        this.f36626d = d13;
        nativeBuildAnimation(this.nativeInstance, d10, d11, d12, d13);
    }

    private static native boolean nativeBuildAnimation(long j10, double d10, double d11, double d12, double d13);

    private static native long nativeCreate();
}
