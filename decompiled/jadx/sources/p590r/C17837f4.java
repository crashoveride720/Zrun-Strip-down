package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p022b0.AbstractC1338a;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1426u2;
import p022b0.AbstractC1440y0;
import p022b0.C1377i1;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1420t0;
import p502o0.C16629h;
import p564q.C17527a;
import p614rp.C18227h;
import p615s.C18268b0;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.f4 */
/* JADX INFO: loaded from: classes.dex */
public final class C17837f4 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1420t0.a<Long> f91740a = InterfaceC1420t0.a.m7581a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: b */
    public static final Map<Long, Set<InterfaceC1362e3.b>> f91741b;

    /* JADX INFO: renamed from: c */
    public static final Map<Long, Set<InterfaceC1362e3.b>> f91742c;

    static {
        HashMap map = new HashMap();
        f91741b = map;
        HashMap map2 = new HashMap();
        f91742c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            InterfaceC1362e3.b bVar = InterfaceC1362e3.b.PREVIEW;
            hashSet.add(bVar);
            InterfaceC1362e3.b bVar2 = InterfaceC1362e3.b.METERING_REPEATING;
            hashSet.add(bVar2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(bVar);
            hashSet2.add(bVar2);
            hashSet2.add(InterfaceC1362e3.b.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            InterfaceC1362e3.b bVar3 = InterfaceC1362e3.b.IMAGE_CAPTURE;
            hashSet3.add(bVar3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            InterfaceC1362e3.b bVar4 = InterfaceC1362e3.b.VIDEO_CAPTURE;
            hashSet4.add(bVar4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(bVar);
            hashSet5.add(bVar3);
            hashSet5.add(bVar4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(bVar);
            hashSet6.add(bVar4);
            map2.put(3L, hashSet6);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m87193a(Map<Integer, AbstractC1338a> map, Map<Integer, InterfaceC1357d3<?>> map2, List<AbstractC1426u2> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jMo7378f = list.get(i10).mo7378f();
            if (map.containsKey(Integer.valueOf(i10))) {
                AbstractC1338a abstractC1338a = map.get(Integer.valueOf(i10));
                if (!m87199g(abstractC1338a.mo7169b().size() == 1 ? abstractC1338a.mo7169b().get(0) : InterfaceC1362e3.b.STREAM_SHARING, jMo7378f, abstractC1338a.mo7169b())) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i10))) {
                    C18227h.m88594a("SurfaceConfig does not map to any use case");
                    return false;
                }
                InterfaceC1357d3<?> interfaceC1357d3 = map2.get(Integer.valueOf(i10));
                if (!m87199g(interfaceC1357d3.mo7255O(), jMo7378f, interfaceC1357d3.mo7255O() == InterfaceC1362e3.b.STREAM_SHARING ? ((C16629h) interfaceC1357d3).m83378Y() : Collections.EMPTY_LIST)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m87194b(Set<Long> set, Set<Long> set2) {
        Iterator<Long> it = set2.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m87195c(C18268b0 c18268b0, List<AbstractC1426u2> list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) c18268b0.m88811a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j10 : jArr) {
            hashSet.add(Long.valueOf(j10));
        }
        Iterator<AbstractC1426u2> it = list.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(it.next().mo7378f()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m87196d(List<AbstractC1338a> list, List<InterfaceC1357d3<?>> list2) {
        for (AbstractC1338a abstractC1338a : list) {
            if (m87202j(abstractC1338a.mo7172e(), abstractC1338a.mo7169b().get(0))) {
                return true;
            }
        }
        for (InterfaceC1357d3<?> interfaceC1357d3 : list2) {
            if (m87202j(interfaceC1357d3, interfaceC1357d3.mo7255O())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static C17527a m87197e(InterfaceC1357d3<?> interfaceC1357d3) {
        C1425u1 c1425u1M7593b0 = C1425u1.m7593b0();
        InterfaceC1420t0.a<?> aVar = C17527a.f89333K;
        if (interfaceC1357d3.mo7350e(aVar)) {
            c1425u1M7593b0.mo7586v(aVar, (Long) interfaceC1357d3.mo7351f(aVar));
        }
        InterfaceC1420t0.a<?> aVar2 = InterfaceC1357d3.f6285z;
        if (interfaceC1357d3.mo7350e(aVar2)) {
            c1425u1M7593b0.mo7586v(aVar2, (Boolean) interfaceC1357d3.mo7351f(aVar2));
        }
        InterfaceC1420t0.a<?> aVar3 = C1377i1.f6349J;
        if (interfaceC1357d3.mo7350e(aVar3)) {
            c1425u1M7593b0.mo7586v(aVar3, (Integer) interfaceC1357d3.mo7351f(aVar3));
        }
        InterfaceC1420t0.a<?> aVar4 = InterfaceC1381j1.f6377h;
        if (interfaceC1357d3.mo7350e(aVar4)) {
            c1425u1M7593b0.mo7586v(aVar4, (Integer) interfaceC1357d3.mo7351f(aVar4));
        }
        return new C17527a(c1425u1M7593b0);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1420t0 m87198f(InterfaceC1420t0 interfaceC1420t0, long j10) {
        InterfaceC1420t0.a<Long> aVar = f91740a;
        if (interfaceC1420t0.mo7350e(aVar) && ((Long) interfaceC1420t0.mo7351f(aVar)).longValue() == j10) {
            return null;
        }
        C1425u1 c1425u1M7594c0 = C1425u1.m7594c0(interfaceC1420t0);
        c1425u1M7594c0.mo7586v(aVar, Long.valueOf(j10));
        return new C17527a(c1425u1M7594c0);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m87199g(InterfaceC1362e3.b bVar, long j10, List<InterfaceC1362e3.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != InterfaceC1362e3.b.STREAM_SHARING) {
            Map<Long, Set<InterfaceC1362e3.b>> map = f91741b;
            return map.containsKey(Long.valueOf(j10)) && map.get(Long.valueOf(j10)).contains(bVar);
        }
        Map<Long, Set<InterfaceC1362e3.b>> map2 = f91742c;
        if (!map2.containsKey(Long.valueOf(j10))) {
            return false;
        }
        Set<InterfaceC1362e3.b> set = map2.get(Long.valueOf(j10));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator<InterfaceC1362e3.b> it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m87200h(C18268b0 c18268b0) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) c18268b0.m88811a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m87201i(List<AbstractC1338a> list, List<InterfaceC1357d3<?>> list2, Set<Long> set) {
        boolean z10;
        boolean z11;
        HashSet hashSet = new HashSet();
        Iterator<AbstractC1338a> it = list.iterator();
        if (it.hasNext()) {
            AbstractC1338a next = it.next();
            InterfaceC1420t0 interfaceC1420t0Mo7172e = next.mo7172e();
            InterfaceC1420t0.a<Long> aVar = C17527a.f89333K;
            if (interfaceC1420t0Mo7172e.mo7350e(aVar) && ((Long) next.mo7172e().mo7351f(aVar)).longValue() != 0) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        for (InterfaceC1357d3<?> interfaceC1357d3 : list2) {
            InterfaceC1420t0.a<?> aVar2 = C17527a.f89333K;
            if (interfaceC1357d3.mo7350e(aVar2)) {
                Long l10 = (Long) interfaceC1357d3.mo7351f(aVar2);
                if (l10.longValue() != 0) {
                    if (z11) {
                        m87207o();
                    }
                    hashSet.add(l10);
                    z10 = true;
                } else if (z10) {
                    m87207o();
                }
            } else if (z10) {
                m87207o();
            }
            z11 = true;
        }
        return !z11 && m87194b(set, hashSet);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m87202j(InterfaceC1420t0 interfaceC1420t0, InterfaceC1362e3.b bVar) {
        if (((Boolean) interfaceC1420t0.mo7353h(InterfaceC1357d3.f6285z, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        InterfaceC1420t0.a<Integer> aVar = C1377i1.f6349J;
        return interfaceC1420t0.mo7350e(aVar) && C17931u4.m87489b(bVar, ((Integer) interfaceC1420t0.mo7351f(aVar)).intValue()) == 5;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m87203k(C18268b0 c18268b0, List<AbstractC1338a> list, Map<InterfaceC1357d3<?>, AbstractC1418s2> map, Map<AbstractC1338a, AbstractC1418s2> map2) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<InterfaceC1357d3<?>> arrayList = new ArrayList(map.keySet());
        Iterator<AbstractC1338a> it = list.iterator();
        while (it.hasNext()) {
            C18595i.m90007g(it.next().mo7172e());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C18595i.m90007g(((AbstractC1418s2) C18595i.m90007g(map.get((InterfaceC1357d3) it2.next()))).mo7357d());
        }
        long[] jArr = (long[]) c18268b0.m88811a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (m87201i(list, arrayList, hashSet)) {
                for (AbstractC1338a abstractC1338a : list) {
                    InterfaceC1420t0 interfaceC1420t0Mo7172e = abstractC1338a.mo7172e();
                    InterfaceC1420t0 interfaceC1420t0M87198f = m87198f(interfaceC1420t0Mo7172e, ((Long) interfaceC1420t0Mo7172e.mo7351f(C17527a.f89333K)).longValue());
                    if (interfaceC1420t0M87198f != null) {
                        map2.put(abstractC1338a, abstractC1338a.m7176i(interfaceC1420t0M87198f));
                    }
                }
                for (InterfaceC1357d3<?> interfaceC1357d3 : arrayList) {
                    AbstractC1418s2 abstractC1418s2 = map.get(interfaceC1357d3);
                    InterfaceC1420t0 interfaceC1420t0Mo7357d = abstractC1418s2.mo7357d();
                    InterfaceC1420t0 interfaceC1420t0M87198f2 = m87198f(interfaceC1420t0Mo7357d, ((Long) interfaceC1420t0Mo7357d.mo7351f(C17527a.f89333K)).longValue());
                    if (interfaceC1420t0M87198f2 != null) {
                        map.put(interfaceC1357d3, abstractC1418s2.mo7360g().mo7364d(interfaceC1420t0M87198f2).mo7361a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static void m87204l(Map<InterfaceC1357d3<?>, AbstractC1418s2> map, Map<AbstractC1338a, AbstractC1418s2> map2, Map<Integer, AbstractC1338a> map3, Map<Integer, InterfaceC1357d3<?>> map4, List<AbstractC1426u2> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jMo7378f = list.get(i10).mo7378f();
            if (map3.containsKey(Integer.valueOf(i10))) {
                AbstractC1338a abstractC1338a = map3.get(Integer.valueOf(i10));
                InterfaceC1420t0 interfaceC1420t0M87198f = m87198f(abstractC1338a.mo7172e(), jMo7378f);
                if (interfaceC1420t0M87198f != null) {
                    map2.put(abstractC1338a, abstractC1338a.m7176i(interfaceC1420t0M87198f));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i10))) {
                    C18227h.m88594a("SurfaceConfig does not map to any use case");
                    return;
                }
                InterfaceC1357d3<?> interfaceC1357d3 = map4.get(Integer.valueOf(i10));
                AbstractC1418s2 abstractC1418s2 = map.get(interfaceC1357d3);
                InterfaceC1420t0 interfaceC1420t0M87198f2 = m87198f(abstractC1418s2.mo7357d(), jMo7378f);
                if (interfaceC1420t0M87198f2 != null) {
                    map.put(interfaceC1357d3, abstractC1418s2.mo7360g().mo7364d(interfaceC1420t0M87198f2).mo7361a());
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m87205m(Collection<C1398n2> collection, Collection<InterfaceC1357d3<?>> collection2, Map<AbstractC1440y0, Long> map) {
        ArrayList arrayList = new ArrayList(collection2);
        for (C1398n2 c1398n2 : collection) {
            InterfaceC1420t0 interfaceC1420t0M7436f = c1398n2.m7436f();
            InterfaceC1420t0.a<Long> aVar = f91740a;
            if (interfaceC1420t0M7436f.mo7350e(aVar) && c1398n2.m7445o().size() != 1) {
                C20303h1.m95786c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(c1398n2.m7445o().size())));
                return;
            }
            if (c1398n2.m7436f().mo7350e(aVar)) {
                int i10 = 0;
                for (C1398n2 c1398n3 : collection) {
                    if (((InterfaceC1357d3) arrayList.get(i10)).mo7255O() == InterfaceC1362e3.b.METERING_REPEATING) {
                        C18595i.m90010j(!c1398n3.m7445o().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put(c1398n3.m7445o().get(0), 1L);
                    } else {
                        InterfaceC1420t0 interfaceC1420t0M7436f2 = c1398n3.m7436f();
                        InterfaceC1420t0.a<Long> aVar2 = f91740a;
                        if (interfaceC1420t0M7436f2.mo7350e(aVar2) && !c1398n3.m7445o().isEmpty()) {
                            map.put(c1398n3.m7445o().get(0), (Long) c1398n3.m7436f().mo7351f(aVar2));
                        }
                    }
                    i10++;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m87206n(C17851h4.b bVar) {
        return bVar.mo87161a() == 0 && bVar.mo87162b() == 8;
    }

    /* JADX INFO: renamed from: o */
    public static void m87207o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
