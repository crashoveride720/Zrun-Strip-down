package com.baidu.navisdk.pronavi.data;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5455k {

    /* JADX INFO: renamed from: a */
    private int f26585a;

    /* JADX INFO: renamed from: d */
    private int f26588d;

    /* JADX INFO: renamed from: e */
    private boolean f26589e;

    /* JADX INFO: renamed from: b */
    private int f26586b = -1;

    /* JADX INFO: renamed from: c */
    private int f26587c = -1;

    /* JADX INFO: renamed from: f */
    private boolean f26590f = true;

    /* JADX INFO: renamed from: a */
    public final void m26365a() {
        this.f26585a = 0;
        this.f26586b = -1;
        this.f26588d = 0;
        this.f26589e = false;
        this.f26590f = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m26369b(int i10) {
        this.f26585a = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m26371c() {
        return this.f26585a;
    }

    /* JADX INFO: renamed from: d */
    public final int m26373d() {
        return this.f26587c;
    }

    /* JADX INFO: renamed from: e */
    public final int m26375e() {
        return this.f26588d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26376f() {
        return this.f26590f;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26377g() {
        return this.f26589e;
    }

    public String toString() {
        return "RGSpeedData(curSpeed=" + this.f26585a + ", curLimitSpeed=" + this.f26586b + ", curVdrSpeed=" + this.f26588d + ", isTunnelVdrMode=" + this.f26589e + ", isShowSpeedByEngine=" + this.f26590f + "， curSuperLimitSpeed=" + this.f26587c + ')';
    }

    /* JADX INFO: renamed from: b */
    public final int m26368b() {
        return this.f26586b;
    }

    /* JADX INFO: renamed from: c */
    public final void m26372c(int i10) {
        this.f26587c = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m26374d(int i10) {
        this.f26588d = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26370b(boolean z10) {
        this.f26589e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m26367a(boolean z10) {
        this.f26590f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m26366a(int i10) {
        this.f26586b = i10;
    }
}
