package com.baidu.mshield.p088b.p090b;

import android.content.Context;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.utility.C4164c;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.mshield.b.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4133a {
    /* JADX INFO: renamed from: a */
    public static synchronized String m17961a(Context context) {
        Object objInvoke;
        Method declaredMethod;
        try {
            Method declaredMethod2 = C4124F.class.getDeclaredMethod("getInstance", null);
            declaredMethod2.setAccessible(true);
            objInvoke = declaredMethod2.invoke(null, null);
            declaredMethod = C4124F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod.setAccessible(true);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
        return (String) declaredMethod.invoke(objInvoke, context);
    }

    /* JADX INFO: renamed from: b */
    public static String m17962b(Context context) {
        try {
            Method declaredMethod = C4164c.class.getDeclaredMethod("loadExternalDeviceId", Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, context);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m17963c(Context context) {
        try {
            Method declaredMethod = C4164c.class.getDeclaredMethod("loadSettingDeviceId", Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, context);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }
}
