package com.baidu.navisdk;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNIVoicePersonalityControl;
import com.baidu.navisdk.model.datastruct.EngineCommonConfig;
import com.baidu.navisdk.module.longlink.JNILonglinkControl;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.perform.C5205b;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7407s;
import com.baidu.nplatform.comjni.engine.AppEngine;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4813g {

    /* JADX INFO: renamed from: c */
    private static volatile C4813g f22749c;

    /* JADX INFO: renamed from: a */
    private DefaultJniNavControl f22750a;

    /* JADX INFO: renamed from: b */
    public boolean f22751b;

    private C4813g() {
        this.f22750a = null;
        this.f22750a = DefaultJniNavControl.sInstance;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public boolean m21679a(EngineCommonConfig engineCommonConfig) {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o;
        String str;
        LogUtil.m37974e("Common", "initEngineBySync");
        C7407s.m39037s().m39041q();
        C7285q0.m38240j().m38251g();
        Bundle bundleM38252h = C7285q0.m38240j().m38252h();
        bundleM38252h.putBoolean("showlog", BNSettingManager.isShowNativeLog());
        C5205b.m24640d().m24648b("navi_init_engine");
        LogUtil.m37974e("Common", "initEngineBySync InitEngine start");
        boolean zInitEngine = AppEngine.InitEngine(bundleM38252h);
        LogUtil.m37974e("Common", "initEngineBySync InitEngine flag :" + zInitEngine);
        if (!zInitEngine) {
            AppEngine.UnInitEngine();
            return false;
        }
        LogUtil.m37974e("Common", "NaviEngineManager initNaviManager");
        LogUtil.m37974e("Common", "NaviEngineManager initNaviManager engineCommonConfig" + engineCommonConfig);
        int iInit = DefaultJniNavControl.sInstance.init(engineCommonConfig);
        LogUtil.m37974e("Common", "NaviEngineManager initNaviManager ret : " + iInit);
        if (iInit == 0) {
            m21677a().f22751b = true;
            JNILonglinkControl.getInstance().initLonglinkServer();
            LogUtil.m37974e("Common", "NaviEngineManager initSubSysHandle GUIDANCE");
            m21677a().m21678a(1);
            LogUtil.m37974e("Common", "NaviEngineManager initSubSysHandle VOICE_TTS");
            m21677a().m21678a(8);
            int prefRoutPlanMode = BNSettingManager.getPrefRoutPlanMode();
            if (prefRoutPlanMode != 2) {
                prefRoutPlanMode = 3;
            }
            int[] iArr = {1, 2, 3};
            int[] iArr2 = {prefRoutPlanMode, C5114a.m23500p0().m23624x(), C5352a.m25551m0().m25661t()};
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Common", "initEngineBySync set vehicles: " + Arrays.toString(iArr) + ", netModes:" + Arrays.toString(iArr2));
            }
            JNIGuidanceControl.getInstance().setMultiRoutePlanUserSetting(BNCommSettingManager.getInstance().getForceSwitch(3), iArr2, iArr, BNCommSettingManager.getInstance().getYawingUseMode(3));
            if (C4820j.m21710e()) {
                BNRouteGuider.getInstance().setLightMossPreferMode(BNSettingManager.getLightCommutePreferMode());
            }
            LogUtil.m37974e("Common", "NaviEngineManager mMengMengDa");
            if (C4820j.m21710e() && (str = engineCommonConfig.mMengMengDaTTSPath) != null && str.length() > 0) {
                LogUtil.m37974e("", "NaviEngineManager copy mengmengda.path=" + engineCommonConfig.mMengMengDaTTSPath);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                LogUtil.m37974e("", "NaviEngineManager copy mengmengda.copyOK=" + JNIVoicePersonalityControl.sInstance.CopyMaiDouPath(engineCommonConfig.mMengMengDaTTSPath) + ", time=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            }
            if (C4820j.m21710e() && (voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o()) != null) {
                voiceInterfaceImplProxyM21165o.initTTSSpecText();
            }
            LogUtil.m37974e("Common", "NaviEngineManager after onCreateView Engine");
            BNRoutePlaner.destory();
            BNRoutePlaner.getInstance();
        }
        C5205b.m24640d().m24643a("navi_init_engine");
        if (!C4820j.m21710e()) {
            C7407s.m39037s().m39038n();
        }
        C7407s.m39037s().m39039o();
        return iInit == 0;
    }

    /* JADX INFO: renamed from: b */
    public void m21681b(int i10) {
        DefaultJniNavControl defaultJniNavControl = this.f22750a;
        if (defaultJniNavControl == null) {
            return;
        }
        try {
            defaultJniNavControl.updateAppSource(i10);
        } catch (Throwable th2) {
            if (EnumC7268i.F_BASE.m38117c()) {
                EnumC7268i.F_BASE.m38115c("changeNaviStatisticsNetworkStatus e:" + th2.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m21680a(EngineCommonConfig engineCommonConfig, Handler handler) {
        return m21679a(engineCommonConfig);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4813g m21677a() {
        try {
            if (f22749c == null) {
                synchronized (C4813g.class) {
                    try {
                        if (f22749c == null) {
                            f22749c = new C4813g();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f22749c;
    }

    /* JADX INFO: renamed from: a */
    public int m21678a(int i10) {
        DefaultJniNavControl defaultJniNavControl = this.f22750a;
        if (defaultJniNavControl == null) {
            return 0;
        }
        try {
            defaultJniNavControl.initSubSystem(i10);
        } catch (Throwable th2) {
            if (EnumC7268i.F_BASE.m38117c()) {
                EnumC7268i.F_BASE.m38115c("changeNaviStatisticsNetworkStatus e:" + th2.getLocalizedMessage());
            }
        }
        return 0;
    }
}
