package com.baidu.navisdk.model.datastruct;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4903i {

    /* JADX INFO: renamed from: a */
    private final String f23340a;

    /* JADX INFO: renamed from: b */
    private final int f23341b;

    /* JADX INFO: renamed from: c */
    private final int f23342c;

    /* JADX INFO: renamed from: d */
    private final int f23343d;

    /* JADX INFO: renamed from: e */
    private final int f23344e;

    /* JADX INFO: renamed from: f */
    private final int f23345f;

    /* JADX INFO: renamed from: g */
    private boolean f23346g;

    public AbstractC4903i(String str, int i10, int i11, int i12, int i13, int i14) {
        this.f23340a = str;
        this.f23341b = i10;
        this.f23342c = i11;
        this.f23343d = i12;
        this.f23344e = i13;
        this.f23345f = i14;
    }

    /* JADX INFO: renamed from: a */
    public int mo22360a() {
        return this.f23344e;
    }

    /* JADX INFO: renamed from: b */
    public int mo22362b() {
        return this.f23345f;
    }

    /* JADX INFO: renamed from: c */
    public int mo22363c() {
        return this.f23341b;
    }

    /* JADX INFO: renamed from: d */
    public int mo22364d() {
        return this.f23342c;
    }

    /* JADX INFO: renamed from: e */
    public int mo22365e() {
        return this.f23343d;
    }

    /* JADX INFO: renamed from: f */
    public String m22366f() {
        return this.f23340a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m22367g() {
        return this.f23346g;
    }

    public String toString() {
        return "ChargeWrapper(uid=" + m22366f() + ", groupIndex=" + mo22363c() + ", itemType=" + mo22364d() + ", positionType=" + mo22365e() + ", backgroundType=" + mo22360a() + ", distance=" + mo22362b() + ", isSelected=" + this.f23346g + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m22361a(boolean z10) {
        this.f23346g = z10;
    }
}
