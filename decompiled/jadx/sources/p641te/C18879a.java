package p641te;

import android.content.Context;
import se.C18476o;

/* JADX INFO: renamed from: te.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18879a {

    /* JADX INFO: renamed from: a */
    public static Context f95977a;

    /* JADX INFO: renamed from: b */
    public static Boolean f95978b;

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m91781a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f95977a;
        if (context2 != null && (bool = f95978b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f95978b = null;
        if (C18476o.m89658c()) {
            f95978b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f95978b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f95978b = Boolean.FALSE;
            }
        }
        f95977a = applicationContext;
        return f95978b.booleanValue();
    }
}
