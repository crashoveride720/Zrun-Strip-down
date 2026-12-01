package com.baidu.platform.comapi.map;

import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C7666k {

    /* JADX INFO: renamed from: a */
    static boolean f37197a = false;

    /* JADX INFO: renamed from: a */
    public static void m40909a(String str, String str2) {
        if (f37197a) {
            Log.d("MapTrace-" + str, "thread:" + Thread.currentThread().getName() + SystemInfoUtil.COLON + Thread.currentThread().getId() + SystemInfoUtil.COMMA + str2);
        }
    }
}
