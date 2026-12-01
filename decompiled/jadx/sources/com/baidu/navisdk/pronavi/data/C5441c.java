package com.baidu.navisdk.pronavi.data;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5441c {

    /* JADX INFO: renamed from: a */
    private int f26507a;

    /* JADX INFO: renamed from: b */
    private int f26508b;

    /* JADX INFO: renamed from: c */
    private int f26509c;

    /* JADX INFO: renamed from: d */
    private int f26510d;

    /* JADX INFO: renamed from: e */
    private int f26511e;

    /* JADX INFO: renamed from: a */
    public final void m26247a() {
        this.f26507a = 0;
        this.f26509c = 0;
        this.f26508b = 0;
        this.f26510d = 0;
        this.f26511e = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m26250b(int i10) {
        this.f26507a = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m26251c() {
        return this.f26507a;
    }

    /* JADX INFO: renamed from: d */
    public final void m26254d(int i10) {
        this.f26508b = i10;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26256e() {
        return this.f26507a > 0 && this.f26508b > 0;
    }

    public String toString() {
        return "RGIntervalSpeedData(cameraLimitSpeed=" + this.f26507a + ", cameraTotalDist=" + this.f26508b + ", cameraRemainDist=" + this.f26509c + ", cameraAverageSpeed=" + this.f26510d + ", curSpeed=" + this.f26511e + ')';
    }

    /* JADX INFO: renamed from: b */
    public final int m26249b() {
        return this.f26510d;
    }

    /* JADX INFO: renamed from: c */
    public final void m26252c(int i10) {
        this.f26509c = i10;
    }

    /* JADX INFO: renamed from: d */
    public final int m26253d() {
        return this.f26509c;
    }

    /* JADX INFO: renamed from: a */
    public final void m26248a(int i10) {
        this.f26510d = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m26255e(int i10) {
        this.f26511e = i10;
    }
}
