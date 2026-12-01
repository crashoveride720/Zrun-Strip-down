package com.baidu.xclient.gdid.p238j;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p090b.C4133a;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.j.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8170a {
    /* JADX INFO: renamed from: a */
    public static String m43253a(Context context) {
        try {
            String strM17963c = C4133a.m17963c(context);
            return TextUtils.isEmpty(strM17963c) ? C4133a.m17962b(context) : strM17963c;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }
}
