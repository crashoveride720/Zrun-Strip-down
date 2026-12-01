package com.baidu.navisdk.p159ui.roadcondition;

import com.baidu.navisdk.module.pronavi.model.C5248d;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6715b {

    /* JADX INFO: renamed from: a */
    public C6714a f31721a;

    /* JADX INFO: renamed from: b */
    public C5248d f31722b;

    /* JADX INFO: renamed from: c */
    public int f31723c;

    /* JADX INFO: renamed from: d */
    public int f31724d;

    /* JADX INFO: renamed from: e */
    public int f31725e;

    /* JADX INFO: renamed from: f */
    public int f31726f;

    /* JADX INFO: renamed from: g */
    public boolean f31727g = false;

    /* JADX INFO: renamed from: a */
    public boolean m33765a() {
        C5248d c5248d = this.f31722b;
        return c5248d != null && c5248d.m24844c();
    }

    public String toString() {
        return "BNRoadConditionShowLabelModel{labelViewItem=" + this.f31721a + ", jamModel=" + this.f31722b + ", normalMarginBottom=" + this.f31723c + ", normalMarginRight=" + this.f31724d + ", bigMarginBottom=" + this.f31725e + ", bigMarginRight=" + this.f31726f + ", isBigLabel=" + this.f31727g + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m33764a(C5248d c5248d) {
        C5248d c5248d2 = new C5248d();
        this.f31722b = c5248d2;
        c5248d2.m24840a(c5248d);
    }
}
