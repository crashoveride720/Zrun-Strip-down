package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ef */
/* JADX INFO: loaded from: classes4.dex */
public final class C8928ef {
    /* JADX INFO: renamed from: a */
    public static C8966ff m48718a(C8966ff c8966ff, String[] strArr, Map map) {
        int length;
        int i10 = 0;
        if (c8966ff == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (C8966ff) map.get(strArr[0]);
            }
            if (length2 > 1) {
                C8966ff c8966ff2 = new C8966ff();
                while (i10 < length2) {
                    c8966ff2.m49216H((C8966ff) map.get(strArr[i10]));
                    i10++;
                }
                return c8966ff2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                c8966ff.m49216H((C8966ff) map.get(strArr[0]));
                return c8966ff;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i10 < length) {
                    c8966ff.m49216H((C8966ff) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return c8966ff;
    }
}
