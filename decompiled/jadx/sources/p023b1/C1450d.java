package p023b1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.HashMap;
import p294e1.C13244d;
import p294e1.C13245e;

/* JADX INFO: renamed from: b1.d */
/* JADX INFO: loaded from: classes.dex */
public class C1450d {

    /* JADX INFO: renamed from: s */
    public static boolean f6643s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f6644t = true;

    /* JADX INFO: renamed from: u */
    public static boolean f6645u = true;

    /* JADX INFO: renamed from: v */
    public static boolean f6646v = true;

    /* JADX INFO: renamed from: w */
    public static boolean f6647w = false;

    /* JADX INFO: renamed from: x */
    public static long f6648x;

    /* JADX INFO: renamed from: y */
    public static long f6649y;

    /* JADX INFO: renamed from: e */
    public a f6654e;

    /* JADX INFO: renamed from: o */
    public final C1449c f6664o;

    /* JADX INFO: renamed from: r */
    public a f6667r;

    /* JADX INFO: renamed from: a */
    public int f6650a = 1000;

    /* JADX INFO: renamed from: b */
    public boolean f6651b = false;

    /* JADX INFO: renamed from: c */
    public int f6652c = 0;

    /* JADX INFO: renamed from: d */
    public HashMap<String, C1455i> f6653d = null;

    /* JADX INFO: renamed from: f */
    public int f6655f = 32;

    /* JADX INFO: renamed from: g */
    public int f6656g = 32;

    /* JADX INFO: renamed from: i */
    public boolean f6658i = false;

    /* JADX INFO: renamed from: j */
    public boolean f6659j = false;

    /* JADX INFO: renamed from: k */
    public boolean[] f6660k = new boolean[32];

    /* JADX INFO: renamed from: l */
    public int f6661l = 1;

    /* JADX INFO: renamed from: m */
    public int f6662m = 0;

    /* JADX INFO: renamed from: n */
    public int f6663n = 32;

    /* JADX INFO: renamed from: p */
    public C1455i[] f6665p = new C1455i[1000];

    /* JADX INFO: renamed from: q */
    public int f6666q = 0;

    /* JADX INFO: renamed from: h */
    public C1448b[] f6657h = new C1448b[32];

    /* JADX INFO: renamed from: b1.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        C1455i mo7661a(C1450d c1450d, boolean[] zArr);

        /* JADX INFO: renamed from: b */
        void mo7662b(a aVar);

        /* JADX INFO: renamed from: c */
        void mo7663c(C1455i c1455i);

        void clear();

        C1455i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: b1.d$b */
    public static class b extends C1448b {
        public b(C1449c c1449c) {
            this.f6637e = new C1456j(this, c1449c);
        }
    }

    public C1450d() {
        m7692D();
        C1449c c1449c = new C1449c();
        this.f6664o = c1449c;
        this.f6654e = new C1454h(c1449c);
        if (f6647w) {
            this.f6667r = new b(c1449c);
        } else {
            this.f6667r = new C1448b(c1449c);
        }
    }

    /* JADX INFO: renamed from: s */
    public static C1448b m7687s(C1450d c1450d, C1455i c1455i, C1455i c1455i2, float f10) {
        return c1450d.m7711r().m7670j(c1455i, c1455i2, f10);
    }

    /* JADX INFO: renamed from: x */
    public static C1451e m7688x() {
        return null;
    }

    /* JADX INFO: renamed from: A */
    public void m7689A() throws Exception {
        if (this.f6654e.isEmpty()) {
            m7707n();
            return;
        }
        if (!this.f6658i && !this.f6659j) {
            m7690B(this.f6654e);
            return;
        }
        for (int i10 = 0; i10 < this.f6662m; i10++) {
            if (!this.f6657h[i10].f6638f) {
                m7690B(this.f6654e);
                return;
            }
        }
        m7707n();
    }

    /* JADX INFO: renamed from: B */
    public void m7690B(a aVar) throws Exception {
        m7713u(aVar);
        m7691C(aVar, false);
        m7707n();
    }

    /* JADX INFO: renamed from: C */
    public final int m7691C(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f6661l; i10++) {
            this.f6660k[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f6661l * 2) {
                if (aVar.getKey() != null) {
                    this.f6660k[aVar.getKey().f6683c] = true;
                }
                C1455i c1455iMo7661a = aVar.mo7661a(this, this.f6660k);
                if (c1455iMo7661a != null) {
                    boolean[] zArr = this.f6660k;
                    int i12 = c1455iMo7661a.f6683c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (c1455iMo7661a != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f6662m; i14++) {
                        C1448b c1448b = this.f6657h[i14];
                        if (c1448b.f6633a.f6690j != C1455i.a.UNRESTRICTED && !c1448b.f6638f && c1448b.m7680t(c1455iMo7661a)) {
                            float fMo7652f = c1448b.f6637e.mo7652f(c1455iMo7661a);
                            if (fMo7652f < LlmConfig.TEMPERATURE_MIN) {
                                float f11 = (-c1448b.f6634b) / fMo7652f;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        C1448b c1448b2 = this.f6657h[i13];
                        c1448b2.f6633a.f6684d = -1;
                        c1448b2.m7684x(c1455iMo7661a);
                        C1455i c1455i = c1448b2.f6633a;
                        c1455i.f6684d = i13;
                        c1455i.m7737h(this, c1448b2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    /* JADX INFO: renamed from: D */
    public final void m7692D() {
        int i10 = 0;
        if (f6647w) {
            while (i10 < this.f6662m) {
                C1448b c1448b = this.f6657h[i10];
                if (c1448b != null) {
                    this.f6664o.f6639a.mo7718a(c1448b);
                }
                this.f6657h[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f6662m) {
            C1448b c1448b2 = this.f6657h[i10];
            if (c1448b2 != null) {
                this.f6664o.f6640b.mo7718a(c1448b2);
            }
            this.f6657h[i10] = null;
            i10++;
        }
    }

    /* JADX INFO: renamed from: E */
    public void m7693E() {
        C1449c c1449c;
        int i10 = 0;
        while (true) {
            c1449c = this.f6664o;
            C1455i[] c1455iArr = c1449c.f6642d;
            if (i10 >= c1455iArr.length) {
                break;
            }
            C1455i c1455i = c1455iArr[i10];
            if (c1455i != null) {
                c1455i.m7734e();
            }
            i10++;
        }
        c1449c.f6641c.mo7720c(this.f6665p, this.f6666q);
        this.f6666q = 0;
        Arrays.fill(this.f6664o.f6642d, (Object) null);
        HashMap<String, C1455i> map = this.f6653d;
        if (map != null) {
            map.clear();
        }
        this.f6652c = 0;
        this.f6654e.clear();
        this.f6661l = 1;
        for (int i11 = 0; i11 < this.f6662m; i11++) {
            C1448b c1448b = this.f6657h[i11];
            if (c1448b != null) {
                c1448b.f6635c = false;
            }
        }
        m7692D();
        this.f6662m = 0;
        boolean z10 = f6647w;
        C1449c c1449c2 = this.f6664o;
        if (z10) {
            this.f6667r = new b(c1449c2);
        } else {
            this.f6667r = new C1448b(c1449c2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C1455i m7694a(C1455i.a aVar, String str) {
        C1455i c1455iMo7719b = this.f6664o.f6641c.mo7719b();
        if (c1455iMo7719b == null) {
            c1455iMo7719b = new C1455i(aVar, str);
            c1455iMo7719b.m7736g(aVar, str);
        } else {
            c1455iMo7719b.m7734e();
            c1455iMo7719b.m7736g(aVar, str);
        }
        int i10 = this.f6666q;
        int i11 = this.f6650a;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            this.f6650a = i12;
            this.f6665p = (C1455i[]) Arrays.copyOf(this.f6665p, i12);
        }
        C1455i[] c1455iArr = this.f6665p;
        int i13 = this.f6666q;
        this.f6666q = i13 + 1;
        c1455iArr[i13] = c1455iMo7719b;
        return c1455iMo7719b;
    }

    /* JADX INFO: renamed from: b */
    public void m7695b(C13245e c13245e, C13245e c13245e2, float f10, int i10) {
        C13244d.a aVar = C13244d.a.LEFT;
        C1455i c1455iM7710q = m7710q(c13245e.mo71161q(aVar));
        C13244d.a aVar2 = C13244d.a.TOP;
        C1455i c1455iM7710q2 = m7710q(c13245e.mo71161q(aVar2));
        C13244d.a aVar3 = C13244d.a.RIGHT;
        C1455i c1455iM7710q3 = m7710q(c13245e.mo71161q(aVar3));
        C13244d.a aVar4 = C13244d.a.BOTTOM;
        C1455i c1455iM7710q4 = m7710q(c13245e.mo71161q(aVar4));
        C1455i c1455iM7710q5 = m7710q(c13245e2.mo71161q(aVar));
        C1455i c1455iM7710q6 = m7710q(c13245e2.mo71161q(aVar2));
        C1455i c1455iM7710q7 = m7710q(c13245e2.mo71161q(aVar3));
        C1455i c1455iM7710q8 = m7710q(c13245e2.mo71161q(aVar4));
        C1448b c1448bM7711r = m7711r();
        double d10 = f10;
        double d11 = i10;
        c1448bM7711r.m7677q(c1455iM7710q2, c1455iM7710q4, c1455iM7710q6, c1455iM7710q8, (float) (Math.sin(d10) * d11));
        m7697d(c1448bM7711r);
        C1448b c1448bM7711r2 = m7711r();
        c1448bM7711r2.m7677q(c1455iM7710q, c1455iM7710q3, c1455iM7710q5, c1455iM7710q7, (float) (Math.cos(d10) * d11));
        m7697d(c1448bM7711r2);
    }

    /* JADX INFO: renamed from: c */
    public void m7696c(C1455i c1455i, C1455i c1455i2, int i10, float f10, C1455i c1455i3, C1455i c1455i4, int i11, int i12) {
        C1448b c1448bM7711r = m7711r();
        c1448bM7711r.m7668h(c1455i, c1455i2, i10, f10, c1455i3, c1455i4, i11);
        if (i12 != 8) {
            c1448bM7711r.m7664d(this, i12);
        }
        m7697d(c1448bM7711r);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX INFO: renamed from: d */
    public void m7697d(C1448b c1448b) {
        C1455i c1455iM7682v;
        if (c1448b == null) {
            return;
        }
        boolean z10 = true;
        if (this.f6662m + 1 >= this.f6663n || this.f6661l + 1 >= this.f6656g) {
            m7717z();
        }
        boolean z11 = false;
        if (!c1448b.f6638f) {
            c1448b.m7660D(this);
            if (c1448b.isEmpty()) {
                return;
            }
            c1448b.m7678r();
            if (c1448b.m7666f(this)) {
                C1455i c1455iM7709p = m7709p();
                c1448b.f6633a = c1455iM7709p;
                int i10 = this.f6662m;
                m7705l(c1448b);
                if (this.f6662m == i10 + 1) {
                    this.f6667r.mo7662b(c1448b);
                    m7691C(this.f6667r, true);
                    if (c1455iM7709p.f6684d == -1) {
                        if (c1448b.f6633a == c1455iM7709p && (c1455iM7682v = c1448b.m7682v(c1455iM7709p)) != null) {
                            c1448b.m7684x(c1455iM7682v);
                        }
                        if (!c1448b.f6638f) {
                            c1448b.f6633a.m7737h(this, c1448b);
                        }
                        boolean z12 = f6647w;
                        C1449c c1449c = this.f6664o;
                        if (z12) {
                            c1449c.f6639a.mo7718a(c1448b);
                        } else {
                            c1449c.f6640b.mo7718a(c1448b);
                        }
                        this.f6662m--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!c1448b.m7679s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        m7705l(c1448b);
    }

    /* JADX INFO: renamed from: e */
    public C1448b m7698e(C1455i c1455i, C1455i c1455i2, int i10, int i11) {
        if (f6644t && i11 == 8 && c1455i2.f6687g && c1455i.f6684d == -1) {
            c1455i.m7735f(this, c1455i2.f6686f + i10);
            return null;
        }
        C1448b c1448bM7711r = m7711r();
        c1448bM7711r.m7674n(c1455i, c1455i2, i10);
        if (i11 != 8) {
            c1448bM7711r.m7664d(this, i11);
        }
        m7697d(c1448bM7711r);
        return c1448bM7711r;
    }

    /* JADX INFO: renamed from: f */
    public void m7699f(C1455i c1455i, int i10) {
        if (f6644t && c1455i.f6684d == -1) {
            float f10 = i10;
            c1455i.m7735f(this, f10);
            for (int i11 = 0; i11 < this.f6652c + 1; i11++) {
                C1455i c1455i2 = this.f6664o.f6642d[i11];
                if (c1455i2 != null && c1455i2.f6694n && c1455i2.f6695o == c1455i.f6683c) {
                    c1455i2.m7735f(this, c1455i2.f6696p + f10);
                }
            }
            return;
        }
        int i12 = c1455i.f6684d;
        if (i12 == -1) {
            C1448b c1448bM7711r = m7711r();
            c1448bM7711r.m7669i(c1455i, i10);
            m7697d(c1448bM7711r);
            return;
        }
        C1448b c1448b = this.f6657h[i12];
        if (c1448b.f6638f) {
            c1448b.f6634b = i10;
            return;
        }
        if (c1448b.f6637e.mo7653g() == 0) {
            c1448b.f6638f = true;
            c1448b.f6634b = i10;
        } else {
            C1448b c1448bM7711r2 = m7711r();
            c1448bM7711r2.m7673m(c1455i, i10);
            m7697d(c1448bM7711r2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m7700g(C1455i c1455i, C1455i c1455i2, int i10, boolean z10) {
        C1448b c1448bM7711r = m7711r();
        C1455i c1455iM7712t = m7712t();
        c1455iM7712t.f6685e = 0;
        c1448bM7711r.m7675o(c1455i, c1455i2, c1455iM7712t, i10);
        m7697d(c1448bM7711r);
    }

    /* JADX INFO: renamed from: h */
    public void m7701h(C1455i c1455i, C1455i c1455i2, int i10, int i11) {
        C1448b c1448bM7711r = m7711r();
        C1455i c1455iM7712t = m7712t();
        c1455iM7712t.f6685e = 0;
        c1448bM7711r.m7675o(c1455i, c1455i2, c1455iM7712t, i10);
        if (i11 != 8) {
            m7706m(c1448bM7711r, (int) (c1448bM7711r.f6637e.mo7652f(c1455iM7712t) * (-1.0f)), i11);
        }
        m7697d(c1448bM7711r);
    }

    /* JADX INFO: renamed from: i */
    public void m7702i(C1455i c1455i, C1455i c1455i2, int i10, boolean z10) {
        C1448b c1448bM7711r = m7711r();
        C1455i c1455iM7712t = m7712t();
        c1455iM7712t.f6685e = 0;
        c1448bM7711r.m7676p(c1455i, c1455i2, c1455iM7712t, i10);
        m7697d(c1448bM7711r);
    }

    /* JADX INFO: renamed from: j */
    public void m7703j(C1455i c1455i, C1455i c1455i2, int i10, int i11) {
        C1448b c1448bM7711r = m7711r();
        C1455i c1455iM7712t = m7712t();
        c1455iM7712t.f6685e = 0;
        c1448bM7711r.m7676p(c1455i, c1455i2, c1455iM7712t, i10);
        if (i11 != 8) {
            m7706m(c1448bM7711r, (int) (c1448bM7711r.f6637e.mo7652f(c1455iM7712t) * (-1.0f)), i11);
        }
        m7697d(c1448bM7711r);
    }

    /* JADX INFO: renamed from: k */
    public void m7704k(C1455i c1455i, C1455i c1455i2, C1455i c1455i3, C1455i c1455i4, float f10, int i10) {
        C1448b c1448bM7711r = m7711r();
        c1448bM7711r.m7671k(c1455i, c1455i2, c1455i3, c1455i4, f10);
        if (i10 != 8) {
            c1448bM7711r.m7664d(this, i10);
        }
        m7697d(c1448bM7711r);
    }

    /* JADX INFO: renamed from: l */
    public final void m7705l(C1448b c1448b) {
        int i10;
        if (f6645u && c1448b.f6638f) {
            c1448b.f6633a.m7735f(this, c1448b.f6634b);
        } else {
            C1448b[] c1448bArr = this.f6657h;
            int i11 = this.f6662m;
            c1448bArr[i11] = c1448b;
            C1455i c1455i = c1448b.f6633a;
            c1455i.f6684d = i11;
            this.f6662m = i11 + 1;
            c1455i.m7737h(this, c1448b);
        }
        if (f6645u && this.f6651b) {
            int i12 = 0;
            while (i12 < this.f6662m) {
                if (this.f6657h[i12] == null) {
                    System.out.println("WTF");
                }
                C1448b c1448b2 = this.f6657h[i12];
                if (c1448b2 != null && c1448b2.f6638f) {
                    c1448b2.f6633a.m7735f(this, c1448b2.f6634b);
                    boolean z10 = f6647w;
                    C1449c c1449c = this.f6664o;
                    if (z10) {
                        c1449c.f6639a.mo7718a(c1448b2);
                    } else {
                        c1449c.f6640b.mo7718a(c1448b2);
                    }
                    this.f6657h[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f6662m;
                        if (i13 >= i10) {
                            break;
                        }
                        C1448b[] c1448bArr2 = this.f6657h;
                        int i15 = i13 - 1;
                        C1448b c1448b3 = c1448bArr2[i13];
                        c1448bArr2[i15] = c1448b3;
                        C1455i c1455i2 = c1448b3.f6633a;
                        if (c1455i2.f6684d == i13) {
                            c1455i2.f6684d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f6657h[i14] = null;
                    }
                    this.f6662m = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f6651b = false;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m7706m(C1448b c1448b, int i10, int i11) {
        c1448b.m7665e(m7708o(i11, null), i10);
    }

    /* JADX INFO: renamed from: n */
    public final void m7707n() {
        for (int i10 = 0; i10 < this.f6662m; i10++) {
            C1448b c1448b = this.f6657h[i10];
            c1448b.f6633a.f6686f = c1448b.f6634b;
        }
    }

    /* JADX INFO: renamed from: o */
    public C1455i m7708o(int i10, String str) {
        if (this.f6661l + 1 >= this.f6656g) {
            m7717z();
        }
        C1455i c1455iM7694a = m7694a(C1455i.a.ERROR, str);
        int i11 = this.f6652c + 1;
        this.f6652c = i11;
        this.f6661l++;
        c1455iM7694a.f6683c = i11;
        c1455iM7694a.f6685e = i10;
        this.f6664o.f6642d[i11] = c1455iM7694a;
        this.f6654e.mo7663c(c1455iM7694a);
        return c1455iM7694a;
    }

    /* JADX INFO: renamed from: p */
    public C1455i m7709p() {
        if (this.f6661l + 1 >= this.f6656g) {
            m7717z();
        }
        C1455i c1455iM7694a = m7694a(C1455i.a.SLACK, null);
        int i10 = this.f6652c + 1;
        this.f6652c = i10;
        this.f6661l++;
        c1455iM7694a.f6683c = i10;
        this.f6664o.f6642d[i10] = c1455iM7694a;
        return c1455iM7694a;
    }

    /* JADX INFO: renamed from: q */
    public C1455i m7710q(Object obj) {
        C1455i c1455iM71054i = null;
        if (obj == null) {
            return null;
        }
        if (this.f6661l + 1 >= this.f6656g) {
            m7717z();
        }
        if (obj instanceof C13244d) {
            C13244d c13244d = (C13244d) obj;
            c1455iM71054i = c13244d.m71054i();
            if (c1455iM71054i == null) {
                c13244d.m71064s(this.f6664o);
                c1455iM71054i = c13244d.m71054i();
            }
            int i10 = c1455iM71054i.f6683c;
            if (i10 != -1 && i10 <= this.f6652c && this.f6664o.f6642d[i10] != null) {
                return c1455iM71054i;
            }
            if (i10 != -1) {
                c1455iM71054i.m7734e();
            }
            int i11 = this.f6652c + 1;
            this.f6652c = i11;
            this.f6661l++;
            c1455iM71054i.f6683c = i11;
            c1455iM71054i.f6690j = C1455i.a.UNRESTRICTED;
            this.f6664o.f6642d[i11] = c1455iM71054i;
        }
        return c1455iM71054i;
    }

    /* JADX INFO: renamed from: r */
    public C1448b m7711r() {
        C1448b c1448bMo7719b;
        boolean z10 = f6647w;
        C1449c c1449c = this.f6664o;
        if (z10) {
            c1448bMo7719b = c1449c.f6639a.mo7719b();
            if (c1448bMo7719b == null) {
                c1448bMo7719b = new b(this.f6664o);
                f6649y++;
            } else {
                c1448bMo7719b.m7685y();
            }
        } else {
            c1448bMo7719b = c1449c.f6640b.mo7719b();
            if (c1448bMo7719b == null) {
                c1448bMo7719b = new C1448b(this.f6664o);
                f6648x++;
            } else {
                c1448bMo7719b.m7685y();
            }
        }
        C1455i.m7730c();
        return c1448bMo7719b;
    }

    /* JADX INFO: renamed from: t */
    public C1455i m7712t() {
        if (this.f6661l + 1 >= this.f6656g) {
            m7717z();
        }
        C1455i c1455iM7694a = m7694a(C1455i.a.SLACK, null);
        int i10 = this.f6652c + 1;
        this.f6652c = i10;
        this.f6661l++;
        c1455iM7694a.f6683c = i10;
        this.f6664o.f6642d[i10] = c1455iM7694a;
        return c1455iM7694a;
    }

    /* JADX INFO: renamed from: u */
    public final int m7713u(a aVar) throws Exception {
        float f10;
        for (int i10 = 0; i10 < this.f6662m; i10++) {
            C1448b c1448b = this.f6657h[i10];
            if (c1448b.f6633a.f6690j != C1455i.a.UNRESTRICTED) {
                float f11 = c1448b.f6634b;
                float f12 = LlmConfig.TEMPERATURE_MIN;
                if (f11 < LlmConfig.TEMPERATURE_MIN) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f13 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f6662m) {
                                break;
                            }
                            C1448b c1448b2 = this.f6657h[i12];
                            if (c1448b2.f6633a.f6690j == C1455i.a.UNRESTRICTED || c1448b2.f6638f || c1448b2.f6634b >= f12) {
                                f10 = f12;
                            } else if (f6646v) {
                                int iMo7653g = c1448b2.f6637e.mo7653g();
                                int i16 = 0;
                                while (i16 < iMo7653g) {
                                    C1455i c1455iMo7649c = c1448b2.f6637e.mo7649c(i16);
                                    float fMo7652f = c1448b2.f6637e.mo7652f(c1455iMo7649c);
                                    if (fMo7652f > f12) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f14 = c1455iMo7649c.f6688h[i17] / fMo7652f;
                                            if ((f14 < f13 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = c1455iMo7649c.f6683c;
                                                i13 = i12;
                                                f13 = f14;
                                            }
                                        }
                                    }
                                    i16++;
                                    f12 = f12;
                                }
                                f10 = f12;
                            } else {
                                f10 = f12;
                                for (int i18 = 1; i18 < this.f6661l; i18++) {
                                    C1455i c1455i = this.f6664o.f6642d[i18];
                                    float fMo7652f2 = c1448b2.f6637e.mo7652f(c1455i);
                                    if (fMo7652f2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f15 = c1455i.f6688h[i19] / fMo7652f2;
                                            if ((f15 < f13 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                i13 = i12;
                                                i14 = i18;
                                                f13 = f15;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f12 = f10;
                        }
                        float f16 = f12;
                        if (i13 != -1) {
                            C1448b c1448b3 = this.f6657h[i13];
                            c1448b3.f6633a.f6684d = -1;
                            c1448b3.m7684x(this.f6664o.f6642d[i14]);
                            C1455i c1455i2 = c1448b3.f6633a;
                            c1455i2.f6684d = i13;
                            c1455i2.m7737h(this, c1448b3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f6661l / 2) {
                            z10 = true;
                        }
                        f12 = f16;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public void m7714v(C1451e c1451e) {
    }

    /* JADX INFO: renamed from: w */
    public C1449c m7715w() {
        return this.f6664o;
    }

    /* JADX INFO: renamed from: y */
    public int m7716y(Object obj) {
        C1455i c1455iM71054i = ((C13244d) obj).m71054i();
        if (c1455iM71054i != null) {
            return (int) (c1455iM71054i.f6686f + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public final void m7717z() {
        int i10 = this.f6655f * 2;
        this.f6655f = i10;
        this.f6657h = (C1448b[]) Arrays.copyOf(this.f6657h, i10);
        C1449c c1449c = this.f6664o;
        c1449c.f6642d = (C1455i[]) Arrays.copyOf(c1449c.f6642d, this.f6655f);
        int i11 = this.f6655f;
        this.f6660k = new boolean[i11];
        this.f6656g = i11;
        this.f6663n = i11;
    }
}
