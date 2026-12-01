package com.baidu.navisdk.function;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.function.b */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4802b {
    FUNC_FORCE_LANDSCAPE(false),
    FUNC_POWER_SAVE_MODE(true),
    FUNC_NEARBY_SEARCH(true),
    FUNC_UGC(true),
    FUNC_UGC_REPORT_BTN(true, FUNC_UGC),
    FUNC_UGC_DETAILS(true, FUNC_UGC),
    FUNC_NAVI_DIY(true),
    FUNC_NAVI_MORESTE(true),
    FUNC_CAR_MANAGE(true),
    FUNC_ASSIST_ITEMS(true),
    FUNC_ROAD_CONDITION(true),
    FUNC_SIMPLE_GUIDE_MODE(true),
    FUNC_RED_PROMPT(true),
    FUNC_CUSTOM_VOICE(true),
    FUNC_RECORD_SENSOR_DATA(false),
    FUNC_BLUETOOTH_SOUND(true),
    FUNC_MUSIC_CONTROL(true),
    FUNC_PHONE_VOICE(true),
    FUNC_CAR_LOGO_SELECT(true),
    FUNC_CAR_LOGO_3D_SELECT(true),
    FUNC_TRAVEL_SHARE(true),
    FUNC_WEATHER(true),
    FUNC_REFRESH(true),
    FUNC_HUD(true),
    FUNC_PARK(true),
    FUNC_FLOAT_SETTING(true),
    FUNC_STAR_VOICE(true),
    FUNC_TEAM_TRIP(true),
    FUNC_PLATE_LIMIT(true),
    FUNC_DIY_SPEAK(true),
    FUNC_SCENIC_SETTING(true),
    FUNC_TRIP_SHARE_SETTING(true),
    FUNC_CAR_MODE_3D(true),
    FUNC_ORIENTATION_CHANGE_BTN(true),
    FUNC_SETTING_ROUTE_SEARCH(true),
    FUNC_SETTING_ROUTE_SORT(true),
    FUNC_SETTING_BOTTOM_BAR(true),
    FUNC_SETTING_BOTTOM_BAR_SUPPORT_ANIM(true),
    FUNC_SETTING_MORE(true),
    FUNC_XIAODU(true),
    FUNC_XIAODU_SCENEAID(true),
    FUNC_DIY_SPEAK_MUSIC_MONITOR(true, FUNC_DIY_SPEAK),
    FUNC_DIY_NONLOCAL_GUIDE_TIPS(true, FUNC_DIY_SPEAK),
    FUNC_ENTER_NAVI_RESULT_PAGE(true),
    FUNC_SUPPORT_HIGHWAY_MINI_PANEL(true),
    FUNC_SUPPORT_TTS_VOLUME_INCREASE(false),
    FUNC_VOICE_PLAYER_BTN_FAST_SWITCH(false),
    FUNC_CHARGE_STATION_PANEL(false),
    FUNC_AR(false),
    FUNC_HD_NAVI_SETTING_ITEM(false),
    FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO(true),
    FUNC_NORMAL_HD_NAVI_SETTING_ITEM(true),
    FUNC_RECEIVE_VOICE_ON_CALLING(true),
    FUNC_INDOOR_PACK(true),
    FUNC_ENLARGE(true),
    FUNC_CLICK_SWITCH_ROUTE(true),
    FUNC_CLICK_CARLOGO(true, FUNC_CAR_LOGO_3D_SELECT),
    FUNC_SERVICE_AREA_LIST_PANEL(true),
    FUNC_NAVI_ANGLE(true),
    FUNC_DAY_NIGHT(true),
    FUNC_NAVI_SCALE(true),
    FUNC_VOICE_SELECTOR(true),
    FUNC_ROUTE_PREFER(true),
    FUNC_GROUP_SHORTCUT(true),
    FUNC_ROAD_CONDITION_SWITCH(true);


    /* JADX INFO: renamed from: a */
    private boolean f22745a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, Boolean> f22746b;

    /* JADX INFO: renamed from: c */
    private Boolean f22747c = null;

    /* JADX INFO: renamed from: d */
    private EnumC4802b f22748d;

    EnumC4802b(boolean z10, EnumC4802b enumC4802b) {
        this.f22745a = z10;
        this.f22748d = enumC4802b;
    }

    /* JADX INFO: renamed from: c */
    private boolean m21669c() {
        EnumC4802b enumC4802b = this.f22748d;
        if (enumC4802b == null) {
            return true;
        }
        return enumC4802b.m21675b();
    }

    /* JADX INFO: renamed from: d */
    private boolean m21670d() {
        HashMap<String, Boolean> map = this.f22746b;
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, Boolean>> it = this.f22746b.entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m21672a(String str, boolean z10) {
        if (this.f22746b == null) {
            this.f22746b = new HashMap<>(4, 1.0f);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNFunc", "setEnable: " + EnumC4802b.class.getName() + SystemInfoUtil.COMMA + str + SystemInfoUtil.COMMA + z10);
        }
        HashMap<String, Boolean> map = this.f22746b;
        if (z10) {
            map.remove(str);
        } else {
            map.put(str, Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m21675b() {
        if (this.f22745a) {
            Boolean bool = this.f22747c;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (m21669c() && m21670d()) {
                return true;
            }
        }
        return false;
    }

    EnumC4802b(boolean z10) {
        this.f22745a = z10;
    }

    /* JADX INFO: renamed from: b */
    public void m21674b(boolean z10) {
        this.f22747c = Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m21673a(boolean z10) {
        this.f22745a = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m21671a() {
        this.f22746b = null;
    }
}
