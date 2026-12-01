package com.baidu.mapsdkplatform.comapi.map;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mapsdkplatform.comapi.NativeLoader;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.commonutils.SysUpdateUtil;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.logstatistics.LogStatistics;
import com.baidu.platform.comapi.longlink.BNLongLink;
import com.baidu.platform.comapi.util.C7692e;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4086e {

    /* JADX INFO: renamed from: a */
    private static int f20454a;

    /* JADX INFO: renamed from: b */
    private static Context f20455b = BMapManager.getContext();

    static {
        if (!Initializer.isInitialized()) {
            NativeLoader.getInstance().loadLibrary(com.baidu.mapapi.VersionInfo.getKitName());
        }
        if (!com.baidu.mapapi.VersionInfo.getApiVersion().equals(VersionInfo.getApiVersion())) {
            throw new BaiduMapSDKException("the version of map is not match with base");
        }
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
    }

    /* JADX INFO: renamed from: a */
    public static void m17734a() {
        f20454a--;
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap destroy mRef = " + f20454a);
        }
        if (f20454a == 0) {
            C4077a.m17512a().m17517c();
            LogStatistics.getInstance().m40668a();
            JNIInitializer.destroy();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m17735b() {
        return f20454a;
    }

    /* JADX INFO: renamed from: c */
    public static void m17736c() {
        if (f20454a == 0) {
            if (f20455b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                f20455b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            SysOSUtil.updateCuid();
            C4077a.m17512a().m17516b();
            JNIInitializer.attach((Application) f20455b, true, false, false, true);
            JNIInitializer.initEngine();
            JNIInitializer.initEngineResource(new AppResList());
            C7692e.m40981a();
            BNLongLink.initLongLink();
            NAEngine.m42478b();
            NAEngine.startRunningRequest();
            SysUpdateObservable.getInstance().addObserver(new SysUpdateUtil());
            SysUpdateObservable.getInstance().init("");
            C7692e.m40984d();
        }
        f20454a++;
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap init mRef = " + f20454a);
        }
    }
}
