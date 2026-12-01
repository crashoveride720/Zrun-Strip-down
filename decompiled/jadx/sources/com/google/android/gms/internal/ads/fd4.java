package com.google.android.gms.internal.ads;

import com.qix.library.sdk.BTConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fd4 extends gd4 {
    /* JADX INFO: renamed from: a */
    public static int m49195a(long j10) {
        int i10 = (int) j10;
        g64.m49634e(((long) i10) == j10, "Out of range: %s", j10);
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m49196b(long j10) {
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    /* JADX INFO: renamed from: c */
    public static int m49197c(int i10, int i11, int i12) {
        g64.m49636g(true, "min (%s) must be less than or equal to max (%s)", i11, 1073741823);
        return Math.min(Math.max(i10, i11), 1073741823);
    }

    /* JADX INFO: renamed from: d */
    public static int m49198d(byte[] bArr) {
        int length = bArr.length;
        g64.m49636g(length >= 4, "array too small: %s < %s", length, 4);
        return (bArr[3] & 255) | (bArr[0] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* JADX INFO: renamed from: e */
    public static int[] m49199e(Collection collection) {
        if (collection instanceof ed4) {
            ed4 ed4Var = (ed4) collection;
            return Arrays.copyOfRange(ed4Var.f46903a, ed4Var.f46904b, ed4Var.f46905c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            iArr[i10] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public static List m49200f(int... iArr) {
        int length = iArr.length;
        return length == 0 ? Collections.EMPTY_LIST : new ed4(iArr, 0, length);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    /* JADX INFO: renamed from: g */
    public static Integer m49201g(String str, int i10) {
        Long lValueOf;
        str.getClass();
        if (!str.isEmpty()) {
            char cCharAt = str.charAt(0);
            int i11 = cCharAt == '-' ? 1 : 0;
            if (i11 != str.length()) {
                int i12 = i11 + 1;
                int iM50314a = hd4.m50314a(str.charAt(i11));
                if (iM50314a >= 0 && iM50314a < 10) {
                    long j10 = -iM50314a;
                    while (true) {
                        if (i12 >= str.length()) {
                            if (cCharAt != '-') {
                                if (j10 != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j10);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j10);
                            break;
                        }
                        int i13 = i12 + 1;
                        int iM50314a2 = hd4.m50314a(str.charAt(i12));
                        if (iM50314a2 >= 0 && iM50314a2 < 10 && j10 >= -922337203685477580L) {
                            long j11 = j10 * 10;
                            long j12 = iM50314a2;
                            if (j11 >= Long.MIN_VALUE + j12) {
                                j10 = j11 - j12;
                                i12 = i13;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m49202h(int[] iArr, int i10, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }
}
