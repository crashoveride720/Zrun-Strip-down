package org.repackage.com.meizu.flyme.openidsdk;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class OpenIdHelper {

    /* JADX INFO: renamed from: a */
    private static final String f88619a = "OpenIdHelper";

    /* JADX INFO: renamed from: b */
    private static Method f88620b;

    /* JADX INFO: renamed from: a */
    public static final boolean m84834a() {
        Context context = null;
        try {
            if (f88620b == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null);
                f88620b = method;
                method.setAccessible(true);
            }
            context = (Context) f88620b.invoke(null, null);
        } catch (Exception e10) {
            Log.e(f88619a, "ActivityThread:currentApplication --> " + e10.toString());
        }
        if (context == null) {
            return false;
        }
        return C17368b.m84845a().m84853a(context, false);
    }

    /* JADX INFO: renamed from: b */
    public static String m84835b(Context context) {
        C17368b c17368bM84845a = C17368b.m84845a();
        return c17368bM84845a.m84852a(context.getApplicationContext(), c17368bM84845a.f88629b);
    }

    /* JADX INFO: renamed from: c */
    public static String m84836c(Context context) {
        C17368b c17368bM84845a = C17368b.m84845a();
        return c17368bM84845a.m84852a(context.getApplicationContext(), c17368bM84845a.f88631d);
    }

    /* JADX INFO: renamed from: d */
    public static String m84837d(Context context) {
        C17368b c17368bM84845a = C17368b.m84845a();
        return c17368bM84845a.m84852a(context.getApplicationContext(), c17368bM84845a.f88630c);
    }

    /* JADX INFO: renamed from: a */
    public static void m84833a(boolean z10) {
        C17368b.m84845a();
        C17368b.m84847a(z10);
    }

    /* JADX INFO: renamed from: a */
    public static String m84832a(Context context) {
        C17368b c17368bM84845a = C17368b.m84845a();
        return c17368bM84845a.m84852a(context.getApplicationContext(), c17368bM84845a.f88628a);
    }
}
