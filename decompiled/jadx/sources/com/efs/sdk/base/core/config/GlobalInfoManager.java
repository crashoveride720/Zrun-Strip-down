package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p239a.C8264a;
import com.efs.sdk.base.core.util.C8317c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.umeng.ccg.C11902a;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.umcrash.UMCrash;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalInfoManager {

    /* JADX INFO: renamed from: a */
    private GlobalInfo f40148a;

    /* JADX INFO: renamed from: b */
    private Context f40149b;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.config.GlobalInfoManager$a */
    public static class C8294a {

        /* JADX INFO: renamed from: a */
        private static final GlobalInfoManager f40150a = new GlobalInfoManager(0);
    }

    private GlobalInfoManager() {
        this.f40149b = ControllerCenter.getGlobalEnvStruct().mAppContext;
    }

    /* JADX INFO: renamed from: a */
    private static String m43969a(Context context) {
        Class<DeviceConfig> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = DeviceConfig.class;
            String str = DeviceConfig.UNKNOW;
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getSid", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, context);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    public static GlobalInfoManager getInstance() {
        return C8294a.f40150a;
    }

    public GlobalInfo getGlobalInfo() {
        try {
            String strM43969a = m43969a(this.f40149b);
            if (!TextUtils.isEmpty(strM43969a)) {
                this.f40148a.m43967a(UMCrash.KEY_CALLBACK_SESSION_ID, strM43969a);
            }
        } catch (Throwable th2) {
            Log.m44021d("efs.info.manager", "refreshSessionId caused error: " + th2.getMessage());
        }
        return this.f40148a;
    }

    public String getNetStatus() {
        return this.f40148a.m43968b("net", NetworkUtil.NETWORK_CLASS_DISCONNECTED).toString();
    }

    public void initGlobalInfo() {
        Log.m44025e("ballack", "initGlobalInfo called once.");
        GlobalInfo globalInfo = new GlobalInfo();
        this.f40148a = globalInfo;
        globalInfo.m43967a(TtsStatsUploadBag.KEY_APP_ID, ControllerCenter.getGlobalEnvStruct().getAppid());
        int iMyPid = ProcessUtil.myPid();
        this.f40148a.m43967a(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(iMyPid));
        this.f40148a.m43967a("ps", ProcessUtil.getProcessName(iMyPid));
        String strM44065a = C8317c.m44065a(this.f40149b);
        this.f40148a.m43967a("wid", strM44065a);
        boolean zIsEmpty = TextUtils.isEmpty(ControllerCenter.getGlobalEnvStruct().getUid());
        GlobalInfo globalInfo2 = this.f40148a;
        if (zIsEmpty) {
            globalInfo2.m43967a("uid", strM44065a);
        } else {
            globalInfo2.m43967a("uid", ControllerCenter.getGlobalEnvStruct().getUid());
        }
        GlobalInfo globalInfo3 = this.f40148a;
        C8264a.m43909a();
        globalInfo3.m43967a("stime", Long.valueOf(C8264a.m43912b() - Process.getElapsedCpuTime()));
        this.f40148a.m43967a("pkg", PackageUtil.getPackageName(this.f40149b));
        this.f40148a.m43967a("ver", PackageUtil.getAppVersionName(this.f40149b));
        this.f40148a.m43967a("vcode", PackageUtil.getAppVersionCode(this.f40149b));
        this.f40148a.m43967a("sdk_ver", BuildConfig.VERSION_NAME);
        this.f40148a.m43967a("brand", Build.BRAND.toLowerCase());
        GlobalInfo globalInfo4 = this.f40148a;
        String str = Build.MODEL;
        globalInfo4.m43967a("model", str == null ? NetworkUtil.NETWORK_CLASS_UNKNOWN : str.replace(" ", "-").replace(JNISearchConst.LAYER_ID_DIVIDER, "-").toLowerCase());
        this.f40148a.m43967a("build_model", str);
        DisplayMetrics displayMetrics = this.f40149b.getResources().getDisplayMetrics();
        this.f40148a.m43967a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
        this.f40148a.m43967a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
        this.f40148a.m43967a("fr", HttpConstants.OS_TYPE_VALUE);
        this.f40148a.m43967a("rom", Build.VERSION.RELEASE);
        this.f40148a.m43967a(C11902a.f67836u, Integer.valueOf(Build.VERSION.SDK_INT));
        this.f40148a.m43967a("lang", Locale.getDefault().getLanguage());
        this.f40148a.m43967a("tzone", TimeZone.getDefault().getID());
        this.f40148a.m43967a("net", NetworkUtil.getNetworkType(this.f40149b));
        try {
            String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(this.f40149b);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                this.f40148a.m43967a(UMCrash.KEY_HEADER_ACCESS, NetworkUtil.NETWORK_TYPE_WIFI);
            } else {
                boolean zEquals = "2G/3G".equals(networkAccessMode[0]);
                GlobalInfo globalInfo5 = this.f40148a;
                if (zEquals) {
                    globalInfo5.m43967a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                } else {
                    globalInfo5.m43967a(UMCrash.KEY_HEADER_ACCESS, "unknow");
                }
            }
            if (!"".equals(networkAccessMode[1])) {
                this.f40148a.m43967a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
            }
            this.f40148a.m43967a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(this.f40149b)));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            this.f40148a.m43967a("log_uid", EncodeUtil.base64DecodeToStr(ControllerCenter.getGlobalEnvStruct().getLogUid().getBytes()));
            this.f40148a.m43967a("log_did", ControllerCenter.getGlobalEnvStruct().getLogDid());
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public void refreshNetStatus() {
        String networkType = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
        Log.m44037w("efs.info.manager", "network change: ".concat(String.valueOf(networkType)));
        this.f40148a.m43967a("net", networkType);
    }

    public /* synthetic */ GlobalInfoManager(byte b10) {
        this();
    }
}
