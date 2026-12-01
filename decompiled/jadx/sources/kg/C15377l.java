package kg;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import p416jg.C14892o;
import p416jg.InterfaceC14893p;

/* JADX INFO: renamed from: kg.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C15377l {
    /* JADX INFO: renamed from: a */
    public static boolean m79555a(Collection<?> collection, Collection<?> collection2) {
        Iterator<?> it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m79556b(int i10) {
        C15374k.m79552b(i10, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        return new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79557c(Collection<?> collection, Object obj) {
        C14892o.m77294l(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: kg.l$a */
    public static class a<E> extends AbstractCollection<E> {

        /* JADX INFO: renamed from: a */
        public final Collection<E> f83042a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC14893p<? super E> f83043b;

        public a(Collection<E> collection, InterfaceC14893p<? super E> interfaceC14893p) {
            this.f83042a = collection;
            this.f83043b = interfaceC14893p;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e10) {
            C14892o.m77286d(this.f83043b.apply(e10));
            return this.f83042a.add(e10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                C14892o.m77286d(this.f83043b.apply(it.next()));
            }
            return this.f83042a.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C15369i0.m79516i(this.f83042a, this.f83043b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (C15377l.m79557c(this.f83042a, obj)) {
                return this.f83043b.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return C15377l.m79555a(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !C15369i0.m79508a(this.f83042a, this.f83043b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return C15372j0.m79535j(this.f83042a.iterator(), this.f83043b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f83042a.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<E> it = this.f83042a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f83043b.apply(next) && collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<E> it = this.f83042a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f83043b.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator<E> it = this.f83042a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f83043b.apply(it.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return C15378l0.m79564g(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) C15378l0.m79564g(iterator()).toArray(tArr);
        }
    }
}
