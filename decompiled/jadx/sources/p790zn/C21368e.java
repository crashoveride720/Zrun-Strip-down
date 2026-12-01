package p790zn;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: zn.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C21368e<K, V> extends AbstractC21364a<Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a */
    public final C21367d<K, V> f103396a;

    public C21368e(C21367d<K, V> c21367d) {
        c21367d.getClass();
        this.f103396a = c21367d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f103396a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return this.f103396a.m99559q(collection);
    }

    @Override // p765yn.AbstractC20782g
    /* JADX INFO: renamed from: e */
    public int mo97595e() {
        return this.f103396a.size();
    }

    @Override // p790zn.AbstractC21364a
    /* JADX INFO: renamed from: h */
    public boolean mo99476h(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        return this.f103396a.m99560r(entry);
    }

    @Override // p790zn.AbstractC21364a
    /* JADX INFO: renamed from: i */
    public boolean mo99477i(Map.Entry<K, V> entry) {
        entry.getClass();
        return this.f103396a.m99547L(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f103396a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.f103396a.m99562v();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry<K, V> entry) {
        entry.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        this.f103396a.m99557o();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        this.f103396a.m99557o();
        return super.retainAll(collection);
    }
}
