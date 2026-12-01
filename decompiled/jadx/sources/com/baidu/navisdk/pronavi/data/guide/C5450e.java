package com.baidu.navisdk.pronavi.data.guide;

import com.baidu.navisdk.module.pronavi.C5232a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5450e {

    /* JADX INFO: renamed from: a */
    private boolean f26567a;

    /* JADX INFO: renamed from: b */
    private boolean f26568b;

    /* JADX INFO: renamed from: c */
    private boolean f26569c;

    /* JADX INFO: renamed from: d */
    private boolean f26570d;

    /* JADX INFO: renamed from: e */
    private boolean f26571e;

    /* JADX INFO: renamed from: a */
    public final boolean m26334a() {
        return this.f26571e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26336b() {
        if (C5232a.f25532j == 2) {
            return false;
        }
        return this.f26567a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26338c() {
        return this.f26570d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26340d() {
        return this.f26568b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26342e() {
        return this.f26569c;
    }

    /* JADX INFO: renamed from: f */
    public final void m26343f() {
        this.f26567a = false;
        this.f26568b = false;
        this.f26569c = false;
        this.f26570d = false;
        this.f26571e = false;
    }

    public String toString() {
        return "RGRouteStateData(isCarLogoFree=" + m26336b() + ", isPreYawing=" + this.f26568b + ", isYawing=" + this.f26569c + ", isFakeYawing=" + this.f26570d + ", isCalcRouteFail=" + this.f26571e + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m26333a(boolean z10) {
        this.f26571e = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m26337c(boolean z10) {
        this.f26570d = z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m26339d(boolean z10) {
        this.f26568b = z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m26341e(boolean z10) {
        this.f26569c = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26335b(boolean z10) {
        this.f26567a = z10;
    }
}
