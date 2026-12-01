package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* JADX INFO: loaded from: classes3.dex */
public class BmSurfaceStyle extends BmObject {

    /* JADX INFO: renamed from: a */
    private int f36648a;

    /* JADX INFO: renamed from: b */
    private int f36649b;

    /* JADX INFO: renamed from: c */
    private BmBitmapResource f36650c;

    public BmSurfaceStyle() {
        super(53, nativeCreate());
        this.f36648a = 0;
        this.f36649b = 0;
        this.f36650c = null;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j10, long j11);

    private static native boolean nativeSetBmpResId(long j10, int i10);

    private static native boolean nativeSetColor(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40557a(BmBitmapResource bmBitmapResource) {
        this.f36650c = bmBitmapResource;
        this.f36648a = 0;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40556a(int i10) {
        this.f36649b = i10;
        return nativeSetColor(this.nativeInstance, C7596a.m40571a(i10));
    }
}
