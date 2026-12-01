package p790zn;

import java.util.Collection;
import java.util.Iterator;
import p527oo.InterfaceC17000b;
import p765yn.AbstractC20778e;

/* JADX INFO: renamed from: zn.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C21370g<V> extends AbstractC20778e<V> implements Collection<V>, InterfaceC17000b {

    /* JADX INFO: renamed from: a */
    public final C21367d<?, V> f103398a;

    public C21370g(C21367d<?, V> c21367d) {
        c21367d.getClass();
        this.f103398a = c21367d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends V> collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f103398a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f103398a.containsValue(obj);
    }

    @Override // p765yn.AbstractC20778e
    /* JADX INFO: renamed from: e */
    public int mo97588e() {
        return this.f103398a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f103398a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return this.f103398a.m99553R();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f103398a.m99551P(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        this.f103398a.m99557o();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        this.f103398a.m99557o();
        return super.retainAll(collection);
    }
}
