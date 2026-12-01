package kg;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kg.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15350c<K, V> extends AbstractC15353d<K, V> implements InterfaceC15375k0<K, V> {
    public AbstractC15350c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // kg.AbstractC15353d
    /* JADX INFO: renamed from: A */
    public Collection<V> mo79367A(K k10, Collection<V> collection) {
        return m79382B(k10, (List) collection, null);
    }

    @Override // kg.AbstractC15353d, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public List<V> get(K k10) {
        return (List) super.get(k10);
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: b */
    public Map<K, Collection<V>> mo79369b() {
        return super.mo79369b();
    }

    @Override // kg.AbstractC15359f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // kg.AbstractC15353d, kg.InterfaceC15386o0
    public boolean put(K k10, V v10) {
        return super.put(k10, v10);
    }

    @Override // kg.AbstractC15353d
    /* JADX INFO: renamed from: z */
    public <E> Collection<E> mo79370z(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }
}
