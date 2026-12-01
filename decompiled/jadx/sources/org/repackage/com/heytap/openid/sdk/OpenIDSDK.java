package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import com.baidu.p057b.p060c.p061a.C3552j;
import org.repackage.p542a.p543a.p544a.p545a.C17364a;
import org.repackage.p542a.p543a.p544a.p545a.C17366c;

/* JADX INFO: loaded from: classes6.dex */
public class OpenIDSDK {
    /* JADX INFO: renamed from: a */
    public static void m84821a(Context context) {
        C17364a.f88607b = C17366c.a.f88614a.m84819a(context.getApplicationContext());
        C17364a.f88606a = true;
    }

    /* JADX INFO: renamed from: b */
    public static String m84823b(Context context) {
        if (C17364a.f88606a) {
            return C17366c.a.f88614a.m84818a(context.getApplicationContext(), "GUID");
        }
        C3552j.m15396a("SDK Need Init First!");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m84824c(Context context) {
        if (C17364a.f88606a) {
            return C17366c.a.f88614a.m84818a(context.getApplicationContext(), "OUID");
        }
        C3552j.m15396a("SDK Need Init First!");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m84825d(Context context) {
        if (C17364a.f88606a) {
            return C17366c.a.f88614a.m84818a(context.getApplicationContext(), "DUID");
        }
        C3552j.m15396a("SDK Need Init First!");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m84826e(Context context) {
        if (C17364a.f88606a) {
            return C17366c.a.f88614a.m84818a(context.getApplicationContext(), "AUID");
        }
        C3552j.m15396a("SDK Need Init First!");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84822a() {
        if (C17364a.f88606a) {
            return C17364a.f88607b;
        }
        C3552j.m15396a("SDK Need Init First!");
        return false;
    }
}
