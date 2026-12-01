package kg;

import java.io.Serializable;

/* JADX INFO: renamed from: kg.y */
/* JADX INFO: loaded from: classes4.dex */
public class C15405y<K, V> extends AbstractC15356e<K, V> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final K f83107a;

    /* JADX INFO: renamed from: b */
    public final V f83108b;

    public C15405y(K k10, V v10) {
        this.f83107a = k10;
        this.f83108b = v10;
    }

    @Override // kg.AbstractC15356e, java.util.Map.Entry
    public final K getKey() {
        return this.f83107a;
    }

    @Override // kg.AbstractC15356e, java.util.Map.Entry
    public final V getValue() {
        return this.f83108b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v10) {
        throw new UnsupportedOperationException();
    }
}
