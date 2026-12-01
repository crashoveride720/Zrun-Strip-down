package com.baidu.navisdk.module.pronavi.model;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5247c {

    /* JADX INFO: renamed from: a */
    public C5248d f25589a;

    /* JADX INFO: renamed from: b */
    public int f25590b;

    /* JADX INFO: renamed from: c */
    public String f25591c;

    /* JADX INFO: renamed from: d */
    public String f25592d;

    public C5247c(C5248d c5248d) {
        C5248d c5248d2 = new C5248d();
        this.f25589a = c5248d2;
        c5248d2.m24840a(c5248d);
    }

    /* JADX INFO: renamed from: a */
    public boolean m24838a() {
        return this.f25590b >= 0;
    }

    public String toString() {
        return "BNRoadConditionAvoidJamModel{jamModel=" + this.f25589a + ", auxRouteIdx=" + this.f25590b + ", panelTitle='" + this.f25591c + "', panelSubContent='" + this.f25592d + "'}";
    }
}
