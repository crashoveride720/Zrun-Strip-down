package com.baidu.navisdk.util.common;

import com.baidu.mapapi.http.HttpClient;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.w */
/* JADX INFO: loaded from: classes3.dex */
public class C7296w {
    /* JADX INFO: renamed from: a */
    public static String m38319a(int i10) {
        if (i10 >= 10000) {
            return String.valueOf(i10 / 1000);
        }
        if (i10 < 1000) {
            return i10 >= 0 ? String.format("%d", Integer.valueOf(i10)) : HttpClient.ENDFLAG;
        }
        float fRound = Math.round((((float) (((double) i10) / 1000.0d)) * 10.0f) * 1.0f) / 10.0f;
        int i11 = (int) fRound;
        return ((float) i11) == fRound ? String.format("%d", Integer.valueOf(i11)) : String.format("%.1f", Float.valueOf(fRound));
    }
}
