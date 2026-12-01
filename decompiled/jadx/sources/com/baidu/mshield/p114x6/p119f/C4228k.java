package com.baidu.mshield.p114x6.p119f;

import android.content.Context;
import android.os.Process;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.k */
/* JADX INFO: loaded from: classes2.dex */
public class C4228k {
    /* JADX INFO: renamed from: a */
    public static boolean m18665a(Context context, String[] strArr) {
        if (strArr == null) {
            return true;
        }
        try {
            for (String str : strArr) {
                if (context.checkPermission(str, Process.myPid(), Process.myUid()) == -1) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return false;
        }
    }
}
