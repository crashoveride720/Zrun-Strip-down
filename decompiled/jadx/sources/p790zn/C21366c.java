package p790zn;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;

/* JADX INFO: renamed from: zn.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C21366c {
    /* JADX INFO: renamed from: d */
    public static final <E> E[] m99519d(int i10) {
        if (i10 >= 0) {
            return (E[]) new Object[i10];
        }
        C16412h0.m82600a("capacity must be non-negative.");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final <T> T[] m99520e(T[] tArr, int i10) {
        tArr.getClass();
        return (T[]) Arrays.copyOf(tArr, i10);
    }

    /* JADX INFO: renamed from: f */
    public static final <E> void m99521f(E[] eArr, int i10) {
        eArr.getClass();
        eArr[i10] = null;
    }

    /* JADX INFO: renamed from: g */
    public static final <E> void m99522g(E[] eArr, int i10, int i11) {
        eArr.getClass();
        while (i10 < i11) {
            m99521f(eArr, i10);
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final <T> boolean m99523h(T[] tArr, int i10, int i11, List<?> list) {
        if (i11 != list.size()) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!C15526s.m79938b(tArr[i10 + i12], list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static final <T> int m99524i(T[] tArr, int i10, int i11) {
        int iHashCode = 1;
        for (int i12 = 0; i12 < i11; i12++) {
            T t10 = tArr[i10 + i12];
            iHashCode = (iHashCode * 31) + (t10 != null ? t10.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public static final <T> String m99525j(T[] tArr, int i10, int i11, Collection<? extends T> collection) {
        StringBuilder sb2 = new StringBuilder((i11 * 3) + 2);
        sb2.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            T t10 = tArr[i10 + i12];
            if (t10 == collection) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(t10);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
