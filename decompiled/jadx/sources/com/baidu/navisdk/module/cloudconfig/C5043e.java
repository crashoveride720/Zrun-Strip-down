package com.baidu.navisdk.module.cloudconfig;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.crash.C4644c;
import com.baidu.navisdk.debug.C4653b;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4712p;
import com.baidu.navisdk.model.datastruct.C4902h;
import com.baidu.navisdk.module.cloudconfig.config.C5036b;
import com.baidu.navisdk.module.cloudconfig.config.C5037c;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5043e {

    /* JADX INFO: renamed from: a */
    private static final String f24085a = "e";

    /* JADX INFO: renamed from: b */
    static HashMap<String, InterfaceC5047i> f24086b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    static HashMap<String, InterfaceC5048j> f24087c = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a */
    public class a implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "energyNaviCarBrandingConfig,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24092D.f24345a = jSONObject.optInt("jump_type", -1);
                C5044f.m23195c().f24092D.f24346b = jSONObject.optInt("version", -1);
                C5044f.m23195c().f24092D.f24347c = jSONObject.optString("jump_url", "");
                C5044f.m23195c().f24092D.f24348d = jSONObject.optString("image_url", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a0 */
    public class a0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                JSONObject jSONObject2 = jSONObject.getJSONObject(string);
                C5044f.p1 p1Var = new C5044f.p1();
                jSONObject2.getString(MessageBundle.TITLE_ENTRY);
                p1Var.f24368a = new ArrayList();
                JSONArray jSONArray = jSONObject2.getJSONArray("list");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    C5044f.o1 o1Var = new C5044f.o1();
                    String strOptString = jSONObject3.optString(MessageBundle.TITLE_ENTRY);
                    o1Var.f24366a = strOptString;
                    if (!TextUtils.isEmpty(strOptString)) {
                        p1Var.f24368a.add(o1Var);
                    }
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("content");
                    for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i11);
                        C5044f.o1 o1Var2 = new C5044f.o1();
                        jSONObject4.optInt("type", 0);
                        o1Var2.f24366a = jSONObject4.optString(TextBundle.TEXT_ENTRY);
                        jSONObject4.optString("url");
                        jSONObject4.optString("preview");
                        p1Var.f24368a.add(o1Var2);
                    }
                }
                C5044f.m23195c().f24107S.put(Integer.valueOf(Integer.parseInt(string)), p1Var);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a1 */
    public class a1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "navi_poi_notification_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24119c.f24318t0 = jSONObject.optInt("auto_hide_time", 20);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a2 */
    public class a2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("enable_hms_navi_control");
            } else {
                C5032a.m23099b().m23115c("enable_hms_navi_control", jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a3 */
    public class a3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON vdrWifiSwitchStatusTipConfig: " + jSONObject.toString());
            }
            C5044f.m23195c().f24119c.f24265M = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1) == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a4 */
    public class a4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseMotorOperateBtnConfig() --> motorOperateBtnConfig =  " + jSONObject + ", fromOnline = " + z10);
            }
            if (z10) {
                C5044f.m23195c().f24141n = new C5044f.s0();
                C5044f.m23195c().f24141n.f24391c = true;
                C5044f.m23195c().f24141n.f24389a = SystemClock.elapsedRealtime();
                C5044f.m23195c().f24141n.f24390b = jSONObject;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$a5 */
    public class a5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            JSONArray jSONArrayOptJSONArray;
            int length;
            if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("plates")) == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            String[] strArr = new String[length];
            for (int i10 = 0; i10 < length; i10++) {
                strArr[i10] = jSONArrayOptJSONArray.getString(i10);
            }
            C5044f.m23195c().f24090B.f24170a = strArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b */
    public class b implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "truck_route_communicate,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24093E.f24162a = jSONObject.optBoolean("isShown", false);
                C5044f.m23195c().f24093E.f24163b = jSONObject.optString("button_text", "路线互助");
                C5044f.m23195c().f24093E.f24164c = jSONObject.optString("url", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b0 */
    public class b0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("count", 5);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("eta_btn");
                String strOptString = jSONObjectOptJSONObject.optString("wakeup");
                String strOptString2 = jSONObjectOptJSONObject.optString("wakeup_dark");
                String strOptString3 = jSONObjectOptJSONObject.optString("unwakeup");
                String strOptString4 = jSONObjectOptJSONObject.optString("unwakeup_dark");
                C5032a.m23099b().m23113c("xd_anim_count", iOptInt);
                C5032a.m23099b().m23114c("xd_wakeup_url", strOptString);
                C5032a.m23099b().m23114c("xd_wakeup_dark_url", strOptString2);
                C5032a.m23099b().m23114c("xd_unwakeup_url", strOptString3);
                C5032a.m23099b().m23114c("xd_unwakeup_dark_url", strOptString4);
            } else {
                C5032a.m23099b().m23111c("xd_anim_count");
                C5032a.m23099b().m23111c("xd_wakeup_url");
                C5032a.m23099b().m23111c("xd_wakeup_dark_url");
                C5032a.m23099b().m23111c("xd_unwakeup_url");
                C5032a.m23099b().m23111c("xd_unwakeup_dark_url");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject != null ? jSONObject.optJSONObject("lottie") : null;
            if (jSONObjectOptJSONObject2 != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("xd_wave_en", true);
                boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("xd_ball_en", true);
                boolean zOptBoolean3 = jSONObjectOptJSONObject2.optBoolean("xd_start_en", true);
                boolean zOptBoolean4 = jSONObjectOptJSONObject2.optBoolean("xd_enter_en", true);
                boolean zOptBoolean5 = jSONObjectOptJSONObject2.optBoolean("xd_man_bg_en", true);
                boolean zOptBoolean6 = jSONObjectOptJSONObject2.optBoolean("xd_man_en", true);
                C5032a.m23099b().m23116d("xd_wave_en", zOptBoolean);
                C5032a.m23099b().m23116d("xd_ball_en", zOptBoolean2);
                C5032a.m23099b().m23116d("xd_start_en", zOptBoolean3);
                C5032a.m23099b().m23116d("xd_enter_en", zOptBoolean4);
                C5032a.m23099b().m23116d("xd_man_bg_en", zOptBoolean5);
                C5032a.m23099b().m23116d("xd_man_en", zOptBoolean6);
            } else {
                C5032a.m23099b().m23111c("xd_wave_en");
                C5032a.m23099b().m23111c("xd_ball_en");
                C5032a.m23099b().m23111c("xd_start_en");
                C5032a.m23099b().m23111c("xd_enter_en");
                C5032a.m23099b().m23111c("xd_man_bg_en");
                C5032a.m23099b().m23111c("xd_man_en");
            }
            C5032a.m23099b().m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b1 */
    public class b1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5032a.m23099b().m23116d("carlife_focus", jSONObject.optInt("carlife_focus", 0) == 1);
            } else {
                C5032a.m23099b().m23111c("carlife_focus");
            }
            C5032a.m23099b().m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b2 */
    public class b2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt("support", 0);
            C5044f.m23195c().f24119c.f24253A = iOptInt == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b3 */
    public class b3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON showWhenLockedJson: " + jSONObject.toString() + ", Build.MANUFACTURER:" + Build.MANUFACTURER);
            }
            String string = jSONObject.getString("devices");
            C5044f.m23195c().f24119c.f24271S = string != null && string.contains(Build.MANUFACTURER);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b4 */
    public class b4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (z10) {
                if (jSONObject != null) {
                    C5032a.m23099b().m23115c("show_low_perf_voice_tips", jSONObject.optInt("start", 1) == 1);
                } else if (C5032a.m23099b().m23104a("show_low_perf_voice_tips")) {
                    C5032a.m23099b().m23106b("show_low_perf_voice_tips");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$b5 */
    public class b5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("vehicle_dispatch_openapi");
                C5032a.m23099b().m23106b("vehicle_dispatch_nav");
                C5032a.m23099b().m23106b("vehicle_dispatch_route");
            } else {
                boolean z11 = jSONObject.optInt("enable", 1) == 1;
                boolean z12 = jSONObject.optInt("sub_nav", 1) == 1;
                boolean z13 = jSONObject.optInt("sub_route", 1) == 1;
                C5032a.m23099b().m23115c("vehicle_dispatch_openapi", z11);
                C5032a.m23099b().m23115c("vehicle_dispatch_nav", z12);
                C5032a.m23099b().m23115c("vehicle_dispatch_route", z13);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c */
    public class c implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "navi_file_download_setting,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24094F.f24406a = "1.0.0";
                String strOptString = jSONObject.optString("1.0.0");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                JSONArray jSONArray = new JSONArray(strOptString);
                if (jSONArray.length() > 0) {
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        C5044f.m23195c().f24094F.f24407b.add(String.valueOf(jSONArray.opt(i10)));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c0 */
    public class c0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "new_navi_config: " + jSONObject + ", fromOnline:" + z10);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.p0 p0Var = C5044f.m23195c().f24149r;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("new_navi_setting_config");
            if (jSONObjectOptJSONObject != null) {
                p0Var.f24367a = jSONObjectOptJSONObject.optBoolean("support_default_arc_condition", true);
                C5032a.m23099b().m23115c("NAVI_SUPPORT_DEFAULT_ARC_CONDITION", p0Var.f24367a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c1 */
    public class c1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject.has("icon")) {
                C5044f.m23195c().f24119c.f24317t = jSONObject.getString("icon");
            }
            if (jSONObject.has(TextBundle.TEXT_ENTRY)) {
                C5044f.m23195c().f24119c.f24319u = jSONObject.getString(TextBundle.TEXT_ENTRY);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c2 */
    public class c2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt("show", 0);
            C5044f.m23195c().f24119c.f24254B = iOptInt == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c3 */
    public class c3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON isRecycleBitmapJson: " + jSONObject.toString());
            }
            C4823k.f22765a = jSONObject.getInt("isRecycleBitmap") == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c4 */
    public class c4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                if (C5032a.m23099b().m23104a("fps_switch")) {
                    C5032a.m23099b().m23106b("fps_switch");
                }
                if (C5032a.m23099b().m23104a("fps")) {
                    C5032a.m23099b().m23106b("fps");
                }
                if (C5032a.m23099b().m23104a("disable_animation")) {
                    C5032a.m23099b().m23106b("disable_animation");
                    return;
                }
                return;
            }
            int iOptInt = jSONObject.optInt("fps_switch", 0);
            int iOptInt2 = jSONObject.optInt("fps", 0);
            int iOptInt3 = jSONObject.optInt("disable_animation", 0);
            C5032a.m23099b().m23116d("fps_switch", iOptInt == 1);
            C5032a.m23099b().m23116d("disable_animation", iOptInt3 == 1);
            C5032a.m23099b().m23113c("fps", iOptInt2);
            C5032a.m23099b().m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$c5 */
    public class c5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                SparseArray<String> sparseArray = C5044f.m23195c().f24096H.f24439g;
                sparseArray.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        sparseArray.put(Integer.parseInt(next), strOptString);
                    }
                }
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(C5043e.f24085a, "hd_lane_resource: " + sparseArray);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d */
    public class d implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5032a.m23099b().m23109b("heat_monitor_data", jSONObject.toString());
            } else {
                C5032a.m23099b().m23106b("heat_monitor_data");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d0 */
    public class d0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("open_bei_dou_tag");
                C5032a.m23099b().m23106b("open_bei_dou_vdr_h");
                C5032a.m23099b().m23106b("open_bei_dou_vdr_s");
                C5032a.m23099b().m23106b("open_bei_dou_indoor");
                return;
            }
            C5032a c5032aM23099b = C5032a.m23099b();
            c5032aM23099b.m23116d("open_bei_dou_tag", jSONObject.optBoolean("show", true));
            String strOptString = jSONObject.optString("dev_tx", null);
            if (TextUtils.isEmpty(strOptString)) {
                c5032aM23099b.m23111c("bei_dou_dev_tx");
            } else {
                c5032aM23099b.m23114c("bei_dou_dev_tx", strOptString);
            }
            c5032aM23099b.m23114c("bei_dou_hd_icon", jSONObject.optString("hd_icon", ""));
            c5032aM23099b.m23114c("bei_dou_hd_tx", jSONObject.optString("hd_tx", ""));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vdrshow");
            c5032aM23099b.m23116d("open_bei_dou_vdr_h", jSONObjectOptJSONObject.optBoolean("show_high", false));
            c5032aM23099b.m23116d("open_bei_dou_vdr_s", jSONObjectOptJSONObject.optBoolean("show_start", false));
            String strOptString2 = jSONObjectOptJSONObject.optString("dev_tx", "");
            String strOptString3 = jSONObjectOptJSONObject.optString("dev_icon", "");
            if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                c5032aM23099b.m23106b("bei_dou_vdr_dev_tx");
                c5032aM23099b.m23106b("bei_dou_vdr_dev_icon");
            } else {
                c5032aM23099b.m23114c("bei_dou_vdr_dev_tx", strOptString2);
                c5032aM23099b.m23114c("bei_dou_vdr_dev_icon", strOptString3);
            }
            String strOptString4 = jSONObjectOptJSONObject.optString("rn_tx", "");
            c5032aM23099b.m23114c("open_bei_vdr_rn_text", strOptString4);
            if (TextUtils.isEmpty(strOptString4)) {
                c5032aM23099b.m23106b("open_bei_vdr_rn_icon");
            } else {
                c5032aM23099b.m23114c("open_bei_vdr_rn_icon", jSONObjectOptJSONObject.optString("rn_icon", ""));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("indoorshow");
            c5032aM23099b.m23116d("open_bei_dou_indoor", jSONObjectOptJSONObject2.optBoolean("show", false));
            String strOptString5 = jSONObjectOptJSONObject2.optString("dev_tx", null);
            String strOptString6 = jSONObjectOptJSONObject2.optString("dev_icon", null);
            if (TextUtils.isEmpty(strOptString5) || TextUtils.isEmpty(strOptString6)) {
                c5032aM23099b.m23111c("bei_dou_indoor_dev_tx");
                c5032aM23099b.m23111c("bei_dou_indoor_dev_icon");
            } else {
                c5032aM23099b.m23114c("bei_dou_indoor_dev_tx", strOptString5);
                c5032aM23099b.m23114c("bei_dou_indoor_dev_icon", strOptString6);
            }
            String strOptString7 = jSONObjectOptJSONObject2.optString("rn_tx", "");
            c5032aM23099b.m23114c("open_bei_indoor_rn_text", strOptString7);
            if (TextUtils.isEmpty(strOptString7)) {
                c5032aM23099b.m23111c("open_bei_indoor_rn_icon");
            } else {
                c5032aM23099b.m23114c("open_bei_indoor_rn_icon", jSONObjectOptJSONObject2.optString("rn_icon", ""));
            }
            String strOptString8 = jSONObjectOptJSONObject2.optString("enter_voice", null);
            if (TextUtils.isEmpty(strOptString8)) {
                c5032aM23099b.m23111c("open_bei_indoor_voice");
            } else {
                c5032aM23099b.m23114c("open_bei_indoor_voice", strOptString8);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("depth_guide");
            if (jSONObjectOptJSONObject3 != null) {
                c5032aM23099b.m23116d("open_bei_dou_guide", jSONObjectOptJSONObject3.optBoolean("show", true));
                c5032aM23099b.m23113c("bei_dou_guide_count", jSONObjectOptJSONObject3.optInt("count", 2));
                c5032aM23099b.m23114c("bei_dou_guide_icon", jSONObjectOptJSONObject3.optString("icon", ""));
                c5032aM23099b.m23114c("bei_dou_guide_tx", jSONObjectOptJSONObject3.optString("tx", ""));
            }
            c5032aM23099b.m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d1 */
    public class d1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "hdlane_maps_status_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24119c.f24320u0 = jSONObject.optInt("mapsStatus", -1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d2 */
    public class d2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt("off", 0);
            C5044f.m23195c().f24119c.f24255C = iOptInt == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d3 */
    public class d3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String str = C5044f.m23195c().f24119c.f24299k;
            if (TextUtils.isEmpty(str) || str.length() <= 1) {
                C5044f.m23195c().f24119c.f24299k = "{\"engine_multiStyle\":" + string + "}";
                return;
            }
            String strSubstring = str.substring(0, str.length() - 1);
            C5044f.m23195c().f24119c.f24299k = strSubstring + ",\"engine_multiStyle\":" + string + "}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d4 */
    public class d4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5044f.m23195c().f24119c.f24286d0 = null;
            } else {
                C5044f.m23195c().f24119c.f24286d0 = jSONObject.toString();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$d5 */
    public class d5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "no_space_text_view_config,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24157z.f24370a = jSONObject.optBoolean("enable", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e */
    public class e implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5032a.m23099b().m23109b("heat_monitor_heat_level_data", jSONObject.toString());
            } else {
                C5032a.m23099b().m23106b("heat_monitor_heat_level_data");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e0 */
    public class e0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24096H.f24438f = jSONObject.optInt("show_times", 3);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e1 */
    public class e1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "route_plan_config = " + jSONObject);
            }
            boolean z11 = true;
            C5044f.m23195c().f24134j0.m23200a(true);
            C5044f.b1 b1Var = C5044f.m23195c().f24134j0;
            if (jSONObject != null && jSONObject.optInt("is_not_fail_when_calc_id_not_match", 1) != 1) {
                z11 = false;
            }
            b1Var.m23202b(z11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e2 */
    public class e2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5044f.m23195c().f24119c.f24256D = true;
                C5044f.m23195c().f24119c.f24257E = 0.8d;
                C5044f.m23195c().f24119c.f24258F = 3000;
            } else {
                int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_CLOSE, 0);
                C5044f.m23195c().f24119c.f24256D = iOptInt != 1;
                C5044f.m23195c().f24119c.f24257E = jSONObject.optDouble("percent", 0.8d);
                C5044f.m23195c().f24119c.f24258F = jSONObject.optInt("ss_interval", 3000);
                C5044f.m23195c().f24119c.f24259G = jSONObject.optInt("min_total_count", 6);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e3 */
    public class e3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON isRecycleBitmapJson: " + jSONObject.toString());
            }
            C5044f.m.f24331a = jSONObject.getString("name");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e4 */
    public class e4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "mossConfig : " + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m.f24335e = jSONObject.optBoolean("isShowH5EndPage", C5044f.m.f24335e);
                C5044f.m.f24336f = jSONObject.optString("h5PageUrl", C5044f.m.f24336f);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("commuteReportBtnConfig");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("imgUrl");
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable");
                    String strOptString2 = jSONObjectOptJSONObject.optString("h5Url");
                    C5044f.m.f24332b = strOptString;
                    C5044f.m.f24333c = strOptString2;
                    C5044f.m.f24334d = zOptBoolean;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$e5 */
    public class e5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("perf_sm");
            } else {
                C5032a.m23099b().m23115c("perf_sm", jSONObject.optBoolean("enable", true));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f */
    public class f implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "energyNaviCarBrandingConfig,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24095G.f24340a = jSONObject.optString("route_h5_icon", "");
                C5044f.m23195c().f24095G.f24342c = jSONObject.optString("route_h5_title", "");
                C5044f.m23195c().f24095G.f24341b = jSONObject.optString("route_h5_url", "");
                C5044f.m23195c().f24095G.f24343d = jSONObject.optString("route_title", "");
                C5044f.m23195c().f24095G.f24344e = jSONObject.optString("navi_title", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f0 */
    public class f0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "dynamic_panel: " + jSONObject + ", fromOnline:" + z10);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.g1 g1Var = C5044f.m23195c().f24109U;
            g1Var.f24215a = jSONObject.optInt("etaTime");
            g1Var.f24216b = jSONObject.optInt("loopTime");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f1 */
    public class f1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            HashSet hashSet;
            int length;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "my_location_node_error = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("comefrom");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                hashSet = null;
            } else {
                hashSet = new HashSet();
                for (int i10 = 0; i10 < length; i10++) {
                    hashSet.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i10, -1)));
                }
            }
            C5044f.m23195c().f24136k0.m23204a(hashSet);
            C5044f.m23195c().f24136k0.m23205a(jSONObject.optInt("disable", 0) != 0);
            C5044f.m23195c().f24136k0.m23209b(jSONObject.optInt("timeout", 5));
            C5044f.m23195c().f24136k0.m23210c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f2 */
    public class f2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            try {
                int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("day");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(NavigationLuaField.NAVI_LUA_NPC_LAUNCH_NIGHT);
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() != 3 || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() != 3) {
                    C5044f.m23195c().f24121d = new C5044f.e(iOptInt, null, null);
                } else {
                    C5044f.m23195c().f24121d = new C5044f.e(iOptInt, jSONArrayOptJSONArray, jSONArrayOptJSONArray2);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f3 */
    public class f3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON oppo_dest_park: " + jSONObject.toString());
            }
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
            C5044f.m23195c().f24119c.f24272T = iOptInt == 1;
            C5032a.m23099b().m23115c("oppo_dest_park_open", iOptInt == 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f4 */
    public class f4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "intelli_drive cloud config data  =  " + jSONObject);
            }
            List<InterfaceC5049k> listM23123a = C5044f.m23195c().f24152u.m23123a();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5044f.m23195c().f24152u.f24054a = jSONObject;
            C5044f.m23195c().f24152u.f24055b = jElapsedRealtime;
            C5044f.m23195c().f24152u.f24056c = z10;
            Iterator<InterfaceC5049k> it = listM23123a.iterator();
            while (it.hasNext()) {
                it.next().m23271a(jSONObject, jElapsedRealtime, z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$f5 */
    public class f5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "energyNaviEndConfig,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24091C.f24337a = jSONObject.optBoolean("isShowH5EndPage", false);
                C5044f.m23195c().f24091C.f24338b = jSONObject.optString("h5PageUrl", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g */
    public class g implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "hd_navi_config: " + jSONObject);
            }
            C5044f.m23195c().f24096H.f24433a = jSONObject.optInt("user_close_times", 2);
            C5044f.m23195c().f24096H.f24435c = jSONObject.optBoolean("is_close_hd", false);
            C5044f.m23195c().f24096H.f24436d = jSONObject.optBoolean("hd_hot_alert", false);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("default_is_open");
            if (jSONObjectOptJSONObject != null) {
                C5044f.m23195c().f24096H.f24434b = jSONObjectOptJSONObject.optBoolean("is_open", true);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("is_need_hd_animation");
            if (jSONObjectOptJSONObject2 != null) {
                C5044f.m23195c().f24096H.f24437e = jSONObjectOptJSONObject2.optBoolean("is_need_animation", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g0 */
    public class g0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24279a = jSONObject.optString("combine_id", null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g1 */
    public class g1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "rg_widget_zoom_factor_config = " + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24146p0.m23148a(jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g2 */
    public class g2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int i10 = jSONObject.getInt(NavigationLuaField.NAVI_LUA_NPC_OPEN);
            C5044f.m23195c().f24119c.f24270R = i10 != 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g3 */
    public class g3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
            int iOptInt2 = jSONObject.optInt("local_show", 1);
            int iOptInt3 = jSONObject.optInt("tts_log_upload", 1);
            int iOptInt4 = jSONObject.optInt("children_mode", 1);
            int iOptInt5 = jSONObject.optInt("support_image_edit", 1);
            int iOptInt6 = jSONObject.optInt("support_rerecord", 1);
            int iOptInt7 = jSONObject.optInt("personalize_open", 1);
            int iOptInt8 = jSONObject.optInt("to_personalize_tag", 1);
            int iOptInt9 = jSONObject.optInt("is_persist_page", 1);
            int iOptInt10 = jSONObject.optInt("refresh_data_async", 1);
            String strOptString = jSONObject.optString("voice_share_text", "");
            C5044f.m23195c().m23196a().f24200d = iOptInt5 == 1;
            C5044f.m23195c().m23196a().f24201e = iOptInt6 == 1;
            C5044f.m23195c().m23196a().f24203g = iOptInt7 == 1;
            C5044f.m23195c().m23196a().f24204h = iOptInt8 == 1;
            C5032a.m23099b().m23115c("lyrebird_open", iOptInt == 1);
            C5032a.m23099b().m23115c("lyrebird_local_show", iOptInt2 == 1);
            C5032a.m23099b().m23115c("lyrebird_log_upload", iOptInt3 == 1);
            C5032a.m23099b().m23115c("lyrebird_children_mode", iOptInt4 == 1);
            C5032a.m23099b().m23115c("lyrebird_personazlie_open", iOptInt7 == 1);
            C5032a.m23099b().m23115c("lyrebird_to_spec_tag_open", iOptInt8 == 1);
            C5032a.m23099b().m23115c("voice_page_persist", iOptInt9 == 1);
            C5032a.m23099b().m23109b("lyrebird_share_text", strOptString);
            C5032a.m23099b().m23115c("refresh_data_async", iOptInt10 == 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g4 */
    public class g4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "trajectoryRestore cloud config data  =  " + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24290f0 = jSONObject.optInt("hideButton", 0) == 1;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$g5 */
    public class g5 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            boolean z11 = jSONObject.getInt("value") == 1;
            C5044f.m23195c().f24119c.f24295i = z11;
            if (z11 != C7326b.m38528d().m38536c()) {
                C7326b.m38528d().m38533a(C5044f.m23195c().f24119c.f24295i);
                C7326b.m38528d().m38535b();
                C4666b.m20977O();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$h */
    public class h implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23115c("ugc_chat_enable", true);
                C5032a.m23099b().m23115c("ugc_free_input", true);
                C5032a.m23099b().m23115c("ugc_chat_audio_enable", true);
                return;
            }
            C5044f.q1 q1Var = C5044f.m23195c().f24097I;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("q_input");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    String string = jSONObject2.getString("type");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject2.getJSONArray(TextBundle.TEXT_ENTRY);
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        arrayList.add(jSONArray.getString(i11));
                    }
                    linkedHashMap.put(string, arrayList);
                }
            }
            if (linkedHashMap.size() != 0) {
                q1Var.f24372b = linkedHashMap;
            }
            C5032a.m23099b().m23115c("ugc_chat_enable", jSONObject.optBoolean("enable", true));
            C5032a.m23099b().m23115c("ugc_free_input", jSONObject.optBoolean("free_input", true));
            C5032a.m23099b().m23115c("ugc_chat_audio_enable", jSONObject.optBoolean("audio_enable", true));
            q1Var.f24371a = jSONObject.optString("notify_text", "请遵守\"路况信息分享规范\"，共同维护和谐、健康的网络环境");
            q1Var.f24374d = jSONObject.optInt("barrage_interval", 60);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("rule");
            if (jSONArrayOptJSONArray2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i12);
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("section");
                    linkedHashMap2.put(new Pair(Integer.valueOf(jSONArray2.getInt(0)), Integer.valueOf(jSONArray2.getInt(1))), Integer.valueOf(jSONObject3.optInt("factor", 1)));
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("emoticons");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                    try {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i13);
                        C5044f.s sVar = new C5044f.s();
                        jSONObject4.getString("id");
                        jSONObject4.getString(TextBundle.TEXT_ENTRY);
                        jSONObject4.getString("icon");
                        q1Var.f24375e.add(sVar);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$h0 */
    public class h0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "ugcFixBannerConfig: " + jSONObject);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("before_navi");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("in_navi");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("end_navi");
            if (jSONObjectOptJSONObject != null) {
                C5044f.m23195c().f24110V.f24383a = jSONObjectOptJSONObject.optBoolean("show");
                C5044f.m23195c().f24110V.f24386d = jSONObjectOptJSONObject.optBoolean("clickable");
            }
            if (jSONObjectOptJSONObject2 != null) {
                C5044f.m23195c().f24110V.f24384b = jSONObjectOptJSONObject2.optBoolean("show");
                C5044f.m23195c().f24110V.f24387e = jSONObjectOptJSONObject2.optBoolean("clickable");
            }
            if (jSONObjectOptJSONObject3 != null) {
                C5044f.m23195c().f24110V.f24385c = jSONObjectOptJSONObject3.optBoolean("show");
                C5044f.m23195c().f24110V.f24388f = jSONObjectOptJSONObject3.optBoolean("clickable");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$h1 */
    public class h1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "roadname_support_roll = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                JSONObject jSONObject2 = jSONObject.getJSONObject(string);
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("texts");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i10));
                    }
                }
                C5044f.y yVar = new C5044f.y();
                yVar.f24430a = arrayList;
                yVar.f24431b = jSONObject2.optInt(C11807bt.f67070ba, 5);
                C5044f.m23195c().f24138l0.put(Integer.valueOf(Integer.parseInt(string)), yVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$h2 */
    public class h2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("navi_use_local_hd_service");
                return;
            }
            C5032a.m23099b().m23115c("navi_use_local_hd_service", jSONObject.optInt("IsHdServiceOpen", 0) == 1);
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String str = C5044f.m23195c().f24119c.f24299k;
            if (TextUtils.isEmpty(str) || str.length() <= 1) {
                C5044f.m23195c().f24119c.f24299k = "{\"geoyawconfig\":" + string + "}";
                return;
            }
            String strSubstring = str.substring(0, str.length() - 1);
            C5044f.m23195c().f24119c.f24299k = strSubstring + ",\"geoyawconfig\":" + string + "}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$h3 */
    public class h3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().m23196a().f24199c = jSONObject.optDouble("noise_threshold", -50.0d);
            C5044f.f0.a aVar = new C5044f.f0.a();
            int i10 = 0;
            jSONObject.optInt("h_wer_distance", 0);
            String str = "h_speech_speed_min";
            jSONObject.optDouble("h_speech_speed_min", 150.0d);
            jSONObject.optDouble("h_speech_speed_max", 250.0d);
            jSONObject.optDouble("h_speech_snr", 35.0d);
            jSONObject.optDouble("h_speech_level_min", -24.0d);
            jSONObject.optDouble("h_speech_level_max", -3.0d);
            C5044f.m23195c().m23196a().f24197a = aVar;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sub_version");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                C5044f.f0.a aVar2 = new C5044f.f0.a();
                jSONObject2.optInt("h_wer_distance", i10);
                jSONObject2.optDouble(str, 150.0d);
                jSONObject2.optDouble("h_speech_speed_max", 250.0d);
                jSONObject2.optDouble("h_speech_snr", 35.0d);
                jSONObject2.optDouble("h_speech_level_min", -24.0d);
                jSONObject2.optDouble("h_speech_level_max", -3.0d);
                C5044f.m23195c().m23196a().m23226a(next, aVar2);
                str = str;
                i10 = 0;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$h4 */
    public class h4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 0);
                C5044f.m23195c().f24119c.f24292g0 = iOptInt == 1;
            } else {
                C5044f.m23195c().f24119c.f24292g0 = false;
            }
            if (jSONObject == null || !jSONObject.has("close_6001")) {
                C5032a.m23099b().m23106b("gps_close_6001_stat");
            } else {
                C5032a.m23099b().m23115c("gps_close_6001_stat", jSONObject.optInt("close_6001", 0) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$i */
    public class i implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23115c("common_chat_enable", true);
                C5032a.m23099b().m23115c("common_free_input", true);
                C5032a.m23099b().m23115c("common_chat_audio_enable", true);
                return;
            }
            C5044f.k kVar = C5044f.m23195c().f24098J;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("q_input");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    String string = jSONObject2.getString("type");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject2.getJSONArray(TextBundle.TEXT_ENTRY);
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        arrayList.add(jSONArray.getString(i11));
                    }
                    linkedHashMap.put(string, arrayList);
                }
            }
            if (linkedHashMap.size() != 0) {
                kVar.f24242b = linkedHashMap;
            }
            C5032a.m23099b().m23115c("common_chat_enable", jSONObject.optBoolean("enable", true));
            C5032a.m23099b().m23115c("common_free_input", jSONObject.optBoolean("free_input", true));
            C5032a.m23099b().m23115c("common_chat_audio_enable", jSONObject.optBoolean("audio_enable", true));
            kVar.f24241a = jSONObject.optString("notify_text", "请遵守\"信息分享规范\"，共同维护和谐、健康的网络环境");
            kVar.f24244d = jSONObject.optInt("barrage_interval", 60);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("rule");
            if (jSONArrayOptJSONArray2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i12);
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("section");
                    linkedHashMap2.put(new Pair(Integer.valueOf(jSONArray2.getInt(0)), Integer.valueOf(jSONArray2.getInt(1))), Integer.valueOf(jSONObject3.optInt("factor", 1)));
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("emoticons");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                    try {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i13);
                        C5044f.s sVar = new C5044f.s();
                        jSONObject4.getString("id");
                        jSONObject4.getString(TextBundle.TEXT_ENTRY);
                        jSONObject4.getString("icon");
                        kVar.f24245e.add(sVar);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$i0 */
    public class i0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            JSONObject jSONObject2;
            if (jSONObject == null) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "carlife_cloud_config: " + jSONObject);
            }
            C5044f.g gVar = C5044f.m23195c().f24111W;
            Map<String, String> map = gVar.f24209a;
            if (jSONObject.has("pcm") && (jSONObject2 = jSONObject.getJSONObject("pcm")) != null) {
                String strOptString = jSONObject2.optString("navivoice_dadada");
                String strOptString2 = jSONObject2.optString("navivoice_dangdang");
                String strOptString3 = jSONObject2.optString("navivoice_dididi");
                String strOptString4 = jSONObject2.optString("navivoice_digu");
                String strOptString5 = jSONObject2.optString("navivoice_ding");
                String strOptString6 = jSONObject2.optString("navivoice_dududu");
                String strOptString7 = jSONObject2.optString("navivoice_yuyuyu");
                String strOptString8 = jSONObject2.optString("navivoice_aoaoao");
                map.put("dadada", strOptString);
                map.put("dangdang", strOptString2);
                map.put("dididi", strOptString3);
                map.put("digu", strOptString4);
                map.put("ding", strOptString5);
                map.put("dududu", strOptString6);
                map.put("yuyuyu", strOptString7);
                map.put("aoaoao", strOptString8);
            }
            if (jSONObject.has("enable")) {
                boolean z11 = jSONObject.optInt("enable") == 1;
                gVar.f24210b = z11;
                C4627a.m20760i().m20764a(z11);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$i1 */
    public class i1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "traffic_light_cruise_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24140m0.f24339a = jSONObject.optString("dest_search_box", "目的地");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$i2 */
    public class i2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24123e = new C5044f.t1();
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
            C5044f.m23195c().f24123e.f24397a = iOptInt == 1;
            int iOptInt2 = jSONObject.optInt("openSimpleModel", 1);
            C5044f.m23195c().f24123e.f24398b = iOptInt2 == 1;
            int iOptInt3 = jSONObject.optInt("useGPSAdjust", 0);
            C5044f.m23195c().f24123e.f24399c = iOptInt3 == 1;
            C5044f.m23195c().f24123e.f24400d = jSONObject.optInt("maxModelCnt", 5);
            C5044f.m23195c().f24123e.f24401e = (float) jSONObject.optDouble("maxInferPoseDiff", 30.0d);
            C5044f.m23195c().f24123e.f24402f = (float) jSONObject.optDouble("maxValidatePoseDiff", 15.0d);
            C5044f.m23195c().f24123e.f24403g = (float) jSONObject.optDouble("complex_min_stop_value", 0.001500000013038516d);
            C5044f.m23195c().f24123e.f24404h = (float) jSONObject.optDouble("simple_min_stop_value", 0.001500000013038516d);
            String strOptString = jSONObject.optString("blacklist", null);
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            C5044f.m23195c().f24123e.f24405i = strOptString.split(SystemInfoUtil.COMMA);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$i3 */
    public class i3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
            C5044f.m23195c().m23196a().f24202f = iOptInt == 1;
            C5044f.m23195c().m23196a().f24205i = jSONObject.optString("close_msg", "今日录制名额已满，明日10点将开启录制通道，先到先得");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$i4 */
    public class i4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "car_home_page_white_banner cloud config data  =  " + jSONObject);
            }
            List<InterfaceC5049k> listM23123a = C5044f.m23195c().f24153v.m23123a();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5044f.m23195c().f24153v.f24054a = jSONObject;
            C5044f.m23195c().f24153v.f24055b = jElapsedRealtime;
            C5044f.m23195c().f24153v.f24056c = z10;
            Iterator<InterfaceC5049k> it = listM23123a.iterator();
            while (it.hasNext()) {
                it.next().m23271a(jSONObject, jElapsedRealtime, z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$j */
    public class j implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "dest_rec_config,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.q qVar = C5044f.m23195c().f24099K;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("poi_icons");
                Iterator<String> itKeys = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.keys();
                while (jSONObjectOptJSONObject != null && itKeys != null && itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObjectOptJSONObject.optString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                        qVar.f24369a.put(next, strOptString);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$j0 */
    public class j0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            JSONObject jSONObject2;
            if (jSONObject == null) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "tesla_navi_cloud_config: " + jSONObject);
            }
            C5044f.j1 j1Var = C5044f.m23195c().f24113Y;
            Map<String, C5044f.a0> map = j1Var.f24238a;
            Map<String, C5044f.i1> map2 = j1Var.f24239b;
            if (jSONObject.has("image_labels") && (jSONObject2 = jSONObject.getJSONObject("image_labels")) != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                    map.put(next, new C5044f.a0(jSONObjectOptJSONObject.optString("url"), jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0)));
                }
            }
            if (jSONObject.has("tag_labels")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("tag_labels");
                Iterator<String> itKeys2 = jSONObject3.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(next2);
                    if (jSONObjectOptJSONObject2 != null) {
                        map2.put(next2, new C5044f.i1(jSONObjectOptJSONObject2.optString(TextBundle.TEXT_ENTRY)));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$j1 */
    public class j1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "pending_sync_trajectory_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24126f0.f24408a = jSONObject.optInt("clearIntervalHour", 360);
            C5044f.m23195c().f24126f0.f24409b = jSONObject.optInt("maxSaveCountLimit", 20);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$j2 */
    public class j2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
            C5044f.m23195c().f24119c.f24260H = iOptInt == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$j3 */
    public class j3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON is3DCarIconEnable: " + jSONObject.toString());
            }
            C5044f.m23195c().f24150s.f24252d = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1) == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$j4 */
    public class j4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24294h0 = jSONObject.optString("url", null);
            } else {
                C5044f.m23195c().f24119c.f24294h0 = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$k0 */
    public class k0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "ugc freq: " + jSONObject);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("inquiry");
            if (jSONObjectOptJSONObject != null) {
                C5044f.m23195c().f24112X.f24392a = jSONObjectOptJSONObject.optInt("time_interval");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("verify_event");
            if (jSONObjectOptJSONObject2 != null) {
                C5044f.m23195c().f24112X.f24393b = jSONObjectOptJSONObject2.optInt("time_interval");
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("inquiry_hour");
            if (jSONObjectOptJSONObject3 != null) {
                C5044f.m23195c().f24112X.f24394c = C5043e.m23191b(jSONObjectOptJSONObject3);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$k1 */
    public class k1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "charge_station_config = " + jSONObject);
            }
            if (jSONObject != null && (iOptInt = jSONObject.optInt("end_charge_remain_time_limit", 15)) >= 0) {
                C5044f.m23195c().f24119c.f24322v0 = iOptInt;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$k2 */
    public class k2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24261I = jSONObject.optString("display_cutout_devices", "");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$k3 */
    public class k3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("use_nav_sensor_on");
                C5032a.m23099b().m23106b("use_map_gps_state");
                C5032a.m23099b().m23106b("set_rgc_cen_freq");
                C5032a.m23099b().m23106b("preload_nav_view");
                C5032a.m23099b().m23106b("need_app_init_ok");
                C5032a.m23099b().m23106b("is_hide_normal_lane_show_enlarge");
                return;
            }
            int iOptInt = jSONObject.optInt("fullstate_call_onconfig_change", 0);
            C5044f.w wVar = C5044f.m23195c().f24145p;
            wVar.f24414a = iOptInt == 1;
            wVar.f24417d = jSONObject.optInt("fix_wifi_state_chang_freq", 1) == 1;
            wVar.f24416c = jSONObject.optInt("enlarge_surface_view_on_top", 1) == 1;
            wVar.f24418e = jSONObject.optInt("enlarge_use_context_factory", 1) == 1;
            wVar.f24415b = jSONObject.optInt("use_nav_sensor", 1) == 1;
            C5032a.m23099b().m23116d("use_nav_sensor_on", wVar.f24415b);
            C5032a.m23099b().m23116d("use_map_gps_state", jSONObject.optInt("use_map_gps_state", 0) == 1);
            C5032a.m23099b().m23116d("set_rgc_cen_freq", jSONObject.optInt("set_rgc_cen_freq", 1) == 1);
            int iOptInt2 = jSONObject.optInt("preload_nav_view", -1);
            if (iOptInt2 == -1) {
                C5032a.m23099b().m23106b("preload_nav_view");
            } else {
                C5032a.m23099b().m23116d("preload_nav_view", iOptInt2 == 1);
            }
            int iOptInt3 = jSONObject.optInt("need_app_init_ok", -1);
            if (iOptInt3 == -1) {
                C5032a.m23099b().m23106b("need_app_init_ok");
            } else {
                C5032a.m23099b().m23116d("need_app_init_ok", iOptInt3 == 1);
            }
            C5032a.m23099b().m23116d("isInterceptMapFlashRoutePlane", jSONObject.optInt("isInterceptMapFlashRoutePlane", 1) == 1);
            int iOptInt4 = jSONObject.optInt("setting_opt_perf", -1);
            if (iOptInt4 == -1) {
                C5032a.m23099b().m23106b("setting_opt_perf");
            } else {
                C5032a.m23099b().m23116d("setting_opt_perf", iOptInt4 == 1);
            }
            C5032a.m23099b().m23116d("is_hide_normal_lane_show_enlarge", jSONObject.optBoolean("is_hide_normal_lane_show_enlarge", true));
            C5032a.m23099b().m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$k4 */
    public class k4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            boolean z11 = jSONObject.getInt("core_log_record") == 1;
            C5044f.m23195c().f24119c.f24293h = z11;
            SDKDebugFileUtil.getInstance().setCoreLogRecordEnable(z11);
            C4653b.m20865k().m20872a(z11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$l */
    public class l implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "ar_navi_resource: " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.a aVar = C5044f.m23195c().f24102N;
            String[] strArr = {"detector", "detector_night", "lanesegment", "lanesegment_night", C11869f.f67379F, "traffic_night", "engine_resource"};
            for (int i10 = 0; i10 < 7; i10++) {
                String str = strArr[i10];
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    C5044f.b bVar = new C5044f.b();
                    bVar.f24167c = jSONObjectOptJSONObject.optString("md5", null);
                    bVar.f24166b = jSONObjectOptJSONObject.optString("url", null);
                    jSONObjectOptJSONObject.optInt("ver", 1);
                    bVar.f24165a = str;
                    jSONObjectOptJSONObject.optBoolean("force", false);
                    if (bVar.m23199a()) {
                        aVar.f24158a.put(bVar.f24165a, bVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$l0 */
    public class l0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "carlogo_offset_range_percent_config: " + jSONObject + ", fromOnline:" + z10);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.h hVar = C5044f.m23195c().f24114Z;
            hVar.f24217a = jSONObject.optDouble("port_left_offset", 0.2d);
            hVar.f24218b = jSONObject.optDouble("port_right_offset", 0.2d);
            hVar.f24219c = jSONObject.optDouble("land_left_offset", 0.2d);
            hVar.f24220d = jSONObject.optDouble("land_right_offset", 0.2d);
            hVar.m23233a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$l1 */
    public class l1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C4644c.f22156c.m20819a().m20818a(jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$l2 */
    public class l2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("min_gnss_ver");
                return;
            }
            C5044f.m23195c().f24119c.f24262J = jSONObject.optInt("three_second_control_switch", 0) == 1;
            C5044f.m23195c().f24119c.f24263K = jSONObject.optInt("locsdk_type_control_switch", 0) == 1;
            int iOptInt = jSONObject.optInt("min_gnss_ver", 0);
            if (iOptInt > 0) {
                C5032a.m23099b().m23108b("min_gnss_ver", iOptInt);
            } else {
                C5032a.m23099b().m23106b("min_gnss_ver");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$l3 */
    public class l3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "surface_texture_view_config: " + jSONObject + ", fromOnline:" + z10);
            }
            if (jSONObject == null) {
                return;
            }
            int iOptInt = jSONObject.optInt("minimap_use_gltextureview", 0);
            int iOptInt2 = jSONObject.optInt("enlarge_use_gltextureview", 0);
            C5044f.i0 i0Var = C5044f.m23195c().f24147q;
            i0Var.f24227c = iOptInt2 == 1;
            i0Var.f24225a = iOptInt == 1;
            i0Var.f24226b = jSONObject.optString("mini_map_use_texture_sdk_range", "29");
            i0Var.f24228d = jSONObject.optString("enlarge_use_texture_sdk_range", "29");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$l4 */
    public class l4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5032a.m23099b().m23115c("bn_is_finish_haoqiye_2020", jSONObject.optInt("isFinishHaoQiYe2020", 0) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$m */
    public class m implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "navi_quest_info,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24100L.f24429b = jSONObject.optString("audit_type", "0");
                C5044f.m23195c().f24100L.f24428a = jSONObject.optString("banner");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$m0 */
    public class m0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "route_plan_node_type_switch = " + jSONObject);
            }
            boolean z11 = true;
            C5044f.m23195c().f24116a0.m23223a(true);
            C5044f.e1 e1Var = C5044f.m23195c().f24116a0;
            if (jSONObject != null && jSONObject.optInt("is_update_type", 1) != 1) {
                z11 = false;
            }
            e1Var.m23225b(z11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$m1 */
    public class m1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "setting_page_shortcut_corner_icon = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5032a.m23099b().m23109b("shortcut_corner_icon", jSONObject.toString());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$m2 */
    public class m2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24264L = jSONObject.optInt("switch", 1) == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$m3 */
    public class m3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parse3DCarLogoDataJSON 3d_car_logo_config: " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            String strOptString = jSONObject.optString("bubble_show_text", "点击车标即可切换3D车标");
            C5044f.m23195c().f24150s.f24250b = jSONObject.optInt("bubble_text_show_times", 3);
            C5044f.m23195c().f24150s.f24251c = jSONObject.optInt("bubble_text_show_interval", 24);
            if (!TextUtils.isEmpty(strOptString) && strOptString.length() > 20) {
                strOptString = strOptString.substring(0, 20);
            }
            C5044f.m23195c().f24150s.f24249a = strOptString;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$m4 */
    public class m4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24296i0 = jSONObject.optInt("closeFunction", 0) == 1;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$n */
    public class n implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "navi_quest_info,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24101M.f24363a = jSONObject.optInt("charge_station_limit", 2);
                C5044f.m23195c().f24101M.f24364b = jSONObject.optInt("charge_map_jump_type", 0);
                C5044f.m23195c().f24101M.f24365c = jSONObject.optString("charge_map_jump_url");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$n0 */
    public class n0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "d3_guide_panel_config = " + jSONObject);
            }
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("is_close_3d_guide_panel");
            } else {
                C5032a.m23099b().m23115c("is_close_3d_guide_panel", jSONObject.optBoolean("is_close_3d_guide", false));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$n1 */
    public class n1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24315s = jSONObject.optString("entts_taskid");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$n2 */
    public class n2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            boolean z11 = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1) != 0;
            InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
            if (interfaceC4712pM21163m != null) {
                interfaceC4712pM21163m.mo21191c(z11);
            } else if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "isetting null");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$n3 */
    public class n3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24273U = jSONObject.optString("tts_taskid");
            C5044f.m23195c().f24119c.f24274V = jSONObject.optInt("max_level", -1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$n4 */
    public class n4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (z10) {
                if (jSONObject != null) {
                    boolean zOptBoolean = jSONObject.optBoolean("show", false);
                    boolean z11 = jSONObject.optInt("normal_quit", 1) > 0;
                    C5032a.m23099b().m23115c("recover_navi_dialog", zOptBoolean);
                    C5032a.m23099b().m23115c("normal_quit", z11);
                    return;
                }
                if (C5032a.m23099b().m23104a("normal_quit")) {
                    C5032a.m23099b().m23115c("normal_quit", true);
                }
                if (C5032a.m23099b().m23104a("recover_navi_dialog")) {
                    C5032a.m23099b().m23106b("recover_navi_dialog");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$o */
    public class o implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24304m0 = jSONObject.optBoolean(NavigationLuaField.NAVI_LUA_NPC_OPEN, false);
                C5044f.m23195c().f24119c.f24306n0 = jSONObject.optInt("fps", 60);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$o0 */
    public class o0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5032a.m23099b().m23115c(SettingParams.Key.IS_FOLD_ABLE_DEVICE, jSONObject.optInt("is_fold_device", 0) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$o1 */
    public class o1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            JSONObject jSONObjectOptJSONObject;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "navi_dynamic_btn_settings = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24142n0.f24246a = jSONObject.optString("force_show_item");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("items");
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("share")) == null) {
                return;
            }
            C5044f.m23195c().f24142n0.f24247b = jSONObjectOptJSONObject.optString("url");
            C5044f.m23195c().f24142n0.f24248c = jSONObjectOptJSONObject.optString(TextBundle.TEXT_ENTRY);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$o2 */
    public class o2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("location_share_config");
            if (jSONObjectOptJSONObject != null) {
                C5044f.m23195c().f24131i.f24190a = jSONObjectOptJSONObject.optInt("fixedSendLocationInterval", 10);
                C5044f.m23195c().f24131i.f24191b = jSONObjectOptJSONObject.optInt("offlineThreshold", 60);
                C5044f.m23195c().f24131i.f24192c = jSONObjectOptJSONObject.optInt("naviSendLocationDistance", 300);
                C5044f.m23195c().f24131i.f24193d = jSONObjectOptJSONObject.optInt("naviSendLocationInterval", 10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$o3 */
    public class o3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24289f = jSONObject.getInt("collada_component_download") == 1;
            C5044f.m23195c().f24119c.f24291g = jSONObject.getInt("collada_component_init") == 1;
            C4666b.m20976N();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$o4 */
    public class o4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "truck_navi_result_page,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                boolean zOptBoolean = jSONObject.optBoolean("truckEnd2H5ResultPage", false);
                String strOptString = jSONObject.optString("truckH5ResultPage", "");
                C5044f.m23195c().f24154w.f24359k = zOptBoolean;
                C5044f.m23195c().f24154w.f24360l = strOptString;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$p */
    public class p implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24103O.f24327a = jSONObject.optBoolean("enable", false);
                C5044f.m23195c().f24103O.f24328b = jSONObject.optBoolean("block_monitor_enable", false);
            }
            C5032a.m23099b().m23115c("is_open_perform_monitor", C5044f.m23195c().f24103O.f24327a);
            C5032a.m23099b().m23115c("is_open_block_monitor", C5044f.m23195c().f24103O.f24328b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$p0 */
    public class p0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "phone_vehicle_bind_config = " + jSONObject);
            }
            C5044f.v0 v0Var = C5044f.m23195c().f24118b0;
            boolean z11 = true;
            if (jSONObject != null && !jSONObject.optBoolean("could_show_bluetooth_permission", true)) {
                z11 = false;
            }
            v0Var.f24413a = z11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$p1 */
    public class p1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                return;
            }
            if (!jSONObject.has("show_closebtn")) {
                C5032a.m23099b().m23111c("show_enlarge_close_btn");
            } else {
                C5032a.m23099b().m23115c("show_enlarge_close_btn", jSONObject.optInt("show_closebtn", 0) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$p2 */
    public class p2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 0);
            int iOptInt2 = jSONObject.optInt("cityopen", 0);
            boolean z11 = iOptInt == 1;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            if (jSONArrayOptJSONArray != null) {
                C5044f.m23195c().f24125f = new C5044f.r();
                C5044f.m23195c().f24125f.f24376a = z11;
                C5044f.m23195c().f24125f.f24377b = iOptInt2 == 1;
                C5044f.m23195c().f24125f.f24378c = jSONArrayOptJSONArray;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$p3 */
    public class p3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24275W = jSONObject.optInt("closeFunction");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$p4 */
    public class p4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "truck_challenge_mode,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24154w.f24356h = jSONObject.optBoolean("enable", true);
                C5044f.m23195c().f24154w.f24357i = jSONObject.optString("icon_url", "https://lbsnavi.cdn.bcebos.com/base/online/20210621155856/nsdk_drawable_route_result_drive_suggest.png");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("guide_panel_desc");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                        arrayList.add(new C5044f.i(jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY), jSONObjectOptJSONObject.optString("sub_title"), 0, jSONObjectOptJSONObject.optString("img_url")));
                    }
                    C5044f.m23195c().f24154w.f24349a.clear();
                    C5044f.m23195c().f24154w.f24349a.addAll(arrayList);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("truck_home_card");
                if (jSONObjectOptJSONObject2 != null) {
                    C5044f.m23195c().f24154w.f24358j = jSONObjectOptJSONObject2.optBoolean("show_bubble", true);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("invalid_rank_desc");
                if (jSONObjectOptJSONObject3 != null) {
                    C5044f.m23195c().f24154w.f24354f.m23203a(jSONObjectOptJSONObject3.optString("help_title", ""), jSONObjectOptJSONObject3.optString("help_sub_title", ""));
                    C5044f.m23195c().f24154w.f24355g.m23203a(jSONObjectOptJSONObject3.optString("contribute_title", ""), jSONObjectOptJSONObject3.optString("contribute_sub_title", ""));
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("h5_config");
                if (jSONObjectOptJSONObject4 != null) {
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("contribute_list");
                    if (jSONObjectOptJSONObject5 != null) {
                        C5044f.m23195c().f24154w.f24351c.m23239a(jSONObjectOptJSONObject5.optBoolean("enable", true), jSONObjectOptJSONObject5.optString("url"), jSONObjectOptJSONObject5.optString("debug_url"));
                    }
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("help_list");
                    if (jSONObjectOptJSONObject5 != null) {
                        C5044f.m23195c().f24154w.f24350b.m23239a(jSONObjectOptJSONObject6.optBoolean("enable", true), jSONObjectOptJSONObject6.optString("url"), jSONObjectOptJSONObject6.optString("debug_url"));
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("route_list");
                    if (jSONObjectOptJSONObject7 != null) {
                        C5044f.m23195c().f24154w.f24352d.m23239a(jSONObjectOptJSONObject7.optBoolean("enable", true), jSONObjectOptJSONObject7.optString("url"), jSONObjectOptJSONObject7.optString("debug_url"));
                    }
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject4.optJSONObject("user_guide");
                    if (jSONObjectOptJSONObject8 != null) {
                        C5044f.m23195c().f24154w.f24353e.m23239a(jSONObjectOptJSONObject8.optBoolean("enable", true), jSONObjectOptJSONObject8.optString("url"), jSONObjectOptJSONObject8.optString("debug_url"));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$q */
    public class q implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24308o0 = jSONObject.optBoolean("enable", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$q0 */
    public class q0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "operation_v18 = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24120c0.m23246a(jSONObject.optBoolean("route_result", true));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$q1 */
    public class q1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "locate_text = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5032a c5032aM23099b = C5032a.m23099b();
            String strOptString = jSONObject.optString("indoor", null);
            if (TextUtils.isEmpty(strOptString)) {
                c5032aM23099b.m23111c("indoor_tx");
            } else {
                c5032aM23099b.m23114c("indoor_tx", strOptString);
            }
            String strOptString2 = jSONObject.optString("tunnel", null);
            if (TextUtils.isEmpty(strOptString2)) {
                c5032aM23099b.m23111c("tunnel_tx");
            } else {
                c5032aM23099b.m23114c("tunnel_tx", strOptString2);
            }
            String strOptString3 = jSONObject.optString("under_garage", null);
            if (TextUtils.isEmpty(strOptString3)) {
                c5032aM23099b.m23111c("under_garage_tx");
            } else {
                c5032aM23099b.m23114c("under_garage_tx", strOptString3);
            }
            String strOptString4 = jSONObject.optString("weak", null);
            if (TextUtils.isEmpty(strOptString4)) {
                c5032aM23099b.m23111c("weak_tx");
            } else {
                c5032aM23099b.m23114c("weak_tx", strOptString4);
            }
            String strOptString5 = jSONObject.optString("beidou_high_precision", null);
            if (TextUtils.isEmpty(strOptString5)) {
                c5032aM23099b.m23111c("beidou_high_precision_tx");
            } else {
                c5032aM23099b.m23114c("beidou_high_precision_tx", strOptString5);
            }
            String strOptString6 = jSONObject.optString("beidou_locate", null);
            if (TextUtils.isEmpty(strOptString6)) {
                c5032aM23099b.m23111c("beidou_locate_tx");
            } else {
                c5032aM23099b.m23114c("beidou_locate_tx", strOptString6);
            }
            String strOptString7 = jSONObject.optString("medium", null);
            if (TextUtils.isEmpty(strOptString7)) {
                c5032aM23099b.m23111c("medium_tx");
            } else {
                c5032aM23099b.m23114c("medium_tx", strOptString7);
            }
            String strOptString8 = jSONObject.optString("strong", null);
            if (TextUtils.isEmpty(strOptString8)) {
                c5032aM23099b.m23111c("strong_tx");
            } else {
                c5032aM23099b.m23114c("strong_tx", strOptString8);
            }
            c5032aM23099b.m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$q2 */
    public class q2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24127g = new C5044f.p();
            C5044f.m23195c().f24127g.m23240a(jSONObject.optInt("value", 0) == 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$q3 */
    public class q3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24282b0 = jSONObject.optInt("sdk_normalall_log");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$q4 */
    public class q4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24298j0 = jSONObject.optBoolean("enable", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$r */
    public class r implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "winter_olympics_tag, jsonObject:" + jSONObject);
            }
            if (jSONObject == null) {
                C5044f.m23195c().f24119c.f24310p0 = false;
                C5044f.m23195c().f24119c.f24314r0 = false;
            } else {
                C5044f.m23195c().f24119c.f24310p0 = jSONObject.optBoolean(NavigationLuaField.NAVI_LUA_NPC_OPEN, false);
                C5044f.m23195c().f24119c.f24314r0 = jSONObject.optBoolean("gray_test_enable", false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$r0 */
    public class r0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24297j = jSONObject.getInt(NavigationLuaField.NAVI_LUA_NPC_OPEN) == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$r1 */
    public class r1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "ugc_report_talos_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24148q0.f24432a = jSONObject.optBoolean("navi_use_talos", true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$r2 */
    public class r2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24129h = new C5044f.d();
            C5044f.m23195c().f24129h.m23218h(jSONObject.optInt("time"));
            C5044f.m23195c().f24129h.m23211a(jSONObject.optInt("distance"));
            C5044f.m23195c().f24129h.m23212b(jSONObject.optInt("gps2gps_first_accuracy"));
            C5044f.m23195c().f24129h.m23213c(jSONObject.optInt("gps2gps_second_accuracy"));
            C5044f.m23195c().f24129h.m23219i(jSONObject.optInt("wifi2gps_first_accuracy"));
            C5044f.m23195c().f24129h.m23220j(jSONObject.optInt("wifi2gps_second_accuracy"));
            C5044f.m23195c().f24129h.m23214d(jSONObject.optInt("station2gps_first_accuracy"));
            C5044f.m23195c().f24129h.m23215e(jSONObject.optInt("station2gps_second_accuracy"));
            C5044f.m23195c().f24129h.m23216f(jSONObject.optInt("station2wifi_first_accuracy"));
            C5044f.m23195c().f24129h.m23217g(jSONObject.optInt("station2wifi_second_accuracy"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$r3 */
    public class r3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24280a0 = jSONObject.optInt("sdk_caricon_offset");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$r4 */
    public class r4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24300k0 = jSONObject.optBoolean(NavigationLuaField.NAVI_LUA_NPC_OPEN, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$s */
    public class s implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "remain_stall_card_control, jsonObject:" + jSONObject);
            }
            if (jSONObject == null) {
                C5044f.m23195c().f24119c.f24312q0 = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;
            } else {
                C5044f.m23195c().f24119c.f24312q0 = jSONObject.optInt("autoHideTime", UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$s0 */
    public class s0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "tts_playing_judgement = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24132i0.m23237b(jSONObject.optBoolean("judge_queue_empty", true));
            C5044f.m23195c().f24132i0.m23234a(jSONObject.optBoolean("judge_cur_playing_null", false));
            C5044f.m23195c().f24132i0.m23238c(jSONObject.optBoolean("judge_xd_wake_up_when_tts_insert", true));
            C5044f.m23195c().f24132i0.m23236b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$s1 */
    public class s1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            String strOptString = jSONObject.optString("latest_id");
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            if (voiceInterfaceImplProxyM21165o != null) {
                voiceInterfaceImplProxyM21165o.setNewGlobalVoiceTaskId(strOptString);
            } else if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "isetting null");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$s2 */
    public class s2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String str = C5044f.m23195c().f24119c.f24299k;
            if (TextUtils.isEmpty(str) || str.length() <= 1) {
                C5044f.m23195c().f24119c.f24299k = "{\"engine_highprecision\":" + string + "}";
                return;
            }
            String strSubstring = str.substring(0, str.length() - 1);
            C5044f.m23195c().f24119c.f24299k = strSubstring + ",\"engine_highprecision\":" + string + "}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$s3 */
    public class s3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24276X = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_CLOSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$s4 */
    public class s4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5032a.m23099b().m23115c("rg_is_switch_new_guide", jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1) == 1);
                C5044f.m23195c().f24119c.f24302l0 = jSONObject.optInt("isShowExitGuide", 1) == 1;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$t */
    public class t implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24103O.f24327a = jSONObject.optBoolean("enable", false);
                C5044f.m23195c().f24103O.f24328b = jSONObject.optBoolean("block_monitor_enable", false);
            }
            C5032a.m23099b().m23115c("is_open_perform_monitor", C5044f.m23195c().f24103O.f24327a);
            C5032a.m23099b().m23115c("is_open_block_monitor", C5044f.m23195c().f24103O.f24328b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$t0 */
    public class t0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "tts_playing_judgement = " + jSONObject);
            }
            if (jSONObject == null) {
                C5032a.m23099b().m23111c("carlink_wide_screen");
                C5032a.m23099b().m23111c("carlink_use_icarmode");
                C5032a.m23099b().m23111c("carlife_use_icarmode");
                C5032a.m23099b().m23111c("hicar_use_icarmode");
                C5032a.m23099b().m23103a();
                return;
            }
            float fOptDouble = (float) jSONObject.optDouble("wide_screen_factor", 2.4000000953674316d);
            boolean zOptBoolean = jSONObject.optBoolean("carlink_use_icarmode", true);
            boolean zOptBoolean2 = jSONObject.optBoolean("carlife_use_icarmode", true);
            boolean zOptBoolean3 = jSONObject.optBoolean("hicar_use_icarmode", false);
            C5032a.m23099b().m23112c("carlink_wide_screen", fOptDouble);
            C5032a.m23099b().m23116d("carlink_use_icarmode", zOptBoolean);
            C5032a.m23099b().m23116d("carlife_use_icarmode", zOptBoolean2);
            C5032a.m23099b().m23116d("hicar_use_icarmode", zOptBoolean3);
            C5032a.m23099b().m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$t1 */
    public class t1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt("cuid_of_percentage", -1);
            int iHashCode = C7261e0.m38054e().hashCode();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("voice_page-clound_normal_voice", "匹配百分比：cuidHash= " + iHashCode + "， percentage= " + iOptInt);
            }
            if (Math.abs(iHashCode) % 100 < iOptInt) {
                String strOptString = jSONObject.optString("id");
                VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
                if (voiceInterfaceImplProxyM21165o != null) {
                    voiceInterfaceImplProxyM21165o.setNewCloundNormalVoiceId(strOptString);
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.COMMON;
                    if (enumC7268i.m38117c()) {
                        enumC7268i.m38116c(C5043e.f24085a, "clound_normal_voice setting null");
                    }
                }
            }
            int iOptInt2 = jSONObject.optInt("close_switch", 0);
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o2 = C4678c.m21147p().m21165o();
            if (voiceInterfaceImplProxyM21165o2 != null) {
                voiceInterfaceImplProxyM21165o2.setCloseMutliStyle(iOptInt2 == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$t2 */
    public class t2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON trafficLightJson: " + jSONObject.toString());
            }
            int iOptInt = jSONObject.optInt("min_queue_dis", 0);
            if (iOptInt > 0) {
                C5044f.l1.f24329a = iOptInt;
            }
            C5044f.l1.f24330b = jSONObject.optString("statement_content", null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$t3 */
    public class t3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24277Y = jSONObject.optInt("config");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$t4 */
    public class t4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("open_recommend_mode");
            } else {
                C5032a.m23099b().m23115c("open_recommend_mode", jSONObject.optInt("open_recommend", -1) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$u */
    public class u implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24104P.f24410a = jSONObject.optBoolean("enable", true);
                C5044f.m23195c().f24104P.f24411b = Float.parseFloat(jSONObject.optString("wideScale", "0.8"));
                C5032a.m23099b().m23115c("is_open_wide_screen", C5044f.m23195c().f24104P.f24410a);
                C5032a.m23099b().m23107b("wide_screen_scale", C5044f.m23195c().f24104P.f24411b);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(C5043e.f24085a, "wide screen: enable = " + C5032a.m23099b().m23105a("is_open_wide_screen", true) + "scale = " + C5032a.m23099b().m23100a("wide_screen_scale", 0.8f));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$u0 */
    public class u0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("service", 0);
                int iOptInt2 = jSONObject.optInt("chargeStation", 0);
                int iOptInt3 = jSONObject.optInt("rr_service_btn", 0);
                int iOptInt4 = jSONObject.optInt("parkLot", 1);
                int iOptInt5 = jSONObject.optInt("carPage", 1);
                C5032a.m23099b().m23116d("talos_switch_service_list", iOptInt == 1);
                C5032a.m23099b().m23116d("talos_switch_cs_list", iOptInt2 == 1);
                C5032a.m23099b().m23116d("talos_service_btn", iOptInt3 == 1);
                C5032a.m23099b().m23116d("talos_switch_parklot_list", iOptInt4 == 1);
                C5032a.m23099b().m23116d("talos_switch_car_page", iOptInt5 == 1);
            } else {
                C5032a.m23099b().m23111c("talos_switch_service_list");
                C5032a.m23099b().m23111c("talos_switch_cs_list");
                C5032a.m23099b().m23111c("talos_service_btn");
                C5032a.m23099b().m23111c("talos_switch_parklot_list");
                C5032a.m23099b().m23111c("talos_switch_car_page");
            }
            C5032a.m23099b().m23103a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$u1 */
    public class u1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24321v = jSONObject.optInt("value", 0);
            C5044f.m23195c().f24119c.f24288e0 = jSONObject.optInt("futureTripValue", 0) == 0;
            InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
            if (interfaceC4712pM21163m != null) {
                interfaceC4712pM21163m.mo21193l(jSONObject.optBoolean("dynaPreload", true));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$u2 */
    public class u2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON extremeEventJson: " + jSONObject.toString());
            }
            C5044f.t.m23244a(jSONObject.optInt("isOpen", 1) == 1);
            C5044f.t.m23243a(jSONObject.optString("weatherSource"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$u3 */
    public class u3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24278Z = jSONObject.optInt("initialTime");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$u4 */
    public class u4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "history_out_count,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24155x.f24196a = jSONObject.optInt("count", 4);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$v */
    public class v implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt("recordopen", 0);
            C5044f.m23195c().f24119c.f24281b = iOptInt == 1;
            C5044f.m23195c().f24119c.f24283c = true;
            LogUtil.m37974e("CarNaviTrajectoryModel", "carnavicloud recordopen = " + iOptInt);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$v0 */
    public class v0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "navi_multi_routes_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24122d0.f24222b = jSONObject.optInt("prefer_to_default_interval", 10000);
            C5044f.m23195c().f24122d0.f24221a = jSONObject.optInt("default_to_prefer_interval", 30000);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$v1 */
    public class v1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            int iOptInt = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 0);
            C5044f.m23195c().f24119c.f24324x = iOptInt == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$v2 */
    public class v2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON recyclerMapMemoryJson: " + jSONObject.toString());
            }
            boolean z11 = jSONObject.optInt("enableMemOpitimizationForEngTTS", 1) == 1;
            boolean z12 = jSONObject.optInt("releaseCarRoutePage", 1) == 1;
            boolean z13 = jSONObject.optInt("recyclerMapMemory", 1) == 1;
            C5044f.m23195c().f24119c.f24269Q = z11;
            C5044f.m23195c().f24119c.f24267O = z12;
            C5044f.m23195c().f24119c.f24268P = z13;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$v3 */
    public class v3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            if (jSONObject != null) {
                C5044f.m23195c().f24119c.f24284c0 = jSONObject.optJSONObject("tab_tip");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$v4 */
    public class v4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24323w = jSONObject.getInt(NavigationLuaField.NAVI_LUA_NPC_OPEN);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$w */
    public class w implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "parse new_energy_charge_route_prefer_config jsonObject = " + jSONObject);
            }
            if (jSONObject != null) {
                C5036b c5036b = C5044f.m23195c().f24105Q;
                LinkedHashMap<Integer, C4902h> linkedHashMap = new LinkedHashMap<>();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("charge_route_prefer_list");
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                        if (jSONObjectOptJSONObject != null) {
                            C4902h c4902h = new C4902h(jSONObjectOptJSONObject.optInt("prefer", -1), jSONObjectOptJSONObject.optString("prefer_name", ""), jSONObjectOptJSONObject.optString("prefer_abbr_name", ""), jSONObjectOptJSONObject.optString("icon_selected", ""), jSONObjectOptJSONObject.optString("icon_unselected", ""));
                            if (c4902h.m22359a() >= 0) {
                                linkedHashMap.put(Integer.valueOf(c4902h.m22359a()), c4902h);
                            }
                        }
                    }
                }
                c5036b.m23137a(linkedHashMap);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$w0 */
    public class w0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            String[] strArr;
            JSONObject jSONObjectOptJSONObject;
            JSONArray jSONArrayOptJSONArray;
            JSONArray jSONArrayOptJSONArray2;
            JSONObject jSONObject2 = jSONObject;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "routePage_placeholder = " + jSONObject2);
            }
            if (jSONObject2 == null) {
                return;
            }
            String[] strArr2 = C5044f.d1.f24185b;
            int length = strArr2.length;
            int i10 = 0;
            while (i10 < length) {
                String str = strArr2[i10];
                if (!jSONObject2.has(str) || (jSONObjectOptJSONObject = jSONObject2.optJSONObject(str)) == null) {
                    strArr = strArr2;
                } else {
                    ArrayList<C5044f.d1.a> arrayList = new ArrayList<>();
                    if (jSONObjectOptJSONObject.has("through") && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("through")) != null && jSONArrayOptJSONArray2.length() > 0) {
                        int i11 = 0;
                        while (i11 < jSONArrayOptJSONArray2.length()) {
                            JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i11);
                            String strOptString = jSONObject3.optString("placeholder", "");
                            String strOptString2 = jSONObject3.optString("searchKeyword", "");
                            String strOptString3 = jSONObject3.optString("log", "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                arrayList.add(new C5044f.d1.a("through", strOptString, strOptString2, strOptString3));
                            }
                            i11++;
                            strArr2 = strArr2;
                        }
                    }
                    strArr = strArr2;
                    if (jSONObjectOptJSONObject.has("end") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("end")) != null && jSONArrayOptJSONArray.length() > 0) {
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                            JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i12);
                            String strOptString4 = jSONObject4.optString("placeholder", "");
                            String strOptString5 = jSONObject4.optString("searchKeyword", "");
                            String strOptString6 = jSONObject4.optString("log", "");
                            if (!TextUtils.isEmpty(strOptString4)) {
                                arrayList.add(new C5044f.d1.a("end", strOptString4, strOptString5, strOptString6));
                            }
                        }
                    }
                    C5044f.m23195c().f24130h0.m23221a(str, arrayList);
                }
                i10++;
                jSONObject2 = jSONObject;
                strArr2 = strArr;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$w1 */
    public class w1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24119c.f24285d = jSONObject.getInt("collada");
            C5044f.m23195c().f24119c.f24287e = jSONObject.getInt("guidecase");
            C5032a.m23099b().m23108b("is_open_hd_gps_channel", jSONObject.has("hdgpschannel") ? jSONObject.optInt("hdgpschannel") : 1);
            C5044f.m23195c().f24119c.f24299k = jSONObject.toString();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$w2 */
    public class w2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C5044f.m23195c().f24133j = new C5044f.x();
            C5044f.m23195c().f24133j.m23251a(jSONObject.optJSONObject("future_trip"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$w3 */
    public class w3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5032a.m23099b().m23108b("device_perf_level", jSONObject.optInt(MapBundleKey.MapObjKey.OBJ_LEVEL, 100));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$w4 */
    public class w4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "car_to_new_energy,jsonObject:" + jSONObject);
            }
            if (jSONObject != null) {
                C5044f.m23195c().f24156y.f24412a = !jSONObject.optBoolean("disable", false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$x */
    public class x implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "parse new_energy_result_page_brand_icon_config jsonObject = " + jSONObject);
            }
            if (jSONObject != null) {
                C5037c c5037c = C5044f.m23195c().f24106R;
                SparseArray<C5037c.a> sparseArray = new SparseArray<>();
                Object objOpt = jSONObject.opt("brand_icons");
                if (objOpt == null) {
                    return;
                }
                if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objOpt;
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            C5043e.m23192b(Integer.parseInt(next), jSONObject2.optJSONObject(next), sparseArray);
                        } catch (Exception unused) {
                            EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
                            if (enumC7268i2.m38120d()) {
                                enumC7268i2.m38122e(C5043e.f24085a, "parse new_energy_result_page_brand_icon_config exception, key = " + next);
                            }
                        }
                    }
                }
                if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        C5043e.m23192b(i10, jSONArray.optJSONObject(i10), sparseArray);
                    }
                }
                c5037c.m23139a(sparseArray);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$x0 */
    public class x0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24119c.f24316s0 = jSONObject.optBoolean("is_show_pip_ui", true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$x1 */
    public class x1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) {
            C5044f.m23195c().f24119c.f24325y = jSONObject.optInt("bit_switch", -1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$x2 */
    public class x2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            C4666b.m21039c(jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, C4666b.m21066h() ? 1 : 0) == 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$x3 */
    public class x3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseCarOperateBtnConfig() --> carOperateBtnConfig =  " + jSONObject + ", fromOnline = " + z10);
            }
            if (z10) {
                C5044f.m23195c().f24137l = new C5044f.s0();
                C5044f.m23195c().f24137l.f24391c = true;
                C5044f.m23195c().f24137l.f24389a = SystemClock.elapsedRealtime();
                C5044f.m23195c().f24137l.f24390b = jSONObject;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$x4 */
    public class x4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.CAR_HOME;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C5043e.f24085a, "truck_family_mode,jsonObject:" + jSONObject);
            }
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("open_truck_family_mode");
            } else {
                C5032a.m23099b().m23115c("open_truck_family_mode", jSONObject.optBoolean("enable", true));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$y */
    public class y implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "normal_hd_navi_config: " + jSONObject);
            }
            C5044f.m23195c().f24108T.f24380b = jSONObject.optBoolean("is_close_normal_hd", false);
            C5044f.m23195c().f24108T.f24382d = jSONObject.optString("hd_car_logo_url", C5044f.m23195c().f24108T.f24382d);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("normal_hd_switch_defaule_state");
            if (jSONObjectOptJSONObject != null) {
                C5044f.m23195c().f24108T.f24379a = jSONObjectOptJSONObject.optBoolean("is_open", true);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("is_need_normal_hdmap_animation");
            if (jSONObjectOptJSONObject2 != null) {
                C5044f.m23195c().f24108T.f24381c = jSONObjectOptJSONObject2.optBoolean("is_need_animation", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$y0 */
    public class y0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "navi_bluetooth_dialog_config = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24124e0.f24236a = jSONObject.optBoolean("isShow", true);
            C5044f.m23195c().f24124e0.f24237b = jSONObject.optDouble("showTimeInterval", 24.0d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$y1 */
    public class y1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            int iOptInt = jSONObject.optInt("value", 1);
            C5044f.m23195c().f24119c.f24326z = iOptInt == 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$y2 */
    public class y2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON dayNightModeJson: " + jSONObject.toString());
            }
            C5044f.m23195c().f24119c.f24266N = jSONObject.optInt("type", 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$y3 */
    public class y3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseTruckOperateBtnConfig() --> truckOperateBtnConfig =  " + jSONObject + ", fromOnline = " + z10);
            }
            if (z10) {
                C5044f.m23195c().f24139m = new C5044f.s0();
                C5044f.m23195c().f24139m.f24391c = true;
                C5044f.m23195c().f24139m.f24389a = SystemClock.elapsedRealtime();
                C5044f.m23195c().f24139m.f24390b = jSONObject;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$y4 */
    public class y4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.f1.f24206a = jSONObject.optInt("isShowJamLabel", 1) == 1;
                C5044f.f1.f24207b = jSONObject.optString("labelContentColor", null);
                C5044f.f1.f24208c = jSONObject.optString("labelContentAvoidJamColor", "#3377FF");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$z */
    public class z implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "enlarge_minimap_config: " + jSONObject + ", fromOnline:" + z10);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.i0 i0Var = C5044f.m23195c().f24147q;
            i0Var.f24229e = jSONObject.optBoolean("enlargeUseBaseView", true);
            i0Var.f24230f = jSONObject.optBoolean("miniMapUseBaseView", true);
            i0Var.f24231g = jSONObject.optBoolean("isSupportEnlargeMSAA", true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$z0 */
    public class z0 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5043e.f24085a, "btn_send_node_to_tesla = " + jSONObject);
            }
            if (jSONObject == null) {
                return;
            }
            C5044f.m23195c().f24113Y.f24240c = jSONObject.optBoolean("disable", false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$z1 */
    public class z1 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject == null) {
                C5032a.m23099b().m23106b("enable_hms_location");
            } else {
                C5032a.m23099b().m23115c("enable_hms_location", jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1) == 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$z2 */
    public class z2 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C5043e.f24085a, "parseUgcDataJSON voiceRecommendJson: " + jSONObject.toString());
            }
            C5044f.m23195c().m23197a(jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$z3 */
    public class z3 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject.has("is_open")) {
                C5044f.m23195c().f24119c.f24301l = jSONObject.getInt("is_open") == 1;
            }
            if (jSONObject.has("in_navi_open")) {
                C5044f.m23195c().f24119c.f24311q = jSONObject.getInt("in_navi_open") == 1;
            }
            if (jSONObject.has(MessageBundle.TITLE_ENTRY)) {
                String string = jSONObject.getString(MessageBundle.TITLE_ENTRY);
                if (!C7283p0.m38228d(string)) {
                    C5044f.m23195c().f24119c.f24303m = string;
                }
            }
            if (jSONObject.has("light_navi_pic")) {
                C5044f.m23195c().f24119c.f24305n = jSONObject.getString("light_navi_pic");
            }
            if (jSONObject.has("navi_pic")) {
                C5044f.m23195c().f24119c.f24307o = jSONObject.getString("navi_pic");
            }
            if (jSONObject.has("navi_night_icon")) {
                C5044f.m23195c().f24119c.f24309p = jSONObject.getString("navi_night_icon");
            }
            if (jSONObject.has("in_navi_icon")) {
                C5044f.m23195c().f24119c.f24313r = jSONObject.getString("in_navi_icon");
            }
            LogUtil.m37974e("safeJSONObject", " safety safeJSONObject " + jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$z4 */
    public class z4 implements InterfaceC5047i {
        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            if (jSONObject != null) {
                C5044f.m23195c().f24089A.f24419a = jSONObject.optBoolean(NavigationLuaField.NAVI_LUA_NPC_OPEN);
                C5044f.m23195c().f24089A.f24423e = jSONObject.optInt("minSupportApi", 26);
                C5044f.m23195c().f24089A.f24424f = jSONObject.optInt("maxSupportApi", -1);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("blackList");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i10));
                    }
                    C5044f.m23195c().f24089A.f24420b = arrayList;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("blackBrandList");
                if (jSONArrayOptJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                        arrayList2.add(jSONArrayOptJSONArray2.getString(i11));
                    }
                    C5044f.m23195c().f24089A.f24421c = arrayList2;
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("adjustList");
                if (jSONArrayOptJSONArray3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                        arrayList3.add(jSONArrayOptJSONArray3.getString(i12));
                    }
                    C5044f.m23195c().f24089A.f24422d = arrayList3;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("emui");
                if (jSONObjectOptJSONObject != null) {
                    C5044f.m23195c().f24089A.f24426h = jSONObjectOptJSONObject.optString("max");
                    C5044f.m23195c().f24089A.f24425g = jSONObjectOptJSONObject.optString("min");
                    C5044f.m23195c().f24089A.f24427i = jSONObjectOptJSONObject.optInt("strategy");
                }
            }
            C5044f.m23195c().f24089A.m23250a();
        }
    }

    static {
        f24086b.put("engine", new w1());
        f24086b.put("geoyawconfig", new h2());
        f24086b.put("engine_highprecision", new s2());
        f24086b.put("engine_multiStyle", new d3());
        f24086b.put("navi_common", new o3());
        f24086b.put("reunion", new z3());
        f24086b.put("core_log_record", new k4());
        f24086b.put("eta_history", new v4());
        f24086b.put("https_enable", new g5());
        f24086b.put("multi_road", new k());
        f24086b.put("carnavitrajectory", new v());
        f24086b.put("tts_control", new g0());
        f24086b.put("android_foreground_service", new r0());
        f24086b.put("castrol_yellow_tips", new c1());
        f24086b.put("abroad_voice", new n1());
        f24086b.put("international_tts", new s1());
        f24086b.put("clound_normal_voice", new t1());
        f24086b.put("XDVoiceEnable", new u1());
        f24086b.put("skyeye", new v1());
        f24086b.put("skyeye_switch", new x1());
        f24086b.put("open_hw_mm", new y1());
        f24086b.put("hms_location_config", new z1());
        f24086b.put("hms_navi_control", new a2());
        f24086b.put("parkService", new b2());
        f24086b.put("parkShow", new c2());
        f24086b.put("daynight_off", new d2());
        f24086b.put("anti_open", new e2());
        f24086b.put("power_control", new f2());
        f24086b.put("HeteromorphismScreenEnabled", new g2());
        f24086b.put("DrivingDetector", new i2());
        f24086b.put("scenic_broadcast", new j2());
        f24086b.put("AndroidPControl", new k2());
        f24086b.put("nagpscontrol", new l2());
        f24086b.put("factorymode", new m2());
        f24086b.put("location_share", new n2());
        f24086b.put("location_share_config", new o2());
        f24086b.put("diy_speak_mode", new p2());
        f24086b.put("enable_aoi_src_rec", new q2());
        f24086b.put("car_secne_gps_refresh_android", new r2());
        f24086b.put("trafficLight", new t2());
        f24086b.put("NaviExteremRouteEvent", new u2());
        f24086b.put("memoryOptimization", new v2());
        f24086b.put("future_trip", new w2());
        f24086b.put("bluetooth_blank_voice_switch", new x2());
        f24086b.put("dayNightMode", new y2());
        f24086b.put("voice_recommend", new z2());
        f24086b.put("vdr_wifi_switch_status_tip", new a3());
        f24086b.put("showWhenLocked", new b3());
        f24086b.put("isRecycleBitmap", new c3());
        f24086b.put("mossButtonName", new e3());
        f24086b.put("oppo_dest_park", new f3());
        f24086b.put("lyrebird_config", new g3());
        f24086b.put("lyrebird_standard", new h3());
        f24086b.put("lyrebird_entry", new i3());
        f24086b.put("is3DCarIconEnable", new j3());
        f24086b.put("function_switch", new k3());
        f24086b.put("surface_texture_view_config", new l3());
        f24086b.put("3d_car_logo_config", new m3());
        f24086b.put("low_perf_voice", new n3());
        f24086b.put("policeRecord", new p3());
        f24086b.put("sdk_log_skyeye", new q3());
        f24086b.put("sdk_view_controller", new r3());
        f24086b.put("lane_line_animation", new s3());
        f24086b.put("navi_tunnel_exit", new t3());
        f24086b.put("voice_quite_btn_timer", new u3());
        f24086b.put("nimble_function", new v3());
        f24086b.put("brand_mb_level", new w3());
        f24086b.put("car_result_operate_btn", new x3());
        f24086b.put("truck_result_operate_btn", new y3());
        f24086b.put("motor_result_operate_btn", new a4());
        f24086b.put("show_low_perf_voice_tips", new b4());
        f24086b.put("low_perf_config", new c4());
        f24086b.put("eye_spy_v2", new d4());
        f24086b.put("mossConfig", new e4());
        f24086b.put("intelli_drive", new f4());
        f24086b.put("trajectoryRestore", new g4());
        f24086b.put("gps_weak_stat", new h4());
        f24086b.put("car_home_page_tip", new i4());
        f24086b.put("speedy_end_page_config", new j4());
        f24086b.put("operation_activities", new l4());
        f24086b.put("truckOperationActivity", new m4());
        f24086b.put("recovery_navi", new n4());
        f24086b.put("truck_navi_result_page", new o4());
        f24086b.put("truck_challenge_mode", new p4());
        f24086b.put("edog_compensate", new q4());
        f24086b.put("pre_yawing", new r4());
        f24086b.put("pro_navi_upgrade", new s4());
        f24086b.put("openapi_direction_mode", new t4());
        f24086b.put("history_out_count", new u4());
        f24086b.put("car_to_new_energy", new w4());
        f24086b.put("truck_family_mode", new x4());
        f24086b.put("smart_road_condition", new y4());
        f24086b.put("pip_config", new z4());
        f24086b.put("car_area_plates", new a5());
        f24086b.put("open_vehicle_dispatch", new b5());
        f24086b.put("hd_lane_resource", new c5());
        f24086b.put("no_space_text_view_config", new d5());
        f24086b.put("perf_sm", new e5());
        f24086b.put("energyNaviEndConfig", new f5());
        f24086b.put("ne_result_page_car_brand_dialog", new a());
        f24086b.put("truck_route_communicate", new b());
        f24086b.put("navi_file_download_setting", new c());
        f24086b.put("hot_state_config", new d());
        f24086b.put("hot_state_config_hot_level", new e());
        f24086b.put("moss_operation_config", new f());
        f24086b.put("hd_navi_config", new g());
        f24086b.put("ugc_chat", new h());
        f24086b.put("social_chat", new i());
        f24086b.put("dest_rec_config", new j());
        f24086b.put("ar_navi_resource", new l());
        f24086b.put("navi_quest_info", new m());
        f24086b.put("new_eng_home_charge_map", new n());
        f24086b.put("vector_map_dirty_mode", new o());
        f24086b.put("navi_performance_statistics_switch", new p());
        f24086b.put("future_page_open_api", new q());
        f24086b.put("winter_olympics_tag", new r());
        f24086b.put("remain_stall_card_control", new s());
        f24086b.put("navi_performance_statistics_switch", new t());
        f24086b.put("wide_screen_control", new u());
        f24086b.put("new_energy_charge_route_prefer_config", new w());
        f24086b.put("new_energy_result_page_brand_icon_config", new x());
        f24086b.put("normal_hd_navi_config", new y());
        f24086b.put("enlarge_minimap_config", new z());
        f24086b.put("scenario_based_tutorial", new a0());
        f24086b.put("xd_config", new b0());
        f24086b.put("new_navi_config", new c0());
        f24086b.put("beidou_loc", new d0());
        f24086b.put("hd_navi_dialog_config", new e0());
        f24086b.put("dynamic_panel", new f0());
        f24086b.put("ugc_report_optimize", new h0());
        f24086b.put("carlife", new i0());
        f24086b.put("tesla_navi", new j0());
        f24086b.put("ugc_inquiry_frequency_limit", new k0());
        f24086b.put("carlogo_offset_range_percent_config", new l0());
        f24086b.put("route_plan_node_type_switch", new m0());
        f24086b.put("d3_guide_panel_config", new n0());
        f24086b.put("fold_able_device", new o0());
        f24086b.put("phone_vehicle_bind_config", new p0());
        f24086b.put("operation_v18", new q0());
        f24086b.put("tts_playing_judgement", new s0());
        f24086b.put("carlink", new t0());
        f24086b.put("map_talos_swit", new u0());
        f24086b.put("navi_multi_routes_config", new v0());
        f24086b.put("routePage_placeholder", new w0());
        f24086b.put("outer_screen_pip_config", new x0());
        f24086b.put("navi_bluetooth_dialog_config", new y0());
        f24086b.put("btn_send_node_to_tesla", new z0());
        f24086b.put("navi_poi_notification_config", new a1());
        f24086b.put("map_carlife", new b1());
        f24086b.put("hdlane_maps_status_config", new d1());
        f24086b.put("route_plan_config", new e1());
        f24086b.put("my_location_node_error", new f1());
        f24086b.put("rg_widget_zoom_factor_config", new g1());
        f24086b.put("roadname_support_roll", new h1());
        f24086b.put("traffic_light_cruise_config", new i1());
        f24086b.put("pending_sync_trajectory_config", new j1());
        f24086b.put("charge_station_config", new k1());
        f24086b.put("android_exception_rules", new l1());
        f24086b.put("setting_page_shortcut_corner_icon", new m1());
        f24086b.put("navi_dynamic_btn_settings", new o1());
        f24086b.put("expandview_config", new p1());
        f24086b.put("locate_text", new q1());
        f24086b.put("ugc_report_talos_config", new r1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m23192b(int i10, JSONObject jSONObject, SparseArray<C5037c.a> sparseArray) {
        if (jSONObject == null) {
            return;
        }
        C5037c.a aVar = new C5037c.a();
        aVar.m23142a(jSONObject.optString("icon_tab_label", ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon_tip");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    aVar.m23141a(Integer.parseInt(next), jSONObjectOptJSONObject.optString(next, ""));
                } catch (Exception unused) {
                    EnumC7268i enumC7268i = EnumC7268i.COMMON;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(f24085a, "parseResultBrandIconConfig exception, iconType = " + i10 + ", pattern = " + next);
                    }
                }
            }
        }
        sparseArray.put(i10, aVar);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.e$k */
    public class k implements InterfaceC5047i {
        /* JADX INFO: renamed from: a */
        private int[] m23194a(String str) {
            if (str.startsWith("[") && str.endsWith("]")) {
                str = str.substring(1, str.length() - 1);
            }
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
            int length = strArrSplit.length;
            if (length < 1) {
                return null;
            }
            int[] iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    iArr[i10] = Integer.parseInt(strArrSplit[i10]);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return null;
                }
            }
            return iArr;
        }

        @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5047i
        /* JADX INFO: renamed from: a */
        public void mo23193a(JSONObject jSONObject, boolean z10) throws Exception {
            boolean z11 = jSONObject.getInt(NavigationLuaField.NAVI_LUA_NPC_OPEN) != 0;
            C5044f.m23195c().f24115a = new C5044f.g0(z11, m23194a(jSONObject.getString("tag_dis")), jSONObject.optInt("card_show_time", 20), jSONObject.optInt("lastmile", -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Map<String, Integer> m23191b(JSONObject jSONObject) throws JSONException {
        int iIntValue;
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            int i10 = 0;
            if (obj instanceof Double) {
                iIntValue = (int) Math.floor(((Double) obj).doubleValue());
            } else if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
            } else {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c(f24085a, "[parseInquiryLimitMap] value is illegal!");
                }
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                i10 = iIntValue;
            }
            map.put(next, Integer.valueOf(i10));
        }
        return map;
    }
}
