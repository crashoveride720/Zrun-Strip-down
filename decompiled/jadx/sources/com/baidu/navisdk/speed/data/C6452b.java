package com.baidu.navisdk.speed.data;

/* JADX INFO: renamed from: com.baidu.navisdk.speed.data.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6452b {

    /* JADX INFO: renamed from: a */
    private int f29807a;

    /* JADX INFO: renamed from: b */
    private int f29808b;

    /* JADX INFO: renamed from: c */
    private int f29809c;

    /* JADX INFO: renamed from: d */
    private int f29810d;

    /* JADX INFO: renamed from: e */
    private int f29811e;

    /* JADX INFO: renamed from: a */
    public final void m31453a() {
        this.f29807a = 0;
        this.f29809c = 0;
        this.f29808b = 0;
        this.f29810d = 0;
        this.f29811e = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31456b() {
        return this.f29807a > 0 && this.f29808b > 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m31457c(int i10) {
        this.f29809c = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m31458d(int i10) {
        this.f29808b = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m31459e(int i10) {
        this.f29811e = i10;
    }

    public String toString() {
        return "CommonIntervalSpeedData(cameraLimitSpeed=" + this.f29807a + ", cameraTotalDist=" + this.f29808b + ", cameraRemainDist=" + this.f29809c + ", cameraAverageSpeed=" + this.f29810d + ", curSpeed=" + this.f29811e + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m31454a(int i10) {
        this.f29810d = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m31455b(int i10) {
        this.f29807a = i10;
    }
}
