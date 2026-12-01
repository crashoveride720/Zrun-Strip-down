package p739xn;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C15507i;
import kotlin.jvm.internal.C15526s;
import p527oo.InterfaceC16999a;
import p765yn.C20796n;

/* JADX INFO: renamed from: xn.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C20242x implements Collection<C20241w>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final int[] f100039a;

    /* JADX INFO: renamed from: xn.x$a */
    public static final class a implements Iterator<C20241w>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final int[] f100040a;

        /* JADX INFO: renamed from: b */
        public int f100041b;

        public a(int[] iArr) {
            iArr.getClass();
            this.f100040a = iArr;
        }

        /* JADX INFO: renamed from: a */
        public int m95674a() {
            int i10 = this.f100041b;
            int[] iArr = this.f100040a;
            if (i10 >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(i10));
            }
            this.f100041b = i10 + 1;
            return C20241w.m95653b(iArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f100041b < this.f100040a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C20241w next() {
            return C20241w.m95652a(m95674a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ C20242x(int[] iArr) {
        this.f100039a = iArr;
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C20242x m95658e(int[] iArr) {
        return new C20242x(iArr);
    }

    /* JADX INFO: renamed from: g */
    public static int[] m95659g(int i10) {
        return m95660h(new int[i10]);
    }

    /* JADX INFO: renamed from: h */
    public static int[] m95660h(int[] iArr) {
        iArr.getClass();
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m95661j(int[] iArr, int i10) {
        return C20796n.m97659A(iArr, i10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m95662o(int[] iArr, Collection<C20241w> collection) {
        collection.getClass();
        Collection<C20241w> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C20241w) || !C20796n.m97659A(iArr, ((C20241w) obj).m95657f())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m95663q(int[] iArr, Object obj) {
        return (obj instanceof C20242x) && C15526s.m79938b(iArr, ((C20242x) obj).m95673z());
    }

    /* JADX INFO: renamed from: r */
    public static final int m95664r(int[] iArr, int i10) {
        return C20241w.m95653b(iArr[i10]);
    }

    /* JADX INFO: renamed from: t */
    public static int m95665t(int[] iArr) {
        return iArr.length;
    }

    /* JADX INFO: renamed from: u */
    public static int m95666u(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m95667v(int[] iArr) {
        return iArr.length == 0;
    }

    /* JADX INFO: renamed from: w */
    public static Iterator<C20241w> m95668w(int[] iArr) {
        return new a(iArr);
    }

    /* JADX INFO: renamed from: x */
    public static final void m95669x(int[] iArr, int i10, int i11) {
        iArr[i10] = i11;
    }

    /* JADX INFO: renamed from: y */
    public static String m95670y(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C20241w c20241w) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C20241w> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C20241w) {
            return m95671i(((C20241w) obj).m95657f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return m95662o(this.f100039a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m95663q(this.f100039a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m95666u(this.f100039a);
    }

    /* JADX INFO: renamed from: i */
    public boolean m95671i(int i10) {
        return m95661j(this.f100039a, i10);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m95667v(this.f100039a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<C20241w> iterator() {
        return m95668w(this.f100039a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m95665t(this.f100039a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }

    public String toString() {
        return m95670y(this.f100039a);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ int[] m95673z() {
        return this.f100039a;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C15507i.m79890a(this);
    }
}
