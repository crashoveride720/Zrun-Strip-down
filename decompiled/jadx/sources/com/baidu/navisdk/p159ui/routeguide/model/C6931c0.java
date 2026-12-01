package com.baidu.navisdk.p159ui.routeguide.model;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.c0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6931c0 {

    /* JADX INFO: renamed from: a */
    public int f33568a;

    /* JADX INFO: renamed from: b */
    public int f33569b;

    /* JADX INFO: renamed from: c */
    public int f33570c;

    /* JADX INFO: renamed from: a */
    public boolean m36461a() {
        return this.f33568a > 0 && this.f33569b > 0;
    }

    /* JADX INFO: renamed from: b */
    public void m36462b() {
        this.f33569b = 0;
        this.f33568a = 0;
        this.f33570c = 0;
    }

    public String toString() {
        return "RGViaPointEtaModel{viaRemainDistance=" + this.f33568a + ", viaRemainTime=" + this.f33569b + ", viaTrafficLight=" + this.f33570c + '}';
    }
}
