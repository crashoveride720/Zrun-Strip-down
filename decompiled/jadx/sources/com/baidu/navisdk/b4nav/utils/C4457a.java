package com.baidu.navisdk.b4nav.utils;

import android.app.Activity;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.hjq.permissions.Permission;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.utils.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4457a {
    /* JADX INFO: renamed from: a */
    public static String m19734a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (!enumC7268i.m38123e() && !enumC7268i.m38114b()) {
            return null;
        }
        if (i10 == 1020) {
            return "MSG_NAVI_NAME_SEARCH_FOR_PB_SUCCESS";
        }
        if (i10 == 1031) {
            return "MSG_NAVI_DIMISS_LOADDING";
        }
        if (i10 == 3010) {
            return "MSG_NAVI_DRIVING_CAR_POINT";
        }
        if (i10 == 3030) {
            return "MSG_NAVI_RP_IPO_SUCCESS_NORMAL";
        }
        if (i10 == 3040) {
            return "MSG_NAVI_DRIVING_CAR_ARRIVE_DEST";
        }
        if (i10 == 3050) {
            return "MSG_NAVI_DRIVING_CAR_SELECT_ROUTE_SUCCESS";
        }
        if (i10 == 3060) {
            return "MSG_NAVI_RP_IPO_FAIL_NORMAL";
        }
        if (i10 == 4007) {
            return "MSG_NAVI_PARSE_ROUTE_RESULT_YAWING_PB_SUCCESS";
        }
        if (i10 == 4008) {
            return "MSG_NAVI_PARSE_ROUTE_RESULT_YAWING_PB_FAILED";
        }
        if (i10 == 4011) {
            return "MSG_NAVI_PARSE_POILIST_PB_SUCCESS";
        }
        if (i10 == 4012) {
            return "MSG_NAVI_PARSE_POILIST_PB_FAILED";
        }
        if (i10 == 4014) {
            return "MSG_NAVI_PARSE_WEATHER_PB_SUCCESS";
        }
        if (i10 == 4015) {
            return "MSG_NAVI_PARSE_WEATHER_PB_FAILED";
        }
        switch (i10) {
            case 1000:
                return "MSG_NAVI_ROUTE_PLAN_START";
            case 1001:
                return "MSG_NAVI_ROUTE_PLAN_CANCELED";
            case 1002:
                return "MSG_NAVI_ROUTE_PLAN_SUCCESS";
            case 1003:
                return "MSG_NAVI_ROUTE_PLAN_FAILED";
            case 1004:
                return "MSG_NAVI_ROUTE_PLAN_BUILD_SUCCESS";
            case 1005:
                return "MSG_NAVI_ROUTE_PLAN_BUILD_FAILED";
            default:
                switch (i10) {
                    case ARPMessageType.MSG_TYPE_MUSIC_RESET /* 1012 */:
                        return "MSG_NAVI_SHOW_UGC_BUTTON";
                    case ARPMessageType.MSG_TYPE_MUSIC_RESET_RES /* 1013 */:
                        return "MSG_NAVI_START_YAWING";
                    case 1014:
                        return "MSG_NAVI_ROUTE_RESULT_YAWING_SUCCESS";
                    case 1015:
                        return "MSG_NAVI_ROUTE_RESULT_YAWING_FAILED";
                    default:
                        switch (i10) {
                            case 1051:
                                return "MSG_NAVI_RC_PREDICTION";
                            case 1052:
                                return "MSG_NAVI_WEATHER_UPDATE_SUCCESS";
                            case 1053:
                                return "MSG_NAVI_WEATHER_UPDATE_FAILED";
                            default:
                                switch (i10) {
                                    case 4001:
                                        return "MSG_NAVI_PARSE_RP_NORMAL_PB_SUCCESS";
                                    case 4002:
                                        return "MSG_NAVI_PARSE_RP_NORMAL_PB_FAILED";
                                    case 4003:
                                        return "MSG_NAVI_PARSE_RP_BUILD_PB_SUCCESS";
                                    case 4004:
                                        return "MSG_NAVI_PARSE_RP_BUILD_PB_FAILED";
                                    default:
                                        return String.valueOf(i10);
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m19735a(Activity activity) {
        return activity != null && activity.checkSelfPermission(Permission.ACCESS_FINE_LOCATION) == 0;
    }
}
