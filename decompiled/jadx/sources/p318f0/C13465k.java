package p318f0;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1385k1;
import p038c0.C2067a;
import p038c0.C2069c;
import p038c0.C2070d;
import p401j0.C14713d;
import p484n0.C16371a;
import p484n0.C16373c;
import p484n0.C16374d;
import p484n0.InterfaceC16372b;
import p490n6.C16412h0;
import p742y.C20303h1;

/* JADX INFO: renamed from: f0.k */
/* JADX INFO: loaded from: classes.dex */
public class C13465k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1364f0 f75424a;

    /* JADX INFO: renamed from: b */
    public final int f75425b;

    /* JADX INFO: renamed from: c */
    public final int f75426c;

    /* JADX INFO: renamed from: d */
    public final Rational f75427d;

    /* JADX INFO: renamed from: e */
    public final C13466l f75428e;

    public C13465k(InterfaceC1364f0 interfaceC1364f0, Size size) {
        this.f75424a = interfaceC1364f0;
        this.f75425b = interfaceC1364f0.mo7282a();
        this.f75426c = interfaceC1364f0.mo7283d();
        Rational rationalM72083h = size != null ? m72083h(size) : m72084i(interfaceC1364f0);
        this.f75427d = rationalM72083h;
        this.f75428e = new C13466l(interfaceC1364f0, rationalM72083h);
    }

    /* JADX INFO: renamed from: a */
    public static LinkedHashMap<Rational, List<Size>> m72069a(List<Size> list, C16371a c16371a, Rational rational) {
        return m72070b(m72077o(list), c16371a, rational);
    }

    /* JADX INFO: renamed from: b */
    public static LinkedHashMap<Rational, List<Size>> m72070b(Map<Rational, List<Size>> map, C16371a c16371a, Rational rational) {
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        Rational rationalM72076n = m72076n(c16371a.m82465b(), z10);
        if (c16371a.m82464a() == 0) {
            Rational rationalM72076n2 = m72076n(c16371a.m82465b(), z10);
            for (Rational rational2 : new ArrayList(map.keySet())) {
                if (!rational2.equals(rationalM72076n2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new C2067a.a(rationalM72076n, rational));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, map.get(rational3));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    public static void m72071d(LinkedHashMap<Rational, List<Size>> linkedHashMap, Size size) {
        int iM76416b = C14713d.m76416b(size);
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = linkedHashMap.get(it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (C14713d.m76416b(size2) <= iM76416b) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<Size> m72072e(List<Size> list, InterfaceC16372b interfaceC16372b, int i10, int i11, int i12) {
        if (interfaceC16372b == null) {
            return list;
        }
        List<Size> listMo82466a = interfaceC16372b.mo82466a(new ArrayList(list), C2069c.m8846a(C2069c.m8847b(i10), i11, i12 == 1));
        if (list.containsAll(listMo82466a)) {
            return listMo82466a;
        }
        C16412h0.m82600a("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static void m72073f(LinkedHashMap<Rational, List<Size>> linkedHashMap, C16374d c16374d) {
        if (c16374d == null) {
            return;
        }
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            m72074g(linkedHashMap.get(it.next()), c16374d);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m72074g(List<Size> list, C16374d c16374d) {
        if (list.isEmpty()) {
            return;
        }
        int iM82478b = c16374d.m82478b();
        if (c16374d.equals(C16374d.f85617c)) {
            return;
        }
        Size sizeM82477a = c16374d.m82477a();
        if (iM82478b == 0) {
            m72081s(list, sizeM82477a);
            return;
        }
        if (iM82478b == 1) {
            m72079q(list, sizeM82477a, true);
            return;
        }
        if (iM82478b == 2) {
            m72079q(list, sizeM82477a, false);
        } else if (iM82478b == 3) {
            m72080r(list, sizeM82477a, true);
        } else {
            if (iM82478b != 4) {
                return;
            }
            m72080r(list, sizeM82477a, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static List<Rational> m72075k(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2067a.f9489a);
        arrayList.add(C2067a.f9491c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                } while (!C2067a.m8831a(size, (Rational) it.next()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static Rational m72076n(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        if (i10 == 0) {
            return z10 ? C2067a.f9489a : C2067a.f9490b;
        }
        if (i10 == 1) {
            return z10 ? C2067a.f9491c : C2067a.f9492d;
        }
        C20303h1.m95786c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Map<Rational, List<Size>> m72077o(List<Size> list) {
        HashMap map = new HashMap();
        Iterator<Rational> it = m72075k(list).iterator();
        while (it.hasNext()) {
            map.put(it.next(), new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational : map.keySet()) {
                if (C2067a.m8831a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: p */
    public static List<Size> m72078p(C16373c c16373c, List<Size> list, Size size, int i10, Rational rational, int i11, int i12) {
        LinkedHashMap<Rational, List<Size>> linkedHashMapM72069a = m72069a(list, c16373c.m82468b(), rational);
        if (size != null) {
            m72071d(linkedHashMapM72069a, size);
        }
        m72073f(linkedHashMapM72069a, c16373c.m82470d());
        ArrayList arrayList = new ArrayList();
        Iterator<List<Size>> it = linkedHashMapM72069a.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return m72072e(arrayList, c16373c.m82469c(), i10, i11, i12);
    }

    /* JADX INFO: renamed from: q */
    public static void m72079q(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m72080r(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m72081s(List<Size> list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<Size> m72082c(List<Size> list, C16373c c16373c, int i10) {
        if (c16373c.m82467a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f75424a.mo7278e(i10));
        Collections.sort(arrayList, new C2070d(true));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final Rational m72083h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: i */
    public final Rational m72084i(InterfaceC1364f0 interfaceC1364f0) {
        List<Size> listMo7280h = interfaceC1364f0.mo7280h(256);
        if (listMo7280h.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listMo7280h, new C2070d());
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: j */
    public final List<Size> m72085j(List<Pair<Integer, Size[]>> list, int i10) {
        List<Size> listM72086l = m72086l(list, i10);
        if (listM72086l == null) {
            listM72086l = this.f75424a.mo7280h(i10);
        }
        ArrayList arrayList = new ArrayList(listM72086l);
        Collections.sort(arrayList, new C2070d(true));
        if (arrayList.isEmpty()) {
            C20303h1.m95795l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i10 + ".");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final List<Size> m72086l(List<Pair<Integer, Size[]>> list, int i10) {
        Size[] sizeArr;
        if (list != null) {
            for (Pair<Integer, Size[]> pair : list) {
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    /* JADX INFO: renamed from: m */
    public List<Size> m72087m(InterfaceC1357d3<?> interfaceC1357d3) {
        InterfaceC1385k1 interfaceC1385k1 = (InterfaceC1385k1) interfaceC1357d3;
        List<Size> listM7384G = interfaceC1385k1.m7384G(null);
        if (listM7384G != null) {
            return listM7384G;
        }
        C16373c c16373cM7385I = interfaceC1385k1.m7385I(null);
        List<Size> listM72085j = m72085j(interfaceC1385k1.m7390n(null), interfaceC1357d3.mo7212c());
        if (c16373cM7385I == null) {
            return this.f75428e.m72093f(listM72085j, interfaceC1357d3);
        }
        Size sizeM7389j = ((InterfaceC1385k1) interfaceC1357d3).m7389j(null);
        int iM7383E = interfaceC1385k1.m7383E(0);
        if (!interfaceC1357d3.m7256V(false)) {
            listM72085j = m72082c(listM72085j, c16373cM7385I, interfaceC1357d3.mo7212c());
        }
        return m72078p(interfaceC1385k1.m7391p(), listM72085j, sizeM7389j, iM7383E, this.f75427d, this.f75425b, this.f75426c);
    }
}
