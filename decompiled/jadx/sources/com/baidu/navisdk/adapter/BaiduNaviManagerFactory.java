package com.baidu.navisdk.adapter;

import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.navcore.tts.BaseTTSPlayer;
import com.baidu.navisdk.adapter.impl.BNRouteResultManager;
import com.baidu.navisdk.adapter.impl.BaiduNaviManager;
import com.baidu.navisdk.adapter.impl.C4280a;
import com.baidu.navisdk.adapter.impl.C4281b;
import com.baidu.navisdk.adapter.impl.C4289c;
import com.baidu.navisdk.adapter.impl.C4290d;
import com.baidu.navisdk.adapter.impl.C4292f;
import com.baidu.navisdk.adapter.impl.C4295i;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduNaviManagerFactory {
    public static IBaiduNaviManager getBaiduNaviManager() {
        return BaiduNaviManager.m18841d();
    }

    public static IBNOuterSettingManager.IBNCommonSetting getCommonSettingManager() {
        return C4281b.m18860a();
    }

    public static IBNCruiserManager getCruiserManager() {
        return C4280a.m18847a();
    }

    public static IBNLightNaviManager getLightNaviManager() {
        return C4292f.m18968g();
    }

    public static IBNOuterSettingManager.IBNLightNaviSetting getLightNaviSettingManager() {
        return C4281b.m18862b();
    }

    public static IBNMapManager getMapManager() {
        return BNOuterMapViewManager.getInstance();
    }

    public static IBNMiniMapViewManager getMiniMap() {
        return new C4295i();
    }

    public static IBNOuterSettingManager.IBNProfessionalNaviSetting getProfessionalNaviSettingManager() {
        return C4281b.m18864c();
    }

    public static IBNRouteGuideManager getRouteGuideManager() {
        return C4289c.m18889f();
    }

    public static IBNRoutePlanManager getRoutePlanManager() {
        return C4290d.m18929d();
    }

    public static IBNRouteResultManager getRouteResultManager() {
        return BNRouteResultManager.m18796f();
    }

    public static IBNOuterSettingManager.IBNRouteResultSetting getRouteResultSettingManager() {
        return C4281b.m18865d();
    }

    public static IBNTTSManager getTTSManager() {
        return BaseTTSPlayer.m18755j();
    }
}
