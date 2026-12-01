package p502o0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p022b0.InterfaceC1357d3;
import p742y.C20286d0;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: loaded from: classes.dex */
public class C16622a {
    /* JADX INFO: renamed from: a */
    public static C20286d0 m83304a(List<C20286d0> list) {
        if (list.isEmpty()) {
            return null;
        }
        C20286d0 c20286d0 = list.get(0);
        Integer numValueOf = Integer.valueOf(c20286d0.m95756b());
        Integer numValueOf2 = Integer.valueOf(c20286d0.m95755a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            C20286d0 c20286d1 = list.get(i10);
            numValueOf = m83306c(numValueOf, Integer.valueOf(c20286d1.m95756b()));
            numValueOf2 = m83305b(numValueOf2, Integer.valueOf(c20286d1.m95755a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new C20286d0(numValueOf.intValue(), numValueOf2.intValue());
    }

    /* JADX INFO: renamed from: b */
    public static Integer m83305b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static Integer m83306c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    /* JADX INFO: renamed from: d */
    public static C20286d0 m83307d(Set<InterfaceC1357d3<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1357d3<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m7370F());
        }
        return m83304a(arrayList);
    }
}
