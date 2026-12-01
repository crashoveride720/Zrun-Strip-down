package p023b1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: b1.b */
/* JADX INFO: loaded from: classes.dex */
public class C1448b implements C1450d.a {

    /* JADX INFO: renamed from: e */
    public a f6637e;

    /* JADX INFO: renamed from: a */
    public C1455i f6633a = null;

    /* JADX INFO: renamed from: b */
    public float f6634b = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: c */
    public boolean f6635c = false;

    /* JADX INFO: renamed from: d */
    public ArrayList<C1455i> f6636d = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public boolean f6638f = false;

    /* JADX INFO: renamed from: b1.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo7647a(C1455i c1455i);

        /* JADX INFO: renamed from: b */
        float mo7648b(C1448b c1448b, boolean z10);

        /* JADX INFO: renamed from: c */
        C1455i mo7649c(int i10);

        void clear();

        /* JADX INFO: renamed from: d */
        float mo7650d(C1455i c1455i, boolean z10);

        /* JADX INFO: renamed from: e */
        void mo7651e(C1455i c1455i, float f10);

        /* JADX INFO: renamed from: f */
        float mo7652f(C1455i c1455i);

        /* JADX INFO: renamed from: g */
        int mo7653g();

        /* JADX INFO: renamed from: h */
        float mo7654h(int i10);

        /* JADX INFO: renamed from: i */
        void mo7655i(C1455i c1455i, float f10, boolean z10);

        void invert();

        /* JADX INFO: renamed from: j */
        void mo7656j(float f10);
    }

    public C1448b(C1449c c1449c) {
        this.f6637e = new C1447a(this, c1449c);
    }

    /* JADX INFO: renamed from: A */
    public void m7657A(C1450d c1450d, C1455i c1455i, boolean z10) {
        if (c1455i == null || !c1455i.f6687g) {
            return;
        }
        this.f6634b += c1455i.f6686f * this.f6637e.mo7652f(c1455i);
        this.f6637e.mo7650d(c1455i, z10);
        if (z10) {
            c1455i.m7733d(this);
        }
        if (C1450d.f6645u && this.f6637e.mo7653g() == 0) {
            this.f6638f = true;
            c1450d.f6651b = true;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo7658B(C1450d c1450d, C1448b c1448b, boolean z10) {
        this.f6634b += c1448b.f6634b * this.f6637e.mo7648b(c1448b, z10);
        if (z10) {
            c1448b.f6633a.m7733d(this);
        }
        if (C1450d.f6645u && this.f6633a != null && this.f6637e.mo7653g() == 0) {
            this.f6638f = true;
            c1450d.f6651b = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m7659C(C1450d c1450d, C1455i c1455i, boolean z10) {
        if (c1455i == null || !c1455i.f6694n) {
            return;
        }
        float fMo7652f = this.f6637e.mo7652f(c1455i);
        this.f6634b += c1455i.f6696p * fMo7652f;
        this.f6637e.mo7650d(c1455i, z10);
        if (z10) {
            c1455i.m7733d(this);
        }
        this.f6637e.mo7655i(c1450d.f6664o.f6642d[c1455i.f6695o], fMo7652f, z10);
        if (C1450d.f6645u && this.f6637e.mo7653g() == 0) {
            this.f6638f = true;
            c1450d.f6651b = true;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m7660D(C1450d c1450d) {
        ArrayList<C1455i> arrayList;
        if (c1450d.f6657h.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iMo7653g = this.f6637e.mo7653g();
            for (int i10 = 0; i10 < iMo7653g; i10++) {
                C1455i c1455iMo7649c = this.f6637e.mo7649c(i10);
                if (c1455iMo7649c.f6684d != -1 || c1455iMo7649c.f6687g || c1455iMo7649c.f6694n) {
                    this.f6636d.add(c1455iMo7649c);
                }
            }
            int size = this.f6636d.size();
            if (size > 0) {
                int i11 = 0;
                while (true) {
                    arrayList = this.f6636d;
                    if (i11 >= size) {
                        break;
                    }
                    C1455i c1455i = arrayList.get(i11);
                    if (c1455i.f6687g) {
                        m7657A(c1450d, c1455i, true);
                    } else if (c1455i.f6694n) {
                        m7659C(c1450d, c1455i, true);
                    } else {
                        mo7658B(c1450d, c1450d.f6657h[c1455i.f6684d], true);
                    }
                    i11++;
                }
                arrayList.clear();
            } else {
                z10 = true;
            }
        }
        if (C1450d.f6645u && this.f6633a != null && this.f6637e.mo7653g() == 0) {
            this.f6638f = true;
            c1450d.f6651b = true;
        }
    }

    @Override // p023b1.C1450d.a
    /* JADX INFO: renamed from: a */
    public C1455i mo7661a(C1450d c1450d, boolean[] zArr) {
        return m7683w(zArr, null);
    }

    @Override // p023b1.C1450d.a
    /* JADX INFO: renamed from: b */
    public void mo7662b(C1450d.a aVar) {
        if (aVar instanceof C1448b) {
            C1448b c1448b = (C1448b) aVar;
            this.f6633a = null;
            this.f6637e.clear();
            for (int i10 = 0; i10 < c1448b.f6637e.mo7653g(); i10++) {
                this.f6637e.mo7655i(c1448b.f6637e.mo7649c(i10), c1448b.f6637e.mo7654h(i10), true);
            }
        }
    }

    @Override // p023b1.C1450d.a
    /* JADX INFO: renamed from: c */
    public void mo7663c(C1455i c1455i) {
        int i10 = c1455i.f6685e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f6637e.mo7651e(c1455i, f10);
    }

    @Override // p023b1.C1450d.a
    public void clear() {
        this.f6637e.clear();
        this.f6633a = null;
        this.f6634b = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d */
    public C1448b m7664d(C1450d c1450d, int i10) {
        this.f6637e.mo7651e(c1450d.m7708o(i10, "ep"), 1.0f);
        this.f6637e.mo7651e(c1450d.m7708o(i10, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C1448b m7665e(C1455i c1455i, int i10) {
        this.f6637e.mo7651e(c1455i, i10);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public boolean m7666f(C1450d c1450d) {
        boolean z10;
        C1455i c1455iM7667g = m7667g(c1450d);
        if (c1455iM7667g == null) {
            z10 = true;
        } else {
            m7684x(c1455iM7667g);
            z10 = false;
        }
        if (this.f6637e.mo7653g() == 0) {
            this.f6638f = true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: g */
    public C1455i m7667g(C1450d c1450d) {
        int iMo7653g = this.f6637e.mo7653g();
        C1455i c1455i = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        C1455i c1455i2 = null;
        for (int i10 = 0; i10 < iMo7653g; i10++) {
            float fMo7654h = this.f6637e.mo7654h(i10);
            C1455i c1455iMo7649c = this.f6637e.mo7649c(i10);
            if (c1455iMo7649c.f6690j == C1455i.a.UNRESTRICTED) {
                if (c1455i == null || f10 > fMo7654h) {
                    boolean zM7681u = m7681u(c1455iMo7649c, c1450d);
                    z10 = zM7681u;
                    f10 = fMo7654h;
                    c1455i = c1455iMo7649c;
                } else if (!z10 && m7681u(c1455iMo7649c, c1450d)) {
                    f10 = fMo7654h;
                    c1455i = c1455iMo7649c;
                    z10 = true;
                }
            } else if (c1455i == null && fMo7654h < LlmConfig.TEMPERATURE_MIN) {
                if (c1455i2 == null || f11 > fMo7654h) {
                    boolean zM7681u2 = m7681u(c1455iMo7649c, c1450d);
                    z11 = zM7681u2;
                    f11 = fMo7654h;
                    c1455i2 = c1455iMo7649c;
                } else if (!z11 && m7681u(c1455iMo7649c, c1450d)) {
                    f11 = fMo7654h;
                    c1455i2 = c1455iMo7649c;
                    z11 = true;
                }
            }
        }
        return c1455i != null ? c1455i : c1455i2;
    }

    @Override // p023b1.C1450d.a
    public C1455i getKey() {
        return this.f6633a;
    }

    /* JADX INFO: renamed from: h */
    public C1448b m7668h(C1455i c1455i, C1455i c1455i2, int i10, float f10, C1455i c1455i3, C1455i c1455i4, int i11) {
        if (c1455i2 == c1455i3) {
            this.f6637e.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i4, 1.0f);
            this.f6637e.mo7651e(c1455i2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f6637e.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i2, -1.0f);
            this.f6637e.mo7651e(c1455i3, -1.0f);
            this.f6637e.mo7651e(c1455i4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f6634b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= LlmConfig.TEMPERATURE_MIN) {
                this.f6637e.mo7651e(c1455i, -1.0f);
                this.f6637e.mo7651e(c1455i2, 1.0f);
                this.f6634b = i10;
                return this;
            }
            a aVar = this.f6637e;
            if (f10 >= 1.0f) {
                aVar.mo7651e(c1455i4, -1.0f);
                this.f6637e.mo7651e(c1455i3, 1.0f);
                this.f6634b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            aVar.mo7651e(c1455i, f11 * 1.0f);
            this.f6637e.mo7651e(c1455i2, f11 * (-1.0f));
            this.f6637e.mo7651e(c1455i3, (-1.0f) * f10);
            this.f6637e.mo7651e(c1455i4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f6634b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C1448b m7669i(C1455i c1455i, int i10) {
        this.f6633a = c1455i;
        float f10 = i10;
        c1455i.f6686f = f10;
        this.f6634b = f10;
        this.f6638f = true;
        return this;
    }

    @Override // p023b1.C1450d.a
    public boolean isEmpty() {
        return this.f6633a == null && this.f6634b == LlmConfig.TEMPERATURE_MIN && this.f6637e.mo7653g() == 0;
    }

    /* JADX INFO: renamed from: j */
    public C1448b m7670j(C1455i c1455i, C1455i c1455i2, float f10) {
        this.f6637e.mo7651e(c1455i, -1.0f);
        this.f6637e.mo7651e(c1455i2, f10);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C1448b m7671k(C1455i c1455i, C1455i c1455i2, C1455i c1455i3, C1455i c1455i4, float f10) {
        this.f6637e.mo7651e(c1455i, -1.0f);
        this.f6637e.mo7651e(c1455i2, 1.0f);
        this.f6637e.mo7651e(c1455i3, f10);
        this.f6637e.mo7651e(c1455i4, -f10);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C1448b m7672l(float f10, float f11, float f12, C1455i c1455i, C1455i c1455i2, C1455i c1455i3, C1455i c1455i4) {
        this.f6634b = LlmConfig.TEMPERATURE_MIN;
        if (f11 == LlmConfig.TEMPERATURE_MIN || f10 == f12) {
            this.f6637e.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i2, -1.0f);
            this.f6637e.mo7651e(c1455i4, 1.0f);
            this.f6637e.mo7651e(c1455i3, -1.0f);
            return this;
        }
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            this.f6637e.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i2, -1.0f);
            return this;
        }
        a aVar = this.f6637e;
        if (f12 == LlmConfig.TEMPERATURE_MIN) {
            aVar.mo7651e(c1455i3, 1.0f);
            this.f6637e.mo7651e(c1455i4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        aVar.mo7651e(c1455i, 1.0f);
        this.f6637e.mo7651e(c1455i2, -1.0f);
        this.f6637e.mo7651e(c1455i4, f13);
        this.f6637e.mo7651e(c1455i3, -f13);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C1448b m7673m(C1455i c1455i, int i10) {
        if (i10 < 0) {
            this.f6634b = i10 * (-1);
            this.f6637e.mo7651e(c1455i, 1.0f);
            return this;
        }
        this.f6634b = i10;
        this.f6637e.mo7651e(c1455i, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C1448b m7674n(C1455i c1455i, C1455i c1455i2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f6634b = i10;
        }
        a aVar = this.f6637e;
        if (z10) {
            aVar.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i2, -1.0f);
            return this;
        }
        aVar.mo7651e(c1455i, -1.0f);
        this.f6637e.mo7651e(c1455i2, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C1448b m7675o(C1455i c1455i, C1455i c1455i2, C1455i c1455i3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f6634b = i10;
        }
        a aVar = this.f6637e;
        if (z10) {
            aVar.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i2, -1.0f);
            this.f6637e.mo7651e(c1455i3, -1.0f);
            return this;
        }
        aVar.mo7651e(c1455i, -1.0f);
        this.f6637e.mo7651e(c1455i2, 1.0f);
        this.f6637e.mo7651e(c1455i3, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C1448b m7676p(C1455i c1455i, C1455i c1455i2, C1455i c1455i3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f6634b = i10;
        }
        a aVar = this.f6637e;
        if (z10) {
            aVar.mo7651e(c1455i, 1.0f);
            this.f6637e.mo7651e(c1455i2, -1.0f);
            this.f6637e.mo7651e(c1455i3, 1.0f);
            return this;
        }
        aVar.mo7651e(c1455i, -1.0f);
        this.f6637e.mo7651e(c1455i2, 1.0f);
        this.f6637e.mo7651e(c1455i3, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C1448b m7677q(C1455i c1455i, C1455i c1455i2, C1455i c1455i3, C1455i c1455i4, float f10) {
        this.f6637e.mo7651e(c1455i3, 0.5f);
        this.f6637e.mo7651e(c1455i4, 0.5f);
        this.f6637e.mo7651e(c1455i, -0.5f);
        this.f6637e.mo7651e(c1455i2, -0.5f);
        this.f6634b = -f10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m7678r() {
        float f10 = this.f6634b;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            this.f6634b = f10 * (-1.0f);
            this.f6637e.invert();
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m7679s() {
        C1455i c1455i = this.f6633a;
        if (c1455i != null) {
            return c1455i.f6690j == C1455i.a.UNRESTRICTED || this.f6634b >= LlmConfig.TEMPERATURE_MIN;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean m7680t(C1455i c1455i) {
        return this.f6637e.mo7647a(c1455i);
    }

    public String toString() {
        return m7686z();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7681u(C1455i c1455i, C1450d c1450d) {
        return c1455i.f6693m <= 1;
    }

    /* JADX INFO: renamed from: v */
    public C1455i m7682v(C1455i c1455i) {
        return m7683w(null, c1455i);
    }

    /* JADX INFO: renamed from: w */
    public final C1455i m7683w(boolean[] zArr, C1455i c1455i) {
        C1455i.a aVar;
        int iMo7653g = this.f6637e.mo7653g();
        C1455i c1455i2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iMo7653g; i10++) {
            float fMo7654h = this.f6637e.mo7654h(i10);
            if (fMo7654h < LlmConfig.TEMPERATURE_MIN) {
                C1455i c1455iMo7649c = this.f6637e.mo7649c(i10);
                if ((zArr == null || !zArr[c1455iMo7649c.f6683c]) && c1455iMo7649c != c1455i && (((aVar = c1455iMo7649c.f6690j) == C1455i.a.SLACK || aVar == C1455i.a.ERROR) && fMo7654h < f10)) {
                    f10 = fMo7654h;
                    c1455i2 = c1455iMo7649c;
                }
            }
        }
        return c1455i2;
    }

    /* JADX INFO: renamed from: x */
    public void m7684x(C1455i c1455i) {
        C1455i c1455i2 = this.f6633a;
        if (c1455i2 != null) {
            this.f6637e.mo7651e(c1455i2, -1.0f);
            this.f6633a.f6684d = -1;
            this.f6633a = null;
        }
        float fMo7650d = this.f6637e.mo7650d(c1455i, true) * (-1.0f);
        this.f6633a = c1455i;
        if (fMo7650d == 1.0f) {
            return;
        }
        this.f6634b /= fMo7650d;
        this.f6637e.mo7656j(fMo7650d);
    }

    /* JADX INFO: renamed from: y */
    public void m7685y() {
        this.f6633a = null;
        this.f6637e.clear();
        this.f6634b = LlmConfig.TEMPERATURE_MIN;
        this.f6638f = false;
    }

    /* JADX INFO: renamed from: z */
    public String m7686z() {
        boolean z10;
        String strConcat = (this.f6633a == null ? "0" : "" + this.f6633a).concat(" = ");
        if (this.f6634b != LlmConfig.TEMPERATURE_MIN) {
            strConcat = strConcat + this.f6634b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iMo7653g = this.f6637e.mo7653g();
        for (int i10 = 0; i10 < iMo7653g; i10++) {
            C1455i c1455iMo7649c = this.f6637e.mo7649c(i10);
            if (c1455iMo7649c != null) {
                float fMo7654h = this.f6637e.mo7654h(i10);
                if (fMo7654h != LlmConfig.TEMPERATURE_MIN) {
                    String string = c1455iMo7649c.toString();
                    if (z10) {
                        if (fMo7654h > LlmConfig.TEMPERATURE_MIN) {
                            strConcat = strConcat + " + ";
                        } else {
                            strConcat = strConcat + " - ";
                            fMo7654h *= -1.0f;
                        }
                    } else if (fMo7654h < LlmConfig.TEMPERATURE_MIN) {
                        strConcat = strConcat + "- ";
                        fMo7654h *= -1.0f;
                    }
                    strConcat = fMo7654h == 1.0f ? strConcat + string : strConcat + fMo7654h + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return strConcat;
        }
        return strConcat + "0.0";
    }

    public C1448b() {
    }
}
