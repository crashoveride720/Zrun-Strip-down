package com.google.android.gms.internal.ads;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class aa5 {

    /* JADX INFO: renamed from: a */
    public final ra5 f42652a;

    /* JADX INFO: renamed from: b */
    public final t85 f42653b;

    /* JADX INFO: renamed from: c */
    public volatile c85 f42654c;

    /* JADX INFO: renamed from: d */
    public volatile ra5 f42655d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f42656e;

    public aa5(ra5 ra5Var) {
        if (ra5Var == null) {
            C16412h0.m82600a("message cannot be null");
            throw null;
        }
        this.f42655d = ra5Var;
        this.f42652a = ra5Var.mo52208h();
        t85 t85Var = t85.f56896b;
        int i10 = o75.f53717a;
        this.f42653b = t85.f56897c;
        this.f42654c = null;
        this.f42656e = false;
    }

    /* JADX INFO: renamed from: a */
    public final ra5 m46138a() {
        try {
            return this.f42655d;
        } catch (ca5 unused) {
            t85.m56046a();
            return this.f42652a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m46139b() {
        return this.f42654c != null ? this.f42654c.mo46096o() : this.f42655d.mo52207g();
    }

    /* JADX INFO: renamed from: c */
    public final c85 m46140c() {
        if (this.f42654c != null) {
            return this.f42654c;
        }
        synchronized (this) {
            try {
                if (this.f42654c != null) {
                    return this.f42654c;
                }
                this.f42654c = this.f42655d.mo51686d();
                return this.f42654c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa5)) {
            return m46138a().equals(obj);
        }
        aa5 aa5Var = (aa5) obj;
        if (this.f42654c == null || aa5Var.f42654c == null || this.f42653b != aa5Var.f42653b || !this.f42654c.equals(aa5Var.f42654c)) {
            return m46138a().equals(aa5Var.m46138a());
        }
        return true;
    }

    public final int hashCode() {
        return m46138a().hashCode();
    }

    public final String toString() {
        return m46138a().toString();
    }
}
