package com.baidu.mshield.p088b.p093e;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.sec.privacy.p230e.C7968b;

/* JADX INFO: renamed from: com.baidu.mshield.b.e.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4140b {
    /* JADX INFO: renamed from: a */
    public static NetworkInfo m17998a(Context context) {
        C4134a.m17965a("---privacy getActiveNetworkInfo---" + System.currentTimeMillis());
        return C7968b.m42747a(context).m42748a();
    }
}
