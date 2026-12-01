package kg;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.z */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15407z<E> extends AbstractC15403x<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final AbstractC15382m1<Object> f83112b = new b(C15406y0.f83109e, 0);

    /* JADX INFO: renamed from: kg.z$b */
    public static class b<E> extends AbstractC15344a<E> {

        /* JADX INFO: renamed from: c */
        public final AbstractC15407z<E> f83113c;

        public b(AbstractC15407z<E> abstractC15407z, int i10) {
            super(abstractC15407z.size(), i10);
            this.f83113c = abstractC15407z;
        }

        @Override // kg.AbstractC15344a
        /* JADX INFO: renamed from: a */
        public E mo79313a(int i10) {
            return this.f83113c.get(i10);
        }
    }

    /* JADX INFO: renamed from: C */
    public static <E> AbstractC15407z<E> m79719C() {
        return (AbstractC15407z<E>) C15406y0.f83109e;
    }

    /* JADX INFO: renamed from: D */
    public static <E> AbstractC15407z<E> m79720D(E e10) {
        return m79733u(e10);
    }

    /* JADX INFO: renamed from: E */
    public static <E> AbstractC15407z<E> m79721E(E e10, E e11) {
        return m79733u(e10, e11);
    }

    /* JADX INFO: renamed from: F */
    public static <E> AbstractC15407z<E> m79722F(E e10, E e11, E e12) {
        return m79733u(e10, e11, e12);
    }

    /* JADX INFO: renamed from: G */
    public static <E> AbstractC15407z<E> m79723G(E e10, E e11, E e12, E e13) {
        return m79733u(e10, e11, e12, e13);
    }

    /* JADX INFO: renamed from: H */
    public static <E> AbstractC15407z<E> m79724H(E e10, E e11, E e12, E e13, E e14) {
        return m79733u(e10, e11, e12, e13, e14);
    }

    /* JADX INFO: renamed from: I */
    public static <E> AbstractC15407z<E> m79725I(E e10, E e11, E e12, E e13, E e14, E e15) {
        return m79733u(e10, e11, e12, e13, e14, e15);
    }

    /* JADX INFO: renamed from: J */
    public static <E> AbstractC15407z<E> m79726J(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18) {
        return m79733u(e10, e11, e12, e13, e14, e15, e16, e17, e18);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: K */
    public static <E> AbstractC15407z<E> m79727K(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20, E e21, E... eArr) {
        C14892o.m77287e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        objArr[6] = e16;
        objArr[7] = e17;
        objArr[8] = e18;
        objArr[9] = e19;
        objArr[10] = e20;
        objArr[11] = e21;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return m79733u(objArr);
    }

    /* JADX INFO: renamed from: M */
    public static <E> AbstractC15407z<E> m79728M(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C14892o.m77294l(comparator);
        Object[] objArrM79520m = C15369i0.m79520m(iterable);
        C15398u0.m79687b(objArrM79520m);
        Arrays.sort(objArrM79520m, comparator);
        return m79729q(objArrM79520m);
    }

    /* JADX INFO: renamed from: q */
    public static <E> AbstractC15407z<E> m79729q(Object[] objArr) {
        return m79730r(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: r */
    public static <E> AbstractC15407z<E> m79730r(Object[] objArr, int i10) {
        return i10 == 0 ? m79719C() : new C15406y0(objArr, i10);
    }

    /* JADX INFO: renamed from: s */
    public static <E> a<E> m79731s() {
        return new a<>();
    }

    /* JADX INFO: renamed from: t */
    public static <E> a<E> m79732t(int i10) {
        C15374k.m79552b(i10, "expectedSize");
        return new a<>(i10);
    }

    /* JADX INFO: renamed from: u */
    public static <E> AbstractC15407z<E> m79733u(Object... objArr) {
        return m79729q(C15398u0.m79687b(objArr));
    }

    /* JADX INFO: renamed from: v */
    public static <E> AbstractC15407z<E> m79734v(Iterable<? extends E> iterable) {
        C14892o.m77294l(iterable);
        return iterable instanceof Collection ? m79735w((Collection) iterable) : m79736x(iterable.iterator());
    }

    /* JADX INFO: renamed from: w */
    public static <E> AbstractC15407z<E> m79735w(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC15403x)) {
            return m79733u(collection.toArray());
        }
        AbstractC15407z<E> abstractC15407zMo79366e = ((AbstractC15403x) collection).mo79366e();
        return abstractC15407zMo79366e.mo79324m() ? m79729q(abstractC15407zMo79366e.toArray()) : abstractC15407zMo79366e;
    }

    /* JADX INFO: renamed from: x */
    public static <E> AbstractC15407z<E> m79736x(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m79719C();
        }
        E next = it.next();
        return !it.hasNext() ? m79720D(next) : new a().mo79454a(next).m79746l(it).m79747m();
    }

    /* JADX INFO: renamed from: y */
    public static <E> AbstractC15407z<E> m79737y(E[] eArr) {
        return eArr.length == 0 ? m79719C() : m79733u((Object[]) eArr.clone());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public AbstractC15382m1<E> listIterator(int i10) {
        C14892o.m77296n(i10, size());
        return isEmpty() ? (AbstractC15382m1<E>) f83112b : new b(this, i10);
    }

    /* JADX INFO: renamed from: L */
    public AbstractC15407z<E> mo79739L() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: N */
    public AbstractC15407z<E> subList(int i10, int i11) {
        C14892o.m77298p(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? m79719C() : m79741O(i10, i11);
    }

    /* JADX INFO: renamed from: O */
    public AbstractC15407z<E> m79741O(int i10, int i11) {
        return new d(i10, i11 - i10);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // kg.AbstractC15403x
    @Deprecated
    /* JADX INFO: renamed from: e */
    public final AbstractC15407z<E> mo79366e() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C15378l0.m79558a(this, obj);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: g */
    public int mo79320g(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C15378l0.m79559b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C15378l0.m79561d(this, obj);
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC15379l1<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public AbstractC15382m1<E> listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: kg.z$a */
    public static final class a<E> extends AbstractC15403x.a<E> {
        public a() {
            this(4);
        }

        @Override // kg.AbstractC15403x.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> mo79454a(E e10) {
            super.m79713e(e10);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a<E> m79744j(E... eArr) {
            super.m79714f(eArr);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a<E> m79745k(Iterable<? extends E> iterable) {
            super.mo79712b(iterable);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a<E> m79746l(Iterator<? extends E> it) {
            super.m79718c(it);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public AbstractC15407z<E> m79747m() {
            this.f83100c = true;
            return AbstractC15407z.m79730r(this.f83098a, this.f83099b);
        }

        /* JADX INFO: renamed from: n */
        public AbstractC15407z<E> m79748n(Comparator<? super E> comparator) {
            this.f83100c = true;
            Arrays.sort(this.f83098a, 0, this.f83099b, comparator);
            return AbstractC15407z.m79730r(this.f83098a, this.f83099b);
        }

        public a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: kg.z$c */
    public static class c<E> extends AbstractC15407z<E> {

        /* JADX INFO: renamed from: c */
        public final transient AbstractC15407z<E> f83114c;

        public c(AbstractC15407z<E> abstractC15407z) {
            this.f83114c = abstractC15407z;
        }

        @Override // kg.AbstractC15407z
        /* JADX INFO: renamed from: L */
        public AbstractC15407z<E> mo79739L() {
            return this.f83114c;
        }

        @Override // kg.AbstractC15407z, java.util.List
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public AbstractC15407z<E> subList(int i10, int i11) {
            C14892o.m77298p(i10, i11, size());
            return this.f83114c.subList(m79750Q(i11), m79750Q(i10)).mo79739L();
        }

        /* JADX INFO: renamed from: P */
        public final int m79749P(int i10) {
            return (size() - 1) - i10;
        }

        /* JADX INFO: renamed from: Q */
        public final int m79750Q(int i10) {
            return size() - i10;
        }

        @Override // kg.AbstractC15407z, kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f83114c.contains(obj);
        }

        @Override // java.util.List
        public E get(int i10) {
            C14892o.m77292j(i10, size());
            return this.f83114c.get(m79749P(i10));
        }

        @Override // kg.AbstractC15407z, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f83114c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return m79749P(iLastIndexOf);
            }
            return -1;
        }

        @Override // kg.AbstractC15407z, kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // kg.AbstractC15407z, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f83114c.indexOf(obj);
            if (iIndexOf >= 0) {
                return m79749P(iIndexOf);
            }
            return -1;
        }

        @Override // kg.AbstractC15407z, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: m */
        public boolean mo79324m() {
            return this.f83114c.mo79324m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83114c.size();
        }

        @Override // kg.AbstractC15407z, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: renamed from: kg.z$d */
    public class d extends AbstractC15407z<E> {

        /* JADX INFO: renamed from: c */
        public final transient int f83115c;

        /* JADX INFO: renamed from: d */
        public final transient int f83116d;

        public d(int i10, int i11) {
            this.f83115c = i10;
            this.f83116d = i11;
        }

        @Override // kg.AbstractC15407z, java.util.List
        /* JADX INFO: renamed from: N */
        public AbstractC15407z<E> subList(int i10, int i11) {
            C14892o.m77298p(i10, i11, this.f83116d);
            AbstractC15407z abstractC15407z = AbstractC15407z.this;
            int i12 = this.f83115c;
            return abstractC15407z.subList(i10 + i12, i11 + i12);
        }

        @Override // java.util.List
        public E get(int i10) {
            C14892o.m77292j(i10, this.f83116d);
            return AbstractC15407z.this.get(i10 + this.f83115c);
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: h */
        public Object[] mo79321h() {
            return AbstractC15407z.this.mo79321h();
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: i */
        public int mo79322i() {
            return AbstractC15407z.this.mo79323j() + this.f83115c + this.f83116d;
        }

        @Override // kg.AbstractC15407z, kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: j */
        public int mo79323j() {
            return AbstractC15407z.this.mo79323j() + this.f83115c;
        }

        @Override // kg.AbstractC15407z, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: m */
        public boolean mo79324m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83116d;
        }

        @Override // kg.AbstractC15407z, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }
}
