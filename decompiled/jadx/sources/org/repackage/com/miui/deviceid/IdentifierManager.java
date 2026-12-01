package org.repackage.com.miui.deviceid;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class IdentifierManager {

    /* JADX INFO: renamed from: a */
    private static final String f88640a = "IdentifierManager";

    /* JADX INFO: renamed from: b */
    private static Object f88641b;

    /* JADX INFO: renamed from: c */
    private static Class<?> f88642c;

    /* JADX INFO: renamed from: d */
    private static Method f88643d;

    /* JADX INFO: renamed from: e */
    private static Method f88644e;

    /* JADX INFO: renamed from: f */
    private static Method f88645f;

    /* JADX INFO: renamed from: g */
    private static Method f88646g;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f88642c = cls;
            f88641b = cls.newInstance();
            f88643d = f88642c.getMethod("getUDID", Context.class);
            f88644e = f88642c.getMethod("getOAID", Context.class);
            f88645f = f88642c.getMethod("getVAID", Context.class);
            f88646g = f88642c.getMethod("getAAID", Context.class);
        } catch (Exception e10) {
            Log.e(f88640a, "reflect exception!", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m84855a(Context context, Method method) {
        Object obj = f88641b;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e10) {
            Log.e(f88640a, "invoke exception!", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m84857b(Context context) {
        return m84855a(context, f88644e);
    }

    /* JADX INFO: renamed from: c */
    public static String m84858c(Context context) {
        return m84855a(context, f88645f);
    }

    /* JADX INFO: renamed from: d */
    public static String m84859d(Context context) {
        return m84855a(context, f88646g);
    }

    /* JADX INFO: renamed from: a */
    public static String m84854a(Context context) {
        return m84855a(context, f88643d);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84856a() {
        return (f88642c == null || f88641b == null) ? false : true;
    }
}
