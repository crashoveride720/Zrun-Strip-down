package p022b0;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: b0.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1425u1 extends C1445z1 implements InterfaceC1421t1 {

    /* JADX INFO: renamed from: L */
    public static final InterfaceC1420t0.c f6565L = InterfaceC1420t0.c.OPTIONAL;

    public C1425u1(TreeMap<InterfaceC1420t0.a<?>, Map<InterfaceC1420t0.c, Object>> treeMap) {
        super(treeMap);
    }

    /* JADX INFO: renamed from: b0 */
    public static C1425u1 m7593b0() {
        return new C1425u1(new TreeMap(C1445z1.f6618J));
    }

    /* JADX INFO: renamed from: c0 */
    public static C1425u1 m7594c0(InterfaceC1420t0 interfaceC1420t0) {
        TreeMap treeMap = new TreeMap(C1445z1.f6618J);
        for (InterfaceC1420t0.a<?> aVar : interfaceC1420t0.mo7347a()) {
            Set<InterfaceC1420t0.c> setMo7354i = interfaceC1420t0.mo7354i(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (InterfaceC1420t0.c cVar : setMo7354i) {
                arrayMap.put(cVar, interfaceC1420t0.mo7352g(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new C1425u1(treeMap);
    }

    @Override // p022b0.InterfaceC1421t1
    /* JADX INFO: renamed from: R */
    public <ValueT> void mo7585R(InterfaceC1420t0.a<ValueT> aVar, InterfaceC1420t0.c cVar, ValueT valuet) {
        Map<InterfaceC1420t0.c, Object> map = this.f6620I.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f6620I.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        InterfaceC1420t0.c cVar2 = (InterfaceC1420t0.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !InterfaceC1420t0.m7579U(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Option values conflicts: ");
        sb2.append(aVar.mo7242c());
        sb2.append(", existing value (");
        sb2.append(cVar2);
        Object obj = map.get(cVar2);
        sb2.append(")=");
        sb2.append(obj);
        sb2.append(", conflicting (");
        sb2.append(cVar);
        sb2.append(")=");
        sb2.append(valuet);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: d0 */
    public <ValueT> ValueT m7595d0(InterfaceC1420t0.a<ValueT> aVar) {
        return (ValueT) this.f6620I.remove(aVar);
    }

    @Override // p022b0.InterfaceC1421t1
    /* JADX INFO: renamed from: v */
    public <ValueT> void mo7586v(InterfaceC1420t0.a<ValueT> aVar, ValueT valuet) {
        mo7585R(aVar, f6565L, valuet);
    }
}
