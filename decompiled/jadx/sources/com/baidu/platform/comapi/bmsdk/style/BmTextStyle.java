package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* JADX INFO: loaded from: classes3.dex */
public class BmTextStyle extends BmObject implements Cloneable {

    /* JADX INFO: renamed from: a */
    private int f36651a;

    /* JADX INFO: renamed from: b */
    private int f36652b;

    /* JADX INFO: renamed from: c */
    private int f36653c;

    /* JADX INFO: renamed from: d */
    private int f36654d;

    /* JADX INFO: renamed from: e */
    private int f36655e;

    public BmTextStyle() {
        super(54, nativeCreate());
        this.f36651a = -13421773;
        this.f36652b = 22;
        this.f36653c = 0;
        this.f36654d = 0;
        this.f36655e = 0;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBorderColor(long j10, int i10);

    private static native boolean nativeSetBorderWidth(long j10, int i10);

    private static native boolean nativeSetFontOption(long j10, int i10);

    private static native boolean nativeSetTextColor(long j10, int i10);

    private static native boolean nativeSetTextSize(long j10, int i10);

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BmTextStyle clone() {
        BmTextStyle bmTextStyle = new BmTextStyle();
        bmTextStyle.m40562d(this.f36651a);
        bmTextStyle.m40563e(this.f36652b);
        bmTextStyle.m40559a(this.f36653c);
        bmTextStyle.m40560b(this.f36654d);
        bmTextStyle.m40561c(this.f36655e);
        return bmTextStyle;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40560b(int i10) {
        this.f36654d = i10;
        return nativeSetBorderWidth(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40561c(int i10) {
        this.f36655e = i10;
        return nativeSetFontOption(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40562d(int i10) {
        this.f36651a = i10;
        return nativeSetTextColor(this.nativeInstance, C7596a.m40571a(i10));
    }

    /* JADX INFO: renamed from: e */
    public boolean m40563e(int i10) {
        this.f36652b = i10;
        return nativeSetTextSize(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40559a(int i10) {
        this.f36653c = i10;
        return nativeSetBorderColor(this.nativeInstance, C7596a.m40571a(i10));
    }
}
