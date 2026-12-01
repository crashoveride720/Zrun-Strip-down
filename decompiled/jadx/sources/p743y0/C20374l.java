package p743y0;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20792l;
import p769z0.C20932a;
import p769z0.C20935d;

/* JADX INFO: renamed from: y0.l */
/* JADX INFO: loaded from: classes.dex */
public class C20374l<K, V> {

    /* JADX INFO: renamed from: a */
    public int[] f100400a;

    /* JADX INFO: renamed from: b */
    public Object[] f100401b;

    /* JADX INFO: renamed from: c */
    public int f100402c;

    public C20374l(int i10) {
        this.f100400a = i10 == 0 ? C20932a.f102151a : new int[i10];
        this.f100401b = i10 == 0 ? C20932a.f102153c : new Object[i10 << 1];
    }

    /* JADX INFO: renamed from: a */
    public final int m96041a(V v10) {
        int i10 = this.f100402c * 2;
        Object[] objArr = this.f100401b;
        if (v10 == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (C15526s.m79938b(v10, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m96042b(int i10) {
        int i11 = this.f100402c;
        int[] iArr = this.f100400a;
        if (iArr.length < i10) {
            this.f100400a = Arrays.copyOf(iArr, i10);
            this.f100401b = Arrays.copyOf(this.f100401b, i10 * 2);
        }
        if (this.f100402c == i11) {
            return;
        }
        C20364b.m96000a();
    }

    /* JADX INFO: renamed from: c */
    public final int m96043c(K k10, int i10) {
        int i11 = this.f100402c;
        if (i11 == 0) {
            return -1;
        }
        int iM98103a = C20932a.m98103a(this.f100400a, i11, i10);
        if (iM98103a < 0 || C15526s.m79938b(k10, this.f100401b[iM98103a << 1])) {
            return iM98103a;
        }
        int i12 = iM98103a + 1;
        while (i12 < i11 && this.f100400a[i12] == i10) {
            if (C15526s.m79938b(k10, this.f100401b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM98103a - 1; i13 >= 0 && this.f100400a[i13] == i10; i13--) {
            if (C15526s.m79938b(k10, this.f100401b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public void clear() {
        if (this.f100402c > 0) {
            this.f100400a = C20932a.f102151a;
            this.f100401b = C20932a.f102153c;
            this.f100402c = 0;
        }
        if (this.f100402c <= 0) {
            return;
        }
        C20364b.m96000a();
    }

    public boolean containsKey(K k10) {
        return m96044d(k10) >= 0;
    }

    public boolean containsValue(V v10) {
        return m96041a(v10) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public int m96044d(K k10) {
        return k10 == null ? m96045e() : m96043c(k10, k10.hashCode());
    }

    /* JADX INFO: renamed from: e */
    public final int m96045e() {
        int i10 = this.f100402c;
        if (i10 == 0) {
            return -1;
        }
        int iM98103a = C20932a.m98103a(this.f100400a, i10, 0);
        if (iM98103a < 0 || this.f100401b[iM98103a << 1] == null) {
            return iM98103a;
        }
        int i11 = iM98103a + 1;
        while (i11 < i10 && this.f100400a[i11] == 0) {
            if (this.f100401b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM98103a - 1; i12 >= 0 && this.f100400a[i12] == 0; i12--) {
            if (this.f100401b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C20374l) {
                if (size() != ((C20374l) obj).size()) {
                    return false;
                }
                C20374l c20374l = (C20374l) obj;
                int i10 = this.f100402c;
                for (int i11 = 0; i11 < i10; i11++) {
                    K kM96046f = m96046f(i11);
                    V vM96047l = m96047l(i11);
                    Object obj2 = c20374l.get(kM96046f);
                    if (vM96047l == null) {
                        if (obj2 != null || !c20374l.containsKey(kM96046f)) {
                            return false;
                        }
                    } else if (!C15526s.m79938b(vM96047l, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f100402c;
            for (int i13 = 0; i13 < i12; i13++) {
                K kM96046f2 = m96046f(i13);
                V vM96047l2 = m96047l(i13);
                Object obj3 = ((Map) obj).get(kM96046f2);
                if (vM96047l2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kM96046f2)) {
                        return false;
                    }
                } else if (!C15526s.m79938b(vM96047l2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public K m96046f(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f100402c) {
            z10 = true;
        }
        if (!z10) {
            C20935d.m98114a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return (K) this.f100401b[i10 << 1];
    }

    public V get(K k10) {
        int iM96044d = m96044d(k10);
        if (iM96044d >= 0) {
            return (V) this.f100401b[(iM96044d << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(Object obj, V v10) {
        int iM96044d = m96044d(obj);
        return iM96044d >= 0 ? (V) this.f100401b[(iM96044d << 1) + 1] : v10;
    }

    public int hashCode() {
        int[] iArr = this.f100400a;
        Object[] objArr = this.f100401b;
        int i10 = this.f100402c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public void mo74627i(C20374l<? extends K, ? extends V> c20374l) {
        c20374l.getClass();
        int i10 = c20374l.f100402c;
        m96042b(this.f100402c + i10);
        if (this.f100402c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(c20374l.m96046f(i11), c20374l.m96047l(i11));
            }
        } else if (i10 > 0) {
            C20792l.m97618e(c20374l.f100400a, this.f100400a, 0, 0, i10);
            C20792l.m97620g(c20374l.f100401b, this.f100401b, 0, 0, i10 << 1);
            this.f100402c = i10;
        }
    }

    public boolean isEmpty() {
        return this.f100402c <= 0;
    }

    /* JADX INFO: renamed from: j */
    public V mo74628j(int i10) {
        if (!(i10 >= 0 && i10 < this.f100402c)) {
            C20935d.m98114a("Expected index to be within 0..size()-1, but was " + i10);
        }
        Object[] objArr = this.f100401b;
        int i11 = i10 << 1;
        V v10 = (V) objArr[i11 + 1];
        int i12 = this.f100402c;
        if (i12 <= 1) {
            clear();
            return v10;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f100400a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                C20792l.m97618e(iArr, iArr, i10, i14, i12);
                Object[] objArr2 = this.f100401b;
                C20792l.m97620g(objArr2, objArr2, i11, i14 << 1, i12 << 1);
            }
            Object[] objArr3 = this.f100401b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            this.f100400a = Arrays.copyOf(iArr, i16);
            this.f100401b = Arrays.copyOf(this.f100401b, i16 << 1);
            if (i12 != this.f100402c) {
                C20364b.m96000a();
                return null;
            }
            if (i10 > 0) {
                C20792l.m97618e(iArr, this.f100400a, 0, 0, i10);
                C20792l.m97620g(objArr, this.f100401b, 0, 0, i11);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                C20792l.m97618e(iArr, this.f100400a, i10, i17, i12);
                C20792l.m97620g(objArr, this.f100401b, i11, i17 << 1, i12 << 1);
            }
        }
        if (i12 == this.f100402c) {
            this.f100402c = i13;
            return v10;
        }
        C20364b.m96000a();
        return null;
    }

    /* JADX INFO: renamed from: k */
    public V mo74629k(int i10, V v10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f100402c) {
            z10 = true;
        }
        if (!z10) {
            C20935d.m98114a("Expected index to be within 0..size()-1, but was " + i10);
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f100401b;
        V v11 = (V) objArr[i11];
        objArr[i11] = v10;
        return v11;
    }

    /* JADX INFO: renamed from: l */
    public V m96047l(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f100402c) {
            z10 = true;
        }
        if (!z10) {
            C20935d.m98114a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return (V) this.f100401b[(i10 << 1) + 1];
    }

    public V put(K k10, V v10) {
        int i10 = this.f100402c;
        int iHashCode = k10 != null ? k10.hashCode() : 0;
        int iM96043c = k10 != null ? m96043c(k10, iHashCode) : m96045e();
        if (iM96043c >= 0) {
            int i11 = (iM96043c << 1) + 1;
            Object[] objArr = this.f100401b;
            V v11 = (V) objArr[i11];
            objArr[i11] = v10;
            return v11;
        }
        int i12 = ~iM96043c;
        int[] iArr = this.f100400a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            this.f100400a = Arrays.copyOf(iArr, i13);
            this.f100401b = Arrays.copyOf(this.f100401b, i13 << 1);
            if (i10 != this.f100402c) {
                C20364b.m96000a();
                return null;
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f100400a;
            int i14 = i12 + 1;
            C20792l.m97618e(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f100401b;
            C20792l.m97620g(objArr2, objArr2, i14 << 1, i12 << 1, this.f100402c << 1);
        }
        int i15 = this.f100402c;
        if (i10 == i15) {
            int[] iArr3 = this.f100400a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f100401b;
                int i16 = i12 << 1;
                objArr3[i16] = k10;
                objArr3[i16 + 1] = v10;
                this.f100402c = i15 + 1;
                return null;
            }
        }
        C20364b.m96000a();
        return null;
    }

    public V putIfAbsent(K k10, V v10) {
        V v11 = get(k10);
        return v11 == null ? put(k10, v10) : v11;
    }

    public boolean remove(K k10, V v10) {
        int iM96044d = m96044d(k10);
        if (iM96044d < 0 || !C15526s.m79938b(v10, m96047l(iM96044d))) {
            return false;
        }
        mo74628j(iM96044d);
        return true;
    }

    public boolean replace(K k10, V v10, V v11) {
        int iM96044d = m96044d(k10);
        if (iM96044d < 0 || !C15526s.m79938b(v10, m96047l(iM96044d))) {
            return false;
        }
        mo74629k(iM96044d, v11);
        return true;
    }

    public int size() {
        return this.f100402c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f100402c * 28);
        sb2.append('{');
        int i10 = this.f100402c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kM96046f = m96046f(i11);
            if (kM96046f != sb2) {
                sb2.append(kM96046f);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vM96047l = m96047l(i11);
            if (vM96047l != sb2) {
                sb2.append(vM96047l);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public V remove(K k10) {
        int iM96044d = m96044d(k10);
        if (iM96044d >= 0) {
            return mo74628j(iM96044d);
        }
        return null;
    }

    public V replace(K k10, V v10) {
        int iM96044d = m96044d(k10);
        if (iM96044d >= 0) {
            return mo74629k(iM96044d, v10);
        }
        return null;
    }

    public C20374l() {
        this(0, 1, null);
    }

    public /* synthetic */ C20374l(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public C20374l(C20374l<? extends K, ? extends V> c20374l) {
        this(0, 1, null);
        if (c20374l != null) {
            mo74627i(c20374l);
        }
    }
}
