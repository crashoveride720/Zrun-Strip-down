package p765yn;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: yn.l */
/* JADX INFO: loaded from: classes5.dex */
public class C20792l extends C20790k {
    /* JADX INFO: renamed from: c */
    public static <T> List<T> m97616c(T[] tArr) {
        tArr.getClass();
        List<T> listM97708a = C20798o.m97708a(tArr);
        listM97708a.getClass();
        return listM97708a;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m97617d(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i11, bArr2, i10, i12 - i11);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m97618e(int[] iArr, int[] iArr2, int i10, int i11, int i12) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i11, iArr2, i10, i12 - i11);
        return iArr2;
    }

    /* JADX INFO: renamed from: f */
    public static long[] m97619f(long[] jArr, long[] jArr2, int i10, int i11, int i12) {
        jArr.getClass();
        jArr2.getClass();
        System.arraycopy(jArr, i11, jArr2, i10, i12 - i11);
        return jArr2;
    }

    /* JADX INFO: renamed from: g */
    public static <T> T[] m97620g(T[] tArr, T[] tArr2, int i10, int i11, int i12) {
        tArr.getClass();
        tArr2.getClass();
        System.arraycopy(tArr, i11, tArr2, i10, i12 - i11);
        return tArr2;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ byte[] m97621h(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        return m97617d(bArr, bArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int[] m97622i(int[] iArr, int[] iArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = iArr.length;
        }
        return m97618e(iArr, iArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object[] m97623j(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return m97620g(objArr, objArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m97624k(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        C20788j.m97613b(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: l */
    public static char[] m97625l(char[] cArr, int i10, int i11) {
        cArr.getClass();
        C20788j.m97613b(i11, cArr.length);
        char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i10, i11);
        cArrCopyOfRange.getClass();
        return cArrCopyOfRange;
    }

    /* JADX INFO: renamed from: m */
    public static <T> T[] m97626m(T[] tArr, int i10, int i11) {
        tArr.getClass();
        C20788j.m97613b(i11, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i10, i11);
        tArr2.getClass();
        return tArr2;
    }

    /* JADX INFO: renamed from: n */
    public static final void m97627n(int[] iArr, int i10, int i11, int i12) {
        iArr.getClass();
        Arrays.fill(iArr, i11, i12, i10);
    }

    /* JADX INFO: renamed from: o */
    public static <T> void m97628o(T[] tArr, T t10, int i10, int i11) {
        tArr.getClass();
        Arrays.fill(tArr, i10, i11, t10);
    }

    /* JADX INFO: renamed from: p */
    public static final void m97629p(boolean[] zArr, boolean z10, int i10, int i11) {
        zArr.getClass();
        Arrays.fill(zArr, i10, i11, z10);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m97630q(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = iArr.length;
        }
        m97627n(iArr, i10, i11, i12);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m97631r(Object[] objArr, Object obj, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = objArr.length;
        }
        m97628o(objArr, obj, i10, i11);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m97632s(boolean[] zArr, boolean z10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = zArr.length;
        }
        m97629p(zArr, z10, i10, i11);
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m97633t(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: u */
    public static final <T> void m97634u(T[] tArr) {
        tArr.getClass();
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    /* JADX INFO: renamed from: v */
    public static final <T> void m97635v(T[] tArr, Comparator<? super T> comparator) {
        tArr.getClass();
        comparator.getClass();
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
