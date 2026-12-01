package com.baidu.navisdk.pronavi.util.statistic;

import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.util.statistic.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6381a extends AbstractC4595f {

    /* JADX INFO: renamed from: j */
    private static C6381a f29444j;

    private C6381a(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
    }

    /* JADX INFO: renamed from: d */
    private String m31123d(int i10) {
        if (i10 != 2) {
            return i10 != 3 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        return "3";
    }

    /* JADX INFO: renamed from: n */
    public static C6381a m31124n() {
        if (f29444j == null) {
            f29444j = new C6381a(C4591b.m20535f());
        }
        return f29444j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        m20605c("lk", Integer.toString(BNCommSettingManager.getInstance().isRoadCondOnOrOff() ? 1 : 0));
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        int i16 = -1;
        if (voiceMode == 0 || voiceMode == 1) {
            i11 = 4;
        } else if (voiceMode != 2) {
            i11 = voiceMode != 3 ? -1 : 3;
        } else {
            i11 = 0;
        }
        m20605c("bb", Integer.toString(i11));
        int iM37993g = C7255b0.m37993g();
        if (iM37993g == 0) {
            i12 = 0;
        } else if (iM37993g == 1) {
            i12 = 1;
        } else if (iM37993g != 6) {
            i12 = 7;
            if (iM37993g != 7) {
                i12 = -1;
            }
        } else {
            i12 = 6;
        }
        m20605c("dbb", Integer.toString(i12));
        if (i12 == 6) {
            m20605c("dbbv", Long.toString(BNCommSettingManager.getInstance().getDiyCustomModeValue()));
        }
        int mapMode = BNCommSettingManager.getInstance().getMapMode();
        if (mapMode == 1) {
            i13 = 1;
        } else if (mapMode == 2) {
            i13 = 0;
        } else if (mapMode != 3) {
            i13 = -1;
        } else {
            i13 = 1;
        }
        m20605c("sj", Integer.toString(i13));
        int naviDayAndNightMode = BNCommSettingManager.getInstance().getNaviDayAndNightMode();
        if (naviDayAndNightMode == 1) {
            i14 = 0;
        } else if (naviDayAndNightMode != 2) {
            i14 = naviDayAndNightMode != 3 ? -1 : 1;
        } else {
            i14 = 2;
        }
        m20605c("ry", Integer.toString(i14));
        int powerSaveMode = BNCommSettingManager.getInstance().getPowerSaveMode();
        if (powerSaveMode == 0) {
            i15 = 1;
        } else if (powerSaveMode != 1) {
            i15 = powerSaveMode != 2 ? -1 : 0;
        } else {
            i15 = 2;
        }
        m20605c("sd", Integer.toString(i15));
        m20605c("zd", Integer.toString(BNSettingManager.isAutoUpdateNewData() ? 1 : 0));
        m20605c("tc", Integer.toString(BNCommSettingManager.getInstance().getPrefParkSearch() ? 1 : 0));
        m20605c("sjt", Integer.toString(BNCommSettingManager.getInstance().getPrefRealEnlargementNavi() ? 1 : 0));
        m20605c("cl", Integer.toString(BNSettingManager.getColladaStatus() ? 1 : 0));
        m20605c("al", Integer.toString(BNCommSettingManager.getInstance().isAutoLevelMode() ? 1 : 0));
        m20605c("sort", Integer.toString(C5264c.m25060f(C5369b.m25766i().mo21370c())));
        m20605c("pre", Integer.toString(BNRoutePlaner.getInstance().m20487b()));
        m20605c("cn", Integer.toString(C5264c.m25062h(C5369b.m25766i().mo21370c()) ? 1 : 0));
        m20605c("wcn", Integer.toString(C4666b.m20980R() ? 1 : 0));
        m20605c("ol", Integer.toString(BNCommSettingManager.getInstance().getPrefRoutPlanMode() == 3 ? 1 : 0));
        m20605c("rd", Integer.toString(BNSettingManager.getAutoEnterLightNavi() ? 1 : 0));
        m20605c("slk", Integer.toString(BNCommSettingManager.getInstance().getIsShowMapSwitch() == 0 ? 1 : 0));
        m20605c(C11791bd.f66947t, Integer.toString(BNSettingManager.isBlueToothPhoneChannel() ? 1 : 0));
        m20605c("bn", Integer.toString(BNCommSettingManager.getInstance().getPrefFloatSwitch() ? 1 : 0));
        m20605c("float_mode", Integer.toString(BNCommSettingManager.getInstance().getFloatMode()));
        int isShowMapSwitch = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        if (isShowMapSwitch == 0) {
            i16 = 0;
        } else if (isShowMapSwitch == 1) {
            i16 = 1;
        } else if (isShowMapSwitch == 3) {
            i16 = 2;
        }
        m20605c("light_win", Integer.toString(i16));
        m20605c("red_line", Integer.toString(BNCommSettingManager.getInstance().getShowCarLogoToEnd() ? 1 : 0));
        m20605c("music_mode", Integer.toString(BNCommSettingManager.getInstance().getPlayTTsVoiceMode() == 0 ? 1 : 0));
        m20605c("voice_mode", Integer.toString(BNCommSettingManager.getInstance().getVoiceMode() == 2 ? 1 : 0));
        m20605c("guide_panel", Integer.toString((BNCommSettingManager.getInstance().getSimpleGuideMode() == 1 ? 1 : 0) ^ 1));
        m20605c("bt_mode", Integer.toString(BNCommSettingManager.getInstance().getBluetoothChannelMode()));
        m20605c("calling_tts", Integer.toString(BNCommSettingManager.getInstance().isPlayVoiceWhenCalling() ? 1 : 0));
        m20605c("screen_orien", Integer.toString(BNCommSettingManager.getInstance().getScreenOrientationMode()));
        m20605c("lali", Integer.toString(BNCommSettingManager.getInstance().isShowLaneLine() ? 1 : 0));
        m20605c(RouteGuideParams.RGKey.AssistInfo.Speed, Integer.toString(BNCommSettingManager.getInstance().isShowSpeedClock() ? 1 : 0));
        m20605c("servicea", Integer.toString(BNCommSettingManager.getInstance().isShowHighSpeedPanel() ? 1 : 0));
        m20605c(C11807bt.f67075bf, Integer.toString(BNCommSettingManager.getInstance().isShowCurrentRoad() ? 1 : 0));
        m20605c("dcompass", Integer.toString(BNCommSettingManager.getInstance().isShowCarDirCompass() ? 1 : 0));
        m20605c("xdv", Integer.toString(BNCommSettingManager.getInstance().isShowXiaoDu() ? 1 : 0));
        m20605c("hds", m31123d(BNCommSettingManager.getInstance().getUserSetMultiMapState(RGMultiMapStateService.f27926y.m28512a(C6378a.f29433a.m31110k(), C4665a.m20958c().m20961b()))));
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-UserSettingStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50006";
    }
}
