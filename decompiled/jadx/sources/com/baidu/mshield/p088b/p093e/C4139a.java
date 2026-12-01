package com.baidu.mshield.p088b.p093e;

import android.content.Context;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.sec.privacy.p230e.C7967a;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.mshield.b.e.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4139a {
    /* JADX INFO: renamed from: a */
    public static String m17988a(Context context, String str, boolean z10) {
        C4134a.m17965a("---privacy getStringFromSystemSetting---" + System.currentTimeMillis());
        return C7967a.m42712a(context).m42729c(str, true, z10);
    }

    /* JADX INFO: renamed from: b */
    public static int m17991b(Context context, String str) {
        C4134a.m17965a("---privacy getIntFromSystemSecure---" + System.currentTimeMillis());
        return C7967a.m42712a(context).m42719a(str, false);
    }

    /* JADX INFO: renamed from: c */
    public static Class m17995c(Context context) {
        try {
            C4134a.m17965a("---privacy getServiceManagerClass---" + System.currentTimeMillis());
            return C7967a.m42712a(context).mo42678a(context.getClassLoader(), "android.os.ServiceManager");
        } catch (ClassNotFoundException e10) {
            C4134a.m17966a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m17997d(Context context) {
        boolean zM42737g = C7967a.m42712a(context).m42737g();
        C4134a.m17965a("---privacy isCanRequestNetBackground---" + zM42737g + " time: " + System.currentTimeMillis());
        return zM42737g;
    }

    /* JADX INFO: renamed from: a */
    public static String m17989a(Context context, boolean z10) {
        C4134a.m17965a("---privacy getCuidV3ByFile---" + System.currentTimeMillis());
        return C7967a.m42712a(context).m42721a(z10);
    }

    /* JADX INFO: renamed from: b */
    public static String m17993b(Context context, boolean z10) {
        C4134a.m17965a("---privacy getCuidV3ByIPC---" + System.currentTimeMillis());
        return C7967a.m42712a(context).m42726b(z10);
    }

    /* JADX INFO: renamed from: a */
    public static File m17986a(Context context, String str) {
        C4134a.m17965a("---privacy getFile---" + System.currentTimeMillis());
        return C7967a.m42712a(context).mo42677a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m17992b(Context context) {
        return m17993b(context, false);
    }

    /* JADX INFO: renamed from: a */
    public static String m17987a(Context context) {
        return m17989a(context, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m17990a(Context context, String str, String str2) {
        C4134a.m17965a("---privacy setStringFromSystemSetting---" + System.currentTimeMillis());
        C7967a.m42712a(context).m42722a(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static String m17996d(Context context, String str) {
        return m17988a(context, str, false);
    }

    /* JADX INFO: renamed from: c */
    public static int m17994c(Context context, String str) {
        C4134a.m17965a("---privacy getIntFromSystemSetting---" + System.currentTimeMillis());
        return C7967a.m42712a(context).m42723b(str, false);
    }
}
