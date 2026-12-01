package p319f1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import p294e1.C13241a;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13248h;

/* JADX INFO: renamed from: f1.h */
/* JADX INFO: loaded from: classes.dex */
public class C13477h {

    /* JADX INFO: renamed from: a */
    public static C13471b.a f75485a = new C13471b.a();

    /* JADX INFO: renamed from: b */
    public static int f75486b = 0;

    /* JADX INFO: renamed from: c */
    public static int f75487c = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m72137a(int i10, C13245e c13245e) {
        C13245e.b bVar;
        C13245e.b bVar2;
        C13245e.b bVarM71072C = c13245e.m71072C();
        C13245e.b bVarM71110V = c13245e.m71110V();
        C13246f c13246f = c13245e.m71092M() != null ? (C13246f) c13245e.m71092M() : null;
        if (c13246f != null) {
            c13246f.m71072C();
            C13245e.b bVar3 = C13245e.b.FIXED;
        }
        if (c13246f != null) {
            c13246f.m71110V();
            C13245e.b bVar4 = C13245e.b.FIXED;
        }
        C13245e.b bVar5 = C13245e.b.FIXED;
        boolean z10 = bVarM71072C == bVar5 || c13245e.mo71037p0() || bVarM71072C == C13245e.b.WRAP_CONTENT || (bVarM71072C == (bVar2 = C13245e.b.MATCH_CONSTRAINT) && c13245e.f74541w == 0 && c13245e.f74508f0 == LlmConfig.TEMPERATURE_MIN && c13245e.m71124c0(0)) || (bVarM71072C == bVar2 && c13245e.f74541w == 1 && c13245e.m71133f0(0, c13245e.m71116Y()));
        boolean z11 = bVarM71110V == bVar5 || c13245e.mo71038q0() || bVarM71110V == C13245e.b.WRAP_CONTENT || (bVarM71110V == (bVar = C13245e.b.MATCH_CONSTRAINT) && c13245e.f74543x == 0 && c13245e.f74508f0 == LlmConfig.TEMPERATURE_MIN && c13245e.m71124c0(1)) || (bVarM71110V == bVar && c13245e.f74543x == 1 && c13245e.m71133f0(1, c13245e.m71184z()));
        if (c13245e.f74508f0 <= LlmConfig.TEMPERATURE_MIN || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m72138b(int i10, C13245e c13245e, C13471b.b bVar, boolean z10) {
        C13244d c13244d;
        C13244d c13244d2;
        C13244d c13244d3;
        C13244d c13244d4;
        if (c13245e.m71140i0()) {
            return;
        }
        boolean z11 = true;
        f75486b++;
        if (!(c13245e instanceof C13246f) && c13245e.m71157o0()) {
            int i11 = i10 + 1;
            if (m72137a(i11, c13245e)) {
                C13246f.m71187Y1(i11, c13245e, bVar, new C13471b.a(), C13471b.a.f75439k);
            }
        }
        C13244d c13244dMo71161q = c13245e.mo71161q(C13244d.a.LEFT);
        C13244d c13244dMo71161q2 = c13245e.mo71161q(C13244d.a.RIGHT);
        int iM71050e = c13244dMo71161q.m71050e();
        int iM71050e2 = c13244dMo71161q2.m71050e();
        if (c13244dMo71161q.m71049d() != null && c13244dMo71161q.m71059n()) {
            Iterator<C13244d> it = c13244dMo71161q.m71049d().iterator();
            while (it.hasNext()) {
                C13244d next = it.next();
                C13245e c13245e2 = next.f74434d;
                int i12 = i10 + 1;
                boolean zM72137a = m72137a(i12, c13245e2);
                if (c13245e2.m71157o0() && zM72137a) {
                    C13246f.m71187Y1(i12, c13245e2, bVar, new C13471b.a(), C13471b.a.f75439k);
                }
                boolean z12 = ((next == c13245e2.f74483Q && (c13244d4 = c13245e2.f74487S.f74436f) != null && c13244d4.m71059n()) || (next == c13245e2.f74487S && (c13244d3 = c13245e2.f74483Q.f74436f) != null && c13244d3.m71059n())) ? z11 : false;
                C13245e.b bVarM71072C = c13245e2.m71072C();
                C13245e.b bVar2 = C13245e.b.MATCH_CONSTRAINT;
                if (bVarM71072C != bVar2 || zM72137a) {
                    if (!c13245e2.m71157o0()) {
                        C13244d c13244d5 = c13245e2.f74483Q;
                        if (next == c13244d5 && c13245e2.f74487S.f74436f == null) {
                            int iM71051f = c13244d5.m71051f() + iM71050e;
                            c13245e2.m71089K0(iM71051f, c13245e2.m71116Y() + iM71051f);
                            m72138b(i12, c13245e2, bVar, z10);
                        } else {
                            C13244d c13244d6 = c13245e2.f74487S;
                            if (next == c13244d6 && c13244d5.f74436f == null) {
                                int iM71051f2 = iM71050e - c13244d6.m71051f();
                                c13245e2.m71089K0(iM71051f2 - c13245e2.m71116Y(), iM71051f2);
                                m72138b(i12, c13245e2, bVar, z10);
                            } else if (z12 && !c13245e2.m71146k0()) {
                                m72140d(i12, bVar, c13245e2, z10);
                            }
                        }
                    }
                } else if (c13245e2.m71072C() == bVar2 && c13245e2.f74451A >= 0 && c13245e2.f74547z >= 0 && ((c13245e2.m71114X() == 8 || (c13245e2.f74541w == 0 && c13245e2.m71180x() == LlmConfig.TEMPERATURE_MIN)) && !c13245e2.m71146k0() && !c13245e2.m71154n0() && z12 && !c13245e2.m71146k0())) {
                    m72141e(i12, c13245e, bVar, c13245e2, z10);
                }
                z11 = z11;
            }
        }
        boolean z13 = z11;
        if (c13245e instanceof C13248h) {
            return;
        }
        if (c13244dMo71161q2.m71049d() != null && c13244dMo71161q2.m71059n()) {
            Iterator<C13244d> it2 = c13244dMo71161q2.m71049d().iterator();
            while (it2.hasNext()) {
                C13244d next2 = it2.next();
                C13245e c13245e3 = next2.f74434d;
                int i13 = i10 + 1;
                boolean zM72137a2 = m72137a(i13, c13245e3);
                if (c13245e3.m71157o0() && zM72137a2) {
                    C13246f.m71187Y1(i13, c13245e3, bVar, new C13471b.a(), C13471b.a.f75439k);
                }
                boolean z14 = ((next2 == c13245e3.f74483Q && (c13244d2 = c13245e3.f74487S.f74436f) != null && c13244d2.m71059n()) || (next2 == c13245e3.f74487S && (c13244d = c13245e3.f74483Q.f74436f) != null && c13244d.m71059n())) ? z13 : false;
                C13245e.b bVarM71072C2 = c13245e3.m71072C();
                C13245e.b bVar3 = C13245e.b.MATCH_CONSTRAINT;
                if (bVarM71072C2 != bVar3 || zM72137a2) {
                    if (!c13245e3.m71157o0()) {
                        C13244d c13244d7 = c13245e3.f74483Q;
                        if (next2 == c13244d7 && c13245e3.f74487S.f74436f == null) {
                            int iM71051f3 = c13244d7.m71051f() + iM71050e2;
                            c13245e3.m71089K0(iM71051f3, c13245e3.m71116Y() + iM71051f3);
                            m72138b(i13, c13245e3, bVar, z10);
                        } else {
                            C13244d c13244d8 = c13245e3.f74487S;
                            if (next2 == c13244d8 && c13244d7.f74436f == null) {
                                int iM71051f4 = iM71050e2 - c13244d8.m71051f();
                                c13245e3.m71089K0(iM71051f4 - c13245e3.m71116Y(), iM71051f4);
                                m72138b(i13, c13245e3, bVar, z10);
                            } else if (z14 && !c13245e3.m71146k0()) {
                                m72140d(i13, bVar, c13245e3, z10);
                            }
                        }
                    }
                } else if (c13245e3.m71072C() == bVar3 && c13245e3.f74451A >= 0 && c13245e3.f74547z >= 0 && (c13245e3.m71114X() == 8 || (c13245e3.f74541w == 0 && c13245e3.m71180x() == LlmConfig.TEMPERATURE_MIN))) {
                    if (!c13245e3.m71146k0() && !c13245e3.m71154n0() && z14 && !c13245e3.m71146k0()) {
                        m72141e(i13, c13245e, bVar, c13245e3, z10);
                    }
                }
            }
        }
        c13245e.m71167s0();
    }

    /* JADX INFO: renamed from: c */
    public static void m72139c(int i10, C13241a c13241a, C13471b.b bVar, int i11, boolean z10) {
        if (c13241a.m71039y1()) {
            if (i11 == 0) {
                m72138b(i10 + 1, c13241a, bVar, z10);
            } else {
                m72145i(i10 + 1, c13241a, bVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m72140d(int i10, C13471b.b bVar, C13245e c13245e, boolean z10) {
        float fM71068A = c13245e.m71068A();
        int iM71050e = c13245e.f74483Q.f74436f.m71050e();
        int iM71050e2 = c13245e.f74487S.f74436f.m71050e();
        int iM71051f = c13245e.f74483Q.m71051f() + iM71050e;
        int iM71051f2 = iM71050e2 - c13245e.f74487S.m71051f();
        if (iM71050e == iM71050e2) {
            fM71068A = 0.5f;
        } else {
            iM71050e = iM71051f;
            iM71050e2 = iM71051f2;
        }
        int iM71116Y = c13245e.m71116Y();
        int i11 = (iM71050e2 - iM71050e) - iM71116Y;
        if (iM71050e > iM71050e2) {
            i11 = (iM71050e - iM71050e2) - iM71116Y;
        }
        int i12 = ((int) (i11 > 0 ? (fM71068A * i11) + 0.5f : fM71068A * i11)) + iM71050e;
        int i13 = i12 + iM71116Y;
        if (iM71050e > iM71050e2) {
            i13 = i12 - iM71116Y;
        }
        c13245e.m71089K0(i12, i13);
        m72138b(i10 + 1, c13245e, bVar, z10);
    }

    /* JADX INFO: renamed from: e */
    public static void m72141e(int i10, C13245e c13245e, C13471b.b bVar, C13245e c13245e2, boolean z10) {
        float fM71068A = c13245e2.m71068A();
        int iM71050e = c13245e2.f74483Q.f74436f.m71050e() + c13245e2.f74483Q.m71051f();
        int iM71050e2 = c13245e2.f74487S.f74436f.m71050e() - c13245e2.f74487S.m71051f();
        if (iM71050e2 >= iM71050e) {
            int iM71116Y = c13245e2.m71116Y();
            if (c13245e2.m71114X() != 8) {
                int i11 = c13245e2.f74541w;
                if (i11 == 2) {
                    iM71116Y = (int) (c13245e2.m71068A() * 0.5f * (c13245e instanceof C13246f ? c13245e.m71116Y() : c13245e.m71092M().m71116Y()));
                } else if (i11 == 0) {
                    iM71116Y = iM71050e2 - iM71050e;
                }
                iM71116Y = Math.max(c13245e2.f74547z, iM71116Y);
                int i12 = c13245e2.f74451A;
                if (i12 > 0) {
                    iM71116Y = Math.min(i12, iM71116Y);
                }
            }
            int i13 = iM71050e + ((int) ((fM71068A * ((iM71050e2 - iM71050e) - iM71116Y)) + 0.5f));
            c13245e2.m71089K0(i13, iM71116Y + i13);
            m72138b(i10 + 1, c13245e2, bVar, z10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m72142f(int i10, C13471b.b bVar, C13245e c13245e) {
        float fM71106T = c13245e.m71106T();
        int iM71050e = c13245e.f74485R.f74436f.m71050e();
        int iM71050e2 = c13245e.f74489T.f74436f.m71050e();
        int iM71051f = c13245e.f74485R.m71051f() + iM71050e;
        int iM71051f2 = iM71050e2 - c13245e.f74489T.m71051f();
        if (iM71050e == iM71050e2) {
            fM71106T = 0.5f;
        } else {
            iM71050e = iM71051f;
            iM71050e2 = iM71051f2;
        }
        int iM71184z = c13245e.m71184z();
        int i11 = (iM71050e2 - iM71050e) - iM71184z;
        if (iM71050e > iM71050e2) {
            i11 = (iM71050e - iM71050e2) - iM71184z;
        }
        int i12 = (int) (i11 > 0 ? (fM71106T * i11) + 0.5f : fM71106T * i11);
        int i13 = iM71050e + i12;
        int i14 = i13 + iM71184z;
        if (iM71050e > iM71050e2) {
            i13 = iM71050e - i12;
            i14 = i13 - iM71184z;
        }
        c13245e.m71095N0(i13, i14);
        m72145i(i10 + 1, c13245e, bVar);
    }

    /* JADX INFO: renamed from: g */
    public static void m72143g(int i10, C13245e c13245e, C13471b.b bVar, C13245e c13245e2) {
        float fM71106T = c13245e2.m71106T();
        int iM71050e = c13245e2.f74485R.f74436f.m71050e() + c13245e2.f74485R.m71051f();
        int iM71050e2 = c13245e2.f74489T.f74436f.m71050e() - c13245e2.f74489T.m71051f();
        if (iM71050e2 >= iM71050e) {
            int iM71184z = c13245e2.m71184z();
            if (c13245e2.m71114X() != 8) {
                int i11 = c13245e2.f74543x;
                if (i11 == 2) {
                    iM71184z = (int) (fM71106T * 0.5f * (c13245e instanceof C13246f ? c13245e.m71184z() : c13245e.m71092M().m71184z()));
                } else if (i11 == 0) {
                    iM71184z = iM71050e2 - iM71050e;
                }
                iM71184z = Math.max(c13245e2.f74455C, iM71184z);
                int i12 = c13245e2.f74457D;
                if (i12 > 0) {
                    iM71184z = Math.min(i12, iM71184z);
                }
            }
            int i13 = iM71050e + ((int) ((fM71106T * ((iM71050e2 - iM71050e) - iM71184z)) + 0.5f));
            c13245e2.m71095N0(i13, iM71184z + i13);
            m72145i(i10 + 1, c13245e2, bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m72144h(C13246f c13246f, C13471b.b bVar) {
        C13245e.b bVarM71072C = c13246f.m71072C();
        C13245e.b bVarM71110V = c13246f.m71110V();
        f75486b = 0;
        f75487c = 0;
        c13246f.m71183y0();
        ArrayList<C13245e> arrayListM71317w1 = c13246f.m71317w1();
        int size = arrayListM71317w1.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayListM71317w1.get(i10).m71183y0();
        }
        boolean zM71209V1 = c13246f.m71209V1();
        if (bVarM71072C == C13245e.b.FIXED) {
            c13246f.m71089K0(0, c13246f.m71116Y());
        } else {
            c13246f.m71091L0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C13245e c13245e = arrayListM71317w1.get(i11);
            if (c13245e instanceof C13248h) {
                C13248h c13248h = (C13248h) c13245e;
                if (c13248h.m71285x1() == 1) {
                    if (c13248h.m71286y1() != -1) {
                        c13248h.m71279B1(c13248h.m71286y1());
                    } else if (c13248h.m71287z1() != -1 && c13246f.mo71037p0()) {
                        c13248h.m71279B1(c13246f.m71116Y() - c13248h.m71287z1());
                    } else if (c13246f.mo71037p0()) {
                        c13248h.m71279B1((int) ((c13248h.m71278A1() * c13246f.m71116Y()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((c13245e instanceof C13241a) && ((C13241a) c13245e).m71029C1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                C13245e c13245e2 = arrayListM71317w1.get(i12);
                if (c13245e2 instanceof C13248h) {
                    C13248h c13248h2 = (C13248h) c13245e2;
                    if (c13248h2.m71285x1() == 1) {
                        m72138b(0, c13248h2, bVar, zM71209V1);
                    }
                }
            }
        }
        m72138b(0, c13246f, bVar, zM71209V1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                C13245e c13245e3 = arrayListM71317w1.get(i13);
                if (c13245e3 instanceof C13241a) {
                    C13241a c13241a = (C13241a) c13245e3;
                    if (c13241a.m71029C1() == 0) {
                        m72139c(0, c13241a, bVar, 0, zM71209V1);
                    }
                }
            }
        }
        if (bVarM71110V == C13245e.b.FIXED) {
            c13246f.m71095N0(0, c13246f.m71184z());
        } else {
            c13246f.m71093M0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            C13245e c13245e4 = arrayListM71317w1.get(i14);
            if (c13245e4 instanceof C13248h) {
                C13248h c13248h3 = (C13248h) c13245e4;
                if (c13248h3.m71285x1() == 0) {
                    if (c13248h3.m71286y1() != -1) {
                        c13248h3.m71279B1(c13248h3.m71286y1());
                    } else if (c13248h3.m71287z1() != -1 && c13246f.mo71038q0()) {
                        c13248h3.m71279B1(c13246f.m71184z() - c13248h3.m71287z1());
                    } else if (c13246f.mo71038q0()) {
                        c13248h3.m71279B1((int) ((c13248h3.m71278A1() * c13246f.m71184z()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((c13245e4 instanceof C13241a) && ((C13241a) c13245e4).m71029C1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                C13245e c13245e5 = arrayListM71317w1.get(i15);
                if (c13245e5 instanceof C13248h) {
                    C13248h c13248h4 = (C13248h) c13245e5;
                    if (c13248h4.m71285x1() == 0) {
                        m72145i(1, c13248h4, bVar);
                    }
                }
            }
        }
        m72145i(0, c13246f, bVar);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                C13245e c13245e6 = arrayListM71317w1.get(i16);
                if (c13245e6 instanceof C13241a) {
                    C13241a c13241a2 = (C13241a) c13245e6;
                    if (c13241a2.m71029C1() == 1) {
                        m72139c(0, c13241a2, bVar, 1, zM71209V1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            C13245e c13245e7 = arrayListM71317w1.get(i17);
            if (c13245e7.m71157o0() && m72137a(0, c13245e7)) {
                C13246f.m71187Y1(0, c13245e7, bVar, f75485a, C13471b.a.f75439k);
                if (!(c13245e7 instanceof C13248h)) {
                    m72138b(0, c13245e7, bVar, zM71209V1);
                    m72145i(0, c13245e7, bVar);
                } else if (((C13248h) c13245e7).m71285x1() == 0) {
                    m72145i(0, c13245e7, bVar);
                } else {
                    m72138b(0, c13245e7, bVar, zM71209V1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m72145i(int i10, C13245e c13245e, C13471b.b bVar) {
        C13244d c13244d;
        C13244d c13244d2;
        C13244d c13244d3;
        C13244d c13244d4;
        if (c13245e.m71164r0()) {
            return;
        }
        boolean z10 = true;
        f75487c++;
        if (!(c13245e instanceof C13246f) && c13245e.m71157o0()) {
            int i11 = i10 + 1;
            if (m72137a(i11, c13245e)) {
                C13246f.m71187Y1(i11, c13245e, bVar, new C13471b.a(), C13471b.a.f75439k);
            }
        }
        C13244d c13244dMo71161q = c13245e.mo71161q(C13244d.a.TOP);
        C13244d c13244dMo71161q2 = c13245e.mo71161q(C13244d.a.BOTTOM);
        int iM71050e = c13244dMo71161q.m71050e();
        int iM71050e2 = c13244dMo71161q2.m71050e();
        if (c13244dMo71161q.m71049d() != null && c13244dMo71161q.m71059n()) {
            Iterator<C13244d> it = c13244dMo71161q.m71049d().iterator();
            while (it.hasNext()) {
                C13244d next = it.next();
                C13245e c13245e2 = next.f74434d;
                int i12 = i10 + 1;
                boolean zM72137a = m72137a(i12, c13245e2);
                if (c13245e2.m71157o0() && zM72137a) {
                    C13246f.m71187Y1(i12, c13245e2, bVar, new C13471b.a(), C13471b.a.f75439k);
                }
                boolean z11 = ((next == c13245e2.f74485R && (c13244d4 = c13245e2.f74489T.f74436f) != null && c13244d4.m71059n()) || (next == c13245e2.f74489T && (c13244d3 = c13245e2.f74485R.f74436f) != null && c13244d3.m71059n())) ? z10 : false;
                C13245e.b bVarM71110V = c13245e2.m71110V();
                boolean z12 = z10;
                C13245e.b bVar2 = C13245e.b.MATCH_CONSTRAINT;
                if (bVarM71110V != bVar2 || zM72137a) {
                    if (!c13245e2.m71157o0()) {
                        C13244d c13244d5 = c13245e2.f74485R;
                        if (next == c13244d5 && c13245e2.f74489T.f74436f == null) {
                            int iM71051f = c13244d5.m71051f() + iM71050e;
                            c13245e2.m71095N0(iM71051f, c13245e2.m71184z() + iM71051f);
                            m72145i(i12, c13245e2, bVar);
                        } else {
                            C13244d c13244d6 = c13245e2.f74489T;
                            if (next == c13244d6 && c13244d5.f74436f == null) {
                                int iM71051f2 = iM71050e - c13244d6.m71051f();
                                c13245e2.m71095N0(iM71051f2 - c13245e2.m71184z(), iM71051f2);
                                m72145i(i12, c13245e2, bVar);
                            } else if (z11 && !c13245e2.m71152m0()) {
                                m72142f(i12, bVar, c13245e2);
                            }
                        }
                    }
                } else if (c13245e2.m71110V() == bVar2 && c13245e2.f74457D >= 0 && c13245e2.f74455C >= 0 && ((c13245e2.m71114X() == 8 || (c13245e2.f74543x == 0 && c13245e2.m71180x() == LlmConfig.TEMPERATURE_MIN)) && !c13245e2.m71152m0() && !c13245e2.m71154n0() && z11 && !c13245e2.m71152m0())) {
                    m72143g(i12, c13245e, bVar, c13245e2);
                }
                z10 = z12;
            }
        }
        boolean z13 = z10;
        if (c13245e instanceof C13248h) {
            return;
        }
        if (c13244dMo71161q2.m71049d() != null && c13244dMo71161q2.m71059n()) {
            Iterator<C13244d> it2 = c13244dMo71161q2.m71049d().iterator();
            while (it2.hasNext()) {
                C13244d next2 = it2.next();
                C13245e c13245e3 = next2.f74434d;
                int i13 = i10 + 1;
                boolean zM72137a2 = m72137a(i13, c13245e3);
                if (c13245e3.m71157o0() && zM72137a2) {
                    C13246f.m71187Y1(i13, c13245e3, bVar, new C13471b.a(), C13471b.a.f75439k);
                }
                boolean z14 = ((next2 == c13245e3.f74485R && (c13244d2 = c13245e3.f74489T.f74436f) != null && c13244d2.m71059n()) || (next2 == c13245e3.f74489T && (c13244d = c13245e3.f74485R.f74436f) != null && c13244d.m71059n())) ? z13 : false;
                C13245e.b bVarM71110V2 = c13245e3.m71110V();
                C13245e.b bVar3 = C13245e.b.MATCH_CONSTRAINT;
                if (bVarM71110V2 != bVar3 || zM72137a2) {
                    if (!c13245e3.m71157o0()) {
                        C13244d c13244d7 = c13245e3.f74485R;
                        if (next2 == c13244d7 && c13245e3.f74489T.f74436f == null) {
                            int iM71051f3 = c13244d7.m71051f() + iM71050e2;
                            c13245e3.m71095N0(iM71051f3, c13245e3.m71184z() + iM71051f3);
                            m72145i(i13, c13245e3, bVar);
                        } else {
                            C13244d c13244d8 = c13245e3.f74489T;
                            if (next2 == c13244d8 && c13244d7.f74436f == null) {
                                int iM71051f4 = iM71050e2 - c13244d8.m71051f();
                                c13245e3.m71095N0(iM71051f4 - c13245e3.m71184z(), iM71051f4);
                                m72145i(i13, c13245e3, bVar);
                            } else if (z14 && !c13245e3.m71152m0()) {
                                m72142f(i13, bVar, c13245e3);
                            }
                        }
                    }
                } else if (c13245e3.m71110V() == bVar3 && c13245e3.f74457D >= 0 && c13245e3.f74455C >= 0 && (c13245e3.m71114X() == 8 || (c13245e3.f74543x == 0 && c13245e3.m71180x() == LlmConfig.TEMPERATURE_MIN))) {
                    if (!c13245e3.m71152m0() && !c13245e3.m71154n0() && z14 && !c13245e3.m71152m0()) {
                        m72143g(i13, c13245e, bVar, c13245e3);
                    }
                }
            }
        }
        C13244d c13244dMo71161q3 = c13245e.mo71161q(C13244d.a.BASELINE);
        if (c13244dMo71161q3.m71049d() != null && c13244dMo71161q3.m71059n()) {
            int iM71050e3 = c13244dMo71161q3.m71050e();
            for (C13244d c13244d9 : c13244dMo71161q3.m71049d()) {
                C13245e c13245e4 = c13244d9.f74434d;
                int i14 = i10 + 1;
                boolean zM72137a3 = m72137a(i14, c13245e4);
                if (c13245e4.m71157o0() && zM72137a3) {
                    C13246f.m71187Y1(i14, c13245e4, bVar, new C13471b.a(), C13471b.a.f75439k);
                }
                if (c13245e4.m71110V() != C13245e.b.MATCH_CONSTRAINT || zM72137a3) {
                    if (!c13245e4.m71157o0() && c13244d9 == c13245e4.f74491U) {
                        c13245e4.m71087J0(c13244d9.m71051f() + iM71050e3);
                        m72145i(i14, c13245e4, bVar);
                    }
                }
            }
        }
        c13245e.m71170t0();
    }
}
