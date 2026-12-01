package com.google.android.gms.internal.consent_sdk;

import com.baidu.p055ar.C3091e0;
import org.bouncycastle.util.C17356a;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.i2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9901i2 {
    /* JADX INFO: renamed from: a */
    public static int m59116a(int i10, int i11, String str) {
        String strM59225a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM59225a = C10020o2.m59225a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                C3091e0.m13616a("negative size: ", i11);
                return 0;
            }
            strM59225a = C10020o2.m59225a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM59225a);
    }

    /* JADX INFO: renamed from: b */
    public static int m59117b(int i10, int i11, String str) {
        if (i10 >= 0 && i10 <= i11) {
            return i10;
        }
        C17356a.m84810a(m59119d(i10, i11, "index"));
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static void m59118c(int i10, int i11, int i12) {
        String strM59119d;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM59119d = m59119d(i10, i12, "start index");
            } else {
                strM59119d = (i11 < 0 || i11 > i12) ? m59119d(i11, i12, "end index") : C10020o2.m59225a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM59119d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m59119d(int i10, int i11, String str) {
        if (i10 < 0) {
            return C10020o2.m59225a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C10020o2.m59225a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        C3091e0.m13616a("negative size: ", i11);
        return null;
    }
}
