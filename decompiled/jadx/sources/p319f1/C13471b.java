package p319f1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p023b1.C1450d;
import p294e1.C13241a;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13248h;
import p294e1.C13251k;
import p294e1.C13253m;
import p294e1.InterfaceC13249i;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: loaded from: classes.dex */
public class C13471b {

    /* JADX INFO: renamed from: a */
    public final ArrayList<C13245e> f75436a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public a f75437b = new a();

    /* JADX INFO: renamed from: c */
    public C13246f f75438c;

    /* JADX INFO: renamed from: f1.b$a */
    public static class a {

        /* JADX INFO: renamed from: k */
        public static int f75439k = 0;

        /* JADX INFO: renamed from: l */
        public static int f75440l = 1;

        /* JADX INFO: renamed from: m */
        public static int f75441m = 2;

        /* JADX INFO: renamed from: a */
        public C13245e.b f75442a;

        /* JADX INFO: renamed from: b */
        public C13245e.b f75443b;

        /* JADX INFO: renamed from: c */
        public int f75444c;

        /* JADX INFO: renamed from: d */
        public int f75445d;

        /* JADX INFO: renamed from: e */
        public int f75446e;

        /* JADX INFO: renamed from: f */
        public int f75447f;

        /* JADX INFO: renamed from: g */
        public int f75448g;

        /* JADX INFO: renamed from: h */
        public boolean f75449h;

        /* JADX INFO: renamed from: i */
        public boolean f75450i;

        /* JADX INFO: renamed from: j */
        public int f75451j;
    }

    /* JADX INFO: renamed from: f1.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3530a();

        /* JADX INFO: renamed from: b */
        void mo3531b(C13245e c13245e, a aVar);
    }

    public C13471b(C13246f c13246f) {
        this.f75438c = c13246f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72105a(b bVar, C13245e c13245e, int i10) {
        this.f75437b.f75442a = c13245e.m71072C();
        this.f75437b.f75443b = c13245e.m71110V();
        this.f75437b.f75444c = c13245e.m71116Y();
        this.f75437b.f75445d = c13245e.m71184z();
        a aVar = this.f75437b;
        aVar.f75450i = false;
        aVar.f75451j = i10;
        C13245e.b bVar2 = aVar.f75442a;
        C13245e.b bVar3 = C13245e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f75443b == bVar3;
        boolean z12 = z10 && c13245e.f74508f0 > LlmConfig.TEMPERATURE_MIN;
        boolean z13 = z11 && c13245e.f74508f0 > LlmConfig.TEMPERATURE_MIN;
        if (z12 && c13245e.f74545y[0] == 4) {
            aVar.f75442a = C13245e.b.FIXED;
        }
        if (z13 && c13245e.f74545y[1] == 4) {
            aVar.f75443b = C13245e.b.FIXED;
        }
        bVar.mo3531b(c13245e, aVar);
        c13245e.m71160p1(this.f75437b.f75446e);
        c13245e.m71101Q0(this.f75437b.f75447f);
        c13245e.m71099P0(this.f75437b.f75449h);
        c13245e.m71079F0(this.f75437b.f75448g);
        a aVar2 = this.f75437b;
        aVar2.f75451j = a.f75439k;
        return aVar2.f75450i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
      0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public final void m72106b(C13246f c13246f) {
        boolean z10;
        C13481l c13481l;
        C13483n c13483n;
        int size = c13246f.f74653V0.size();
        boolean zM71212Z1 = c13246f.m71212Z1(64);
        b bVarM71202O1 = c13246f.m71202O1();
        for (int i10 = 0; i10 < size; i10++) {
            C13245e c13245e = c13246f.f74653V0.get(i10);
            if (!(c13245e instanceof C13248h) && !(c13245e instanceof C13241a) && !c13245e.m71154n0() && (!zM71212Z1 || (c13481l = c13245e.f74505e) == null || (c13483n = c13245e.f74507f) == null || !c13481l.f75519e.f75472j || !c13483n.f75519e.f75472j)) {
                C13245e.b bVarM71178w = c13245e.m71178w(0);
                C13245e.b bVarM71178w2 = c13245e.m71178w(1);
                C13245e.b bVar = C13245e.b.MATCH_CONSTRAINT;
                boolean z11 = bVarM71178w == bVar && c13245e.f74541w != 1 && bVarM71178w2 == bVar && c13245e.f74543x != 1;
                if (!z11 && c13246f.m71212Z1(1) && !(c13245e instanceof C13253m)) {
                    if (bVarM71178w == bVar && c13245e.f74541w == 0 && bVarM71178w2 != bVar && !c13245e.m71146k0()) {
                        z11 = true;
                    }
                    if (bVarM71178w2 == bVar && c13245e.f74543x == 0 && bVarM71178w != bVar && !c13245e.m71146k0()) {
                        z11 = true;
                    }
                    z10 = (!(bVarM71178w == bVar || bVarM71178w2 == bVar) || c13245e.f74508f0 <= LlmConfig.TEMPERATURE_MIN) ? z11 : true;
                }
                if (!z10) {
                    m72105a(bVarM71202O1, c13245e, a.f75439k);
                }
            }
        }
        bVarM71202O1.mo3530a();
    }

    /* JADX INFO: renamed from: c */
    public final void m72107c(C13246f c13246f, String str, int i10, int i11, int i12) {
        c13246f.getClass();
        int iM71088K = c13246f.m71088K();
        int iM71086J = c13246f.m71086J();
        c13246f.m71134f1(0);
        c13246f.m71131e1(0);
        c13246f.m71160p1(i11);
        c13246f.m71101Q0(i12);
        c13246f.m71134f1(iM71088K);
        c13246f.m71131e1(iM71086J);
        this.f75438c.m71216d2(i10);
        this.f75438c.mo71220x1();
    }

    /* JADX INFO: renamed from: d */
    public long m72108d(C13246f c13246f, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean zM71200M1;
        int i19;
        int i20;
        int i21;
        boolean z10;
        int i22;
        boolean z11;
        C13471b c13471b = this;
        b bVarM71202O1 = c13246f.m71202O1();
        int size = c13246f.f74653V0.size();
        int iM71116Y = c13246f.m71116Y();
        int iM71184z = c13246f.m71184z();
        boolean zM71294b = C13251k.m71294b(i10, 128);
        boolean z12 = zM71294b || C13251k.m71294b(i10, 64);
        if (z12) {
            for (int i23 = 0; i23 < size; i23++) {
                C13245e c13245e = c13246f.f74653V0.get(i23);
                C13245e.b bVarM71072C = c13245e.m71072C();
                C13245e.b bVar = C13245e.b.MATCH_CONSTRAINT;
                boolean z13 = (bVarM71072C == bVar) && (c13245e.m71110V() == bVar) && c13245e.m71180x() > LlmConfig.TEMPERATURE_MIN;
                if ((c13245e.m71146k0() && z13) || ((c13245e.m71152m0() && z13) || (c13245e instanceof C13253m) || c13245e.m71146k0() || c13245e.m71152m0())) {
                    z12 = false;
                    break;
                }
            }
        }
        if (z12) {
            boolean z14 = C1450d.f6643s;
        }
        boolean z15 = z12 & ((i13 == 1073741824 && i15 == 1073741824) || zM71294b);
        int i24 = 2;
        if (z15) {
            int iMin = Math.min(c13246f.m71084I(), i14);
            int iMin2 = Math.min(c13246f.m71082H(), i16);
            if (i13 == 1073741824 && c13246f.m71116Y() != iMin) {
                c13246f.m71160p1(iMin);
                c13246f.m71206S1();
            }
            if (i15 == 1073741824 && c13246f.m71184z() != iMin2) {
                c13246f.m71101Q0(iMin2);
                c13246f.m71206S1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zM71200M1 = c13246f.m71198K1(zM71294b);
                i19 = 2;
            } else {
                boolean zM71199L1 = c13246f.m71199L1(zM71294b);
                if (i13 == 1073741824) {
                    zM71199L1 &= c13246f.m71200M1(zM71294b, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zM71200M1 = c13246f.m71200M1(zM71294b, 1) & zM71199L1;
                    i19++;
                } else {
                    zM71200M1 = zM71199L1;
                }
            }
            if (zM71200M1) {
                c13246f.mo71174u1(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zM71200M1 = false;
            i19 = 0;
        }
        if (zM71200M1 && i19 == 2) {
            return 0L;
        }
        int iM71203P1 = c13246f.m71203P1();
        if (size > 0) {
            m72106b(c13246f);
        }
        m72109e(c13246f);
        int size2 = c13471b.f75436a.size();
        if (size > 0) {
            c13471b.m72107c(c13246f, "First pass", 0, iM71116Y, iM71184z);
            i20 = iM71116Y;
            i21 = iM71184z;
        } else {
            i20 = iM71116Y;
            i21 = iM71184z;
        }
        if (size2 > 0) {
            C13245e.b bVarM71072C2 = c13246f.m71072C();
            C13245e.b bVar2 = C13245e.b.WRAP_CONTENT;
            boolean z16 = bVarM71072C2 == bVar2;
            boolean z17 = c13246f.m71110V() == bVar2;
            int iMax = Math.max(c13246f.m71116Y(), c13471b.f75438c.m71088K());
            int iMax2 = Math.max(c13246f.m71184z(), c13471b.f75438c.m71086J());
            int i25 = 0;
            boolean zM71304K1 = false;
            while (i25 < size2) {
                C13245e c13245e2 = c13471b.f75436a.get(i25);
                if (c13245e2 instanceof C13253m) {
                    int iM71116Y2 = c13245e2.m71116Y();
                    int iM71184z2 = c13245e2.m71184z();
                    boolean zM72105a = c13471b.m72105a(bVarM71202O1, c13245e2, a.f75440l) | zM71304K1;
                    int iM71116Y3 = c13245e2.m71116Y();
                    int iM71184z3 = c13245e2.m71184z();
                    if (iM71116Y3 != iM71116Y2) {
                        c13245e2.m71160p1(iM71116Y3);
                        if (z16 && c13245e2.m71096O() > iMax) {
                            iMax = Math.max(iMax, c13245e2.m71096O() + c13245e2.mo71161q(C13244d.a.RIGHT).m71051f());
                        }
                        z11 = true;
                    } else {
                        z11 = zM72105a;
                    }
                    if (iM71184z3 != iM71184z2) {
                        c13245e2.m71101Q0(iM71184z3);
                        if (z17 && c13245e2.m71169t() > iMax2) {
                            iMax2 = Math.max(iMax2, c13245e2.m71169t() + c13245e2.mo71161q(C13244d.a.BOTTOM).m71051f());
                        }
                        z11 = true;
                    }
                    zM71304K1 = z11 | ((C13253m) c13245e2).m71304K1();
                }
                i25++;
                i20 = i20;
                i24 = 2;
            }
            int i26 = i20;
            int i27 = i24;
            int i28 = 0;
            while (i28 < i27) {
                int i29 = 0;
                while (i29 < size2) {
                    C13245e c13245e3 = c13471b.f75436a.get(i29);
                    if (((c13245e3 instanceof InterfaceC13249i) && !(c13245e3 instanceof C13253m)) || (c13245e3 instanceof C13248h) || c13245e3.m71114X() == 8 || ((z15 && c13245e3.f74505e.f75519e.f75472j && c13245e3.f74507f.f75519e.f75472j) || (c13245e3 instanceof C13253m))) {
                        z10 = z15;
                        i22 = size2;
                    } else {
                        int iM71116Y4 = c13245e3.m71116Y();
                        int iM71184z4 = c13245e3.m71184z();
                        z10 = z15;
                        int iM71163r = c13245e3.m71163r();
                        int i30 = a.f75440l;
                        i22 = size2;
                        if (i28 == 1) {
                            i30 = a.f75441m;
                        }
                        boolean zM72105a2 = c13471b.m72105a(bVarM71202O1, c13245e3, i30) | zM71304K1;
                        int iM71116Y5 = c13245e3.m71116Y();
                        int iM71184z5 = c13245e3.m71184z();
                        if (iM71116Y5 != iM71116Y4) {
                            c13245e3.m71160p1(iM71116Y5);
                            if (z16 && c13245e3.m71096O() > iMax) {
                                iMax = Math.max(iMax, c13245e3.m71096O() + c13245e3.mo71161q(C13244d.a.RIGHT).m71051f());
                            }
                            zM72105a2 = true;
                        }
                        if (iM71184z5 != iM71184z4) {
                            c13245e3.m71101Q0(iM71184z5);
                            if (z17 && c13245e3.m71169t() > iMax2) {
                                iMax2 = Math.max(iMax2, c13245e3.m71169t() + c13245e3.mo71161q(C13244d.a.BOTTOM).m71051f());
                            }
                            zM72105a2 = true;
                        }
                        zM71304K1 = (!c13245e3.m71122b0() || iM71163r == c13245e3.m71163r()) ? zM72105a2 : true;
                    }
                    i29++;
                    c13471b = this;
                    size2 = i22;
                    z15 = z10;
                }
                boolean z18 = z15;
                int i31 = size2;
                if (!zM71304K1) {
                    break;
                }
                i28++;
                m72107c(c13246f, "intermediate pass", i28, i26, i21);
                c13471b = this;
                size2 = i31;
                z15 = z18;
                i27 = 2;
                zM71304K1 = false;
            }
        }
        c13246f.m71215c2(iM71203P1);
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public void m72109e(C13246f c13246f) {
        this.f75436a.clear();
        int size = c13246f.f74653V0.size();
        for (int i10 = 0; i10 < size; i10++) {
            C13245e c13245e = c13246f.f74653V0.get(i10);
            C13245e.b bVarM71072C = c13245e.m71072C();
            C13245e.b bVar = C13245e.b.MATCH_CONSTRAINT;
            if (bVarM71072C == bVar || c13245e.m71110V() == bVar) {
                this.f75436a.add(c13245e);
            }
        }
        c13246f.m71206S1();
    }
}
