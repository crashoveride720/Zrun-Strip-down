package com.google.android.gms.internal.ads;

import java.util.Objects;
import p515od.C16755h;

/* JADX INFO: loaded from: classes4.dex */
public final class t84 {
    /* JADX INFO: renamed from: a */
    public static Object m56042a(int i10) {
        if (i10 < 2 || i10 > 1073741824 || Integer.highestOneBit(i10) != i10) {
            C16755h.m83887a(String.valueOf(i10).length() + 41, "must be power of 2 between 2^1 and 2^30: ", i10);
            return null;
        }
        if (i10 <= 256) {
            return new byte[i10];
        }
        return i10 <= 65536 ? new short[i10] : new int[i10];
    }

    /* JADX INFO: renamed from: b */
    public static int m56043b(Object obj, int i10) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i10] : ((int[]) obj)[i10];
    }

    /* JADX INFO: renamed from: c */
    public static void m56044c(Object obj, int i10, int i11) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m56045d(Object obj, Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM48639b = e94.m48639b(obj);
        int i11 = iM48639b & i10;
        int iM56043b = m56043b(obj3, i11);
        if (iM56043b != 0) {
            int i12 = ~i10;
            int i13 = iM48639b & i12;
            int i14 = -1;
            while (true) {
                int i15 = iM56043b - 1;
                int i16 = iArr[i15];
                int i17 = i16 & i10;
                if ((i16 & i12) != i13 || !Objects.equals(obj, objArr[i15]) || (objArr2 != null && !Objects.equals(obj2, objArr2[i15]))) {
                    if (i17 == 0) {
                        break;
                    }
                    i14 = i15;
                    iM56043b = i17;
                } else {
                    if (i14 == -1) {
                        m56044c(obj3, i11, i17);
                        return i15;
                    }
                    iArr[i14] = (iArr[i14] & i12) | (i17 & i10);
                    return i15;
                }
            }
        }
        return -1;
    }
}
