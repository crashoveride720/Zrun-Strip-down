package mp;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16318o0<K, V> extends AbstractC16309m1<K, V, Map<K, ? extends V>, HashMap<K, V>> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f f85528c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16318o0(InterfaceC14675b<K> interfaceC14675b, InterfaceC14675b<V> interfaceC14675b2) {
        super(interfaceC14675b, interfaceC14675b2, null);
        interfaceC14675b.getClass();
        interfaceC14675b2.getClass();
        this.f85528c = new C16313n0(interfaceC14675b.getDescriptor(), interfaceC14675b2.getDescriptor());
    }

    @Override // mp.AbstractC16309m1, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85528c;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public HashMap<K, V> mo82149b() {
        return new HashMap<>();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo82150c(HashMap<K, V> map) {
        map.getClass();
        return map.size() * 2;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo82151d(HashMap<K, V> map, int i10) {
        map.getClass();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Iterator<Map.Entry<K, V>> mo82152e(Map<K, ? extends V> map) {
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo82153f(Map<K, ? extends V> map) {
        map.getClass();
        return map.size();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public HashMap<K, V> mo82158l(Map<K, ? extends V> map) {
        map.getClass();
        HashMap<K, V> map2 = map instanceof HashMap ? (HashMap) map : null;
        return map2 == null ? new HashMap<>(map) : map2;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Map<K, V> mo82159m(HashMap<K, V> map) {
        map.getClass();
        return map;
    }
}
