package p331fd;

import android.text.Layout;
import p614rp.C18248r0;

/* JADX INFO: renamed from: fd.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C13662g {

    /* JADX INFO: renamed from: a */
    public String f76421a;

    /* JADX INFO: renamed from: b */
    public int f76422b;

    /* JADX INFO: renamed from: c */
    public boolean f76423c;

    /* JADX INFO: renamed from: d */
    public int f76424d;

    /* JADX INFO: renamed from: e */
    public boolean f76425e;

    /* JADX INFO: renamed from: k */
    public float f76431k;

    /* JADX INFO: renamed from: l */
    public String f76432l;

    /* JADX INFO: renamed from: o */
    public Layout.Alignment f76435o;

    /* JADX INFO: renamed from: p */
    public Layout.Alignment f76436p;

    /* JADX INFO: renamed from: r */
    public C13657b f76438r;

    /* JADX INFO: renamed from: f */
    public int f76426f = -1;

    /* JADX INFO: renamed from: g */
    public int f76427g = -1;

    /* JADX INFO: renamed from: h */
    public int f76428h = -1;

    /* JADX INFO: renamed from: i */
    public int f76429i = -1;

    /* JADX INFO: renamed from: j */
    public int f76430j = -1;

    /* JADX INFO: renamed from: m */
    public int f76433m = -1;

    /* JADX INFO: renamed from: n */
    public int f76434n = -1;

    /* JADX INFO: renamed from: q */
    public int f76437q = -1;

    /* JADX INFO: renamed from: s */
    public float f76439s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: A */
    public C13662g m72914A(String str) {
        this.f76432l = str;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C13662g m72915B(boolean z10) {
        this.f76429i = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public C13662g m72916C(boolean z10) {
        this.f76426f = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public C13662g m72917D(Layout.Alignment alignment) {
        this.f76436p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public C13662g m72918E(int i10) {
        this.f76434n = i10;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public C13662g m72919F(int i10) {
        this.f76433m = i10;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public C13662g m72920G(float f10) {
        this.f76439s = f10;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public C13662g m72921H(Layout.Alignment alignment) {
        this.f76435o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public C13662g m72922I(boolean z10) {
        this.f76437q = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public C13662g m72923J(C13657b c13657b) {
        this.f76438r = c13657b;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public C13662g m72924K(boolean z10) {
        this.f76427g = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C13662g m72925a(C13662g c13662g) {
        return m72942r(c13662g, true);
    }

    /* JADX INFO: renamed from: b */
    public int m72926b() {
        if (this.f76425e) {
            return this.f76424d;
        }
        C18248r0.m88772a("Background color has not been defined.");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m72927c() {
        if (this.f76423c) {
            return this.f76422b;
        }
        C18248r0.m88772a("Font color has not been defined.");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public String m72928d() {
        return this.f76421a;
    }

    /* JADX INFO: renamed from: e */
    public float m72929e() {
        return this.f76431k;
    }

    /* JADX INFO: renamed from: f */
    public int m72930f() {
        return this.f76430j;
    }

    /* JADX INFO: renamed from: g */
    public String m72931g() {
        return this.f76432l;
    }

    /* JADX INFO: renamed from: h */
    public Layout.Alignment m72932h() {
        return this.f76436p;
    }

    /* JADX INFO: renamed from: i */
    public int m72933i() {
        return this.f76434n;
    }

    /* JADX INFO: renamed from: j */
    public int m72934j() {
        return this.f76433m;
    }

    /* JADX INFO: renamed from: k */
    public float m72935k() {
        return this.f76439s;
    }

    /* JADX INFO: renamed from: l */
    public int m72936l() {
        int i10 = this.f76428h;
        if (i10 == -1 && this.f76429i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f76429i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: m */
    public Layout.Alignment m72937m() {
        return this.f76435o;
    }

    /* JADX INFO: renamed from: n */
    public boolean m72938n() {
        return this.f76437q == 1;
    }

    /* JADX INFO: renamed from: o */
    public C13657b m72939o() {
        return this.f76438r;
    }

    /* JADX INFO: renamed from: p */
    public boolean m72940p() {
        return this.f76425e;
    }

    /* JADX INFO: renamed from: q */
    public boolean m72941q() {
        return this.f76423c;
    }

    /* JADX INFO: renamed from: r */
    public final C13662g m72942r(C13662g c13662g, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c13662g != null) {
            if (!this.f76423c && c13662g.f76423c) {
                m72947w(c13662g.f76422b);
            }
            if (this.f76428h == -1) {
                this.f76428h = c13662g.f76428h;
            }
            if (this.f76429i == -1) {
                this.f76429i = c13662g.f76429i;
            }
            if (this.f76421a == null && (str = c13662g.f76421a) != null) {
                this.f76421a = str;
            }
            if (this.f76426f == -1) {
                this.f76426f = c13662g.f76426f;
            }
            if (this.f76427g == -1) {
                this.f76427g = c13662g.f76427g;
            }
            if (this.f76434n == -1) {
                this.f76434n = c13662g.f76434n;
            }
            if (this.f76435o == null && (alignment2 = c13662g.f76435o) != null) {
                this.f76435o = alignment2;
            }
            if (this.f76436p == null && (alignment = c13662g.f76436p) != null) {
                this.f76436p = alignment;
            }
            if (this.f76437q == -1) {
                this.f76437q = c13662g.f76437q;
            }
            if (this.f76430j == -1) {
                this.f76430j = c13662g.f76430j;
                this.f76431k = c13662g.f76431k;
            }
            if (this.f76438r == null) {
                this.f76438r = c13662g.f76438r;
            }
            if (this.f76439s == Float.MAX_VALUE) {
                this.f76439s = c13662g.f76439s;
            }
            if (z10 && !this.f76425e && c13662g.f76425e) {
                m72945u(c13662g.f76424d);
            }
            if (z10 && this.f76433m == -1 && (i10 = c13662g.f76433m) != -1) {
                this.f76433m = i10;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: s */
    public boolean m72943s() {
        return this.f76426f == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m72944t() {
        return this.f76427g == 1;
    }

    /* JADX INFO: renamed from: u */
    public C13662g m72945u(int i10) {
        this.f76424d = i10;
        this.f76425e = true;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public C13662g m72946v(boolean z10) {
        this.f76428h = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C13662g m72947w(int i10) {
        this.f76422b = i10;
        this.f76423c = true;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public C13662g m72948x(String str) {
        this.f76421a = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C13662g m72949y(float f10) {
        this.f76431k = f10;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C13662g m72950z(int i10) {
        this.f76430j = i10;
        return this;
    }
}
