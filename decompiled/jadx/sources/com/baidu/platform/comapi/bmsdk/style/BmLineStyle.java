package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* JADX INFO: loaded from: classes3.dex */
public class BmLineStyle extends BmObject {

    /* JADX INFO: renamed from: a */
    private int f36639a;

    /* JADX INFO: renamed from: b */
    private int f36640b;

    /* JADX INFO: renamed from: c */
    private int f36641c;

    /* JADX INFO: renamed from: d */
    private BmBitmapResource f36642d;

    /* JADX INFO: renamed from: e */
    private int f36643e;

    /* JADX INFO: renamed from: f */
    private int f36644f;

    /* JADX INFO: renamed from: g */
    private int f36645g;

    /* JADX INFO: renamed from: h */
    private int f36646h;

    /* JADX INFO: renamed from: i */
    private int f36647i;

    public BmLineStyle() {
        super(51, nativeCreate());
        this.f36639a = 0;
        this.f36640b = 0;
        this.f36641c = 0;
        this.f36642d = null;
        this.f36643e = 0;
        this.f36644f = 0;
        this.f36645g = 0;
        this.f36646h = 0;
        this.f36647i = 0;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j10, long j11);

    private static native boolean nativeSetBmpResId(long j10, int i10);

    private static native boolean nativeSetColor(long j10, int i10);

    private static native boolean nativeSetLineResId(long j10, int i10);

    private static native boolean nativeSetLineType(long j10, int i10);

    private static native boolean nativeSetStrokeColor(long j10, int i10);

    private static native boolean nativeSetStrokeWidth(long j10, int i10);

    private static native boolean nativeSetTextureOption(long j10, int i10);

    private static native boolean nativeSetWidth(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40552a(BmBitmapResource bmBitmapResource) {
        this.f36642d = bmBitmapResource;
        this.f36640b = 0;
        this.f36639a = 0;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40553b(int i10) {
        this.f36647i = i10;
        return nativeSetLineType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40554c(int i10) {
        this.f36646h = i10;
        return nativeSetTextureOption(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40555d(int i10) {
        int i11 = i10 / 2;
        this.f36643e = i11;
        return nativeSetWidth(this.nativeInstance, i11);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40551a(int i10) {
        this.f36641c = i10;
        return nativeSetColor(this.nativeInstance, C7596a.m40571a(i10));
    }
}
