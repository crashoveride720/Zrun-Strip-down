package p739xn;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C15507i;
import kotlin.jvm.internal.C15526s;
import p527oo.InterfaceC16999a;
import p765yn.C20796n;

/* JADX INFO: renamed from: xn.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C20240v implements Collection<C20239u>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final byte[] f100034a;

    /* JADX INFO: renamed from: xn.v$a */
    public static final class a implements Iterator<C20239u>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final byte[] f100035a;

        /* JADX INFO: renamed from: b */
        public int f100036b;

        public a(byte[] bArr) {
            bArr.getClass();
            this.f100035a = bArr;
        }

        /* JADX INFO: renamed from: a */
        public byte m95651a() {
            int i10 = this.f100036b;
            byte[] bArr = this.f100035a;
            if (i10 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(i10));
            }
            this.f100036b = i10 + 1;
            return C20239u.m95630b(bArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f100036b < this.f100035a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C20239u next() {
            return C20239u.m95629a(m95651a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ C20240v(byte[] bArr) {
        this.f100034a = bArr;
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C20240v m95635e(byte[] bArr) {
        return new C20240v(bArr);
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m95636g(int i10) {
        return m95637h(new byte[i10]);
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m95637h(byte[] bArr) {
        bArr.getClass();
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m95638j(byte[] bArr, byte b10) {
        return C20796n.m97703y(bArr, b10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m95639o(byte[] bArr, Collection<C20239u> collection) {
        collection.getClass();
        Collection<C20239u> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C20239u) || !C20796n.m97703y(bArr, ((C20239u) obj).m95634f())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m95640q(byte[] bArr, Object obj) {
        return (obj instanceof C20240v) && C15526s.m79938b(bArr, ((C20240v) obj).m95650z());
    }

    /* JADX INFO: renamed from: r */
    public static final byte m95641r(byte[] bArr, int i10) {
        return C20239u.m95630b(bArr[i10]);
    }

    /* JADX INFO: renamed from: t */
    public static int m95642t(byte[] bArr) {
        return bArr.length;
    }

    /* JADX INFO: renamed from: u */
    public static int m95643u(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m95644v(byte[] bArr) {
        return bArr.length == 0;
    }

    /* JADX INFO: renamed from: w */
    public static Iterator<C20239u> m95645w(byte[] bArr) {
        return new a(bArr);
    }

    /* JADX INFO: renamed from: x */
    public static final void m95646x(byte[] bArr, int i10, byte b10) {
        bArr[i10] = b10;
    }

    /* JADX INFO: renamed from: y */
    public static String m95647y(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C20239u c20239u) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C20239u> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C20239u) {
            return m95648i(((C20239u) obj).m95634f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return m95639o(this.f100034a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m95640q(this.f100034a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m95643u(this.f100034a);
    }

    /* JADX INFO: renamed from: i */
    public boolean m95648i(byte b10) {
        return m95638j(this.f100034a, b10);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m95644v(this.f100034a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<C20239u> iterator() {
        return m95645w(this.f100034a);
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
        return m95642t(this.f100034a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }

    public String toString() {
        return m95647y(this.f100034a);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ byte[] m95650z() {
        return this.f100034a;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C15507i.m79890a(this);
    }
}
