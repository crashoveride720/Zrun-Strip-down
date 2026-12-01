package com.baidu.navisdk.speed.data;

/* JADX INFO: renamed from: com.baidu.navisdk.speed.data.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6453c {

    /* JADX INFO: renamed from: a */
    private int f29812a;

    /* JADX INFO: renamed from: c */
    private int f29814c;

    /* JADX INFO: renamed from: d */
    private boolean f29815d;

    /* JADX INFO: renamed from: b */
    private int f29813b = -1;

    /* JADX INFO: renamed from: e */
    private boolean f29816e = true;

    /* JADX INFO: renamed from: a */
    public final void m31460a() {
        this.f29812a = 0;
        this.f29813b = -1;
        this.f29814c = 0;
        this.f29815d = false;
        this.f29816e = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m31464b(int i10) {
        this.f29812a = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m31465c() {
        return this.f29812a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31466d() {
        return this.f29816e;
    }

    public String toString() {
        return "CruiseSpeedData(curSpeed=" + this.f29812a + ", curLimitSpeed=" + this.f29813b + ", curVdrSpeed=" + this.f29814c + ", isTunnelVdrMode=" + this.f29815d + ", isShowSpeedByEngine=" + this.f29816e + ')';
    }

    /* JADX INFO: renamed from: b */
    public final int m31463b() {
        return this.f29813b;
    }

    /* JADX INFO: renamed from: a */
    public final void m31462a(boolean z10) {
        this.f29816e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m31461a(int i10) {
        this.f29813b = i10;
    }
}
