package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11978a {

    /* JADX INFO: renamed from: a */
    private static Context f68324a;

    /* JADX INFO: renamed from: b */
    private String f68325b;

    /* JADX INFO: renamed from: c */
    private String f68326c;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11978a f68327a = new C11978a();

        private a() {
        }
    }

    private C11978a() {
        this.f68325b = null;
        this.f68326c = null;
    }

    /* JADX INFO: renamed from: a */
    public static C11978a m65700a(Context context) {
        if (f68324a == null && context != null) {
            f68324a = context.getApplicationContext();
        }
        return a.f68327a;
    }

    /* JADX INFO: renamed from: f */
    private void m65701f(String str) {
        try {
            this.f68325b = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", WatchConstant.FAT_FS_ROOT) + "/Android " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f68324a));
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f68324a, th2);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m65702g(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C11807bt.f67039aW);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith("=")) {
                        strSubstring = strSubstring.replace("=", "");
                    }
                    sb2.append(strSubstring);
                }
            }
            this.f68326c = sb2.toString();
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f68324a, th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m65706b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(C11807bt.f67031aO);
    }

    /* JADX INFO: renamed from: c */
    public boolean m65707c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("z");
    }

    /* JADX INFO: renamed from: d */
    public boolean m65708d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(C11807bt.f67029aM);
    }

    /* JADX INFO: renamed from: e */
    public void m65709e(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        m65702g(strSubstring);
        m65701f(strSubstring);
    }

    /* JADX INFO: renamed from: b */
    public String m65705b() {
        return this.f68325b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m65704a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(C11807bt.f67018aB);
    }

    /* JADX INFO: renamed from: a */
    public String m65703a() {
        return this.f68326c;
    }
}
