package com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5647a {

    /* JADX INFO: renamed from: a */
    private final int f27322a;

    /* JADX INFO: renamed from: b */
    private int f27323b;

    /* JADX INFO: renamed from: c */
    private int f27324c;

    public C5647a(int i10, int i11, int i12) {
        this.f27322a = i10;
        this.f27323b = i11;
        this.f27324c = i12;
    }

    /* JADX INFO: renamed from: a */
    public final int m27531a() {
        return this.f27323b;
    }

    /* JADX INFO: renamed from: b */
    public final int m27533b() {
        return this.f27324c;
    }

    /* JADX INFO: renamed from: c */
    public final int m27534c() {
        return this.f27322a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5647a)) {
            return false;
        }
        C5647a c5647a = (C5647a) obj;
        return this.f27322a == c5647a.f27322a && this.f27323b == c5647a.f27323b && this.f27324c == c5647a.f27324c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f27322a) * 31) + Integer.hashCode(this.f27323b)) * 31) + Integer.hashCode(this.f27324c);
    }

    public String toString() {
        return "RGItemData(id=" + this.f27322a + ", iconRes=" + this.f27323b + ", iconTintColorId=" + this.f27324c + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m27532a(int i10) {
        this.f27323b = i10;
    }
}
