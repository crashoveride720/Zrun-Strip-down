package com.baidu.navisdk;

import com.baidu.navisdk.adapter.IBNUIController;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.function.InterfaceC4809i;

/* JADX INFO: renamed from: com.baidu.navisdk.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4661e implements InterfaceC4809i {

    /* JADX INFO: renamed from: a */
    private final IBNUIController f22256a;

    public C4661e(IBNUIController iBNUIController) {
        this.f22256a = iBNUIController;
    }

    @Override // com.baidu.navisdk.function.InterfaceC4809i
    /* JADX INFO: renamed from: a */
    public void mo20951a() {
        EnumC4802b.FUNC_STAR_VOICE.m21673a(false);
        EnumC4802b.FUNC_CUSTOM_VOICE.m21673a(false);
        EnumC4802b.FUNC_TEAM_TRIP.m21673a(false);
        EnumC4802b.FUNC_PLATE_LIMIT.m21673a(false);
        EnumC4802b.FUNC_CAR_LOGO_SELECT.m21673a(false);
        EnumC4802b.FUNC_CAR_LOGO_3D_SELECT.m21673a(false);
        EnumC4802b.FUNC_UGC.m21673a(true);
        EnumC4802b.FUNC_UGC_DETAILS.m21673a(true);
        EnumC4802b.FUNC_UGC_REPORT_BTN.m21673a(true);
        EnumC4802b.FUNC_TRAVEL_SHARE.m21673a(false);
        EnumC4802b.FUNC_WEATHER.m21673a(false);
        EnumC4802b.FUNC_PARK.m21673a(false);
        EnumC4802b.FUNC_MUSIC_CONTROL.m21673a(false);
        EnumC4802b.FUNC_PHONE_VOICE.m21673a(false);
        EnumC4802b.FUNC_SCENIC_SETTING.m21673a(false);
        EnumC4802b.FUNC_POWER_SAVE_MODE.m21673a(false);
        EnumC4802b.FUNC_FLOAT_SETTING.m21673a(false);
        EnumC4802b.FUNC_REFRESH.m21673a(this.f22256a.isRefreshButtonVisible());
        EnumC4802b.FUNC_ORIENTATION_CHANGE_BTN.m21673a(false);
        EnumC4802b.FUNC_SETTING_ROUTE_SEARCH.m21673a(true);
        EnumC4802b.FUNC_SETTING_ROUTE_SORT.m21673a(true);
        EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21673a(this.f22256a.isBottomBarExpanded());
        EnumC4802b.FUNC_SETTING_MORE.m21673a(true);
        EnumC4802b.FUNC_XIAODU.m21673a(false);
        EnumC4802b.FUNC_XIAODU_SCENEAID.m21673a(true);
        EnumC4802b.FUNC_DIY_SPEAK_MUSIC_MONITOR.m21673a(false);
        EnumC4802b.FUNC_HUD.m21673a(false);
        EnumC4802b.FUNC_AR.m21673a(false);
        EnumC4802b.FUNC_CAR_MANAGE.m21673a(false);
        EnumC4802b.FUNC_NAVI_MORESTE.m21673a(false);
    }
}
