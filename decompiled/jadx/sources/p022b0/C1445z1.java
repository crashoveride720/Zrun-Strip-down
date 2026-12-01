package p022b0;

import android.util.ArrayMap;
import com.baidu.p055ar.C2968b0;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: b0.z1 */
/* JADX INFO: loaded from: classes.dex */
public class C1445z1 implements InterfaceC1420t0 {

    /* JADX INFO: renamed from: J */
    public static final Comparator<InterfaceC1420t0.a<?>> f6618J;

    /* JADX INFO: renamed from: K */
    public static final C1445z1 f6619K;

    /* JADX INFO: renamed from: I */
    public final TreeMap<InterfaceC1420t0.a<?>, Map<InterfaceC1420t0.c, Object>> f6620I;

    static {
        Comparator<InterfaceC1420t0.a<?>> comparator = new Comparator() { // from class: b0.y1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((InterfaceC1420t0.a) obj).mo7242c().compareTo(((InterfaceC1420t0.a) obj2).mo7242c());
            }
        };
        f6618J = comparator;
        f6619K = new C1445z1(new TreeMap(comparator));
    }

    public C1445z1(TreeMap<InterfaceC1420t0.a<?>, Map<InterfaceC1420t0.c, Object>> treeMap) {
        this.f6620I = treeMap;
    }

    /* JADX INFO: renamed from: Z */
    public static C1445z1 m7645Z() {
        return f6619K;
    }

    /* JADX INFO: renamed from: a0 */
    public static C1445z1 m7646a0(InterfaceC1420t0 interfaceC1420t0) {
        if (C1445z1.class.equals(interfaceC1420t0.getClass())) {
            return (C1445z1) interfaceC1420t0;
        }
        TreeMap treeMap = new TreeMap(f6618J);
        for (InterfaceC1420t0.a<?> aVar : interfaceC1420t0.mo7347a()) {
            Set<InterfaceC1420t0.c> setMo7354i = interfaceC1420t0.mo7354i(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (InterfaceC1420t0.c cVar : setMo7354i) {
                arrayMap.put(cVar, interfaceC1420t0.mo7352g(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new C1445z1(treeMap);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: a */
    public Set<InterfaceC1420t0.a<?>> mo7347a() {
        return Collections.unmodifiableSet(this.f6620I.keySet());
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: b */
    public void mo7348b(String str, InterfaceC1420t0.b bVar) {
        for (Map.Entry<InterfaceC1420t0.a<?>, Map<InterfaceC1420t0.c, Object>> entry : this.f6620I.tailMap(InterfaceC1420t0.a.m7581a(str, Void.class)).entrySet()) {
            if (!entry.getKey().mo7242c().startsWith(str) || !bVar.mo7583a(entry.getKey())) {
                return;
            }
        }
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: d */
    public InterfaceC1420t0.c mo7349d(InterfaceC1420t0.a<?> aVar) {
        Map<InterfaceC1420t0.c, Object> map = this.f6620I.get(aVar);
        if (map != null) {
            return (InterfaceC1420t0.c) Collections.min(map.keySet());
        }
        C2968b0.m13077a("Option does not exist: ", aVar);
        return null;
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: e */
    public boolean mo7350e(InterfaceC1420t0.a<?> aVar) {
        return this.f6620I.containsKey(aVar);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: f */
    public <ValueT> ValueT mo7351f(InterfaceC1420t0.a<ValueT> aVar) {
        Map<InterfaceC1420t0.c, Object> map = this.f6620I.get(aVar);
        if (map != null) {
            return (ValueT) map.get((InterfaceC1420t0.c) Collections.min(map.keySet()));
        }
        C2968b0.m13077a("Option does not exist: ", aVar);
        return null;
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: g */
    public <ValueT> ValueT mo7352g(InterfaceC1420t0.a<ValueT> aVar, InterfaceC1420t0.c cVar) {
        Map<InterfaceC1420t0.c, Object> map = this.f6620I.get(aVar);
        if (map == null) {
            C2968b0.m13077a("Option does not exist: ", aVar);
            return null;
        }
        if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        }
        C18113c0.m88308a("Option does not exist: ", aVar, " with priority=", cVar);
        return null;
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: h */
    public <ValueT> ValueT mo7353h(InterfaceC1420t0.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) mo7351f(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: i */
    public Set<InterfaceC1420t0.c> mo7354i(InterfaceC1420t0.a<?> aVar) {
        Map<InterfaceC1420t0.c, Object> map = this.f6620I.get(aVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }
}
