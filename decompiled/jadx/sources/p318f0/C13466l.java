package p318f0;

import android.util.Rational;
import android.util.Size;
import com.google.gson.reflect.C10683a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1385k1;
import p038c0.C2067a;
import p038c0.C2069c;
import p038c0.C2070d;
import p401j0.C14713d;

/* JADX INFO: renamed from: f0.l */
/* JADX INFO: loaded from: classes.dex */
public class C13466l {

    /* JADX INFO: renamed from: a */
    public final int f75429a;

    /* JADX INFO: renamed from: b */
    public final int f75430b;

    /* JADX INFO: renamed from: c */
    public final Rational f75431c;

    /* JADX INFO: renamed from: d */
    public final boolean f75432d;

    public C13466l(InterfaceC1364f0 interfaceC1364f0, Rational rational) {
        this.f75429a = interfaceC1364f0.mo7282a();
        this.f75430b = interfaceC1364f0.mo7283d();
        this.f75431c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f75432d = z10;
    }

    /* JADX INFO: renamed from: a */
    public static Size m72088a(Size size, int i10, int i11, int i12) {
        return (size == null || !m72090e(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    /* JADX INFO: renamed from: b */
    public static Rational m72089b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : C13465k.m72075k(list)) {
            if (C2067a.m8831a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m72090e(int i10, int i11, int i12) {
        int iM8846a = C2069c.m8846a(C2069c.m8847b(i10), i12, 1 == i11);
        return iM8846a == 90 || iM8846a == 270;
    }

    /* JADX INFO: renamed from: c */
    public final Rational m72091c(InterfaceC1385k1 interfaceC1385k1, List<Size> list) {
        if (interfaceC1385k1.m7393y()) {
            return C13465k.m72076n(interfaceC1385k1.m7382B(), this.f75432d);
        }
        Size sizeM72092d = m72092d(interfaceC1385k1);
        if (sizeM72092d != null) {
            return m72089b(sizeM72092d, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Size m72092d(InterfaceC1385k1 interfaceC1385k1) {
        return m72088a(interfaceC1385k1.m7387N(null), interfaceC1385k1.m7383E(0), this.f75430b, this.f75429a);
    }

    /* JADX INFO: renamed from: f */
    public List<Size> m72093f(List<Size> list, InterfaceC1357d3<?> interfaceC1357d3) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new C2070d(true));
        ArrayList arrayList2 = new ArrayList();
        InterfaceC1385k1 interfaceC1385k1 = (InterfaceC1385k1) interfaceC1357d3;
        Size sizeM7389j = interfaceC1385k1.m7389j(null);
        Size size = (Size) arrayList.get(0);
        Size size2 = (sizeM7389j == null || C14713d.m76416b(size) < C14713d.m76416b(sizeM7389j)) ? size : sizeM7389j;
        Size sizeM72092d = m72092d(interfaceC1385k1);
        Size size3 = C14713d.f80318c;
        int iM76416b = C14713d.m76416b(size3);
        if (C14713d.m76416b(size2) < iM76416b) {
            size3 = C14713d.f80316a;
        } else if (sizeM72092d != null && C14713d.m76416b(sizeM72092d) < iM76416b) {
            size3 = sizeM72092d;
        }
        for (Size size4 : arrayList) {
            if (C14713d.m76416b(size4) <= C14713d.m76416b(size2) && C14713d.m76416b(size4) >= C14713d.m76416b(size3) && !arrayList2.contains(size4)) {
                arrayList2.add(size4);
            }
        }
        if (arrayList2.isEmpty()) {
            C10683a.m61657a("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = ", size3, "\nmaxSize = ", size2, "\ninitial size list: ", arrayList);
            return null;
        }
        Rational rationalM72091c = m72091c(interfaceC1385k1, arrayList2);
        if (sizeM72092d == null) {
            sizeM72092d = interfaceC1385k1.m7386J(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalM72091c == null) {
            arrayList3.addAll(arrayList2);
            if (sizeM72092d != null) {
                C13465k.m72079q(arrayList3, sizeM72092d, true);
                return arrayList3;
            }
        } else {
            Map<Rational, List<Size>> mapM72077o = C13465k.m72077o(arrayList2);
            if (sizeM72092d != null) {
                Iterator<Rational> it = mapM72077o.keySet().iterator();
                while (it.hasNext()) {
                    C13465k.m72079q(mapM72077o.get(it.next()), sizeM72092d, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapM72077o.keySet());
            Collections.sort(arrayList4, new C2067a.a(rationalM72091c, this.f75431c));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                for (Size size5 : mapM72077o.get((Rational) it2.next())) {
                    if (!arrayList3.contains(size5)) {
                        arrayList3.add(size5);
                    }
                }
            }
        }
        return arrayList3;
    }
}
