package com.baidu.sec.privacy.p232f;

import android.content.Context;
import android.os.Process;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7975e {
    /* JADX INFO: renamed from: a */
    public static boolean m42808a(Context context, String[] strArr) {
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
            C7973c.m42769a(th2);
            return false;
        }
    }
}
