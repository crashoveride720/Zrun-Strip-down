package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rr5 {

    /* JADX INFO: renamed from: a */
    public final int f55770a;

    /* JADX INFO: renamed from: b */
    public final int f55771b;

    /* JADX INFO: renamed from: c */
    public final int f55772c;

    /* JADX INFO: renamed from: d */
    public final boolean f55773d = false;

    /* JADX INFO: renamed from: e */
    public final int f55774e;

    /* JADX INFO: renamed from: f */
    public final ja1 f55775f;

    /* JADX INFO: renamed from: g */
    public final int f55776g;

    /* JADX INFO: renamed from: h */
    public final int f55777h;

    public /* synthetic */ rr5(qr5 qr5Var, byte[] bArr) {
        this.f55770a = qr5Var.m54817i();
        this.f55771b = qr5Var.m54818j();
        this.f55772c = qr5Var.m54819k();
        this.f55774e = qr5Var.m54820l();
        this.f55775f = qr5Var.m54821m();
        this.f55776g = qr5Var.m54822n();
        this.f55777h = qr5Var.m54823o();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rr5.class == obj.getClass()) {
            rr5 rr5Var = (rr5) obj;
            if (this.f55770a == rr5Var.f55770a && this.f55771b == rr5Var.f55771b && this.f55772c == rr5Var.f55772c && this.f55774e == rr5Var.f55774e && this.f55776g == rr5Var.f55776g && this.f55777h == rr5Var.f55777h && this.f55775f.equals(rr5Var.f55775f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f55770a);
        Integer numValueOf2 = Integer.valueOf(this.f55771b);
        Integer numValueOf3 = Integer.valueOf(this.f55772c);
        Boolean bool = Boolean.FALSE;
        return Objects.hash(numValueOf, numValueOf2, numValueOf3, bool, bool, Integer.valueOf(this.f55774e), this.f55775f, Integer.valueOf(this.f55776g), Integer.valueOf(this.f55777h), bool, bool);
    }
}
