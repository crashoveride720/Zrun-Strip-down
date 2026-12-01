package kg;

import com.artillery.ctc.uitls.MemoryConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.e0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15357e0<E> extends AbstractC15403x<E> implements Set<E> {

    /* JADX INFO: renamed from: b */
    public transient AbstractC15407z<E> f82997b;

    /* JADX INFO: renamed from: kg.e0$a */
    public static class a<E> extends AbstractC15403x.a<E> {

        /* JADX INFO: renamed from: d */
        public Object[] f82998d;

        /* JADX INFO: renamed from: e */
        public int f82999e;

        public a() {
            super(4);
        }

        @Override // kg.AbstractC15403x.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> mo79454a(E e10) {
            C14892o.m77294l(e10);
            if (this.f82998d != null && AbstractC15357e0.m79448s(this.f83099b) <= this.f82998d.length) {
                m79458l(e10);
                return this;
            }
            this.f82998d = null;
            super.m79713e(e10);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a<E> m79456j(E... eArr) {
            if (this.f82998d == null) {
                super.m79714f(eArr);
                return this;
            }
            for (E e10 : eArr) {
                mo79454a(e10);
            }
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a<E> m79457k(Iterable<? extends E> iterable) {
            C14892o.m77294l(iterable);
            if (this.f82998d == null) {
                super.mo79712b(iterable);
                return this;
            }
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                mo79454a(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final void m79458l(E e10) {
            Objects.requireNonNull(this.f82998d);
            int length = this.f82998d.length - 1;
            int iHashCode = e10.hashCode();
            int iM79691b = C15399v.m79691b(iHashCode);
            while (true) {
                int i10 = iM79691b & length;
                Object[] objArr = this.f82998d;
                Object obj = objArr[i10];
                if (obj == null) {
                    objArr[i10] = e10;
                    this.f82999e += iHashCode;
                    super.m79713e(e10);
                    return;
                } else if (obj.equals(e10)) {
                    return;
                } else {
                    iM79691b = i10 + 1;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public AbstractC15357e0<E> m79459m() {
            AbstractC15357e0<E> abstractC15357e0M79449t;
            int i10 = this.f83099b;
            if (i10 == 0) {
                return AbstractC15357e0.m79452y();
            }
            if (i10 == 1) {
                Object obj = this.f83098a[0];
                Objects.requireNonNull(obj);
                return AbstractC15357e0.m79453z(obj);
            }
            if (this.f82998d == null || AbstractC15357e0.m79448s(i10) != this.f82998d.length) {
                abstractC15357e0M79449t = AbstractC15357e0.m79449t(this.f83099b, this.f83098a);
                this.f83099b = abstractC15357e0M79449t.size();
            } else {
                boolean zM79445E = AbstractC15357e0.m79445E(this.f83099b, this.f83098a.length);
                Object[] objArrCopyOf = this.f83098a;
                if (zM79445E) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, this.f83099b);
                }
                int i11 = this.f82999e;
                Object[] objArr = this.f82998d;
                abstractC15357e0M79449t = new C15346a1<>(objArrCopyOf, i11, objArr, objArr.length - 1, this.f83099b);
            }
            this.f83100c = true;
            this.f82998d = null;
            return abstractC15357e0M79449t;
        }
    }

    /* JADX INFO: renamed from: A */
    public static <E> AbstractC15357e0<E> m79442A(E e10, E e11) {
        return m79449t(2, e10, e11);
    }

    /* JADX INFO: renamed from: C */
    public static <E> AbstractC15357e0<E> m79443C(E e10, E e11, E e12) {
        return m79449t(3, e10, e11, e12);
    }

    /* JADX INFO: renamed from: D */
    public static <E> AbstractC15357e0<E> m79444D(E e10, E e11, E e12, E e13, E e14) {
        return m79449t(5, e10, e11, e12, e13, e14);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m79445E(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    /* JADX INFO: renamed from: s */
    public static int m79448s(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            C14892o.m77287e(iMax < 1073741824, "collection too large");
            return MemoryConstants.f12967GB;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: t */
    public static <E> AbstractC15357e0<E> m79449t(int i10, Object... objArr) {
        if (i10 == 0) {
            return m79452y();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m79453z(obj);
        }
        int iM79448s = m79448s(i10);
        Object[] objArr2 = new Object[iM79448s];
        int i11 = iM79448s - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objM79686a = C15398u0.m79686a(objArr[i14], i14);
            int iHashCode = objM79686a.hashCode();
            int iM79691b = C15399v.m79691b(iHashCode);
            while (true) {
                int i15 = iM79691b & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objM79686a;
                    objArr2[i15] = objM79686a;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objM79686a)) {
                    break;
                }
                iM79691b++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C15364g1(obj3);
        }
        if (m79448s(i13) < iM79448s / 2) {
            return m79449t(i13, objArr);
        }
        if (m79445E(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C15346a1(objArr, i12, objArr2, i11, i13);
    }

    /* JADX INFO: renamed from: u */
    public static <E> AbstractC15357e0<E> m79450u(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC15357e0) && !(collection instanceof SortedSet)) {
            AbstractC15357e0<E> abstractC15357e0 = (AbstractC15357e0) collection;
            if (!abstractC15357e0.mo79324m()) {
                return abstractC15357e0;
            }
        }
        Object[] array = collection.toArray();
        return m79449t(array.length, array);
    }

    /* JADX INFO: renamed from: v */
    public static <E> AbstractC15357e0<E> m79451v(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? m79449t(eArr.length, (Object[]) eArr.clone()) : m79453z(eArr[0]);
        }
        return m79452y();
    }

    /* JADX INFO: renamed from: y */
    public static <E> AbstractC15357e0<E> m79452y() {
        return C15346a1.f82918i;
    }

    /* JADX INFO: renamed from: z */
    public static <E> AbstractC15357e0<E> m79453z(E e10) {
        return new C15364g1(e10);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: e */
    public AbstractC15407z<E> mo79366e() {
        AbstractC15407z<E> abstractC15407z = this.f82997b;
        if (abstractC15407z != null) {
            return abstractC15407z;
        }
        AbstractC15407z<E> abstractC15407zMo79326w = mo79326w();
        this.f82997b = abstractC15407zMo79326w;
        return abstractC15407zMo79326w;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC15357e0) && mo79327x() && ((AbstractC15357e0) obj).mo79327x() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C15361f1.m79463a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C15361f1.m79466d(this);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: o */
    public abstract AbstractC15379l1<E> iterator();

    /* JADX INFO: renamed from: w */
    public AbstractC15407z<E> mo79326w() {
        return AbstractC15407z.m79729q(toArray());
    }

    /* JADX INFO: renamed from: x */
    public boolean mo79327x() {
        return false;
    }
}
