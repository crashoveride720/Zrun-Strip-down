package kg;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.z0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15408z0<K, V> extends AbstractC15348b0<K, V> {

    /* JADX INFO: renamed from: h */
    public static final AbstractC15348b0<Object, Object> f83118h = new C15408z0(null, new Object[0], 0);

    /* JADX INFO: renamed from: e */
    public final transient Object f83119e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f83120f;

    /* JADX INFO: renamed from: g */
    public final transient int f83121g;

    /* JADX INFO: renamed from: kg.z0$a */
    public static class a<K, V> extends AbstractC15357e0<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c */
        public final transient AbstractC15348b0<K, V> f83122c;

        /* JADX INFO: renamed from: d */
        public final transient Object[] f83123d;

        /* JADX INFO: renamed from: e */
        public final transient int f83124e;

        /* JADX INFO: renamed from: f */
        public final transient int f83125f;

        /* JADX INFO: renamed from: kg.z0$a$a, reason: collision with other inner class name */
        public class C21739a extends AbstractC15407z<Map.Entry<K, V>> {
            public C21739a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i10) {
                C14892o.m77292j(i10, a.this.f83125f);
                int i11 = i10 * 2;
                Object obj = a.this.f83123d[a.this.f83124e + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f83123d[i11 + (a.this.f83124e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // kg.AbstractC15403x
            /* JADX INFO: renamed from: m */
            public boolean mo79324m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f83125f;
            }
        }

        public a(AbstractC15348b0<K, V> abstractC15348b0, Object[] objArr, int i10, int i11) {
            this.f83122c = abstractC15348b0;
            this.f83123d = objArr;
            this.f83124e = i10;
            this.f83125f = i11;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f83122c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: g */
        public int mo79320g(Object[] objArr, int i10) {
            return mo79366e().mo79320g(objArr, i10);
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: m */
        public boolean mo79324m() {
            return true;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: o */
        public AbstractC15379l1<Map.Entry<K, V>> iterator() {
            return mo79366e().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83125f;
        }

        @Override // kg.AbstractC15357e0
        /* JADX INFO: renamed from: w */
        public AbstractC15407z<Map.Entry<K, V>> mo79326w() {
            return new C21739a();
        }
    }

    /* JADX INFO: renamed from: kg.z0$b */
    public static final class b<K> extends AbstractC15357e0<K> {

        /* JADX INFO: renamed from: c */
        public final transient AbstractC15348b0<K, ?> f83127c;

        /* JADX INFO: renamed from: d */
        public final transient AbstractC15407z<K> f83128d;

        public b(AbstractC15348b0<K, ?> abstractC15348b0, AbstractC15407z<K> abstractC15407z) {
            this.f83127c = abstractC15348b0;
            this.f83128d = abstractC15407z;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f83127c.get(obj) != null;
        }

        @Override // kg.AbstractC15357e0, kg.AbstractC15403x
        /* JADX INFO: renamed from: e */
        public AbstractC15407z<K> mo79366e() {
            return this.f83128d;
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: g */
        public int mo79320g(Object[] objArr, int i10) {
            return mo79366e().mo79320g(objArr, i10);
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: m */
        public boolean mo79324m() {
            return true;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: o */
        public AbstractC15379l1<K> iterator() {
            return mo79366e().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83127c.size();
        }
    }

    /* JADX INFO: renamed from: kg.z0$c */
    public static final class c extends AbstractC15407z<Object> {

        /* JADX INFO: renamed from: c */
        public final transient Object[] f83129c;

        /* JADX INFO: renamed from: d */
        public final transient int f83130d;

        /* JADX INFO: renamed from: e */
        public final transient int f83131e;

        public c(Object[] objArr, int i10, int i11) {
            this.f83129c = objArr;
            this.f83130d = i10;
            this.f83131e = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            C14892o.m77292j(i10, this.f83131e);
            Object obj = this.f83129c[(i10 * 2) + this.f83130d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: m */
        public boolean mo79324m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83131e;
        }
    }

    public C15408z0(Object obj, Object[] objArr, int i10) {
        this.f83119e = obj;
        this.f83120f = objArr;
        this.f83121g = i10;
    }

    /* JADX INFO: renamed from: r */
    public static <K, V> C15408z0<K, V> m79751r(int i10, Object[] objArr, AbstractC15348b0.a<K, V> aVar) {
        if (i10 == 0) {
            return (C15408z0) f83118h;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            C15374k.m79551a(obj, obj2);
            return new C15408z0<>(null, objArr, 1);
        }
        C14892o.m77296n(i10, objArr.length >> 1);
        Object objM79752s = m79752s(objArr, i10, AbstractC15357e0.m79448s(i10), 0);
        if (objM79752s instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM79752s;
            AbstractC15348b0.a.C21733a c21733a = (AbstractC15348b0.a.C21733a) objArr2[2];
            if (aVar == null) {
                throw c21733a.m79355a();
            }
            aVar.f82939e = c21733a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM79752s = obj3;
            i10 = iIntValue;
        }
        return new C15408z0<>(objM79752s, objArr, i10);
    }

    /* JADX INFO: renamed from: s */
    public static Object m79752s(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        AbstractC15348b0.a.C21733a c21733a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            C15374k.m79551a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                C15374k.m79551a(obj3, obj4);
                int iM79691b = C15399v.m79691b(obj3.hashCode());
                while (true) {
                    int i20 = iM79691b & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c21733a = new AbstractC15348b0.a.C21733a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iM79691b = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c21733a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                C15374k.m79551a(obj6, obj7);
                int iM79691b2 = C15399v.m79691b(obj6.hashCode());
                while (true) {
                    int i27 = iM79691b2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c21733a = new AbstractC15348b0.a.C21733a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iM79691b2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c21733a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            C15374k.m79551a(obj9, obj10);
            int iM79691b3 = C15399v.m79691b(obj9.hashCode());
            while (true) {
                int i34 = iM79691b3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c21733a = new AbstractC15348b0.a.C21733a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iM79691b3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c21733a;
        return objArr2;
    }

    /* JADX INFO: renamed from: t */
    public static Object m79753t(Object[] objArr, int i10, int i11, int i12) {
        Object objM79752s = m79752s(objArr, i10, i11, i12);
        if (objM79752s instanceof Object[]) {
            throw ((AbstractC15348b0.a.C21733a) ((Object[]) objM79752s)[2]).m79355a();
        }
        return objM79752s;
    }

    /* JADX INFO: renamed from: u */
    public static Object m79754u(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM79691b = C15399v.m79691b(obj2.hashCode());
            while (true) {
                int i12 = iM79691b & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iM79691b = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM79691b2 = C15399v.m79691b(obj2.hashCode());
            while (true) {
                int i14 = iM79691b2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iM79691b2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM79691b3 = C15399v.m79691b(obj2.hashCode());
            while (true) {
                int i16 = iM79691b3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iM79691b3 = i16 + 1;
            }
        }
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: f */
    public AbstractC15357e0<Map.Entry<K, V>> mo79338f() {
        return new a(this, this.f83120f, 0, this.f83121g);
    }

    @Override // kg.AbstractC15348b0, java.util.Map
    public V get(Object obj) {
        V v10 = (V) m79754u(this.f83119e, this.f83120f, this.f83121g, 0, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: i */
    public AbstractC15357e0<K> mo79339i() {
        return new b(this, new c(this.f83120f, 0, this.f83121g));
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: j */
    public AbstractC15403x<V> mo79340j() {
        return new c(this.f83120f, 1, this.f83121g);
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: n */
    public boolean mo79343n() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f83121g;
    }
}
