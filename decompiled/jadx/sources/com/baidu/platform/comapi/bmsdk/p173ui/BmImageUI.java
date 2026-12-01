package com.baidu.platform.comapi.bmsdk.p173ui;

import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.C7596a;

/* JADX INFO: loaded from: classes3.dex */
public class BmImageUI extends BmBaseUI {
    public BmImageUI() {
        super(34, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBmpResId(long j10, int i10);

    private static native boolean nativeSetColor(long j10, int i10);

    private static native boolean nativeSetDrawableResource(long j10, long j11);

    private static native boolean nativeSetMaskResource(long j10, long j11);

    /* JADX INFO: renamed from: b */
    public boolean m40594b(BmDrawableResource bmDrawableResource) {
        long j10 = this.nativeInstance;
        return bmDrawableResource != null ? nativeSetDrawableResource(j10, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(j10, 0L);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40595c(BmDrawableResource bmDrawableResource) {
        long j10 = this.nativeInstance;
        return bmDrawableResource != null ? nativeSetMaskResource(j10, bmDrawableResource.getNativeInstance()) : nativeSetMaskResource(j10, 0L);
    }

    /* JADX INFO: renamed from: j */
    public boolean m40596j(int i10) {
        return nativeSetColor(this.nativeInstance, C7596a.m40571a(i10));
    }
}
