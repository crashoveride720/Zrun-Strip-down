package com.google.android.gms.internal.ads;

import android.text.Layout;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ff */
/* JADX INFO: loaded from: classes4.dex */
public final class C8966ff {

    /* JADX INFO: renamed from: a */
    public String f47513a;

    /* JADX INFO: renamed from: b */
    public int f47514b;

    /* JADX INFO: renamed from: c */
    public boolean f47515c;

    /* JADX INFO: renamed from: d */
    public int f47516d;

    /* JADX INFO: renamed from: e */
    public boolean f47517e;

    /* JADX INFO: renamed from: k */
    public float f47523k;

    /* JADX INFO: renamed from: l */
    public String f47524l;

    /* JADX INFO: renamed from: o */
    public Layout.Alignment f47527o;

    /* JADX INFO: renamed from: p */
    public Layout.Alignment f47528p;

    /* JADX INFO: renamed from: r */
    public C9673ye f47530r;

    /* JADX INFO: renamed from: t */
    public String f47532t;

    /* JADX INFO: renamed from: u */
    public String f47533u;

    /* JADX INFO: renamed from: v */
    public String f47534v;

    /* JADX INFO: renamed from: f */
    public int f47518f = -1;

    /* JADX INFO: renamed from: g */
    public int f47519g = -1;

    /* JADX INFO: renamed from: h */
    public int f47520h = -1;

    /* JADX INFO: renamed from: i */
    public int f47521i = -1;

    /* JADX INFO: renamed from: j */
    public int f47522j = -1;

    /* JADX INFO: renamed from: m */
    public int f47525m = -1;

    /* JADX INFO: renamed from: n */
    public int f47526n = -1;

    /* JADX INFO: renamed from: q */
    public int f47529q = -1;

    /* JADX INFO: renamed from: s */
    public float f47531s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: A */
    public final C8966ff m49209A(int i10) {
        this.f47514b = i10;
        this.f47515c = true;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m49210B() {
        return this.f47515c;
    }

    /* JADX INFO: renamed from: C */
    public final int m49211C() {
        if (this.f47517e) {
            return this.f47516d;
        }
        C18248r0.m88772a("Background color has not been defined.");
        return 0;
    }

    /* JADX INFO: renamed from: D */
    public final C8966ff m49212D(int i10) {
        this.f47516d = i10;
        this.f47517e = true;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m49213E() {
        return this.f47517e;
    }

    /* JADX INFO: renamed from: F */
    public final C8966ff m49214F(float f10) {
        this.f47531s = f10;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final float m49215G() {
        return this.f47531s;
    }

    /* JADX INFO: renamed from: H */
    public final C8966ff m49216H(C8966ff c8966ff) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c8966ff != null) {
            if (!this.f47515c && c8966ff.f47515c) {
                m49209A(c8966ff.f47514b);
            }
            if (this.f47520h == -1) {
                this.f47520h = c8966ff.f47520h;
            }
            if (this.f47521i == -1) {
                this.f47521i = c8966ff.f47521i;
            }
            if (this.f47513a == null && (str = c8966ff.f47513a) != null) {
                this.f47513a = str;
            }
            if (this.f47518f == -1) {
                this.f47518f = c8966ff.f47518f;
            }
            if (this.f47519g == -1) {
                this.f47519g = c8966ff.f47519g;
            }
            if (this.f47526n == -1) {
                this.f47526n = c8966ff.f47526n;
            }
            if (this.f47527o == null && (alignment2 = c8966ff.f47527o) != null) {
                this.f47527o = alignment2;
            }
            if (this.f47528p == null && (alignment = c8966ff.f47528p) != null) {
                this.f47528p = alignment;
            }
            if (this.f47529q == -1) {
                this.f47529q = c8966ff.f47529q;
            }
            if (this.f47522j == -1) {
                this.f47522j = c8966ff.f47522j;
                this.f47523k = c8966ff.f47523k;
            }
            if (this.f47530r == null) {
                this.f47530r = c8966ff.f47530r;
            }
            if (this.f47531s == Float.MAX_VALUE) {
                this.f47531s = c8966ff.f47531s;
            }
            if (this.f47532t == null) {
                this.f47532t = c8966ff.f47532t;
            }
            if (this.f47533u == null) {
                this.f47533u = c8966ff.f47533u;
            }
            if (this.f47534v == null) {
                this.f47534v = c8966ff.f47534v;
            }
            if (!this.f47517e && c8966ff.f47517e) {
                m49212D(c8966ff.f47516d);
            }
            if (this.f47525m == -1 && (i10 = c8966ff.f47525m) != -1) {
                this.f47525m = i10;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final C8966ff m49217I(String str) {
        this.f47524l = str;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public final String m49218J() {
        return this.f47524l;
    }

    /* JADX INFO: renamed from: K */
    public final C8966ff m49219K(int i10) {
        this.f47525m = i10;
        return this;
    }

    /* JADX INFO: renamed from: L */
    public final int m49220L() {
        return this.f47525m;
    }

    /* JADX INFO: renamed from: M */
    public final C8966ff m49221M(int i10) {
        this.f47526n = i10;
        return this;
    }

    /* JADX INFO: renamed from: N */
    public final int m49222N() {
        return this.f47526n;
    }

    /* JADX INFO: renamed from: O */
    public final Layout.Alignment m49223O() {
        return this.f47527o;
    }

    /* JADX INFO: renamed from: P */
    public final C8966ff m49224P(Layout.Alignment alignment) {
        this.f47527o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final Layout.Alignment m49225a() {
        return this.f47528p;
    }

    /* JADX INFO: renamed from: b */
    public final C8966ff m49226b(Layout.Alignment alignment) {
        this.f47528p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m49227c() {
        return this.f47529q == 1;
    }

    /* JADX INFO: renamed from: d */
    public final C8966ff m49228d(boolean z10) {
        this.f47529q = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C9673ye m49229e() {
        return this.f47530r;
    }

    /* JADX INFO: renamed from: f */
    public final C8966ff m49230f(C9673ye c9673ye) {
        this.f47530r = c9673ye;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8966ff m49231g(float f10) {
        this.f47523k = f10;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final C8966ff m49232h(int i10) {
        this.f47522j = i10;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final int m49233i() {
        return this.f47522j;
    }

    /* JADX INFO: renamed from: j */
    public final float m49234j() {
        return this.f47523k;
    }

    /* JADX INFO: renamed from: k */
    public final C8966ff m49235k(String str) {
        this.f47532t = str;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final String m49236l() {
        return this.f47532t;
    }

    /* JADX INFO: renamed from: m */
    public final C8966ff m49237m(String str) {
        this.f47533u = str;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final String m49238n() {
        return this.f47533u;
    }

    /* JADX INFO: renamed from: o */
    public final C8966ff m49239o(String str) {
        this.f47534v = str;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final String m49240p() {
        return this.f47534v;
    }

    /* JADX INFO: renamed from: q */
    public final int m49241q() {
        int i10 = this.f47520h;
        if (i10 == -1 && this.f47521i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f47521i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m49242r() {
        return this.f47518f == 1;
    }

    /* JADX INFO: renamed from: s */
    public final C8966ff m49243s(boolean z10) {
        this.f47518f = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m49244t() {
        return this.f47519g == 1;
    }

    /* JADX INFO: renamed from: u */
    public final C8966ff m49245u(boolean z10) {
        this.f47519g = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final C8966ff m49246v(boolean z10) {
        this.f47520h = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public final C8966ff m49247w(boolean z10) {
        this.f47521i = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final String m49248x() {
        return this.f47513a;
    }

    /* JADX INFO: renamed from: y */
    public final C8966ff m49249y(String str) {
        this.f47513a = str;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public final int m49250z() {
        if (this.f47515c) {
            return this.f47514b;
        }
        C18248r0.m88772a("Font color has not been defined.");
        return 0;
    }
}
