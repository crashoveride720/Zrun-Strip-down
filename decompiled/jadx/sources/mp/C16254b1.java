package mp;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.b1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16254b1<K, V> extends AbstractC16309m1<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f f85426c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16254b1(InterfaceC14675b<K> interfaceC14675b, InterfaceC14675b<V> interfaceC14675b2) {
        super(interfaceC14675b, interfaceC14675b2, null);
        interfaceC14675b.getClass();
        interfaceC14675b2.getClass();
        this.f85426c = new C16249a1(interfaceC14675b.getDescriptor(), interfaceC14675b2.getDescriptor());
    }

    @Override // mp.AbstractC16309m1, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85426c;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap<K, V> mo82149b() {
        return new LinkedHashMap<>();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo82150c(LinkedHashMap<K, V> linkedHashMap) {
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo82151d(LinkedHashMap<K, V> linkedHashMap, int i10) {
        linkedHashMap.getClass();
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
    public LinkedHashMap<K, V> mo82158l(Map<K, ? extends V> map) {
        map.getClass();
        LinkedHashMap<K, V> linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap<>(map) : linkedHashMap;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Map<K, V> mo82159m(LinkedHashMap<K, V> linkedHashMap) {
        linkedHashMap.getClass();
        return linkedHashMap;
    }
}
