package p294e1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: e1.c */
/* JADX INFO: loaded from: classes.dex */
public class C13243c {

    /* JADX INFO: renamed from: a */
    public C13245e f74409a;

    /* JADX INFO: renamed from: b */
    public C13245e f74410b;

    /* JADX INFO: renamed from: c */
    public C13245e f74411c;

    /* JADX INFO: renamed from: d */
    public C13245e f74412d;

    /* JADX INFO: renamed from: e */
    public C13245e f74413e;

    /* JADX INFO: renamed from: f */
    public C13245e f74414f;

    /* JADX INFO: renamed from: g */
    public C13245e f74415g;

    /* JADX INFO: renamed from: h */
    public ArrayList<C13245e> f74416h;

    /* JADX INFO: renamed from: i */
    public int f74417i;

    /* JADX INFO: renamed from: j */
    public int f74418j;

    /* JADX INFO: renamed from: k */
    public float f74419k = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: l */
    public int f74420l;

    /* JADX INFO: renamed from: m */
    public int f74421m;

    /* JADX INFO: renamed from: n */
    public int f74422n;

    /* JADX INFO: renamed from: o */
    public boolean f74423o;

    /* JADX INFO: renamed from: p */
    public int f74424p;

    /* JADX INFO: renamed from: q */
    public boolean f74425q;

    /* JADX INFO: renamed from: r */
    public boolean f74426r;

    /* JADX INFO: renamed from: s */
    public boolean f74427s;

    /* JADX INFO: renamed from: t */
    public boolean f74428t;

    /* JADX INFO: renamed from: u */
    public boolean f74429u;

    /* JADX INFO: renamed from: v */
    public boolean f74430v;

    public C13243c(C13245e c13245e, int i10, boolean z10) {
        this.f74409a = c13245e;
        this.f74424p = i10;
        this.f74425q = z10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m71043c(C13245e c13245e, int i10) {
        if (c13245e.m71114X() == 8 || c13245e.f74500b0[i10] != C13245e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = c13245e.f74545y[i10];
        return i11 == 0 || i11 == 3;
    }

    /* JADX INFO: renamed from: a */
    public void m71044a() {
        if (!this.f74430v) {
            m71045b();
        }
        this.f74430v = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m71045b() {
        int i10 = this.f74424p * 2;
        C13245e c13245e = this.f74409a;
        this.f74423o = true;
        C13245e c13245e2 = c13245e;
        boolean z10 = false;
        while (!z10) {
            this.f74417i++;
            C13245e[] c13245eArr = c13245e.f74482P0;
            int i11 = this.f74424p;
            C13245e c13245e3 = null;
            c13245eArr[i11] = null;
            c13245e.f74480O0[i11] = null;
            if (c13245e.m71114X() != 8) {
                this.f74420l++;
                C13245e.b bVarM71178w = c13245e.m71178w(this.f74424p);
                C13245e.b bVar = C13245e.b.MATCH_CONSTRAINT;
                if (bVarM71178w != bVar) {
                    this.f74421m += c13245e.m71080G(this.f74424p);
                }
                int iM71051f = this.f74421m + c13245e.f74495Y[i10].m71051f();
                this.f74421m = iM71051f;
                int i12 = i10 + 1;
                this.f74421m = iM71051f + c13245e.f74495Y[i12].m71051f();
                int iM71051f2 = this.f74422n + c13245e.f74495Y[i10].m71051f();
                this.f74422n = iM71051f2;
                this.f74422n = iM71051f2 + c13245e.f74495Y[i12].m71051f();
                if (this.f74410b == null) {
                    this.f74410b = c13245e;
                }
                this.f74412d = c13245e;
                C13245e.b[] bVarArr = c13245e.f74500b0;
                int i13 = this.f74424p;
                if (bVarArr[i13] == bVar) {
                    int i14 = c13245e.f74545y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f74418j++;
                        float f10 = c13245e.f74478N0[i13];
                        if (f10 > LlmConfig.TEMPERATURE_MIN) {
                            this.f74419k += f10;
                        }
                        if (m71043c(c13245e, i13)) {
                            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                                this.f74426r = true;
                            } else {
                                this.f74427s = true;
                            }
                            if (this.f74416h == null) {
                                this.f74416h = new ArrayList<>();
                            }
                            this.f74416h.add(c13245e);
                        }
                        if (this.f74414f == null) {
                            this.f74414f = c13245e;
                        }
                        C13245e c13245e4 = this.f74415g;
                        if (c13245e4 != null) {
                            c13245e4.f74480O0[this.f74424p] = c13245e;
                        }
                        this.f74415g = c13245e;
                    }
                    if (this.f74424p == 0) {
                        if (c13245e.f74541w != 0 || c13245e.f74547z != 0 || c13245e.f74451A != 0) {
                            this.f74423o = false;
                        }
                    } else if (c13245e.f74543x != 0 || c13245e.f74455C != 0 || c13245e.f74457D != 0) {
                        this.f74423o = false;
                    }
                    if (c13245e.f74508f0 != LlmConfig.TEMPERATURE_MIN) {
                        this.f74423o = false;
                        this.f74429u = true;
                    }
                }
            }
            if (c13245e2 != c13245e) {
                c13245e2.f74482P0[this.f74424p] = c13245e;
            }
            C13244d c13244d = c13245e.f74495Y[i10 + 1].f74436f;
            if (c13244d != null) {
                C13245e c13245e5 = c13244d.f74434d;
                C13244d c13244d2 = c13245e5.f74495Y[i10].f74436f;
                if (c13244d2 != null && c13244d2.f74434d == c13245e) {
                    c13245e3 = c13245e5;
                }
            }
            if (c13245e3 == null) {
                c13245e3 = c13245e;
                z10 = true;
            }
            c13245e2 = c13245e;
            c13245e = c13245e3;
        }
        C13245e c13245e6 = this.f74410b;
        if (c13245e6 != null) {
            this.f74421m -= c13245e6.f74495Y[i10].m71051f();
        }
        C13245e c13245e7 = this.f74412d;
        if (c13245e7 != null) {
            this.f74421m -= c13245e7.f74495Y[i10 + 1].m71051f();
        }
        this.f74411c = c13245e;
        if (this.f74424p == 0 && this.f74425q) {
            this.f74413e = c13245e;
        } else {
            this.f74413e = this.f74409a;
        }
        this.f74428t = this.f74427s && this.f74426r;
    }
}
