package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.oc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9298oc {

    /* JADX INFO: renamed from: a */
    public final C9634xc f53779a;

    /* JADX INFO: renamed from: b */
    public final C8778ad f53780b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9293o7 f53781c;

    /* JADX INFO: renamed from: d */
    public final C9330p7 f53782d;

    /* JADX INFO: renamed from: e */
    public final boolean f53783e;

    /* JADX INFO: renamed from: f */
    public final boolean f53784f;

    /* JADX INFO: renamed from: g */
    public int f53785g;

    /* JADX INFO: renamed from: h */
    public lv5 f53786h;

    public C9298oc(C9634xc c9634xc, C8778ad c8778ad, InterfaceC9293o7 interfaceC9293o7) {
        this.f53779a = c9634xc;
        this.f53780b = c8778ad;
        this.f53781c = interfaceC9293o7;
        this.f53783e = c9634xc.f59678b == 2;
        this.f53784f = Objects.equals(c9634xc.f59683g.f52281p, "application/x-itut-t35");
        this.f53782d = "audio/true-hd".equals(c9634xc.f59683g.f52281p) ? new C9330p7() : null;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean m53792a() {
        return this.f53783e;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean m53793b() {
        return this.f53784f;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lv5 m53794c() {
        return this.f53786h;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m53795d(lv5 lv5Var) {
        this.f53786h = lv5Var;
    }
}
