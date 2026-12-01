package kg;

import com.baidu.p055ar.C3091e0;
import java.util.Arrays;
import p416jg.C14888k;

/* JADX INFO: renamed from: kg.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C15383n {
    /* JADX INFO: renamed from: a */
    public static Object m79622a(int i10) {
        if (i10 < 2 || i10 > 1073741824 || Integer.highestOneBit(i10) != i10) {
            C3091e0.m13616a("must be power of 2 between 2^1 and 2^30: ", i10);
            return null;
        }
        if (i10 <= 256) {
            return new byte[i10];
        }
        return i10 <= 65536 ? new short[i10] : new int[i10];
    }

    /* JADX INFO: renamed from: b */
    public static int m79623b(int i10, int i11) {
        return i10 & (~i11);
    }

    /* JADX INFO: renamed from: c */
    public static int m79624c(int i10, int i11) {
        return i10 & i11;
    }

    /* JADX INFO: renamed from: d */
    public static int m79625d(int i10, int i11, int i12) {
        return (i10 & (~i12)) | (i11 & i12);
    }

    /* JADX INFO: renamed from: e */
    public static int m79626e(int i10) {
        return (i10 < 32 ? 4 : 2) * (i10 + 1);
    }

    /* JADX INFO: renamed from: f */
    public static int m79627f(Object obj, Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM79692c = C15399v.m79692c(obj);
        int i11 = iM79692c & i10;
        int iM79629h = m79629h(obj3, i11);
        if (iM79629h == 0) {
            return -1;
        }
        int iM79623b = m79623b(iM79692c, i10);
        int i12 = -1;
        while (true) {
            int i13 = iM79629h - 1;
            int i14 = iArr[i13];
            if (m79623b(i14, i10) == iM79623b && C14888k.m77276a(obj, objArr[i13]) && (objArr2 == null || C14888k.m77276a(obj2, objArr2[i13]))) {
                int iM79624c = m79624c(i14, i10);
                if (i12 == -1) {
                    m79630i(obj3, i11, iM79624c);
                    return i13;
                }
                iArr[i12] = m79625d(iArr[i12], iM79624c, i10);
                return i13;
            }
            int iM79624c2 = m79624c(i14, i10);
            if (iM79624c2 == 0) {
                return -1;
            }
            i12 = i13;
            iM79629h = iM79624c2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m79628g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m79629h(Object obj, int i10) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i10] & 65535 : ((int[]) obj)[i10];
    }

    /* JADX INFO: renamed from: i */
    public static void m79630i(Object obj, int i10, int i11) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m79631j(int i10) {
        return Math.max(4, C15399v.m79690a(i10 + 1, 1.0d));
    }
}
