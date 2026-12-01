package com.baidu.navisdk.util.common;

import android.content.Context;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.r0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7287r0 {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static boolean m38268a(Context context, String str, boolean z10, String str2) {
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38267a(Context context, String str) {
        return m38268a(context, str, false, null);
    }
}
