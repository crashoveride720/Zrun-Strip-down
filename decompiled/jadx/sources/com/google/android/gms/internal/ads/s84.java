package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class s84 implements Map, Serializable {

    /* JADX INFO: renamed from: g */
    public static final Object f56301g = new Object();

    /* JADX INFO: renamed from: a */
    public transient Object f56302a;

    /* JADX INFO: renamed from: b */
    public transient int[] f56303b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f56304c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f56305d;

    /* JADX INFO: renamed from: e */
    public transient int f56306e;

    /* JADX INFO: renamed from: f */
    public transient int f56307f;

    public s84(int i10) {
        m55581d(8);
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m55572A(int i10) {
        this.f56307f = i10;
    }

    /* JADX INFO: renamed from: B */
    public final void m55573B(int i10) {
        this.f56306e = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f56306e & (-32));
    }

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final int m55588n() {
        return (1 << (this.f56306e & 31)) - 1;
    }

    /* JADX INFO: renamed from: D */
    public final int m55575D(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object objM56042a = t84.m56042a(i11);
        if (i13 != 0) {
            t84.m56044c(objM56042a, i12 & i14, i13 + 1);
        }
        Object obj = this.f56302a;
        Objects.requireNonNull(obj);
        int[] iArrM55592r = m55592r();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iM56043b = t84.m56043b(obj, i15);
            while (iM56043b != 0) {
                int i16 = iM56043b - 1;
                int i17 = iArrM55592r[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iM56043b2 = t84.m56043b(objM56042a, i19);
                t84.m56044c(objM56042a, i19, iM56043b);
                iArrM55592r[i16] = ((~i14) & i18) | (iM56043b2 & i14);
                iM56043b = i17 & i10;
            }
        }
        this.f56302a = objM56042a;
        m55573B(i14);
        return i14;
    }

    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final int m55589o(Object obj) {
        if (m55582e()) {
            return -1;
        }
        int iM48639b = e94.m48639b(obj);
        int iM55588n = m55588n();
        Object obj2 = this.f56302a;
        Objects.requireNonNull(obj2);
        int iM56043b = t84.m56043b(obj2, iM48639b & iM55588n);
        if (iM56043b != 0) {
            int i10 = ~iM55588n;
            int i11 = iM48639b & i10;
            do {
                int i12 = iM56043b - 1;
                int i13 = m55592r()[i12];
                if ((i13 & i10) == i11 && Objects.equals(obj, m55593s()[i12])) {
                    return i12;
                }
                iM56043b = i13 & iM55588n;
            } while (iM56043b != 0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final Object m55590p(Object obj) {
        if (!m55582e()) {
            int iM55588n = m55588n();
            Object obj2 = this.f56302a;
            Objects.requireNonNull(obj2);
            int iM56045d = t84.m56045d(obj, null, iM55588n, obj2, m55592r(), m55593s(), null);
            if (iM56045d != -1) {
                Object obj3 = m55594t()[iM56045d];
                m55585j(iM56045d, iM55588n);
                this.f56307f--;
                m55584i();
                return obj3;
            }
        }
        return f56301g;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int[] m55592r() {
        int[] iArr = this.f56303b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object[] m55593s() {
        Object[] objArr = this.f56304c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object[] m55594t() {
        Object[] objArr = this.f56305d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        if (m55582e()) {
            return;
        }
        m55584i();
        Map mapM55583f = m55583f();
        if (mapM55583f != null) {
            this.f56306e = fd4.m49197c(size(), 3, 1073741823);
            mapM55583f.clear();
            this.f56302a = null;
            this.f56307f = 0;
            return;
        }
        Arrays.fill(m55593s(), 0, this.f56307f, (Object) null);
        Arrays.fill(m55594t(), 0, this.f56307f, (Object) null);
        Object obj = this.f56302a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m55592r(), 0, this.f56307f, 0);
        this.f56307f = 0;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapM55583f = m55583f();
        if (mapM55583f != null) {
            return mapM55583f.containsKey(obj);
        }
        return m55589o(obj) != -1;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapM55583f = m55583f();
        if (mapM55583f != null) {
            return mapM55583f.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f56307f; i10++) {
            if (Objects.equals(obj, m55594t()[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m55581d(int i10) {
        this.f56306e = fd4.m49197c(i10, 1, 1073741823);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m55582e() {
        return this.f56302a == null;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new n84(this, null);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return ua4.m56454a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public final Map m55583f() {
        Object obj = this.f56302a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Map mapM55583f = m55583f();
        if (mapM55583f != null) {
            return mapM55583f.get(obj);
        }
        int iM55589o = m55589o(obj);
        if (iM55589o == -1) {
            return null;
        }
        return m55594t()[iM55589o];
    }

    @Override // java.util.Map
    public final int hashCode() {
        return new n84(this, null).hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m55584i() {
        this.f56306e += 32;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m55585j(int i10, int i11) {
        Object obj = this.f56302a;
        Objects.requireNonNull(obj);
        int[] iArrM55592r = m55592r();
        Object[] objArrM55593s = m55593s();
        Object[] objArrM55594t = m55594t();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrM55593s[i10] = null;
            objArrM55594t[i10] = null;
            iArrM55592r[i10] = 0;
            return;
        }
        int i13 = i10 + 1;
        Object obj2 = objArrM55593s[i12];
        objArrM55593s[i10] = obj2;
        objArrM55594t[i10] = objArrM55594t[i12];
        objArrM55593s[i12] = null;
        objArrM55594t[i12] = null;
        iArrM55592r[i10] = iArrM55592r[i12];
        iArrM55592r[i12] = 0;
        int iM48639b = e94.m48639b(obj2) & i11;
        int iM56043b = t84.m56043b(obj, iM48639b);
        if (iM56043b == size) {
            t84.m56044c(obj, iM48639b, i13);
            return;
        }
        while (true) {
            int i14 = iM56043b - 1;
            int i15 = iArrM55592r[i14];
            int i16 = i15 & i11;
            if (i16 == size) {
                iArrM55592r[i14] = (i15 & (~i11)) | (i11 & i13);
                return;
            }
            iM56043b = i16;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m55586k() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new p84(this, null);
    }

    /* JADX INFO: renamed from: l */
    public final int m55587l(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f56307f) {
            return i11;
        }
        return -1;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i10;
        if (m55582e()) {
            g64.m49638i(m55582e(), "Arrays already allocated");
            int i11 = this.f56306e;
            int iMax = Math.max(i11 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = MemoryConstants.f12967GB;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f56302a = t84.m56042a(iMax2);
            m55573B(iMax2 - 1);
            this.f56303b = new int[i11];
            this.f56304c = new Object[i11];
            this.f56305d = new Object[i11];
        }
        Map mapM55583f = m55583f();
        if (mapM55583f != null) {
            return mapM55583f.put(obj, obj2);
        }
        int[] iArrM55592r = m55592r();
        Object[] objArrM55593s = m55593s();
        Object[] objArrM55594t = m55594t();
        int i12 = this.f56307f;
        int i13 = i12 + 1;
        int iM48639b = e94.m48639b(obj);
        int iM55588n = m55588n();
        int i14 = iM48639b & iM55588n;
        Object obj3 = this.f56302a;
        Objects.requireNonNull(obj3);
        int iM56043b = t84.m56043b(obj3, i14);
        if (iM56043b == 0) {
            if (i13 > iM55588n) {
                iM55588n = m55575D(iM55588n, (iM55588n + 1) * (iM55588n < 32 ? 4 : 2), iM48639b, i12);
            } else {
                Object obj4 = this.f56302a;
                Objects.requireNonNull(obj4);
                t84.m56044c(obj4, i14, i13);
            }
            i10 = 1;
        } else {
            int i15 = ~iM55588n;
            int i16 = iM48639b & i15;
            int i17 = 0;
            while (true) {
                int i18 = iM56043b - 1;
                int i19 = iArrM55592r[i18];
                i10 = 1;
                int i20 = i19 & i15;
                if (i20 == i16 && Objects.equals(obj, objArrM55593s[i18])) {
                    Object obj5 = objArrM55594t[i18];
                    objArrM55594t[i18] = obj2;
                    return obj5;
                }
                int i21 = i19 & iM55588n;
                int i22 = i17 + 1;
                if (i21 == 0) {
                    if (i22 < 9) {
                        if (i13 <= iM55588n) {
                            iArrM55592r[i18] = i20 | (i13 & iM55588n);
                            break;
                        }
                        iM55588n = m55575D(iM55588n, (iM55588n < 32 ? 4 : 2) * (iM55588n + 1), iM48639b, i12);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m55588n() + 1, 1.0f);
                    int iM55586k = m55586k();
                    while (iM55586k >= 0) {
                        linkedHashMap.put(m55593s()[iM55586k], m55594t()[iM55586k]);
                        iM55586k = m55587l(iM55586k);
                    }
                    this.f56302a = linkedHashMap;
                    this.f56303b = null;
                    this.f56304c = null;
                    this.f56305d = null;
                    m55584i();
                    return linkedHashMap.put(obj, obj2);
                }
                iM56043b = i21;
                i17 = i22;
            }
        }
        int length = m55592r().length;
        if (i13 > length) {
            int i23 = i10;
            int iMin = Math.min(1073741823, (Math.max(i23, length >>> 1) + length) | i23);
            if (iMin != length) {
                this.f56303b = Arrays.copyOf(m55592r(), iMin);
                this.f56304c = Arrays.copyOf(m55593s(), iMin);
                this.f56305d = Arrays.copyOf(m55594t(), iMin);
            }
        }
        m55592r()[i12] = (~iM55588n) & iM48639b;
        m55593s()[i12] = obj;
        m55594t()[i12] = obj2;
        this.f56307f = i13;
        m55584i();
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object m55591q() {
        Object obj = this.f56302a;
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Map mapM55583f = m55583f();
        if (mapM55583f != null) {
            return mapM55583f.remove(obj);
        }
        Object objM55590p = m55590p(obj);
        if (objM55590p == f56301g) {
            return null;
        }
        return objM55590p;
    }

    @Override // java.util.Map
    public final int size() {
        Map mapM55583f = m55583f();
        return mapM55583f != null ? mapM55583f.size() : this.f56307f;
    }

    public final String toString() {
        return ua4.m56455b(this);
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object m55595u(int i10) {
        return m55593s()[i10];
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object m55596v(int i10) {
        return m55594t()[i10];
    }

    @Override // java.util.Map
    public final Collection values() {
        return new r84(this, null);
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m55597w(int i10, Object obj) {
        m55594t()[i10] = obj;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ int m55598y() {
        return this.f56306e;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ int m55599z() {
        return this.f56307f;
    }

    public s84() {
        m55581d(3);
    }
}
