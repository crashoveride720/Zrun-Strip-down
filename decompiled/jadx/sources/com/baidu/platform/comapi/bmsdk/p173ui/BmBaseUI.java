package com.baidu.platform.comapi.bmsdk.p173ui;

import com.baidu.mapapi.map.bmsdk.p080ui.BaseUI;
import com.baidu.platform.comapi.bmsdk.BmObject;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.C7596a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmBaseUI extends BmObject {

    /* JADX INFO: renamed from: a */
    private int f36667a;

    /* JADX INFO: renamed from: b */
    private String f36668b;

    /* JADX INFO: renamed from: c */
    private String f36669c;

    /* JADX INFO: renamed from: d */
    private boolean f36670d;

    /* JADX INFO: renamed from: e */
    private boolean f36671e;

    /* JADX INFO: renamed from: f */
    private BaseUI f36672f;

    private BmBaseUI() {
        super(31, 0L);
        this.f36667a = 1;
        this.f36668b = "";
        this.f36669c = "";
        this.f36670d = false;
        this.f36671e = false;
    }

    private static native boolean nativeSetAlignParent(long j10, int i10);

    private static native boolean nativeSetBackground(long j10, long j11);

    private static native boolean nativeSetBackgroundColor(long j10, int i10);

    private static native boolean nativeSetBackgroundResId(long j10, int i10);

    private static native boolean nativeSetBkColorOfLeft(long j10, int i10);

    private static native boolean nativeSetBkColorOfRight(long j10, int i10);

    private static native boolean nativeSetClickable(long j10, boolean z10);

    private static native boolean nativeSetGravity(long j10, int i10);

    private static native boolean nativeSetHeight(long j10, int i10);

    private static native boolean nativeSetLayoutWeight(long j10, int i10);

    private static native boolean nativeSetMargin(long j10, int i10, int i11, int i12, int i13);

    private static native boolean nativeSetPadding(long j10, int i10, int i11, int i12, int i13);

    private static native boolean nativeSetVisibility(long j10, int i10);

    private static native boolean nativeSetWidth(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40581a(BmDrawableResource bmDrawableResource) {
        this.f36670d = bmDrawableResource != null;
        long j10 = this.nativeInstance;
        return bmDrawableResource != null ? nativeSetBackground(j10, bmDrawableResource.getNativeInstance()) : nativeSetBackground(j10, 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40583b(int i10) {
        this.f36671e = i10 != 0;
        return nativeSetBackgroundColor(this.nativeInstance, C7596a.m40571a(i10));
    }

    /* JADX INFO: renamed from: c */
    public boolean m40585c(int i10) {
        this.f36671e = i10 != 0;
        return nativeSetBkColorOfLeft(this.nativeInstance, C7596a.m40571a(i10));
    }

    /* JADX INFO: renamed from: d */
    public boolean m40586d(int i10) {
        this.f36671e = i10 != 0;
        return nativeSetBkColorOfRight(this.nativeInstance, C7596a.m40571a(i10));
    }

    /* JADX INFO: renamed from: e */
    public boolean m40587e(int i10) {
        return nativeSetGravity(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40588f(int i10) {
        return nativeSetHeight(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40589g(int i10) {
        return nativeSetLayoutWeight(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: h */
    public boolean m40590h(int i10) {
        this.f36667a = i10;
        return nativeSetVisibility(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: i */
    public boolean m40591i(int i10) {
        return nativeSetWidth(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40584b(int i10, int i11, int i12, int i13) {
        return nativeSetPadding(this.nativeInstance, i10, i11, i12, i13);
    }

    public BmBaseUI(int i10, long j10) {
        super(i10, j10);
        this.f36667a = 1;
        this.f36668b = "";
        this.f36669c = "";
        this.f36670d = false;
        this.f36671e = false;
    }

    /* JADX INFO: renamed from: a */
    public BaseUI m40575a() {
        return this.f36672f;
    }

    /* JADX INFO: renamed from: a */
    public BmBaseUI mo40576a(long j10) {
        if (this.nativeInstance == j10) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m40577a(BaseUI baseUI) {
        this.f36672f = baseUI;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40579a(int i10) {
        return nativeSetAlignParent(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40580a(int i10, int i11, int i12, int i13) {
        return nativeSetMargin(this.nativeInstance, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40582a(boolean z10) {
        return nativeSetClickable(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m40578a(String str) {
        this.f36668b = str;
    }
}
