package p790zn;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p527oo.InterfaceC16999a;
import p527oo.InterfaceC17003e;
import p614rp.C18248r0;
import p743y0.C20364b;
import p765yn.AbstractC20776d;
import retrofit2.C18109a0;
import to.C18912h;

/* JADX INFO: renamed from: zn.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C21367d<K, V> implements Map<K, V>, Serializable, InterfaceC17003e {

    /* JADX INFO: renamed from: n */
    public static final a f103374n = new a(null);

    /* JADX INFO: renamed from: o */
    public static final C21367d f103375o;

    /* JADX INFO: renamed from: a */
    public K[] f103376a;

    /* JADX INFO: renamed from: b */
    public V[] f103377b;

    /* JADX INFO: renamed from: c */
    public int[] f103378c;

    /* JADX INFO: renamed from: d */
    public int[] f103379d;

    /* JADX INFO: renamed from: e */
    public int f103380e;

    /* JADX INFO: renamed from: f */
    public int f103381f;

    /* JADX INFO: renamed from: g */
    public int f103382g;

    /* JADX INFO: renamed from: h */
    public int f103383h;

    /* JADX INFO: renamed from: i */
    public int f103384i;

    /* JADX INFO: renamed from: j */
    public C21369f<K> f103385j;

    /* JADX INFO: renamed from: k */
    public C21370g<V> f103386k;

    /* JADX INFO: renamed from: l */
    public C21368e<K, V> f103387l;

    /* JADX INFO: renamed from: m */
    public boolean f103388m;

    /* JADX INFO: renamed from: zn.d$b */
    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC16999a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C21367d<K, V> c21367d) {
            super(c21367d);
            c21367d.getClass();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public c<K, V> next() {
            m99576a();
            if (m99577b() >= m99579d().f103381f) {
                C18109a0.m88300a();
                return null;
            }
            int iM99577b = m99577b();
            m99581f(iM99577b + 1);
            m99582g(iM99577b);
            c<K, V> cVar = new c<>(m99579d(), m99578c());
            m99580e();
            return cVar;
        }

        /* JADX INFO: renamed from: i */
        public final void m99573i(StringBuilder sb2) {
            sb2.getClass();
            if (m99577b() >= m99579d().f103381f) {
                C18109a0.m88300a();
                return;
            }
            int iM99577b = m99577b();
            m99581f(iM99577b + 1);
            m99582g(iM99577b);
            Object obj = m99579d().f103376a[m99578c()];
            if (obj == m99579d()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = m99579d().f103377b;
            objArr.getClass();
            Object obj2 = objArr[m99578c()];
            if (obj2 == m99579d()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            m99580e();
        }

        /* JADX INFO: renamed from: j */
        public final int m99574j() {
            if (m99577b() >= m99579d().f103381f) {
                C18109a0.m88300a();
                return 0;
            }
            int iM99577b = m99577b();
            m99581f(iM99577b + 1);
            m99582g(iM99577b);
            Object obj = m99579d().f103376a[m99578c()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = m99579d().f103377b;
            objArr.getClass();
            Object obj2 = objArr[m99578c()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m99580e();
            return iHashCode2;
        }
    }

    /* JADX INFO: renamed from: zn.d$c */
    public static final class c<K, V> implements Map.Entry<K, V>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final C21367d<K, V> f103389a;

        /* JADX INFO: renamed from: b */
        public final int f103390b;

        /* JADX INFO: renamed from: c */
        public final int f103391c;

        public c(C21367d<K, V> c21367d, int i10) {
            c21367d.getClass();
            this.f103389a = c21367d;
            this.f103390b = i10;
            this.f103391c = c21367d.f103383h;
        }

        /* JADX INFO: renamed from: a */
        private final void m99575a() {
            if (this.f103389a.f103383h != this.f103391c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C15526s.m79938b(entry.getKey(), getKey()) && C15526s.m79938b(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            m99575a();
            return (K) this.f103389a.f103376a[this.f103390b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            m99575a();
            Object[] objArr = this.f103389a.f103377b;
            objArr.getClass();
            return (V) objArr[this.f103390b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            m99575a();
            this.f103389a.m99557o();
            Object[] objArrM99555l = this.f103389a.m99555l();
            int i10 = this.f103390b;
            V v11 = (V) objArrM99555l[i10];
            objArrM99555l[i10] = v10;
            return v11;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: zn.d$d */
    public static class d<K, V> {

        /* JADX INFO: renamed from: a */
        public final C21367d<K, V> f103392a;

        /* JADX INFO: renamed from: b */
        public int f103393b;

        /* JADX INFO: renamed from: c */
        public int f103394c;

        /* JADX INFO: renamed from: d */
        public int f103395d;

        public d(C21367d<K, V> c21367d) {
            c21367d.getClass();
            this.f103392a = c21367d;
            this.f103394c = -1;
            this.f103395d = c21367d.f103383h;
            m99580e();
        }

        /* JADX INFO: renamed from: a */
        public final void m99576a() {
            if (this.f103392a.f103383h == this.f103395d) {
                return;
            }
            C20364b.m96000a();
        }

        /* JADX INFO: renamed from: b */
        public final int m99577b() {
            return this.f103393b;
        }

        /* JADX INFO: renamed from: c */
        public final int m99578c() {
            return this.f103394c;
        }

        /* JADX INFO: renamed from: d */
        public final C21367d<K, V> m99579d() {
            return this.f103392a;
        }

        /* JADX INFO: renamed from: e */
        public final void m99580e() {
            while (this.f103393b < this.f103392a.f103381f) {
                int[] iArr = this.f103392a.f103378c;
                int i10 = this.f103393b;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.f103393b = i10 + 1;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m99581f(int i10) {
            this.f103393b = i10;
        }

        /* JADX INFO: renamed from: g */
        public final void m99582g(int i10) {
            this.f103394c = i10;
        }

        public final boolean hasNext() {
            return this.f103393b < this.f103392a.f103381f;
        }

        public final void remove() {
            m99576a();
            if (this.f103394c == -1) {
                C18248r0.m88772a("Call next() before removing element from the iterator.");
                return;
            }
            this.f103392a.m99557o();
            this.f103392a.m99548M(this.f103394c);
            this.f103394c = -1;
            this.f103395d = this.f103392a.f103383h;
        }
    }

    /* JADX INFO: renamed from: zn.d$e */
    public static final class e<K, V> extends d<K, V> implements Iterator<K>, InterfaceC16999a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C21367d<K, V> c21367d) {
            super(c21367d);
            c21367d.getClass();
        }

        @Override // java.util.Iterator
        public K next() {
            m99576a();
            if (m99577b() >= m99579d().f103381f) {
                C18109a0.m88300a();
                return null;
            }
            int iM99577b = m99577b();
            m99581f(iM99577b + 1);
            m99582g(iM99577b);
            K k10 = (K) m99579d().f103376a[m99578c()];
            m99580e();
            return k10;
        }
    }

    /* JADX INFO: renamed from: zn.d$f */
    public static final class f<K, V> extends d<K, V> implements Iterator<V>, InterfaceC16999a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C21367d<K, V> c21367d) {
            super(c21367d);
            c21367d.getClass();
        }

        @Override // java.util.Iterator
        public V next() {
            m99576a();
            if (m99577b() >= m99579d().f103381f) {
                C18109a0.m88300a();
                return null;
            }
            int iM99577b = m99577b();
            m99581f(iM99577b + 1);
            m99582g(iM99577b);
            Object[] objArr = m99579d().f103377b;
            objArr.getClass();
            V v10 = (V) objArr[m99578c()];
            m99580e();
            return v10;
        }
    }

    static {
        C21367d c21367d = new C21367d(0);
        c21367d.f103388m = true;
        f103375o = c21367d;
    }

    public C21367d(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f103376a = kArr;
        this.f103377b = vArr;
        this.f103378c = iArr;
        this.f103379d = iArr2;
        this.f103380e = i10;
        this.f103381f = i11;
        this.f103382g = f103374n.m99570d(m99537A());
    }

    /* JADX INFO: renamed from: J */
    private final void m99526J() {
        this.f103383h++;
    }

    /* JADX INFO: renamed from: t */
    private final void m99535t(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        if (i10 > m99565y()) {
            int iM97576e = AbstractC20776d.f101994a.m97576e(m99565y(), i10);
            this.f103376a = (K[]) C21366c.m99520e(this.f103376a, iM97576e);
            V[] vArr = this.f103377b;
            this.f103377b = vArr != null ? (V[]) C21366c.m99520e(vArr, iM97576e) : null;
            this.f103378c = Arrays.copyOf(this.f103378c, iM97576e);
            int iM99569c = f103374n.m99569c(iM97576e);
            if (iM99569c > m99537A()) {
                m99546K(iM99569c);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m99536u(int i10) {
        if (m99552Q(i10)) {
            m99558p(true);
        } else {
            m99535t(this.f103381f + i10);
        }
    }

    /* JADX INFO: renamed from: A */
    public final int m99537A() {
        return this.f103379d.length;
    }

    /* JADX INFO: renamed from: B */
    public Set<K> m99538B() {
        C21369f<K> c21369f = this.f103385j;
        if (c21369f != null) {
            return c21369f;
        }
        C21369f<K> c21369f2 = new C21369f<>(this);
        this.f103385j = c21369f2;
        return c21369f2;
    }

    /* JADX INFO: renamed from: C */
    public int m99539C() {
        return this.f103384i;
    }

    /* JADX INFO: renamed from: D */
    public Collection<V> m99540D() {
        C21370g<V> c21370g = this.f103386k;
        if (c21370g != null) {
            return c21370g;
        }
        C21370g<V> c21370g2 = new C21370g<>(this);
        this.f103386k = c21370g2;
        return c21370g2;
    }

    /* JADX INFO: renamed from: E */
    public final int m99541E(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * (-1640531527)) >>> this.f103382g;
    }

    /* JADX INFO: renamed from: F */
    public final e<K, V> m99542F() {
        return new e<>(this);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m99543G(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        m99536u(collection.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = collection.iterator();
        while (it.hasNext()) {
            if (m99544H(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m99544H(Map.Entry<? extends K, ? extends V> entry) {
        int iM99554k = m99554k(entry.getKey());
        V[] vArrM99555l = m99555l();
        if (iM99554k >= 0) {
            vArrM99555l[iM99554k] = entry.getValue();
            return true;
        }
        int i10 = (-iM99554k) - 1;
        if (C15526s.m79938b(entry.getValue(), vArrM99555l[i10])) {
            return false;
        }
        vArrM99555l[i10] = entry.getValue();
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m99545I(int i10) {
        int iM99541E = m99541E(this.f103376a[i10]);
        int i11 = this.f103380e;
        while (true) {
            int[] iArr = this.f103379d;
            if (iArr[iM99541E] == 0) {
                iArr[iM99541E] = i10 + 1;
                this.f103378c[i10] = iM99541E;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iM99541E = iM99541E == 0 ? m99537A() - 1 : iM99541E - 1;
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m99546K(int i10) {
        m99526J();
        int i11 = 0;
        if (this.f103381f > size()) {
            m99558p(false);
        }
        this.f103379d = new int[i10];
        this.f103382g = f103374n.m99570d(i10);
        while (i11 < this.f103381f) {
            int i12 = i11 + 1;
            if (!m99545I(i11)) {
                C18248r0.m88772a("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                return;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m99547L(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        m99557o();
        int iM99563w = m99563w(entry.getKey());
        if (iM99563w < 0) {
            return false;
        }
        V[] vArr = this.f103377b;
        vArr.getClass();
        if (!C15526s.m79938b(vArr[iM99563w], entry.getValue())) {
            return false;
        }
        m99548M(iM99563w);
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final void m99548M(int i10) {
        C21366c.m99521f(this.f103376a, i10);
        V[] vArr = this.f103377b;
        if (vArr != null) {
            C21366c.m99521f(vArr, i10);
        }
        m99549N(this.f103378c[i10]);
        this.f103378c[i10] = -1;
        this.f103384i = size() - 1;
        m99526J();
    }

    /* JADX INFO: renamed from: N */
    public final void m99549N(int i10) {
        int iM91896h = C18912h.m91896h(this.f103380e * 2, m99537A() / 2);
        int i11 = 0;
        int i12 = i10;
        do {
            i10 = i10 == 0 ? m99537A() - 1 : i10 - 1;
            i11++;
            int i13 = this.f103380e;
            int[] iArr = this.f103379d;
            if (i11 > i13) {
                iArr[i12] = 0;
                return;
            }
            int i14 = iArr[i10];
            if (i14 == 0) {
                iArr[i12] = 0;
                return;
            }
            if (i14 < 0) {
                iArr[i12] = -1;
            } else {
                int i15 = i14 - 1;
                if (((m99541E(this.f103376a[i15]) - i10) & (m99537A() - 1)) >= i11) {
                    this.f103379d[i12] = i14;
                    this.f103378c[i15] = i12;
                }
                iM91896h--;
            }
            i12 = i10;
            i11 = 0;
            iM91896h--;
        } while (iM91896h >= 0);
        this.f103379d[i12] = -1;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m99550O(K k10) {
        m99557o();
        int iM99563w = m99563w(k10);
        if (iM99563w < 0) {
            return false;
        }
        m99548M(iM99563w);
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m99551P(V v10) {
        m99557o();
        int iM99564x = m99564x(v10);
        if (iM99564x < 0) {
            return false;
        }
        m99548M(iM99564x);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m99552Q(int i10) {
        int iM99565y = m99565y();
        int i11 = this.f103381f;
        int i12 = iM99565y - i11;
        int size = i11 - size();
        return i12 < i10 && i12 + size >= i10 && size >= m99565y() / 4;
    }

    /* JADX INFO: renamed from: R */
    public final f<K, V> m99553R() {
        return new f<>(this);
    }

    @Override // java.util.Map
    public void clear() {
        m99557o();
        int i10 = this.f103381f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f103378c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f103379d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        C21366c.m99522g(this.f103376a, 0, this.f103381f);
        V[] vArr = this.f103377b;
        if (vArr != null) {
            C21366c.m99522g(vArr, 0, this.f103381f);
        }
        this.f103384i = 0;
        this.f103381f = 0;
        m99526J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m99563w(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m99564x(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m99566z();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && m99561s((Map) obj);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V get(Object obj) {
        int iM99563w = m99563w(obj);
        if (iM99563w < 0) {
            return null;
        }
        V[] vArr = this.f103377b;
        vArr.getClass();
        return vArr[iM99563w];
    }

    @Override // java.util.Map
    public int hashCode() {
        b<K, V> bVarM99562v = m99562v();
        int iM99574j = 0;
        while (bVarM99562v.hasNext()) {
            iM99574j += bVarM99562v.m99574j();
        }
        return iM99574j;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m99554k(K k10) {
        m99557o();
        while (true) {
            int iM99541E = m99541E(k10);
            int iM91896h = C18912h.m91896h(this.f103380e * 2, m99537A() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.f103379d[iM99541E];
                if (i11 <= 0) {
                    if (this.f103381f >= m99565y()) {
                        m99536u(1);
                        break;
                    }
                    int i12 = this.f103381f;
                    int i13 = i12 + 1;
                    this.f103381f = i13;
                    this.f103376a[i12] = k10;
                    this.f103378c[i12] = iM99541E;
                    this.f103379d[iM99541E] = i13;
                    this.f103384i = size() + 1;
                    m99526J();
                    if (i10 > this.f103380e) {
                        this.f103380e = i10;
                    }
                    return i12;
                }
                if (C15526s.m79938b(this.f103376a[i11 - 1], k10)) {
                    return -i11;
                }
                i10++;
                if (i10 > iM91896h) {
                    m99546K(m99537A() * 2);
                    break;
                }
                iM99541E = iM99541E == 0 ? m99537A() - 1 : iM99541E - 1;
            }
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m99538B();
    }

    /* JADX INFO: renamed from: l */
    public final V[] m99555l() {
        V[] vArr = this.f103377b;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) C21366c.m99519d(m99565y());
        this.f103377b = vArr2;
        return vArr2;
    }

    /* JADX INFO: renamed from: n */
    public final Map<K, V> m99556n() {
        m99557o();
        this.f103388m = true;
        if (size() > 0) {
            return this;
        }
        C21367d c21367d = f103375o;
        c21367d.getClass();
        return c21367d;
    }

    /* JADX INFO: renamed from: o */
    public final void m99557o() {
        if (this.f103388m) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m99558p(boolean z10) {
        int i10;
        V[] vArr = this.f103377b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f103381f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f103378c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f103376a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f103379d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        C21366c.m99522g(this.f103376a, i12, i10);
        if (vArr != null) {
            C21366c.m99522g(vArr, i12, this.f103381f);
        }
        this.f103381f = i12;
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        m99557o();
        int iM99554k = m99554k(k10);
        V[] vArrM99555l = m99555l();
        if (iM99554k >= 0) {
            vArrM99555l[iM99554k] = v10;
            return null;
        }
        int i10 = (-iM99554k) - 1;
        V v11 = vArrM99555l[i10];
        vArrM99555l[i10] = v10;
        return v11;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        map.getClass();
        m99557o();
        m99543G(map.entrySet());
    }

    /* JADX INFO: renamed from: q */
    public final boolean m99559q(Collection<?> collection) {
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!m99560r((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m99560r(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        int iM99563w = m99563w(entry.getKey());
        if (iM99563w < 0) {
            return false;
        }
        V[] vArr = this.f103377b;
        vArr.getClass();
        return C15526s.m79938b(vArr[iM99563w], entry.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V remove(Object obj) {
        m99557o();
        int iM99563w = m99563w(obj);
        if (iM99563w < 0) {
            return null;
        }
        V[] vArr = this.f103377b;
        vArr.getClass();
        V v10 = vArr[iM99563w];
        m99548M(iM99563w);
        return v10;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m99561s(Map<?, ?> map) {
        return size() == map.size() && m99559q(map.entrySet());
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m99539C();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        b<K, V> bVarM99562v = m99562v();
        int i10 = 0;
        while (bVarM99562v.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            bVarM99562v.m99573i(sb2);
            i10++;
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public final b<K, V> m99562v() {
        return new b<>(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m99540D();
    }

    /* JADX INFO: renamed from: w */
    public final int m99563w(K k10) {
        int iM99541E = m99541E(k10);
        int i10 = this.f103380e;
        while (true) {
            int i11 = this.f103379d[iM99541E];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (C15526s.m79938b(this.f103376a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iM99541E = iM99541E == 0 ? m99537A() - 1 : iM99541E - 1;
        }
    }

    /* JADX INFO: renamed from: x */
    public final int m99564x(V v10) {
        int i10 = this.f103381f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f103378c[i10] >= 0) {
                V[] vArr = this.f103377b;
                vArr.getClass();
                if (C15526s.m79938b(vArr[i10], v10)) {
                    return i10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final int m99565y() {
        return this.f103376a.length;
    }

    /* JADX INFO: renamed from: z */
    public Set<Map.Entry<K, V>> m99566z() {
        C21368e<K, V> c21368e = this.f103387l;
        if (c21368e != null) {
            return c21368e;
        }
        C21368e<K, V> c21368e2 = new C21368e<>(this);
        this.f103387l = c21368e2;
        return c21368e2;
    }

    /* JADX INFO: renamed from: zn.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final int m99569c(int i10) {
            return Integer.highestOneBit(C18912h.m91892d(i10, 1) * 3);
        }

        /* JADX INFO: renamed from: d */
        public final int m99570d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        /* JADX INFO: renamed from: e */
        public final C21367d m99571e() {
            return C21367d.f103375o;
        }

        public a() {
        }
    }

    public C21367d() {
        this(8);
    }

    public C21367d(int i10) {
        this(C21366c.m99519d(i10), null, new int[i10], new int[f103374n.m99569c(i10)], 2, 0);
    }
}
