package kg;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import p416jg.C14892o;
import p490n6.C16412h0;

/* JADX INFO: renamed from: kg.x */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15403x<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final Object[] f83097a = new Object[0];

    /* JADX INFO: renamed from: kg.x$a */
    public static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a */
        public Object[] f83098a;

        /* JADX INFO: renamed from: b */
        public int f83099b;

        /* JADX INFO: renamed from: c */
        public boolean f83100c;

        public a(int i10) {
            C15374k.m79552b(i10, "initialCapacity");
            this.f83098a = new Object[i10];
            this.f83099b = 0;
        }

        @Override // kg.AbstractC15403x.b
        /* JADX INFO: renamed from: b */
        public b<E> mo79712b(Iterable<? extends E> iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m79716h(collection.size());
                if (collection instanceof AbstractC15403x) {
                    this.f83099b = ((AbstractC15403x) collection).mo79320g(this.f83098a, this.f83099b);
                    return this;
                }
            }
            super.mo79712b(iterable);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a<E> m79713e(E e10) {
            C14892o.m77294l(e10);
            m79716h(1);
            Object[] objArr = this.f83098a;
            int i10 = this.f83099b;
            this.f83099b = i10 + 1;
            objArr[i10] = e10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b<E> m79714f(E... eArr) {
            m79715g(eArr, eArr.length);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final void m79715g(Object[] objArr, int i10) {
            C15398u0.m79688c(objArr, i10);
            m79716h(i10);
            System.arraycopy(objArr, 0, this.f83098a, this.f83099b, i10);
            this.f83099b += i10;
        }

        /* JADX INFO: renamed from: h */
        public final void m79716h(int i10) {
            Object[] objArr = this.f83098a;
            int iM79717d = b.m79717d(objArr.length, this.f83099b + i10);
            if (iM79717d > objArr.length || this.f83100c) {
                this.f83098a = Arrays.copyOf(this.f83098a, iM79717d);
                this.f83100c = false;
            }
        }
    }

    /* JADX INFO: renamed from: kg.x$b */
    public static abstract class b<E> {
        /* JADX INFO: renamed from: d */
        public static int m79717d(int i10, int i11) {
            if (i11 < 0) {
                C16412h0.m82600a("cannot store more than MAX_VALUE elements");
                return 0;
            }
            if (i11 <= i10) {
                return i10;
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public abstract b<E> mo79454a(E e10);

        /* JADX INFO: renamed from: b */
        public b<E> mo79712b(Iterable<? extends E> iterable) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                mo79454a(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b<E> m79718c(Iterator<? extends E> it) {
            while (it.hasNext()) {
                mo79454a(it.next());
            }
            return this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    /* JADX INFO: renamed from: e */
    public AbstractC15407z<E> mo79366e() {
        return isEmpty() ? AbstractC15407z.m79719C() : AbstractC15407z.m79729q(toArray());
    }

    /* JADX INFO: renamed from: g */
    public int mo79320g(Object[] objArr, int i10) {
        AbstractC15379l1<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public Object[] mo79321h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public int mo79322i() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public int mo79323j() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo79324m();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o */
    public abstract AbstractC15379l1<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        C14892o.m77294l(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrMo79321h = mo79321h();
            if (objArrMo79321h != null) {
                return (T[]) C15402w0.m79708a(objArrMo79321h, mo79323j(), mo79322i(), tArr);
            }
            tArr = (T[]) C15398u0.m79689d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo79320g(tArr, 0);
        return tArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f83097a);
    }
}
