package kg;

import java.util.Map;

/* JADX INFO: renamed from: kg.c0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15351c0<K, V> extends AbstractC15357e0<Map.Entry<K, V>> {
    /* JADX INFO: renamed from: F */
    public abstract AbstractC15348b0<K, V> mo79371F();

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            V v10 = mo79371F().get(entry.getKey());
            if (v10 != null && v10.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // kg.AbstractC15357e0, java.util.Collection, java.util.Set
    public int hashCode() {
        return mo79371F().hashCode();
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: m */
    public boolean mo79324m() {
        return mo79371F().mo79343n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return mo79371F().size();
    }

    @Override // kg.AbstractC15357e0
    /* JADX INFO: renamed from: x */
    public boolean mo79327x() {
        return mo79371F().m79342l();
    }
}
