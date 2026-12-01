package kg;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import ng.C16475f;
import p416jg.C14888k;
import p416jg.C14892o;
import p743y0.C20364b;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: kg.m */
/* JADX INFO: loaded from: classes4.dex */
public class C15380m<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: j */
    public static final Object f83050j = new Object();

    /* JADX INFO: renamed from: a */
    public transient Object f83051a;

    /* JADX INFO: renamed from: b */
    public transient int[] f83052b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f83053c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f83054d;

    /* JADX INFO: renamed from: e */
    public transient int f83055e;

    /* JADX INFO: renamed from: f */
    public transient int f83056f;

    /* JADX INFO: renamed from: g */
    public transient Set<K> f83057g;

    /* JADX INFO: renamed from: h */
    public transient Set<Map.Entry<K, V>> f83058h;

    /* JADX INFO: renamed from: i */
    public transient Collection<V> f83059i;

    /* JADX INFO: renamed from: kg.m$a */
    public class a extends C15380m<K, V>.e<K> {
        public a() {
            super(C15380m.this, null);
        }

        @Override // kg.C15380m.e
        /* JADX INFO: renamed from: b */
        public K mo79617b(int i10) {
            return (K) C15380m.this.m79591K(i10);
        }
    }

    /* JADX INFO: renamed from: kg.m$b */
    public class b extends C15380m<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super(C15380m.this, null);
        }

        @Override // kg.C15380m.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> mo79617b(int i10) {
            return new g(i10);
        }
    }

    /* JADX INFO: renamed from: kg.m$c */
    public class c extends C15380m<K, V>.e<V> {
        public c() {
            super(C15380m.this, null);
        }

        @Override // kg.C15380m.e
        /* JADX INFO: renamed from: b */
        public V mo79617b(int i10) {
            return (V) C15380m.this.m79607a0(i10);
        }
    }

    /* JADX INFO: renamed from: kg.m$d */
    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C15380m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapM79581A = C15380m.this.m79581A();
            if (mapM79581A != null) {
                return mapM79581A.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM79588H = C15380m.this.m79588H(entry.getKey());
                if (iM79588H != -1 && C14888k.m77276a(C15380m.this.m79607a0(iM79588H), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C15380m.this.m79583C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM79586F;
            int iM79627f;
            Map<K, V> mapM79581A = C15380m.this.m79581A();
            if (mapM79581A != null) {
                return mapM79581A.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C15380m.this.m79594N() || (iM79627f = C15383n.m79627f(entry.getKey(), entry.getValue(), (iM79586F = C15380m.this.m79586F()), C15380m.this.m79598R(), C15380m.this.m79596P(), C15380m.this.m79597Q(), C15380m.this.m79599S())) == -1) {
                return false;
            }
            C15380m.this.m79593M(iM79627f, iM79586F);
            C15380m.m79570e(C15380m.this);
            C15380m.this.m79587G();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C15380m.this.size();
        }
    }

    /* JADX INFO: renamed from: kg.m$f */
    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C15380m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C15380m.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C15380m.this.m79592L();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapM79581A = C15380m.this.m79581A();
            if (mapM79581A != null) {
                return mapM79581A.keySet().remove(obj);
            }
            return C15380m.this.m79595O(obj) != C15380m.f83050j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C15380m.this.size();
        }
    }

    /* JADX INFO: renamed from: kg.m$g */
    public final class g extends AbstractC15356e<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f83069a;

        /* JADX INFO: renamed from: b */
        public int f83070b;

        public g(int i10) {
            this.f83069a = (K) C15380m.this.m79591K(i10);
            this.f83070b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m79621a() {
            int i10 = this.f83070b;
            if (i10 == -1 || i10 >= C15380m.this.size() || !C14888k.m77276a(this.f83069a, C15380m.this.m79591K(this.f83070b))) {
                this.f83070b = C15380m.this.m79588H(this.f83069a);
            }
        }

        @Override // kg.AbstractC15356e, java.util.Map.Entry
        public K getKey() {
            return this.f83069a;
        }

        @Override // kg.AbstractC15356e, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapM79581A = C15380m.this.m79581A();
            if (mapM79581A != null) {
                return (V) C15396t0.m79684a(mapM79581A.get(this.f83069a));
            }
            m79621a();
            int i10 = this.f83070b;
            return i10 == -1 ? (V) C15396t0.m79685b() : (V) C15380m.this.m79607a0(i10);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            Map<K, V> mapM79581A = C15380m.this.m79581A();
            if (mapM79581A != null) {
                return (V) C15396t0.m79684a(mapM79581A.put(this.f83069a, v10));
            }
            m79621a();
            int i10 = this.f83070b;
            C15380m c15380m = C15380m.this;
            if (i10 == -1) {
                c15380m.put(this.f83069a, v10);
                return (V) C15396t0.m79685b();
            }
            V v11 = (V) c15380m.m79607a0(i10);
            C15380m.this.m79606Z(this.f83070b, v10);
            return v11;
        }
    }

    /* JADX INFO: renamed from: kg.m$h */
    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C15380m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C15380m.this.m79608b0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C15380m.this.size();
        }
    }

    public C15380m() {
        m79589I(3);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m79570e(C15380m c15380m) {
        int i10 = c15380m.f83056f;
        c15380m.f83056f = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: u */
    public static <K, V> C15380m<K, V> m79579u() {
        return new C15380m<>();
    }

    /* JADX INFO: renamed from: z */
    public static <K, V> C15380m<K, V> m79580z(int i10) {
        return new C15380m<>(i10);
    }

    /* JADX INFO: renamed from: A */
    public Map<K, V> m79581A() {
        Object obj = this.f83051a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final int m79582B(int i10) {
        return m79596P()[i10];
    }

    /* JADX INFO: renamed from: C */
    public Iterator<Map.Entry<K, V>> m79583C() {
        Map<K, V> mapM79581A = m79581A();
        return mapM79581A != null ? mapM79581A.entrySet().iterator() : new b();
    }

    /* JADX INFO: renamed from: D */
    public int m79584D() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: E */
    public int m79585E(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f83056f) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: F */
    public final int m79586F() {
        return (1 << (this.f83055e & 31)) - 1;
    }

    /* JADX INFO: renamed from: G */
    public void m79587G() {
        this.f83055e += 32;
    }

    /* JADX INFO: renamed from: H */
    public final int m79588H(Object obj) {
        if (m79594N()) {
            return -1;
        }
        int iM79692c = C15399v.m79692c(obj);
        int iM79586F = m79586F();
        int iM79629h = C15383n.m79629h(m79598R(), iM79692c & iM79586F);
        if (iM79629h == 0) {
            return -1;
        }
        int iM79623b = C15383n.m79623b(iM79692c, iM79586F);
        do {
            int i10 = iM79629h - 1;
            int iM79582B = m79582B(i10);
            if (C15383n.m79623b(iM79582B, iM79586F) == iM79623b && C14888k.m77276a(obj, m79591K(i10))) {
                return i10;
            }
            iM79629h = C15383n.m79624c(iM79582B, iM79586F);
        } while (iM79629h != 0);
        return -1;
    }

    /* JADX INFO: renamed from: I */
    public void m79589I(int i10) {
        C14892o.m77287e(i10 >= 0, "Expected size must be >= 0");
        this.f83055e = C16475f.m82784g(i10, 1, 1073741823);
    }

    /* JADX INFO: renamed from: J */
    public void m79590J(int i10, K k10, V v10, int i11, int i12) {
        m79603W(i10, C15383n.m79625d(i11, 0, i12));
        m79605Y(i10, k10);
        m79606Z(i10, v10);
    }

    /* JADX INFO: renamed from: K */
    public final K m79591K(int i10) {
        return (K) m79597Q()[i10];
    }

    /* JADX INFO: renamed from: L */
    public Iterator<K> m79592L() {
        Map<K, V> mapM79581A = m79581A();
        return mapM79581A != null ? mapM79581A.keySet().iterator() : new a();
    }

    /* JADX INFO: renamed from: M */
    public void m79593M(int i10, int i11) {
        Object objM79598R = m79598R();
        int[] iArrM79596P = m79596P();
        Object[] objArrM79597Q = m79597Q();
        Object[] objArrM79599S = m79599S();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrM79597Q[i10] = null;
            objArrM79599S[i10] = null;
            iArrM79596P[i10] = 0;
            return;
        }
        Object obj = objArrM79597Q[i12];
        objArrM79597Q[i10] = obj;
        objArrM79599S[i10] = objArrM79599S[i12];
        objArrM79597Q[i12] = null;
        objArrM79599S[i12] = null;
        iArrM79596P[i10] = iArrM79596P[i12];
        iArrM79596P[i12] = 0;
        int iM79692c = C15399v.m79692c(obj) & i11;
        int iM79629h = C15383n.m79629h(objM79598R, iM79692c);
        if (iM79629h == size) {
            C15383n.m79630i(objM79598R, iM79692c, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iM79629h - 1;
            int i14 = iArrM79596P[i13];
            int iM79624c = C15383n.m79624c(i14, i11);
            if (iM79624c == size) {
                iArrM79596P[i13] = C15383n.m79625d(i14, i10 + 1, i11);
                return;
            }
            iM79629h = iM79624c;
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m79594N() {
        return this.f83051a == null;
    }

    /* JADX INFO: renamed from: O */
    public final Object m79595O(Object obj) {
        int iM79586F;
        int iM79627f;
        if (!m79594N() && (iM79627f = C15383n.m79627f(obj, null, (iM79586F = m79586F()), m79598R(), m79596P(), m79597Q(), null)) != -1) {
            V vM79607a0 = m79607a0(iM79627f);
            m79593M(iM79627f, iM79586F);
            this.f83056f--;
            m79587G();
            return vM79607a0;
        }
        return f83050j;
    }

    /* JADX INFO: renamed from: P */
    public final int[] m79596P() {
        int[] iArr = this.f83052b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: Q */
    public final Object[] m79597Q() {
        Object[] objArr = this.f83053c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: R */
    public final Object m79598R() {
        Object obj = this.f83051a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: S */
    public final Object[] m79599S() {
        Object[] objArr = this.f83054d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: T */
    public void m79600T(int i10) {
        this.f83052b = Arrays.copyOf(m79596P(), i10);
        this.f83053c = Arrays.copyOf(m79597Q(), i10);
        this.f83054d = Arrays.copyOf(m79599S(), i10);
    }

    /* JADX INFO: renamed from: U */
    public final void m79601U(int i10) {
        int iMin;
        int length = m79596P().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        m79600T(iMin);
    }

    /* JADX INFO: renamed from: V */
    public final int m79602V(int i10, int i11, int i12, int i13) {
        Object objM79622a = C15383n.m79622a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C15383n.m79630i(objM79622a, i12 & i14, i13 + 1);
        }
        Object objM79598R = m79598R();
        int[] iArrM79596P = m79596P();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iM79629h = C15383n.m79629h(objM79598R, i15);
            while (iM79629h != 0) {
                int i16 = iM79629h - 1;
                int i17 = iArrM79596P[i16];
                int iM79623b = C15383n.m79623b(i17, i10) | i15;
                int i18 = iM79623b & i14;
                int iM79629h2 = C15383n.m79629h(objM79622a, i18);
                C15383n.m79630i(objM79622a, i18, iM79629h);
                iArrM79596P[i16] = C15383n.m79625d(iM79623b, iM79629h2, i14);
                iM79629h = C15383n.m79624c(i17, i10);
            }
        }
        this.f83051a = objM79622a;
        m79604X(i14);
        return i14;
    }

    /* JADX INFO: renamed from: W */
    public final void m79603W(int i10, int i11) {
        m79596P()[i10] = i11;
    }

    /* JADX INFO: renamed from: X */
    public final void m79604X(int i10) {
        this.f83055e = C15383n.m79625d(this.f83055e, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    /* JADX INFO: renamed from: Y */
    public final void m79605Y(int i10, K k10) {
        m79597Q()[i10] = k10;
    }

    /* JADX INFO: renamed from: Z */
    public final void m79606Z(int i10, V v10) {
        m79599S()[i10] = v10;
    }

    /* JADX INFO: renamed from: a0 */
    public final V m79607a0(int i10) {
        return (V) m79599S()[i10];
    }

    /* JADX INFO: renamed from: b0 */
    public Iterator<V> m79608b0() {
        Map<K, V> mapM79581A = m79581A();
        return mapM79581A != null ? mapM79581A.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m79594N()) {
            return;
        }
        m79587G();
        Map<K, V> mapM79581A = m79581A();
        if (mapM79581A != null) {
            this.f83055e = C16475f.m82784g(size(), 3, 1073741823);
            mapM79581A.clear();
            this.f83051a = null;
            this.f83056f = 0;
            return;
        }
        Arrays.fill(m79597Q(), 0, this.f83056f, (Object) null);
        Arrays.fill(m79599S(), 0, this.f83056f, (Object) null);
        C15383n.m79628g(m79598R());
        Arrays.fill(m79596P(), 0, this.f83056f, 0);
        this.f83056f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapM79581A = m79581A();
        if (mapM79581A != null) {
            return mapM79581A.containsKey(obj);
        }
        return m79588H(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapM79581A = m79581A();
        if (mapM79581A != null) {
            return mapM79581A.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f83056f; i10++) {
            if (C14888k.m77276a(obj, m79607a0(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f83058h;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setM79613v = m79613v();
        this.f83058h = setM79613v;
        return setM79613v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapM79581A = m79581A();
        if (mapM79581A != null) {
            return mapM79581A.get(obj);
        }
        int iM79588H = m79588H(obj);
        if (iM79588H == -1) {
            return null;
        }
        m79609q(iM79588H);
        return m79607a0(iM79588H);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f83057g;
        if (set != null) {
            return set;
        }
        Set<K> setM79615x = m79615x();
        this.f83057g = setM79615x;
        return setM79615x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (m79594N()) {
            m79611s();
        }
        Map<K, V> mapM79581A = m79581A();
        if (mapM79581A != null) {
            return mapM79581A.put(k10, v10);
        }
        int[] iArrM79596P = m79596P();
        Object[] objArrM79597Q = m79597Q();
        Object[] objArrM79599S = m79599S();
        int i10 = this.f83056f;
        int i11 = i10 + 1;
        int iM79692c = C15399v.m79692c(k10);
        int iM79586F = m79586F();
        int i12 = iM79692c & iM79586F;
        int iM79629h = C15383n.m79629h(m79598R(), i12);
        if (iM79629h != 0) {
            int iM79623b = C15383n.m79623b(iM79692c, iM79586F);
            int i13 = 0;
            while (true) {
                int i14 = iM79629h - 1;
                int i15 = iArrM79596P[i14];
                if (C15383n.m79623b(i15, iM79586F) == iM79623b && C14888k.m77276a(k10, objArrM79597Q[i14])) {
                    V v11 = (V) objArrM79599S[i14];
                    objArrM79599S[i14] = v10;
                    m79609q(i14);
                    return v11;
                }
                int iM79624c = C15383n.m79624c(i15, iM79586F);
                i13++;
                if (iM79624c == 0) {
                    if (i13 < 9) {
                        if (i11 <= iM79586F) {
                            iArrM79596P[i14] = C15383n.m79625d(i15, i11, iM79586F);
                            break;
                        }
                        iM79586F = m79602V(iM79586F, C15383n.m79626e(iM79586F), iM79692c, i10);
                        break;
                    }
                    return m79612t().put(k10, v10);
                }
                k10 = k10;
                v10 = v10;
                iM79629h = iM79624c;
            }
        } else if (i11 > iM79586F) {
            iM79586F = m79602V(iM79586F, C15383n.m79626e(iM79586F), iM79692c, i10);
        } else {
            C15383n.m79630i(m79598R(), i12, i11);
        }
        int i16 = iM79586F;
        m79601U(i11);
        m79590J(i10, k10, v10, iM79692c, i16);
        this.f83056f = i11;
        m79587G();
        return null;
    }

    /* JADX INFO: renamed from: q */
    public void m79609q(int i10) {
    }

    /* JADX INFO: renamed from: r */
    public int m79610r(int i10, int i11) {
        return i10 - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapM79581A = m79581A();
        if (mapM79581A != null) {
            return mapM79581A.remove(obj);
        }
        V v10 = (V) m79595O(obj);
        if (v10 == f83050j) {
            return null;
        }
        return v10;
    }

    /* JADX INFO: renamed from: s */
    public int m79611s() {
        C14892o.m77300r(m79594N(), "Arrays already allocated");
        int i10 = this.f83055e;
        int iM79631j = C15383n.m79631j(i10);
        this.f83051a = C15383n.m79622a(iM79631j);
        m79604X(iM79631j - 1);
        this.f83052b = new int[i10];
        this.f83053c = new Object[i10];
        this.f83054d = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapM79581A = m79581A();
        return mapM79581A != null ? mapM79581A.size() : this.f83056f;
    }

    /* JADX INFO: renamed from: t */
    public Map<K, V> m79612t() {
        Map<K, V> mapM79614w = m79614w(m79586F() + 1);
        int iM79584D = m79584D();
        while (iM79584D >= 0) {
            mapM79614w.put(m79591K(iM79584D), m79607a0(iM79584D));
            iM79584D = m79585E(iM79584D);
        }
        this.f83051a = mapM79614w;
        this.f83052b = null;
        this.f83053c = null;
        this.f83054d = null;
        m79587G();
        return mapM79614w;
    }

    /* JADX INFO: renamed from: v */
    public Set<Map.Entry<K, V>> m79613v() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f83059i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionM79616y = m79616y();
        this.f83059i = collectionM79616y;
        return collectionM79616y;
    }

    /* JADX INFO: renamed from: w */
    public Map<K, V> m79614w(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    /* JADX INFO: renamed from: x */
    public Set<K> m79615x() {
        return new f();
    }

    /* JADX INFO: renamed from: y */
    public Collection<V> m79616y() {
        return new h();
    }

    public C15380m(int i10) {
        m79589I(i10);
    }

    /* JADX INFO: renamed from: kg.m$e */
    public abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public int f83064a;

        /* JADX INFO: renamed from: b */
        public int f83065b;

        /* JADX INFO: renamed from: c */
        public int f83066c;

        public e() {
            this.f83064a = C15380m.this.f83055e;
            this.f83065b = C15380m.this.m79584D();
            this.f83066c = -1;
        }

        /* JADX INFO: renamed from: a */
        public final void m79619a() {
            if (C15380m.this.f83055e == this.f83064a) {
                return;
            }
            C20364b.m96000a();
        }

        /* JADX INFO: renamed from: b */
        public abstract T mo79617b(int i10);

        /* JADX INFO: renamed from: c */
        public void m79620c() {
            this.f83064a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83065b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m79619a();
            if (!hasNext()) {
                C18109a0.m88300a();
                return null;
            }
            int i10 = this.f83065b;
            this.f83066c = i10;
            T tMo79617b = mo79617b(i10);
            this.f83065b = C15380m.this.m79585E(this.f83065b);
            return tMo79617b;
        }

        @Override // java.util.Iterator
        public void remove() {
            m79619a();
            C15374k.m79553c(this.f83066c >= 0);
            m79620c();
            C15380m c15380m = C15380m.this;
            c15380m.remove(c15380m.m79591K(this.f83066c));
            this.f83065b = C15380m.this.m79610r(this.f83065b, this.f83066c);
            this.f83066c = -1;
        }

        public /* synthetic */ e(C15380m c15380m, a aVar) {
            this();
        }
    }
}
