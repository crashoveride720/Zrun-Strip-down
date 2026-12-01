package com.google.android.gms.internal.ads;

import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class h83 {

    /* JADX INFO: renamed from: a */
    public final long f49145a;

    /* JADX INFO: renamed from: c */
    public long f49147c;

    /* JADX INFO: renamed from: b */
    public final g83 f49146b = new g83();

    /* JADX INFO: renamed from: d */
    public int f49148d = 0;

    /* JADX INFO: renamed from: e */
    public int f49149e = 0;

    /* JADX INFO: renamed from: f */
    public int f49150f = 0;

    public h83() {
        long jMo89628b = C19070s.m92449o().mo89628b();
        this.f49145a = jMo89628b;
        this.f49147c = jMo89628b;
    }

    /* JADX INFO: renamed from: a */
    public final void m50231a() {
        this.f49147c = C19070s.m92449o().mo89628b();
        this.f49148d++;
    }

    /* JADX INFO: renamed from: b */
    public final void m50232b() {
        this.f49149e++;
        this.f49146b.f48226a = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m50233c() {
        this.f49150f++;
        this.f49146b.f48227b++;
    }

    /* JADX INFO: renamed from: d */
    public final long m50234d() {
        return this.f49145a;
    }

    /* JADX INFO: renamed from: e */
    public final long m50235e() {
        return this.f49147c;
    }

    /* JADX INFO: renamed from: f */
    public final int m50236f() {
        return this.f49148d;
    }

    /* JADX INFO: renamed from: g */
    public final g83 m50237g() {
        g83 g83Var = this.f49146b;
        g83 g83VarClone = g83Var.clone();
        g83Var.f48226a = false;
        g83Var.f48227b = 0;
        return g83VarClone;
    }

    /* JADX INFO: renamed from: h */
    public final String m50238h() {
        return "Created: " + this.f49145a + " Last accessed: " + this.f49147c + " Accesses: " + this.f49148d + "\nEntries retrieved: Valid: " + this.f49149e + " Stale: " + this.f49150f;
    }
}
