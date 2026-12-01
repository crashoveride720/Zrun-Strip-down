package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import p743y0.C20374l;

/* JADX INFO: loaded from: classes4.dex */
public final class qs1 {

    /* JADX INFO: renamed from: h */
    public static final qs1 f55137h = new qs1(new ps1());

    /* JADX INFO: renamed from: a */
    public final r80 f55138a;

    /* JADX INFO: renamed from: b */
    public final o80 f55139b;

    /* JADX INFO: renamed from: c */
    public final e90 f55140c;

    /* JADX INFO: renamed from: d */
    public final b90 f55141d;

    /* JADX INFO: renamed from: e */
    public final qd0 f55142e;

    /* JADX INFO: renamed from: f */
    public final C20374l f55143f;

    /* JADX INFO: renamed from: g */
    public final C20374l f55144g;

    public qs1(ps1 ps1Var) {
        this.f55138a = ps1Var.f54622a;
        this.f55139b = ps1Var.f54623b;
        this.f55140c = ps1Var.f54624c;
        this.f55143f = new C20374l(ps1Var.f54627f);
        this.f55144g = new C20374l(ps1Var.f54628g);
        this.f55141d = ps1Var.f54625d;
        this.f55142e = ps1Var.f54626e;
    }

    /* JADX INFO: renamed from: a */
    public final r80 m54825a() {
        return this.f55138a;
    }

    /* JADX INFO: renamed from: b */
    public final o80 m54826b() {
        return this.f55139b;
    }

    /* JADX INFO: renamed from: c */
    public final e90 m54827c() {
        return this.f55140c;
    }

    /* JADX INFO: renamed from: d */
    public final b90 m54828d() {
        return this.f55141d;
    }

    /* JADX INFO: renamed from: e */
    public final qd0 m54829e() {
        return this.f55142e;
    }

    /* JADX INFO: renamed from: f */
    public final x80 m54830f(String str) {
        if (str == null) {
            return null;
        }
        return (x80) this.f55143f.get(str);
    }

    /* JADX INFO: renamed from: g */
    public final u80 m54831g(String str) {
        return (u80) this.f55144g.get(str);
    }

    /* JADX INFO: renamed from: h */
    public final ArrayList m54832h() {
        ArrayList arrayList = new ArrayList();
        if (this.f55140c != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.f55138a != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.f55139b != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.f55143f.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.f55142e != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final ArrayList m54833i() {
        C20374l c20374l = this.f55143f;
        ArrayList arrayList = new ArrayList(c20374l.size());
        for (int i10 = 0; i10 < c20374l.size(); i10++) {
            arrayList.add((String) c20374l.m96046f(i10));
        }
        return arrayList;
    }

    public /* synthetic */ qs1(ps1 ps1Var, byte[] bArr) {
        this(ps1Var);
    }
}
