package com.baidu.mapsdkplatform.comapi;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapapi.ISDKInitializerListener;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.http.wrapper.ThreadPoolUtils;
import com.baidu.mapsdkplatform.comapi.p083a.p084a.C4069b;
import com.baidu.mapsdkplatform.comapi.util.C4119f;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.util.p181a.C7687a;
import com.baidu.platform.comapi.util.p181a.C7688b;
import java.io.File;
import java.io.IOException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class Initializer {

    /* JADX INFO: renamed from: a */
    private static boolean f20216a = false;

    /* JADX INFO: renamed from: b */
    private static CommonInfo f20217b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f20218c = false;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.Initializer$a */
    public static class RunnableC4064a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            SysOSUtil.updateCuid();
        }
    }

    private Initializer() {
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17450a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            File file = new File(str.concat("/check.0"));
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            if (!file.exists()) {
                return true;
            }
            file.delete();
            return true;
        } catch (IOException e10) {
            Log.e("SDKInitializer", "SDCard cache path invalid", e10);
            C16412h0.m82600a("BDMapSDKException: Provided sdcard cache path invalid can not used.");
            return false;
        }
    }

    public static CommonInfo getCommonInfo() {
        return f20217b;
    }

    public static void initialize(Context context, boolean z10, String str, String str2, String str3, ISDKInitializerListener iSDKInitializerListener) {
        if (f20216a) {
            return;
        }
        if (context == null) {
            C16412h0.m82600a("BDMapSDKException: context can not be null");
            return;
        }
        if (!(context instanceof Application)) {
            C3552j.m15396a("BDMapSDKException: context must be an ApplicationContext");
            return;
        }
        NativeLoader.setContext(context);
        NativeLoader.m17456a(z10, str);
        JNIInitializer.setContext((Application) context);
        com.baidu.platform.comapi.util.SysOSUtil.getInstance().init(new C7688b(), new C7687a());
        if (m17450a(str2)) {
            EnvironmentUtilities.setSDCardPath(str2);
        }
        EnvironmentUtilities.initAppDirectory(context);
        BMapManagerInternal.getInstance().m17445a(context);
        BMapManagerInternal.getInstance().permcheck();
        if (OpenLogUtil.isNativeLogAnalysisEnable()) {
            C4069b.m17484c().m17489a(context);
        }
        f20216a = true;
        if (iSDKInitializerListener != null) {
            iSDKInitializerListener.initializerFinish();
        }
    }

    public static boolean isAgreePrivacyMode() {
        return f20218c;
    }

    public static boolean isInitialized() {
        return f20216a;
    }

    public static void onBackground() {
        C4119f.m17881a(false);
    }

    public static void onForeground() {
        C4119f.m17881a(true);
    }

    public static void setCommonInfo(CommonInfo commonInfo) {
        f20217b = commonInfo;
    }

    public static void setPrivacyMode(Context context, boolean z10) {
        if (context == null) {
            C16412h0.m82600a("BDMapSDKException: context can not be null");
            return;
        }
        if (!(context instanceof Application)) {
            C3552j.m15396a("BDMapSDKException: context must be an ApplicationContext");
            return;
        }
        f20218c = z10;
        PermissionCheck.setPrivacyMode(z10);
        C4119f.m17886b(z10);
        LBSAuthManager.getInstance(context).setPrivacyMode(z10);
        ThreadPoolUtils.getThreadPool().submit(new RunnableC4064a());
    }
}
