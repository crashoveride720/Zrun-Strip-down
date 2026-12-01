package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmDrawItem extends BmObject {

    /* JADX INFO: renamed from: a */
    protected int f36571a;

    /* JADX INFO: renamed from: b */
    protected float f36572b;

    /* JADX INFO: renamed from: c */
    protected String f36573c;

    /* JADX INFO: renamed from: d */
    int f36574d;

    /* JADX INFO: renamed from: e */
    private int f36575e;

    /* JADX INFO: renamed from: f */
    private int f36576f;

    /* JADX INFO: renamed from: g */
    long f36577g;

    /* JADX INFO: renamed from: h */
    protected BmAnimation f36578h;

    private BmDrawItem() {
        super(2, 0L);
        this.f36571a = 1;
        this.f36572b = 1.0f;
        this.f36573c = "";
        this.f36575e = 4;
        this.f36576f = 22;
        this.f36577g = -1L;
        this.f36578h = null;
    }

    private static native boolean nativeSetAnimation(long j10, long j11);

    private static native boolean nativeSetClickable(long j10, boolean z10);

    private static native boolean nativeSetHoleClickable(long j10, boolean z10);

    private static native boolean nativeSetOpacity(long j10, float f10);

    private static native boolean nativeSetShowLevel(long j10, int i10, int i11);

    private static native boolean nativeSetVisibility(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40446a(BmAnimation bmAnimation) {
        this.f36578h = bmAnimation;
        return nativeSetAnimation(this.nativeInstance, bmAnimation == null ? 0L : bmAnimation.getNativeInstance());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40449b(int i10) {
        return nativeSetShowLevel(this.nativeInstance, i10, this.f36576f);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40451c(int i10) {
        this.f36571a = i10;
        return nativeSetVisibility(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: d */
    public void m40452d(int i10) {
        this.f36574d = i10;
    }

    /* JADX INFO: renamed from: b */
    public int m40448b() {
        return this.f36574d;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40450b(boolean z10) {
        return nativeSetHoleClickable(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m40442a(long j10) {
        this.f36577g = j10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40445a(int i10, int i11) {
        this.f36575e = i10;
        this.f36576f = i11;
        return nativeSetShowLevel(this.nativeInstance, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40444a(int i10) {
        return nativeSetShowLevel(this.nativeInstance, this.f36575e, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40443a(float f10) {
        this.f36572b = f10;
        return nativeSetOpacity(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40447a(boolean z10) {
        return nativeSetClickable(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public long m40441a() {
        return this.f36577g;
    }

    public BmDrawItem(int i10, long j10) {
        super(i10, j10);
        this.f36571a = 1;
        this.f36572b = 1.0f;
        this.f36573c = "";
        this.f36575e = 4;
        this.f36576f = 22;
        this.f36577g = -1L;
        this.f36578h = null;
    }
}
