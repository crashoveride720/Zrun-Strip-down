package p406j5;

import androidx.room.AbstractC1189c0;
import androidx.room.C1188c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p361h5.AbstractC14154a;
import p739xn.C20232n;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: j5.i */
/* JADX INFO: loaded from: classes.dex */
public final class C14765i {
    /* JADX INFO: renamed from: a */
    public static final boolean m76537a(AbstractC1189c0.e eVar, int i10, int i11) {
        eVar.getClass();
        Map<Integer, Map<Integer, AbstractC14154a>> mapM6470e = eVar.m6470e();
        if (!mapM6470e.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        Map<Integer, AbstractC14154a> mapM97642h = mapM6470e.get(Integer.valueOf(i10));
        if (mapM97642h == null) {
            mapM97642h = C20795m0.m97642h();
        }
        return mapM97642h.containsKey(Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: b */
    public static final List<AbstractC14154a> m76538b(AbstractC1189c0.e eVar, int i10, int i11) {
        eVar.getClass();
        if (i10 == i11) {
            return C20803r.m97725l();
        }
        return m76539c(eVar, new ArrayList(), i11 > i10, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static final List<AbstractC14154a> m76539c(AbstractC1189c0.e eVar, List<AbstractC14154a> list, boolean z10, int i10, int i11) {
        int iIntValue;
        boolean z11;
        while (true) {
            if (z10) {
                if (i10 >= i11) {
                    return list;
                }
            } else if (i10 <= i11) {
                return list;
            }
            C20232n<Map<Integer, AbstractC14154a>, Iterable<Integer>> c20232nM6471f = z10 ? eVar.m6471f(i10) : eVar.m6472g(i10);
            if (c20232nM6471f == null) {
                return null;
            }
            Map<Integer, AbstractC14154a> mapM95606a = c20232nM6471f.m95606a();
            Iterator<Integer> it = c20232nM6471f.m95607b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = i10;
                    z11 = false;
                    break;
                }
                iIntValue = it.next().intValue();
                if (!z10) {
                    if (i11 <= iIntValue && iIntValue < i10) {
                        AbstractC14154a abstractC14154a = mapM95606a.get(Integer.valueOf(iIntValue));
                        abstractC14154a.getClass();
                        list.add(abstractC14154a);
                        z11 = true;
                        break;
                    }
                } else if (i10 + 1 <= iIntValue && iIntValue <= i11) {
                    AbstractC14154a abstractC14154a2 = mapM95606a.get(Integer.valueOf(iIntValue));
                    abstractC14154a2.getClass();
                    list.add(abstractC14154a2);
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                return null;
            }
            i10 = iIntValue;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m76540d(C1188c c1188c, int i10, int i11) {
        c1188c.getClass();
        if (i10 > i11 && c1188c.f5512l) {
            return false;
        }
        Set<Integer> setM6442c = c1188c.m6442c();
        return c1188c.f5511k && (setM6442c == null || !setM6442c.contains(Integer.valueOf(i10)));
    }
}
