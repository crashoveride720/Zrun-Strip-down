package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class gb4 {
    /* JADX INFO: renamed from: a */
    public static Object[] m49680a(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            m49681b(objArr[i11], i11);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: b */
    public static Object m49681b(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 9);
        sb2.append("at index ");
        sb2.append(i10);
        throw new NullPointerException(sb2.toString());
    }
}
