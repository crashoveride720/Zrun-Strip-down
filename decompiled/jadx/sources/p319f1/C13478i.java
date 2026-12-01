package p319f1;

import java.util.ArrayList;
import java.util.Iterator;
import p294e1.C13241a;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13247g;
import p294e1.C13248h;
import p294e1.C13250j;

/* JADX INFO: renamed from: f1.i */
/* JADX INFO: loaded from: classes.dex */
public class C13478i {
    /* JADX INFO: renamed from: a */
    public static C13484o m72146a(C13245e c13245e, int i10, ArrayList<C13484o> arrayList, C13484o c13484o) {
        int iM71292x1;
        int i11 = i10 == 0 ? c13245e.f74488S0 : c13245e.f74490T0;
        if (i11 != -1 && (c13484o == null || i11 != c13484o.m72161c())) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                C13484o c13484o2 = arrayList.get(i12);
                if (c13484o2.m72161c() == i11) {
                    if (c13484o != null) {
                        c13484o.m72165g(i10, c13484o2);
                        arrayList.remove(c13484o);
                    }
                    c13484o = c13484o2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return c13484o;
        }
        if (c13484o == null) {
            if ((c13245e instanceof C13250j) && (iM71292x1 = ((C13250j) c13245e).m71292x1(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    C13484o c13484o3 = arrayList.get(i13);
                    if (c13484o3.m72161c() == iM71292x1) {
                        c13484o = c13484o3;
                        break;
                    }
                }
            }
            if (c13484o == null) {
                c13484o = new C13484o(i10);
            }
            arrayList.add(c13484o);
        }
        if (c13484o.m72159a(c13245e)) {
            if (c13245e instanceof C13248h) {
                C13248h c13248h = (C13248h) c13245e;
                c13248h.m71284w1().m71048c(c13248h.m71285x1() == 0 ? 1 : 0, arrayList, c13484o);
            }
            if (i10 == 0) {
                c13245e.f74488S0 = c13484o.m72161c();
                c13245e.f74483Q.m71048c(i10, arrayList, c13484o);
                c13245e.f74487S.m71048c(i10, arrayList, c13484o);
            } else {
                c13245e.f74490T0 = c13484o.m72161c();
                c13245e.f74485R.m71048c(i10, arrayList, c13484o);
                c13245e.f74491U.m71048c(i10, arrayList, c13484o);
                c13245e.f74489T.m71048c(i10, arrayList, c13484o);
            }
            c13245e.f74494X.m71048c(i10, arrayList, c13484o);
        }
        return c13484o;
    }

    /* JADX INFO: renamed from: b */
    public static C13484o m72147b(ArrayList<C13484o> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C13484o c13484o = arrayList.get(i11);
            if (i10 == c13484o.m72161c()) {
                return c13484o;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0349  */
    /* JADX INFO: renamed from: c */
    public static boolean m72148c(C13246f c13246f, C13471b.b bVar) {
        C13484o c13484o;
        boolean z10;
        C13484o c13484o2;
        ArrayList<C13245e> arrayListM71317w1 = c13246f.m71317w1();
        int size = arrayListM71317w1.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C13245e c13245e = arrayListM71317w1.get(i11);
            if (!m72149d(c13246f.m71072C(), c13246f.m71110V(), c13245e.m71072C(), c13245e.m71110V()) || (c13245e instanceof C13247g)) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList<C13250j> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<C13250j> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            C13245e c13245e2 = arrayListM71317w1.get(i12);
            if (!m72149d(c13246f.m71072C(), c13246f.m71110V(), c13245e2.m71072C(), c13245e2.m71110V())) {
                C13246f.m71187Y1(i10, c13245e2, bVar, c13246f.f74584z1, C13471b.a.f75439k);
            }
            boolean z11 = c13245e2 instanceof C13248h;
            if (z11) {
                C13248h c13248h = (C13248h) c13245e2;
                if (c13248h.m71285x1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(c13248h);
                }
                if (c13248h.m71285x1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c13248h);
                }
            }
            if (c13245e2 instanceof C13250j) {
                if (c13245e2 instanceof C13241a) {
                    C13241a c13241a = (C13241a) c13245e2;
                    if (c13241a.m71029C1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c13241a);
                    }
                    if (c13241a.m71029C1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(c13241a);
                    }
                } else {
                    C13250j c13250j = (C13250j) c13245e2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(c13250j);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(c13250j);
                }
            }
            if (c13245e2.f74483Q.f74436f == null && c13245e2.f74487S.f74436f == null && !z11 && !(c13245e2 instanceof C13241a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(c13245e2);
            }
            if (c13245e2.f74485R.f74436f == null && c13245e2.f74489T.f74436f == null && c13245e2.f74491U.f74436f == null && !z11 && !(c13245e2 instanceof C13241a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(c13245e2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<C13484o> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m72146a((C13248h) it.next(), 0, arrayList7, null);
            }
        }
        C13484o c13484o3 = null;
        int i13 = 0;
        if (arrayList2 != null) {
            for (C13250j c13250j2 : arrayList2) {
                C13484o c13484oM72146a = m72146a(c13250j2, i13, arrayList7, c13484o3);
                c13250j2.m71291w1(arrayList7, i13, c13484oM72146a);
                c13484oM72146a.m72160b(arrayList7);
                c13484o3 = null;
                i13 = 0;
            }
        }
        C13244d c13244dMo71161q = c13246f.mo71161q(C13244d.a.LEFT);
        if (c13244dMo71161q.m71049d() != null) {
            Iterator<C13244d> it2 = c13244dMo71161q.m71049d().iterator();
            while (it2.hasNext()) {
                m72146a(it2.next().f74434d, 0, arrayList7, null);
            }
        }
        C13244d c13244dMo71161q2 = c13246f.mo71161q(C13244d.a.RIGHT);
        if (c13244dMo71161q2.m71049d() != null) {
            Iterator<C13244d> it3 = c13244dMo71161q2.m71049d().iterator();
            while (it3.hasNext()) {
                m72146a(it3.next().f74434d, 0, arrayList7, null);
            }
        }
        C13244d c13244dMo71161q3 = c13246f.mo71161q(C13244d.a.CENTER);
        if (c13244dMo71161q3.m71049d() != null) {
            Iterator<C13244d> it4 = c13244dMo71161q3.m71049d().iterator();
            while (it4.hasNext()) {
                m72146a(it4.next().f74434d, 0, arrayList7, null);
            }
        }
        C13484o c13484o4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                m72146a((C13245e) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                m72146a((C13248h) it6.next(), 1, arrayList7, null);
            }
        }
        int i14 = 1;
        if (arrayList4 != null) {
            for (C13250j c13250j3 : arrayList4) {
                C13484o c13484oM72146a2 = m72146a(c13250j3, i14, arrayList7, c13484o4);
                c13250j3.m71291w1(arrayList7, i14, c13484oM72146a2);
                c13484oM72146a2.m72160b(arrayList7);
                c13484o4 = null;
                i14 = 1;
            }
        }
        C13244d c13244dMo71161q4 = c13246f.mo71161q(C13244d.a.TOP);
        if (c13244dMo71161q4.m71049d() != null) {
            Iterator<C13244d> it7 = c13244dMo71161q4.m71049d().iterator();
            while (it7.hasNext()) {
                m72146a(it7.next().f74434d, 1, arrayList7, null);
            }
        }
        C13244d c13244dMo71161q5 = c13246f.mo71161q(C13244d.a.BASELINE);
        if (c13244dMo71161q5.m71049d() != null) {
            Iterator<C13244d> it8 = c13244dMo71161q5.m71049d().iterator();
            while (it8.hasNext()) {
                m72146a(it8.next().f74434d, 1, arrayList7, null);
            }
        }
        C13244d c13244dMo71161q6 = c13246f.mo71161q(C13244d.a.BOTTOM);
        if (c13244dMo71161q6.m71049d() != null) {
            Iterator<C13244d> it9 = c13244dMo71161q6.m71049d().iterator();
            while (it9.hasNext()) {
                m72146a(it9.next().f74434d, 1, arrayList7, null);
            }
        }
        C13244d c13244dMo71161q7 = c13246f.mo71161q(C13244d.a.CENTER);
        if (c13244dMo71161q7.m71049d() != null) {
            Iterator<C13244d> it10 = c13244dMo71161q7.m71049d().iterator();
            while (it10.hasNext()) {
                m72146a(it10.next().f74434d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                m72146a((C13245e) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            C13245e c13245e3 = arrayListM71317w1.get(i15);
            if (c13245e3.m71173u0()) {
                C13484o c13484oM72147b = m72147b(arrayList7, c13245e3.f74488S0);
                C13484o c13484oM72147b2 = m72147b(arrayList7, c13245e3.f74490T0);
                if (c13484oM72147b != null && c13484oM72147b2 != null) {
                    c13484oM72147b.m72165g(0, c13484oM72147b2);
                    c13484oM72147b2.m72167i(2);
                    arrayList7.remove(c13484oM72147b);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (c13246f.m71072C() == C13245e.b.WRAP_CONTENT) {
            c13484o = null;
            int i16 = 0;
            for (C13484o c13484o5 : arrayList7) {
                if (c13484o5.m72162d() != 1) {
                    c13484o5.m72166h(false);
                    int iM72164f = c13484o5.m72164f(c13246f.m71204Q1(), 0);
                    if (iM72164f > i16) {
                        c13484o = c13484o5;
                        i16 = iM72164f;
                    }
                }
            }
            if (c13484o != null) {
                c13246f.m71109U0(C13245e.b.FIXED);
                c13246f.m71160p1(i16);
                c13484o.m72166h(true);
            } else {
                c13484o = null;
            }
        } else {
            c13484o = null;
        }
        if (c13246f.m71110V() == C13245e.b.WRAP_CONTENT) {
            C13484o c13484o6 = null;
            int i17 = 0;
            for (C13484o c13484o7 : arrayList7) {
                if (c13484o7.m72162d() != 0) {
                    c13484o7.m72166h(false);
                    int iM72164f2 = c13484o7.m72164f(c13246f.m71204Q1(), 1);
                    if (iM72164f2 > i17) {
                        c13484o6 = c13484o7;
                        i17 = iM72164f2;
                    }
                }
            }
            z10 = true;
            if (c13484o6 != null) {
                c13246f.m71150l1(C13245e.b.FIXED);
                c13246f.m71101Q0(i17);
                c13484o6.m72166h(true);
                c13484o2 = c13484o6;
            }
            if (c13484o == null || c13484o2 != null) {
                return z10;
            }
            return false;
        }
        z10 = true;
        c13484o2 = null;
        if (c13484o == null) {
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m72149d(C13245e.b bVar, C13245e.b bVar2, C13245e.b bVar3, C13245e.b bVar4) {
        C13245e.b bVar5;
        C13245e.b bVar6;
        C13245e.b bVar7 = C13245e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = C13245e.b.WRAP_CONTENT) || (bVar3 == C13245e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = C13245e.b.WRAP_CONTENT) || (bVar4 == C13245e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
