package p790zn;

import java.util.Map;
import java.util.Map.Entry;
import p765yn.AbstractC20782g;

/* JADX INFO: renamed from: zn.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC21364a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC20782g<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m99475g((Map.Entry) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m99475g(E e10) {
        e10.getClass();
        return mo99476h(e10);
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo99476h(Map.Entry<? extends K, ? extends V> entry);

    /* JADX INFO: renamed from: i */
    public abstract /* bridge */ boolean mo99477i(Map.Entry<?, ?> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return mo99477i((Map.Entry) obj);
        }
        return false;
    }
}
