package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.net.URL;

/* JADX INFO: renamed from: com.umeng.analytics.pro.by */
/* JADX INFO: loaded from: classes3.dex */
public class C11812by {

    /* JADX INFO: renamed from: a */
    public static final String f67188a = "resolve.umeng.com";

    /* JADX INFO: renamed from: b */
    public static final int f67189b = 15000;

    /* JADX INFO: renamed from: c */
    private static C11818cc f67190c = null;

    /* JADX INFO: renamed from: d */
    private static volatile int f67191d = -1;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C11812by f67192a = new C11812by();

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private String m64808c() {
        if (f67190c == null) {
            f67190c = C11818cc.m64827b();
        }
        C11816ca c11816ca = new C11816ca("https://resolve.umeng.com/resolve", C11816ca.a.GET, null, f67190c);
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 发送domain下发请求。");
        return c11816ca.m64823a(15000, "");
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m64810a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        m64808c();
        String strM64830c = C11818cc.m64827b().m64830c();
        if (!TextUtils.isEmpty(strM64830c)) {
            str2 = BNWebViewClient.URL_HTTPS_PREFIX + strM64830c + WatchConstant.FAT_FS_ROOT + str;
        }
        return str2;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m64811b() {
        try {
            if (f67191d < 0) {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), "cj_domain", "0");
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> cj_domain读取值：" + strImprintProperty);
                if ("1".equalsIgnoreCase(strImprintProperty)) {
                    f67191d = 1;
                } else {
                    f67191d = 0;
                }
            }
            return f67191d <= 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private C11812by() {
    }

    /* JADX INFO: renamed from: c */
    private static String m64809c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11812by m64805a() {
        return a.f67192a;
    }

    /* JADX INFO: renamed from: a */
    public static String m64806a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return BNWebViewClient.URL_HTTPS_PREFIX + str + WatchConstant.FAT_FS_ROOT + str2;
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m64807b(String str) {
        try {
            String strM64809c = m64809c(str);
            return str.substring(str.indexOf(strM64809c) + strM64809c.length() + 1);
        } catch (Throwable unused) {
            return "";
        }
    }
}
