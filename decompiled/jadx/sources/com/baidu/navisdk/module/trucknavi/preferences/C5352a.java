package com.baidu.navisdk.module.trucknavi.preferences;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.commontool.BNPowerSaver;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.preferences.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5352a {

    /* JADX INFO: renamed from: b */
    private static int f26170b = -1;

    /* JADX INFO: renamed from: a */
    private final C7269i0 f26171a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.preferences.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5352a f26172a = new C5352a();
    }

    private C5352a() {
        this.f26171a = BNSettingManager.getPreferenceHelper();
        m25552n0();
    }

    /* JADX INFO: renamed from: l0 */
    private int m25550l0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckPreferenceManager", "getICarShowMapSwitch: ");
        }
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("truck_NAVI_SHOW_NEW_MAP_SWITCH", 1);
    }

    /* JADX INFO: renamed from: m0 */
    public static C5352a m25551m0() {
        return b.f26172a;
    }

    /* JADX INFO: renamed from: n0 */
    private void m25552n0() {
        this.f26171a.m38144b("truck_first_install_user", C7261e0.m38059g(C4665a.m20958c().m20959a()));
    }

    /* JADX INFO: renamed from: A */
    public int m25553A() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_truck_type", 0);
    }

    /* JADX INFO: renamed from: B */
    public String m25554B() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a("truck_navi_vdr_low_notif_SHOW_DATE", (String) null);
    }

    /* JADX INFO: renamed from: C */
    public boolean m25555C() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_sp_show_naving_vector_expand", true);
    }

    /* JADX INFO: renamed from: D */
    public int m25556D() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_NAVI_VOICE_MODE", 0);
    }

    /* JADX INFO: renamed from: E */
    public boolean m25557E() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_AUTO_LEVEL", true);
    }

    /* JADX INFO: renamed from: F */
    public boolean m25558F() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_navi_bt_guide_showed_2", false);
    }

    /* JADX INFO: renamed from: G */
    public boolean m25559G() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_is_clicked_toolbox_setting_item", false);
    }

    /* JADX INFO: renamed from: H */
    public boolean m25560H() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_day_night_guide_has_show", false);
    }

    /* JADX INFO: renamed from: I */
    public boolean m25561I() {
        return false;
    }

    /* JADX INFO: renamed from: J */
    public boolean m25562J() {
        return true;
    }

    /* JADX INFO: renamed from: K */
    public boolean m25563K() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_FIRST_ITS_ON", true);
    }

    /* JADX INFO: renamed from: L */
    public boolean m25564L() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_SHOW_LOCATION_SHARE_BTN_NEW_TAG", true);
    }

    /* JADX INFO: renamed from: M */
    public boolean m25565M() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_SHOW_MORE_BTN_NEW_TAG", false);
    }

    /* JADX INFO: renamed from: N */
    public boolean m25566N() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_NAVI_REAL_HISTORY_ITS", true);
    }

    /* JADX INFO: renamed from: O */
    public boolean m25567O() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_ORITATION_BTN_NEW_TAG", true);
    }

    /* JADX INFO: renamed from: P */
    public boolean m25568P() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_NAVI_SHOW_PHONE_STATE_DECLARE", true);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m25569Q() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_NAVI_PLAY_BACKGROUND_SPEAK", true);
    }

    /* JADX INFO: renamed from: R */
    public boolean m25570R() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_navi_p_v_w_c", false);
    }

    /* JADX INFO: renamed from: S */
    public boolean m25571S() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_rg_float_show_open_guide", false);
    }

    /* JADX INFO: renamed from: T */
    public boolean m25572T() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_ROADCOND_ON_OFF", false);
    }

    /* JADX INFO: renamed from: U */
    public boolean m25573U() {
        if (this.f26171a == null) {
            return false;
        }
        if (C5044f.m23195c().f24119c.f24260H) {
            return this.f26171a.m38137a("truck_bn_s_b_open", true);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TruckPreferenceManager", "scenic_broadcast cloud close");
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    public boolean m25574V() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_nav_weather_btn_tips_has_show", false);
    }

    /* JADX INFO: renamed from: W */
    public boolean m25575W() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_VOICE_BTN_NEW_TAG", false);
    }

    /* JADX INFO: renamed from: X */
    public boolean m25576X() {
        return true;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m25577Y() {
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m25578Z() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public int m25581a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckPreferenceManager", "getIsShowMapSwitch: " + z10);
        }
        if (z10) {
            return m25550l0();
        }
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        boolean zM38136a = c7269i0.m38136a("truck_NAVI_SHOW_NEW_MAP_SWITCH");
        C7269i0 c7269i1 = this.f26171a;
        if (zM38136a) {
            return c7269i1.m38131a("truck_NAVI_SHOW_NEW_MAP_SWITCH", 3);
        }
        int iM38131a = c7269i1.m38131a("truck_NAVI_SHOW_MAP_SWITCH", 3);
        if (C5032a.m23099b().m23105a("NAVI_SUPPORT_DEFAULT_ARC_CONDITION", true)) {
            return iM38131a == 0 ? 0 : 3;
        }
        return iM38131a;
    }

    /* JADX INFO: renamed from: a0 */
    public void m25588a0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_navi_bt_guide_showed_2", true);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25596b(String str, boolean z10) {
        LogUtil.m37974e("TruckPreferenceManager", "getFirstGuide-> key: " + str + ", defaultValue: " + z10);
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            LogUtil.m37974e("TruckPreferenceManager", "getFirstGuide-> mPreferenceHelper == null, return false!");
            return z10;
        }
        String strTrim = c7269i0.m38134a("truck_BN_FIRST_GUIDE", "").trim();
        if (!C7283p0.m38228d(strTrim)) {
            try {
                boolean zOptBoolean = new JSONObject(strTrim).optBoolean(str, z10);
                if (!LogUtil.LOGGABLE) {
                    return zOptBoolean;
                }
                LogUtil.m37974e("TruckPreferenceManager", "getFirstGuide-> firstGuideStr= " + strTrim + ", value= " + zOptBoolean + ", defaultValue= " + z10);
                return zOptBoolean;
            } catch (JSONException e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                    LogUtil.printException("getFirstGuide", e10);
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: b0 */
    public void m25597b0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_day_night_guide_has_show", true);
    }

    /* JADX INFO: renamed from: c */
    public boolean m25602c(String str, boolean z10) {
        if (this.f26171a == null) {
            return false;
        }
        return this.f26171a.m38144b("truck_" + str, z10);
    }

    /* JADX INFO: renamed from: c0 */
    public void m25603c0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_nav_dest_park_switch_clicked", true);
    }

    /* JADX INFO: renamed from: d */
    public boolean m25608d(String str, boolean z10) {
        LogUtil.m37974e("TruckPreferenceManager", "saveFirstGuide-> key: " + str + ", value: " + z10);
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            LogUtil.m37974e("TruckPreferenceManager", "saveFirstGuide-> mPreferenceHelper == null, return false!");
            return false;
        }
        String strTrim = c7269i0.m38134a("truck_BN_FIRST_GUIDE", "").trim();
        try {
            JSONObject jSONObject = C7283p0.m38228d(strTrim) ? new JSONObject() : new JSONObject(strTrim);
            jSONObject.put(str, z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("TruckPreferenceManager", "saveFirstGuide-> firstGuideStr= " + strTrim + ", mJsonObj= " + jSONObject);
            }
            this.f26171a.m38143b("truck_BN_FIRST_GUIDE", jSONObject.toString());
            return true;
        } catch (JSONException e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("saveFirstGuide", e10);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m25609d0() {
    }

    /* JADX INFO: renamed from: e */
    public void m25612e(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_FIRST_CAR_LOGO_GUIDE", z10);
    }

    /* JADX INFO: renamed from: e0 */
    public void m25613e0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_ORITATION_BTN_NEW_TAG", false);
    }

    /* JADX INFO: renamed from: f */
    public void m25616f(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_FIRST_ITS_ON", z10);
    }

    /* JADX INFO: renamed from: f0 */
    public void m25617f0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_rg_float_show_open_guide", true);
    }

    /* JADX INFO: renamed from: g */
    public void m25620g(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_FIRST_VOICE_GUIDE", z10);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m25621g0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return this.f26171a.m38141b("truck_service_area_tip_display_count", c7269i0.m38131a("truck_service_area_tip_display_count", 0) + 1);
    }

    /* JADX INFO: renamed from: h */
    public void m25622h(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 2 || i10 == 3) {
            c7269i0.m38141b("truck_NAVI_LAST_QUIET_MODE", i10);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m25625h0() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_nav_weather_btn_tips_has_show", true);
    }

    /* JADX INFO: renamed from: i */
    public boolean m25628i() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_FIRST_VOICE_GUIDE", false);
    }

    /* JADX INFO: renamed from: i0 */
    public void m25629i0() {
    }

    /* JADX INFO: renamed from: j */
    public void m25630j(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        if (1 == i10 || 2 == i10 || 3 == i10) {
            c7269i0.m38141b("truck_NAVI_MODE_DAY_AND_NIGHT", i10);
            C4547a.getInstance().m20138c(i10);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m25633j0() {
    }

    /* JADX INFO: renamed from: k */
    public boolean m25636k(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        if (!c7269i0.m38141b("truck_NAVI_TTS_PLAY_MODE", i10)) {
            return true;
        }
        f26170b = i10;
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public void m25637k0() {
    }

    /* JADX INFO: renamed from: l */
    public void m25639l(int i10) {
        if (this.f26171a == null) {
            return;
        }
        if (i10 == 0 || 1 == i10 || 2 == i10) {
            boolean zM21675b = EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b();
            C7269i0 c7269i0 = this.f26171a;
            if (zM21675b) {
                c7269i0.m38141b("truck_NAVI_POWER_SAVE_MODE", i10);
            } else {
                c7269i0.m38141b("truck_NAVI_POWER_SAVE_MODE", 2);
            }
            BNPowerSaver.getInstance().m20124a(i10);
            C5231f.m24805o().mo24782a(i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public int m25641m() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a("truck_NAVI_LAST_QUIET_MODE", 2);
    }

    /* JADX INFO: renamed from: n */
    public int m25644n() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("truck_navi_map_mode", 1);
    }

    /* JADX INFO: renamed from: o */
    public int m25647o() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return C4820j.m21710e() ? 2 : 1;
        }
        return c7269i0.m38131a("truck_NAVI_MODE_DAY_AND_NIGHT", C4820j.m21710e() ? 2 : 1);
    }

    /* JADX INFO: renamed from: p */
    public int m25650p() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_navi_orientation_changed_dialog_show_count", 0);
    }

    /* JADX INFO: renamed from: q */
    public int m25653q() {
        int i10 = f26170b;
        if (i10 > -1) {
            return i10;
        }
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        int iM38131a = c7269i0.m38131a("truck_NAVI_TTS_PLAY_MODE", 0);
        f26170b = iM38131a;
        return iM38131a;
    }

    /* JADX INFO: renamed from: r */
    public int m25656r() {
        C7269i0 c7269i0;
        return (!EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b() || (c7269i0 = this.f26171a) == null || c7269i0.m38131a("truck_NAVI_POWER_SAVE_MODE", 2) == 2) ? 2 : 0;
    }

    /* JADX INFO: renamed from: s */
    public boolean m25660s() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_sp_show_naving_real_enlargement", true);
    }

    /* JADX INFO: renamed from: t */
    public int m25661t() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 3;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_RP_NET_MODE_TRUCK, 1);
    }

    /* JADX INFO: renamed from: u */
    public void m25664u(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_bn_s_b_open", z10);
    }

    /* JADX INFO: renamed from: v */
    public int m25665v() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_charge_prefer", 1);
    }

    /* JADX INFO: renamed from: w */
    public boolean m25668w(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38144b("truck_sp_show_naving_vector_expand", z10);
    }

    /* JADX INFO: renamed from: x */
    public boolean m25670x() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("truck_SHOW_CAR_LOGO_TO_END", true);
    }

    /* JADX INFO: renamed from: y */
    public void m25672y(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_REAL_HISTORY_ITS", z10);
    }

    /* JADX INFO: renamed from: z */
    public int m25673z() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_truck_func_on", 0);
    }

    /* JADX INFO: renamed from: e */
    public void m25611e(int i10) {
    }

    /* JADX INFO: renamed from: f */
    public void m25615f(int i10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public int m25618g() {
        return C4820j.m21708c() ? 1 : 0;
    }

    /* JADX INFO: renamed from: u */
    public int m25663u() {
        return 3;
    }

    /* JADX INFO: renamed from: y */
    public int m25671y() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m25610e() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m25614f() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m25619g(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("truck_NAVI_SHOW_NEW_MAP_SWITCH", i10);
    }

    /* JADX INFO: renamed from: i */
    public void m25626i(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("truck_navi_map_mode", i10);
    }

    /* JADX INFO: renamed from: m */
    public boolean m25643m(boolean z10) {
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void m25646n(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_PLAY_BACKGROUND_SPEAK", z10);
    }

    /* JADX INFO: renamed from: p */
    public void m25652p(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_PARK_SEARCH", z10);
    }

    /* JADX INFO: renamed from: s */
    public void m25659s(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_ROADCOND_ON_OFF", z10);
    }

    /* JADX INFO: renamed from: w */
    public int m25667w() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_service_area_tip_display_count", 0);
    }

    /* JADX INFO: renamed from: x */
    public void m25669x(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_VOICE_BTN_NEW_TAG", z10);
    }

    /* JADX INFO: renamed from: m */
    public void m25642m(int i10) {
    }

    /* JADX INFO: renamed from: t */
    public void m25662t(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_SAVE_PARKING_SWITCH", z10);
    }

    /* JADX INFO: renamed from: v */
    public void m25666v(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_SHOW_CAR_LOGO_TO_END", z10);
    }

    /* JADX INFO: renamed from: i */
    public void m25627i(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_rr_is_show_broadcast_content_setting_page", z10);
    }

    /* JADX INFO: renamed from: n */
    public void m25645n(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("truck_charge_prefer", i10);
    }

    /* JADX INFO: renamed from: p */
    public void m25651p(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 != null) {
            c7269i0.m38141b("truck_truck_func_on", i10);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m25635k() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_VOICE_RECOMMEN_HAS_CLICKED", false);
    }

    /* JADX INFO: renamed from: h */
    public boolean m25624h() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("truck_NAVI_DIY_VOICE_MODE_OPEN", false);
    }

    /* JADX INFO: renamed from: k */
    public void m25634k(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_SHOW_MORE_BTN_NEW_TAG", z10);
    }

    /* JADX INFO: renamed from: h */
    public void m25623h(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_FIRST_VOICE_NOTIFY_GUIDE", z10);
    }

    /* JADX INFO: renamed from: q */
    public boolean m25655q(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38144b("truck_sp_show_naving_real_enlargement", z10);
    }

    /* JADX INFO: renamed from: q */
    public void m25654q(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("truck_truck_type", i10);
    }

    /* JADX INFO: renamed from: r */
    public void m25658r(boolean z10) {
        m25642m(z10 ? 2 : 3);
    }

    /* JADX INFO: renamed from: c */
    public int m25598c() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("truck_NAVI_DEFAULT_SORT_VALUE", 1);
    }

    /* JADX INFO: renamed from: r */
    public void m25657r(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 0 || i10 == 2 || i10 == 1 || i10 == 3) {
            c7269i0.m38141b("truck_NAVI_VOICE_MODE", i10);
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m25649o(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b("truck_SIMPLE_GUIDE_MODE", i10);
    }

    /* JADX INFO: renamed from: c */
    public void m25599c(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("truck_NAVI_DEFAULT_SORT_VALUE", i10);
    }

    /* JADX INFO: renamed from: j */
    public boolean m25632j() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public void m25631j(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_SHOW_LOCATION_SHARE_BTN_NEW_TAG", z10);
    }

    /* JADX INFO: renamed from: o */
    public void m25648o(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_navi_p_v_w_c", z10);
    }

    /* JADX INFO: renamed from: c */
    public void m25601c(boolean z10) {
    }

    /* JADX INFO: renamed from: c */
    public void m25600c(String str) {
        if (this.f26171a == null) {
            return;
        }
        this.f26171a.m38145c("truck_" + str);
    }

    /* JADX INFO: renamed from: l */
    public void m25640l(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_SHOW_PHONE_STATE_DECLARE", z10);
    }

    /* JADX INFO: renamed from: l */
    public int m25638l() {
        return m25581a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m25585a(long j10) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m25586a(String str) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38136a("truck_" + str);
    }

    /* JADX INFO: renamed from: a */
    public void m25584a() {
        if (this.f26171a == null) {
            return;
        }
        this.f26171a.m38141b("truck_navi_orientation_changed_dialog_show_count", m25650p() + 1);
    }

    /* JADX INFO: renamed from: a */
    public int m25579a(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        return c7269i0 == null ? i10 : c7269i0.m38131a("truck_last_calc_preference", i10);
    }

    /* JADX INFO: renamed from: a */
    public String m25583a(String str, String str2) {
        if (this.f26171a == null) {
            return str2;
        }
        return this.f26171a.m38134a("truck_" + str, str2);
    }

    /* JADX INFO: renamed from: a */
    public int m25580a(String str, int i10) {
        if (this.f26171a == null) {
            return i10;
        }
        return this.f26171a.m38131a("truck_" + str, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m25587a(String str, boolean z10) {
        if (this.f26171a == null) {
            return z10;
        }
        return this.f26171a.m38137a("truck_" + str, z10);
    }

    /* JADX INFO: renamed from: a */
    public long m25582a(String str, long j10) {
        if (this.f26171a == null) {
            return j10;
        }
        return this.f26171a.m38132a("truck_" + str, j10);
    }

    /* JADX INFO: renamed from: b */
    public void m25591b(int i10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("truck_nav_b_c_t", i10);
    }

    /* JADX INFO: renamed from: b */
    public int m25589b() {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("truck_nav_b_c_t", 0);
    }

    /* JADX INFO: renamed from: b */
    public void m25592b(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_AUTO_LEVEL", z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25595b(String str, String str2) {
        if (this.f26171a == null) {
            return false;
        }
        return this.f26171a.m38143b("truck_" + str, str2);
    }

    /* JADX INFO: renamed from: d */
    public void m25605d(int i10) {
    }

    /* JADX INFO: renamed from: d */
    public void m25607d(boolean z10) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("truck_NAVI_DIY_VOICE_MODE_OPEN", z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25593b(String str, int i10) {
        if (this.f26171a == null) {
            return false;
        }
        return this.f26171a.m38141b("truck_" + str, i10);
    }

    /* JADX INFO: renamed from: d */
    public long m25604d() {
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public void m25606d(String str) {
        C7269i0 c7269i0 = this.f26171a;
        if (c7269i0 != null) {
            c7269i0.m38143b("truck_navi_vdr_low_notif_SHOW_DATE", str);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m25594b(String str, long j10) {
        if (this.f26171a == null) {
            return false;
        }
        return this.f26171a.m38142b("truck_" + str, j10);
    }

    /* JADX INFO: renamed from: b */
    public String m25590b(String str) {
        return "truck_" + str;
    }
}
