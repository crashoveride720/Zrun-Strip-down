package com.baidu.navisdk.module.newguide.settings.shortcut;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.HashMap;
import java.util.Objects;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5153a {

    /* JADX INFO: renamed from: a */
    private static String f24887a = "";

    /* JADX INFO: renamed from: b */
    private static HashMap<Integer, C5044f.o> f24888b = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static C5155a m24023a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("createShortcutBaseData:" + i10);
        }
        C5155a c5155a = new C5155a();
        c5155a.f24889a = i10;
        if (i10 != 100) {
            switch (i10) {
                case 1:
                    c5155a.f24890b = "沿途搜索";
                    if (!EnumC4802b.FUNC_NEARBY_SEARCH.m21675b()) {
                        return null;
                    }
                    break;
                case 2:
                    c5155a.f24890b = "组队出行";
                    if (!EnumC4802b.FUNC_TEAM_TRIP.m21675b()) {
                        return null;
                    }
                    break;
                case 3:
                    c5155a.f24890b = "行程分享";
                    if (!EnumC4802b.FUNC_TRAVEL_SHARE.m21675b()) {
                        return null;
                    }
                    break;
                case 4:
                    c5155a.f24890b = "问题上报";
                    if (!EnumC4802b.FUNC_UGC.m21675b()) {
                        return null;
                    }
                    break;
                case 5:
                    c5155a.f24890b = "页面显示";
                    if (!EnumC4802b.FUNC_NAVI_DIY.m21675b()) {
                        return null;
                    }
                    break;
                case 6:
                    c5155a.f24890b = "个性语音包";
                    if (!EnumC4802b.FUNC_CUSTOM_VOICE.m21675b()) {
                        return null;
                    }
                    break;
                case 7:
                    c5155a.f24890b = "个性车标";
                    if (!EnumC4802b.FUNC_CAR_LOGO_SELECT.m21675b()) {
                        return null;
                    }
                    break;
                case 8:
                    c5155a.f24890b = "车辆管理";
                    if (!EnumC4802b.FUNC_CAR_MANAGE.m21675b()) {
                        return null;
                    }
                    break;
                case 9:
                    c5155a.f24890b = JarUtils.getResources().getString(C4662R.string.nsdk_ar_navi);
                    return c5155a;
                default:
                    return null;
            }
        } else {
            c5155a.f24890b = "更多功能";
            if (!EnumC4802b.FUNC_NAVI_MORESTE.m21675b()) {
                return null;
            }
        }
        return c5155a;
    }

    /* JADX INFO: renamed from: b */
    public static int m24025b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getAllShortcutIcon:" + i10);
        }
        switch (i10) {
            case 1:
                return C4662R.drawable.bn_shortcut_ic_route_search;
            case 2:
                return C4662R.drawable.bn_shortcut_ic_location_share;
            case 3:
                return C4662R.drawable.bn_shortcut_ic_trip_share;
            case 4:
                return C4662R.drawable.bn_shortcut_ic_ugc_report;
            case 5:
                return C4662R.drawable.bn_shortcut_ic_custom_navi;
            case 6:
                return C4662R.drawable.bn_shortcut_ic_guide_voice;
            case 7:
                return C4662R.drawable.bn_shortcut_ic_car_logo;
            case 8:
                return C4662R.drawable.bn_shortcut_ic_car_manager;
            case 9:
                return C4662R.drawable.bn_shortcut_ic_ar;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m24026c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getCustomShortcutIcon:" + i10);
        }
        if (i10 == 100) {
            return C4662R.drawable.bn_ic_short_fun_more;
        }
        switch (i10) {
            case 1:
                return C4662R.drawable.bn_ic_short_fun_route_search;
            case 2:
                return C4662R.drawable.bn_ic_short_fun_location_share;
            case 3:
                return C4662R.drawable.bn_ic_short_fun_trip_share;
            case 4:
                return C4662R.drawable.bn_ic_short_fun_ugc_report;
            case 5:
                return C4662R.drawable.bn_ic_short_fun_custom_navi;
            case 6:
                return C4662R.drawable.bn_ic_short_fun_guide_voice;
            case 7:
                return C4662R.drawable.bn_ic_short_fun_car_logo;
            case 8:
                return C4662R.drawable.bn_ic_short_fun_car_manager;
            case 9:
                return C4662R.drawable.bn_ic_short_fun_ar;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m24027d(int i10) throws JSONException {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getShortcutCornerIconImg:" + i10);
        }
        m24024a();
        if (!f24888b.containsKey(Integer.valueOf(i10))) {
            return null;
        }
        C5044f.o oVar = f24888b.get(Integer.valueOf(i10));
        Objects.requireNonNull(oVar);
        return oVar.f24361a;
    }

    /* JADX INFO: renamed from: e */
    public static String m24028e(int i10) throws JSONException {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getShortcutCornerIconText:" + i10);
        }
        m24024a();
        if (!f24888b.containsKey(Integer.valueOf(i10))) {
            return null;
        }
        C5044f.o oVar = f24888b.get(Integer.valueOf(i10));
        Objects.requireNonNull(oVar);
        return oVar.f24362b;
    }

    /* JADX INFO: renamed from: a */
    private static void m24024a() throws JSONException {
        String strM23102a = C5032a.m23099b().m23102a("shortcut_corner_icon", "");
        if (TextUtils.equals(f24887a, strM23102a)) {
            return;
        }
        f24887a = strM23102a;
        JSONArray jSONArrayOptJSONArray = new JSONObject(f24887a).optJSONArray("corner_settings");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                C5044f.o oVar = new C5044f.o();
                oVar.f24361a = jSONObject.optString("url");
                oVar.f24362b = jSONObject.optString(TextBundle.TEXT_ENTRY);
                f24888b.put(Integer.valueOf(jSONObject.optInt("id")), oVar);
            }
        }
    }
}
