package com.baidu.nplatform.comapi.basestruct;

import java.io.Serializable;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.basestruct.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7505c implements Serializable {

    /* JADX INFO: renamed from: a */
    private double f36084a;

    /* JADX INFO: renamed from: b */
    private double f36085b;

    public C7505c(C7505c c7505c) {
        if (c7505c != null) {
            this.f36084a = c7505c.m39793a();
            this.f36085b = c7505c.m39798b();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m39797a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7505c.class == obj.getClass()) {
            C7505c c7505c = (C7505c) obj;
            if (Math.abs(this.f36084a - c7505c.m39793a()) < 3.0d && Math.abs(this.f36085b - c7505c.m39798b()) < 3.0d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m39800b(int i10) {
        this.f36085b = i10;
    }

    /* JADX INFO: renamed from: c */
    public int m39801c() {
        return (int) this.f36084a;
    }

    /* JADX INFO: renamed from: d */
    public int m39802d() {
        return (int) this.f36085b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m39803e() {
        double d10 = this.f36084a;
        return (d10 == 0.0d && this.f36085b == 0.0d) || d10 == -2.147483648E9d || this.f36085b == -2.147483648E9d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7505c.class != obj.getClass()) {
            return false;
        }
        C7505c c7505c = (C7505c) obj;
        return this.f36084a == c7505c.f36084a && this.f36085b == c7505c.f36085b;
    }

    public int hashCode() {
        return ((m39801c() + 31) * 31) + m39802d();
    }

    public String toString() {
        return "Point [x=" + this.f36084a + ", y=" + this.f36085b + "]";
    }

    /* JADX INFO: renamed from: b */
    public double m39798b() {
        return this.f36085b;
    }

    /* JADX INFO: renamed from: b */
    public void m39799b(double d10) {
        this.f36085b = d10;
    }

    public C7505c(double d10, double d11) {
        this.f36084a = d10;
        this.f36085b = d11;
    }

    public C7505c() {
    }

    /* JADX INFO: renamed from: a */
    public double m39793a() {
        return this.f36084a;
    }

    /* JADX INFO: renamed from: a */
    public void m39794a(double d10) {
        this.f36084a = d10;
    }

    /* JADX INFO: renamed from: a */
    public void m39795a(double d10, double d11) {
        m39794a(d10);
        m39799b(d11);
    }

    /* JADX INFO: renamed from: a */
    public void m39796a(int i10) {
        this.f36084a = i10;
    }
}
