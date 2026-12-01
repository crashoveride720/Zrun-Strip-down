package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.crash.c */
/* JADX INFO: loaded from: classes5.dex */
final class C12004c {

    /* JADX INFO: renamed from: r */
    private static final C12004c f68574r = new C12004c();

    /* JADX INFO: renamed from: a */
    Application f68575a;

    /* JADX INFO: renamed from: b */
    String f68576b;

    /* JADX INFO: renamed from: c */
    String f68577c;

    /* JADX INFO: renamed from: d */
    String f68578d;

    /* JADX INFO: renamed from: e */
    String f68579e;

    /* JADX INFO: renamed from: f */
    String f68580f;

    /* JADX INFO: renamed from: g */
    String f68581g;

    /* JADX INFO: renamed from: h */
    String f68582h;

    /* JADX INFO: renamed from: i */
    String f68583i;

    /* JADX INFO: renamed from: j */
    String f68584j;

    /* JADX INFO: renamed from: k */
    long f68585k;

    /* JADX INFO: renamed from: o */
    int f68589o;

    /* JADX INFO: renamed from: p */
    int f68590p;

    /* JADX INFO: renamed from: l */
    int f68586l = 300;

    /* JADX INFO: renamed from: m */
    int f68587m = 100;

    /* JADX INFO: renamed from: n */
    int f68588n = 100;

    /* JADX INFO: renamed from: q */
    final Map<String, String> f68591q = new LinkedHashMap();

    private C12004c() {
    }

    /* JADX INFO: renamed from: a */
    public static void m65945a(final Context context) {
        final C12004c c12004c = f68574r;
        c12004c.f68585k = System.currentTimeMillis();
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        c12004c.f68575a = (Application) context;
        c12004c.f68579e = packageName;
        c12004c.f68576b = C12014m.m65995c(context);
        c12004c.f68581g = C12014m.m65997d(context);
        c12004c.f68582h = C12014m.m66000e(context);
        c12004c.f68580f = C12014m.m65985a(context);
        c12004c.f68583i = C12014m.m65992b(context);
        c12004c.f68584j = context.getApplicationInfo().nativeLibraryDir;
        c12004c.f68577c = C12012k.m65966a(context).getPath();
        C12003b.m65942a(new Runnable() { // from class: com.umeng.crash.c.1
            @Override // java.lang.Runnable
            public final void run() {
                String strM65961a = C12011j.m65961a(context, c12004c.f68580f);
                if (!TextUtils.equals(strM65961a, c12004c.f68581g)) {
                    Context context2 = context;
                    C12004c c12004c2 = c12004c;
                    String str = c12004c2.f68580f;
                    String str2 = c12004c2.f68581g;
                    try {
                        SharedPreferences sharedPreferences = context2.getSharedPreferences("um_crash_cfg", 0);
                        String str3 = "k_ver";
                        if (!TextUtils.isEmpty(str)) {
                            String[] strArrSplit = str.split(SystemInfoUtil.COLON);
                            if (strArrSplit.length > 1) {
                                str3 = "k_ver_" + strArrSplit[1];
                            }
                        }
                        sharedPreferences.edit().putString(str3, str2).apply();
                    } catch (Exception e10) {
                        UCrash.m65937a().mo65952a("UCrash", "save app ver failed", e10);
                    }
                }
                c12004c.f68578d = strM65961a;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, String> m65946b() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f68591q) {
            linkedHashMap = new LinkedHashMap(this.f68591q);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static C12004c m65944a() {
        return f68574r;
    }
}
