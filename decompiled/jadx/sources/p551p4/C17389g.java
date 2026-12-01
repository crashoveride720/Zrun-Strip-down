package p551p4;

import android.text.Layout;
import p614rp.C18248r0;

/* JADX INFO: renamed from: p4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C17389g {

    /* JADX INFO: renamed from: a */
    public String f88832a;

    /* JADX INFO: renamed from: b */
    public int f88833b;

    /* JADX INFO: renamed from: c */
    public boolean f88834c;

    /* JADX INFO: renamed from: d */
    public int f88835d;

    /* JADX INFO: renamed from: e */
    public boolean f88836e;

    /* JADX INFO: renamed from: k */
    public float f88842k;

    /* JADX INFO: renamed from: l */
    public String f88843l;

    /* JADX INFO: renamed from: o */
    public Layout.Alignment f88846o;

    /* JADX INFO: renamed from: p */
    public Layout.Alignment f88847p;

    /* JADX INFO: renamed from: r */
    public C17384b f88849r;

    /* JADX INFO: renamed from: t */
    public String f88851t;

    /* JADX INFO: renamed from: u */
    public String f88852u;

    /* JADX INFO: renamed from: f */
    public int f88837f = -1;

    /* JADX INFO: renamed from: g */
    public int f88838g = -1;

    /* JADX INFO: renamed from: h */
    public int f88839h = -1;

    /* JADX INFO: renamed from: i */
    public int f88840i = -1;

    /* JADX INFO: renamed from: j */
    public int f88841j = -1;

    /* JADX INFO: renamed from: m */
    public int f88844m = -1;

    /* JADX INFO: renamed from: n */
    public int f88845n = -1;

    /* JADX INFO: renamed from: q */
    public int f88848q = -1;

    /* JADX INFO: renamed from: s */
    public float f88850s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: A */
    public C17389g m85026A(String str) {
        this.f88832a = str;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C17389g m85027B(float f10) {
        this.f88842k = f10;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public C17389g m85028C(int i10) {
        this.f88841j = i10;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public C17389g m85029D(String str) {
        this.f88843l = str;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public C17389g m85030E(boolean z10) {
        this.f88840i = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public C17389g m85031F(boolean z10) {
        this.f88837f = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public C17389g m85032G(Layout.Alignment alignment) {
        this.f88847p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public C17389g m85033H(String str) {
        this.f88851t = str;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public C17389g m85034I(int i10) {
        this.f88845n = i10;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public C17389g m85035J(int i10) {
        this.f88844m = i10;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public C17389g m85036K(float f10) {
        this.f88850s = f10;
        return this;
    }

    /* JADX INFO: renamed from: L */
    public C17389g m85037L(Layout.Alignment alignment) {
        this.f88846o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: M */
    public C17389g m85038M(boolean z10) {
        this.f88848q = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: N */
    public C17389g m85039N(C17384b c17384b) {
        this.f88849r = c17384b;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public C17389g m85040O(boolean z10) {
        this.f88838g = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17389g m85041a(C17389g c17389g) {
        return m85060t(c17389g, true);
    }

    /* JADX INFO: renamed from: b */
    public int m85042b() {
        if (this.f88836e) {
            return this.f88835d;
        }
        C18248r0.m88772a("Background color has not been defined.");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public String m85043c() {
        return this.f88852u;
    }

    /* JADX INFO: renamed from: d */
    public int m85044d() {
        if (this.f88834c) {
            return this.f88833b;
        }
        C18248r0.m88772a("Font color has not been defined.");
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public String m85045e() {
        return this.f88832a;
    }

    /* JADX INFO: renamed from: f */
    public float m85046f() {
        return this.f88842k;
    }

    /* JADX INFO: renamed from: g */
    public int m85047g() {
        return this.f88841j;
    }

    /* JADX INFO: renamed from: h */
    public String m85048h() {
        return this.f88843l;
    }

    /* JADX INFO: renamed from: i */
    public Layout.Alignment m85049i() {
        return this.f88847p;
    }

    /* JADX INFO: renamed from: j */
    public String m85050j() {
        return this.f88851t;
    }

    /* JADX INFO: renamed from: k */
    public int m85051k() {
        return this.f88845n;
    }

    /* JADX INFO: renamed from: l */
    public int m85052l() {
        return this.f88844m;
    }

    /* JADX INFO: renamed from: m */
    public float m85053m() {
        return this.f88850s;
    }

    /* JADX INFO: renamed from: n */
    public int m85054n() {
        int i10 = this.f88839h;
        if (i10 == -1 && this.f88840i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f88840i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: o */
    public Layout.Alignment m85055o() {
        return this.f88846o;
    }

    /* JADX INFO: renamed from: p */
    public boolean m85056p() {
        return this.f88848q == 1;
    }

    /* JADX INFO: renamed from: q */
    public C17384b m85057q() {
        return this.f88849r;
    }

    /* JADX INFO: renamed from: r */
    public boolean m85058r() {
        return this.f88836e;
    }

    /* JADX INFO: renamed from: s */
    public boolean m85059s() {
        return this.f88834c;
    }

    /* JADX INFO: renamed from: t */
    public final C17389g m85060t(C17389g c17389g, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c17389g != null) {
            if (!this.f88834c && c17389g.f88834c) {
                m85066z(c17389g.f88833b);
            }
            if (this.f88839h == -1) {
                this.f88839h = c17389g.f88839h;
            }
            if (this.f88840i == -1) {
                this.f88840i = c17389g.f88840i;
            }
            if (this.f88832a == null && (str = c17389g.f88832a) != null) {
                this.f88832a = str;
            }
            if (this.f88837f == -1) {
                this.f88837f = c17389g.f88837f;
            }
            if (this.f88838g == -1) {
                this.f88838g = c17389g.f88838g;
            }
            if (this.f88845n == -1) {
                this.f88845n = c17389g.f88845n;
            }
            if (this.f88846o == null && (alignment2 = c17389g.f88846o) != null) {
                this.f88846o = alignment2;
            }
            if (this.f88847p == null && (alignment = c17389g.f88847p) != null) {
                this.f88847p = alignment;
            }
            if (this.f88848q == -1) {
                this.f88848q = c17389g.f88848q;
            }
            if (this.f88841j == -1) {
                this.f88841j = c17389g.f88841j;
                this.f88842k = c17389g.f88842k;
            }
            if (this.f88849r == null) {
                this.f88849r = c17389g.f88849r;
            }
            if (this.f88850s == Float.MAX_VALUE) {
                this.f88850s = c17389g.f88850s;
            }
            if (this.f88851t == null) {
                this.f88851t = c17389g.f88851t;
            }
            if (this.f88852u == null) {
                this.f88852u = c17389g.f88852u;
            }
            if (z10 && !this.f88836e && c17389g.f88836e) {
                m85063w(c17389g.f88835d);
            }
            if (z10 && this.f88844m == -1 && (i10 = c17389g.f88844m) != -1) {
                this.f88844m = i10;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: u */
    public boolean m85061u() {
        return this.f88837f == 1;
    }

    /* JADX INFO: renamed from: v */
    public boolean m85062v() {
        return this.f88838g == 1;
    }

    /* JADX INFO: renamed from: w */
    public C17389g m85063w(int i10) {
        this.f88835d = i10;
        this.f88836e = true;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public C17389g m85064x(boolean z10) {
        this.f88839h = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C17389g m85065y(String str) {
        this.f88852u = str;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C17389g m85066z(int i10) {
        this.f88833b = i10;
        this.f88834c = true;
        return this;
    }
}
