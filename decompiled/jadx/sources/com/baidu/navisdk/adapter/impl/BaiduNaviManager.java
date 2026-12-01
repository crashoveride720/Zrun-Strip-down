package com.baidu.navisdk.adapter.impl;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.datahub.BDLog;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.mapsdkplatform.comapi.NativeLoader;
import com.baidu.mapsdkplatform.comapi.map.AppResList;
import com.baidu.mapsdkplatform.comapi.map.VersionInfo;
import com.baidu.navcore.model.C4250a;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.IBNLicenseListener;
import com.baidu.navisdk.adapter.IBaiduNaviManager;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.impl.base.LicenseAuthManager;
import com.baidu.navisdk.adapter.impl.base.mapsensor.C4287b;
import com.baidu.navisdk.adapter.struct.BNLocationData;
import com.baidu.navisdk.adapter.struct.BNaviInitConfig;
import com.baidu.navisdk.comapi.geolocate.AbstractC4553a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4738t;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.AbstractC7364f;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BaiduNaviManager implements IBaiduNaviManager {

    /* JADX INFO: renamed from: h */
    private static final String f21041h = "BaiduNaviManager";

    /* JADX INFO: renamed from: i */
    private static BaiduNaviManager f21042i;

    /* JADX INFO: renamed from: a */
    private Context f21043a = null;

    /* JADX INFO: renamed from: b */
    private long f21044b = 0;

    /* JADX INFO: renamed from: c */
    private final C4287b.c f21045c = new C4287b.c() { // from class: com.baidu.navisdk.adapter.impl.BaiduNaviManager.1
        @Override // com.baidu.navisdk.adapter.impl.base.mapsensor.C4287b.c
        public void onSensorChanged(int i10, float[] fArr) {
            if (SystemClock.elapsedRealtime() - BaiduNaviManager.this.f21044b < 80) {
                return;
            }
            BaiduNaviManager.this.f21044b = SystemClock.elapsedRealtime();
            BaiduNaviManager.this.m18832a(i10);
            BaiduNaviManager.this.m18831a(i10, (float) Math.toDegrees(fArr[1]), (float) Math.toDegrees(fArr[2]));
        }

        @Override // com.baidu.navisdk.adapter.impl.base.mapsensor.C4287b.b
        public void onSensorChanged(int i10) {
        }
    };

    /* JADX INFO: renamed from: d */
    private final AbstractC4553a f21046d = new AbstractC4553a() { // from class: com.baidu.navisdk.adapter.impl.BaiduNaviManager.2
        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            int i10 = 1;
            if (c4906l.f23368k == 1) {
                int i11 = c4906l.f23369l;
                if (i11 != 1) {
                    i10 = i11 == 0 ? 2 : 0;
                }
                BNRouteGuider.getInstance().triggerStartLocationData((int) (c4906l.f23359b * 100000.0d), (int) (c4906l.f23358a * 100000.0d), (float) c4906l.f23365h, c4906l.f23360c, c4906l.f23362e, c4906l.f23363f, 1.0f, 0, i10, c4906l.f23367j);
            }
        }
    };

    /* JADX INFO: renamed from: e */
    private List<IBaiduNaviManager.LocationLostListener> f21047e = null;

    /* JADX INFO: renamed from: f */
    private boolean f21048f = false;

    /* JADX INFO: renamed from: g */
    private final AbstractC7364f.a f21049g = new AbstractC7364f.a() { // from class: com.baidu.navisdk.adapter.impl.BaiduNaviManager.3
        @Override // com.baidu.navisdk.util.logic.AbstractC7364f.a
        public void locationLost(boolean z10) {
            if (BaiduNaviManager.this.f21048f != z10) {
                BaiduNaviManager.this.f21048f = z10;
                if (BaiduNaviManager.this.f21047e != null) {
                    for (IBaiduNaviManager.LocationLostListener locationLostListener : BaiduNaviManager.this.f21047e) {
                        if (locationLostListener != null) {
                            locationLostListener.locationLost(z10);
                        }
                    }
                }
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18833a(Context context, String str, BNaviInitConfig bNaviInitConfig) {
        final IBaiduNaviManager.INaviInitListener naviInitListener = bNaviInitConfig.getNaviInitListener();
        C4296j.m19035a().m19036a(context, str, "BaiduNavi", "arm", new InterfaceC4676b() { // from class: com.baidu.navisdk.adapter.impl.BaiduNaviManager.5
            @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
            public void initFailed(int i10) {
                LogUtil.out(BaiduNaviManager.f21041h, "engineInitFail");
                C7411b.m39083r().m39086a("4.0.20.1671", "1", i10 + "");
                IBaiduNaviManager.INaviInitListener iNaviInitListener = naviInitListener;
                if (iNaviInitListener != null) {
                    iNaviInitListener.initFailed(i10);
                }
            }

            @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
            public void initStart() {
                LogUtil.out(BaiduNaviManager.f21041h, "engineInitStart");
                IBaiduNaviManager.INaviInitListener iNaviInitListener = naviInitListener;
                if (iNaviInitListener != null) {
                    iNaviInitListener.initStart();
                }
                C7411b.m39083r().mo21702a("4.0.20.1671", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            }

            @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
            public void initSuccess(boolean z10) {
                LogUtil.out(BaiduNaviManager.f21041h, "engineInitSuccess, SDK Version: " + BaiduNaviManager.this.getSDKVersion());
                BNOuterMapViewManager.getInstance().unRegisterLongLink();
                BaiduNaviManager.this.initSensor();
                BaiduNaviManager.this.m18843e();
                C4290d.m18929d().m18932a();
                JNIGuidanceControl.getInstance().setRoutePlanTokenParam(BNaviAuthManager.getInstance().getToken());
                IBaiduNaviManager.INaviInitListener iNaviInitListener = naviInitListener;
                if (iNaviInitListener != null) {
                    iNaviInitListener.initSuccess();
                }
                C7411b.m39083r().mo21702a("4.0.20.1671", "0");
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static BaiduNaviManager m18841d() {
        if (f21042i == null) {
            f21042i = new BaiduNaviManager();
        }
        return f21042i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m18843e() {
        BNMapController.getInstance().getSDKMapController().m40172a(true, 0);
        BNMapController.getInstance().getSDKMapController().m40172a(true, 1);
        BNMapController.getInstance().getSDKMapController().m40172a(true, 2);
        BNMapController.getInstance().getSDKMapController().m40172a(true, 3);
        if (BNaviAuthManager.getInstance().hasHdNaviPermission()) {
            C4289c.m18889f().m18906d();
        } else {
            C4289c.m18889f().m18898a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18846b() {
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        for (int i10 = 0; i10 < 2 && !m18845a("app_BaiduNaviApplib"); i10++) {
        }
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void enableOutLog(boolean z10) {
        C4815i.m21698b().m21701a("enableOutLog");
        EnumC7268i.f34756h0 = z10;
        LogUtil.OUT_LOGGABLE = z10;
        BDLog.setLogEnable(z10);
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void externalLocation(boolean z10) {
        C4815i.m21698b().m21701a("externalLocation");
        if (z10) {
            LogUtil.out("gps", "externalLocation 1");
            C7369k.m38753r().mo38676i();
            C4820j.m21706a(true);
        } else {
            LogUtil.out("gps", "externalLocation 0");
            C4820j.m21706a(false);
            C7369k.m38753r().mo38670a(this.f21043a);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public String getCUID() {
        C4815i.m21698b().m21701a("getCUID");
        return C7261e0.m38054e();
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public String getSDKVersion() {
        return C4820j.m21707b();
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void init(final Context context, final BNaviInitConfig bNaviInitConfig) {
        final IBaiduNaviManager.INaviInitListener naviInitListener = bNaviInitConfig.getNaviInitListener();
        if (context == null) {
            Log.e(f21041h, "init() return for context = null.");
            if (naviInitListener != null) {
                naviInitListener.initFailed(1);
                return;
            }
            return;
        }
        if (isInited()) {
            LogUtil.out(f21041h, "init() return for inited.");
            if (naviInitListener != null) {
                naviInitListener.initSuccess();
                return;
            }
            return;
        }
        this.f21043a = context.getApplicationContext();
        C4665a.m20958c().m20960a(this.f21043a);
        String sdcardRootPath = bNaviInitConfig.getSdcardRootPath();
        if (sdcardRootPath == null) {
            sdcardRootPath = context.getExternalFilesDir(null).getPath();
        }
        final String str = sdcardRootPath;
        C4250a.m18744b().m18746a(str, "BaiduNavi");
        C4250a.m18744b().m18745a();
        new Thread("Nav-Auth") { // from class: com.baidu.navisdk.adapter.impl.BaiduNaviManager.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                LogUtil.out(BaiduNaviManager.f21041h, "Nav-Auth thread start.");
                BaiduNaviManager.this.m18846b();
                JNIInitializer.attach((Application) context.getApplicationContext(), true, false, false, true);
                JNIInitializer.initEngine();
                JNIInitializer.initEngineResource(new AppResList());
                BNaviAuthManager.getInstance().authenticate(new LBSAuthManagerListener() { // from class: com.baidu.navisdk.adapter.impl.BaiduNaviManager.4.1
                    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
                    public void onAuthResult(int i10, String str2) {
                        BNaviAuthManager.getInstance().setAuthManagerListener(null);
                        IBaiduNaviManager.INaviInitListener iNaviInitListener = naviInitListener;
                        if (iNaviInitListener != null) {
                            iNaviInitListener.onAuthResult(i10, str2);
                            if (i10 != 0) {
                                naviInitListener.initFailed(10);
                                return;
                            }
                        }
                        C42784 c42784 = C42784.this;
                        BaiduNaviManager.this.m18833a(context, str, bNaviInitConfig);
                    }
                });
            }
        }.start();
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void initSensor() {
        LogUtil.out(f21041h, "initSensor");
        try {
            C4287b.m18873c().m18882b();
            C4287b.m18873c().m18881a(this.f21045c);
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                th2.printStackTrace();
            }
        }
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public boolean isInited() {
        return C5098a.m23421a();
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void loadAuth(String str, String str2, IBNLicenseListener iBNLicenseListener) {
        C4815i.m21698b().m21701a(f21041h + "loadAuth");
        if (iBNLicenseListener == null) {
            return;
        }
        LicenseAuthManager.getInstance().authenticate(str, str2, iBNLicenseListener);
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void removeLocLostListener(IBaiduNaviManager.LocationLostListener locationLostListener) {
        List<IBaiduNaviManager.LocationLostListener> list = this.f21047e;
        if (list != null) {
            list.remove(locationLostListener);
        }
        List<IBaiduNaviManager.LocationLostListener> list2 = this.f21047e;
        if (list2 == null || list2.isEmpty()) {
            C7359a.m38638j().m38700b(this.f21049g);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void setGpsLoseLocationData(BNLocationData bNLocationData) {
        C4815i.m21698b().m21701a("setGpsLoseLocationData");
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f21041h, "setGpsLoseLocationData: " + bNLocationData.toString());
        }
        C4906l c4906l = new C4906l();
        c4906l.f23358a = bNLocationData.latitude;
        c4906l.f23359b = bNLocationData.longitude;
        c4906l.f23363f = bNLocationData.accuracy;
        c4906l.f23360c = bNLocationData.speed;
        c4906l.f23362e = bNLocationData.direction;
        c4906l.f23365h = bNLocationData.altitude;
        c4906l.f23364g = bNLocationData.satellitesNum;
        c4906l.f23367j = bNLocationData.time;
        c4906l.f23368k = bNLocationData.locType;
        C7361c.m38661l().m38671b(null, c4906l);
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void setGpsNeverClose(boolean z10) {
        C4815i.m21698b().m21701a("setGpsNeverClose");
        BNSettingManager.setGpsNeverClose(z10);
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void setLocLostListener(IBaiduNaviManager.LocationLostListener locationLostListener) {
        if (this.f21047e == null) {
            this.f21047e = new ArrayList();
        }
        this.f21047e.add(locationLostListener);
        locationLostListener.locationLost(this.f21048f);
        C7359a.m38638j().m38695a(this.f21049g);
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void setVdrEnable(boolean z10) {
        C4815i.m21698b().m21701a("setVdrEnable");
        InterfaceC4738t interfaceC4738tM21162l = C4678c.m21147p().m21162l();
        if (interfaceC4738tM21162l != null) {
            interfaceC4738tM21162l.mo18827k(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void startLocationMonitor() {
        C4815i.m21698b().m21701a("startLocationMonitor");
        C7369k.m38753r().m38692a(this.f21046d);
        C7369k.m38753r().mo38670a(m18844a());
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void stopLocationMonitor() {
        C4815i.m21698b().m21701a("stopLocationMonitor");
        C7369k.m38753r().m38699b(this.f21046d);
        C7369k.m38753r().mo38676i();
    }

    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager
    public void unInitSensor() {
        LogUtil.out(f21041h, "unInitSensor");
        try {
            C4287b.m18878h();
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m18845a(String str) {
        System.loadLibrary(str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public Context m18844a() {
        return this.f21043a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18832a(int i10) {
        if (C5098a.m23421a()) {
            BNRoutePlaner.getInstance().m20345a(i10, 1.0d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18831a(float f10, float f11, float f12) {
        if (C5098a.m23421a()) {
            BNRoutePlaner.getInstance().m20347a(f10, f11, f12);
        }
    }
}
