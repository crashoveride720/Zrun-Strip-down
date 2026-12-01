package com.baidu.navisdk.module.motorbike.preferences;

import android.text.TextUtils;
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

/* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.preferences.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5114a {

    /* JADX INFO: renamed from: b */
    private static int f24641b = -1;

    /* JADX INFO: renamed from: a */
    private final C7269i0 f24642a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.preferences.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5114a f24643a = new C5114a();
    }

    private C5114a() {
        this.f24642a = BNSettingManager.getPreferenceHelper();
        m23501q0();
    }

    /* JADX INFO: renamed from: o0 */
    private int m23499o0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("motor_NAVI_SHOW_NEW_MAP_SWITCH", 1);
    }

    /* JADX INFO: renamed from: p0 */
    public static C5114a m23500p0() {
        return b.f24643a;
    }

    /* JADX INFO: renamed from: q0 */
    private void m23501q0() {
        this.f24642a.m38144b("motor_first_install_user", C7261e0.m38059g(C4665a.m20958c().m20959a()));
    }

    /* JADX INFO: renamed from: A */
    public int m23502A() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_NAVI_SORT_DRIVING_HABIT_VALUE", 0);
    }

    /* JADX INFO: renamed from: B */
    public int m23504B() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_service_area_tip_display_count", 0);
    }

    /* JADX INFO: renamed from: C */
    public boolean m23505C() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_SHOW_CAR_LOGO_TO_END", true);
    }

    /* JADX INFO: renamed from: D */
    public int m23506D() {
        return 0;
    }

    /* JADX INFO: renamed from: E */
    public String m23507E() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a("motor_navi_vdr_low_notif_SHOW_DATE", (String) null);
    }

    /* JADX INFO: renamed from: F */
    public boolean m23508F() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_sp_show_naving_vector_expand", true);
    }

    /* JADX INFO: renamed from: G */
    public int m23509G() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_NAVI_VOICE_MODE", 0);
    }

    /* JADX INFO: renamed from: H */
    public boolean m23510H() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_NAVI_AUTO_LEVEL", true);
    }

    /* JADX INFO: renamed from: I */
    public boolean m23511I() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_navi_bt_guide_showed_2", false);
    }

    /* JADX INFO: renamed from: J */
    public boolean m23512J() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_is_clicked_toolbox_setting_item", false);
    }

    /* JADX INFO: renamed from: K */
    public boolean m23513K() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_day_night_guide_has_show", false);
    }

    /* JADX INFO: renamed from: L */
    public boolean m23514L() {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public boolean m23515M() {
        return true;
    }

    /* JADX INFO: renamed from: N */
    public boolean m23516N() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_FIRST_ITS_ON", true);
    }

    /* JADX INFO: renamed from: O */
    public boolean m23517O() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_SHOW_LOCATION_SHARE_BTN_NEW_TAG", true);
    }

    /* JADX INFO: renamed from: P */
    public boolean m23518P() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_SHOW_MORE_BTN_NEW_TAG", false);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m23519Q() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_NAVI_REAL_HISTORY_ITS", true);
    }

    /* JADX INFO: renamed from: R */
    public boolean m23520R() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_ORITATION_BTN_NEW_TAG", true);
    }

    /* JADX INFO: renamed from: S */
    public boolean m23521S() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_NAVI_SHOW_PHONE_STATE_DECLARE", true);
    }

    /* JADX INFO: renamed from: T */
    public boolean m23522T() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_NAVI_PLAY_BACKGROUND_SPEAK", true);
    }

    /* JADX INFO: renamed from: U */
    public boolean m23523U() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_navi_p_v_w_c", false);
    }

    /* JADX INFO: renamed from: V */
    public boolean m23524V() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_rg_float_show_open_guide", false);
    }

    /* JADX INFO: renamed from: W */
    public boolean m23525W() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_ROADCOND_ON_OFF", false);
    }

    /* JADX INFO: renamed from: X */
    public boolean m23526X() {
        if (C5044f.m23195c().f24119c.f24260H) {
            C7269i0 c7269i0 = this.f24642a;
            if (c7269i0 == null) {
                return true;
            }
            return c7269i0.m38137a("motor_bn_s_b_open", true);
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e("MotorPreferenceManager", "scenic_broadcast cloud close");
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m23527Y() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_nav_weather_btn_tips_has_show", false);
    }

    /* JADX INFO: renamed from: Z */
    public boolean m23528Z() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_VOICE_BTN_NEW_TAG", false);
    }

    /* JADX INFO: renamed from: a */
    public int m23531a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MotorPreferenceManager", "getIsShowMapSwitch: " + z10);
        }
        if (z10) {
            return m23499o0();
        }
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 1;
        }
        boolean zM38136a = c7269i0.m38136a("motor_NAVI_SHOW_NEW_MAP_SWITCH");
        C7269i0 c7269i1 = this.f24642a;
        if (zM38136a) {
            return c7269i1.m38131a("motor_NAVI_SHOW_NEW_MAP_SWITCH", 3);
        }
        int iM38131a = c7269i1.m38131a("motor_NAVI_SHOW_MAP_SWITCH", 1);
        if (C5032a.m23099b().m23105a("NAVI_SUPPORT_DEFAULT_ARC_CONDITION", true)) {
            return iM38131a == 0 ? 0 : 3;
        }
        return iM38131a;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m23540a0() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23548b(String str, boolean z10) {
        LogUtil.m37974e("MotorPreferenceManager", "getFirstGuide-> key: " + str + ", defaultValue: " + z10);
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            LogUtil.m37974e("MotorPreferenceManager", "getFirstGuide-> mPreferenceHelper == null, return false!");
            return z10;
        }
        String strTrim = c7269i0.m38134a("motor_BN_FIRST_GUIDE", "").trim();
        if (!C7283p0.m38228d(strTrim)) {
            try {
                boolean zOptBoolean = new JSONObject(strTrim).optBoolean(str, z10);
                if (!LogUtil.LOGGABLE) {
                    return zOptBoolean;
                }
                LogUtil.m37974e("MotorPreferenceManager", "getFirstGuide-> firstGuideStr= " + strTrim + ", value= " + zOptBoolean + ", defaultValue= " + z10);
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
    public boolean m23549b0() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m23554c(String str, boolean z10) {
        if (this.f24642a == null) {
            return false;
        }
        return this.f24642a.m38144b("motor_" + str, z10);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m23555c0() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m23560d(String str, boolean z10) {
        LogUtil.m37974e("MotorPreferenceManager", "saveFirstGuide-> key: " + str + ", value: " + z10);
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            LogUtil.m37974e("MotorPreferenceManager", "saveFirstGuide-> mPreferenceHelper == null, return false!");
            return false;
        }
        String strTrim = c7269i0.m38134a("motor_BN_FIRST_GUIDE", "").trim();
        try {
            JSONObject jSONObject = C7283p0.m38228d(strTrim) ? new JSONObject() : new JSONObject(strTrim);
            jSONObject.put(str, z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorPreferenceManager", "saveFirstGuide-> firstGuideStr= " + strTrim + ", mJsonObj= " + jSONObject);
            }
            this.f24642a.m38143b("motor_BN_FIRST_GUIDE", jSONObject.toString());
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
    public void m23561d0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_navi_bt_guide_showed_2", true);
    }

    /* JADX INFO: renamed from: e */
    public void m23564e(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_FIRST_CAR_LOGO_GUIDE", z10);
    }

    /* JADX INFO: renamed from: e0 */
    public void m23565e0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_day_night_guide_has_show", true);
    }

    /* JADX INFO: renamed from: f */
    public void m23568f(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_FIRST_ITS_ON", z10);
    }

    /* JADX INFO: renamed from: f0 */
    public void m23569f0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_nav_dest_park_switch_clicked", true);
    }

    /* JADX INFO: renamed from: g */
    public void m23572g(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_FIRST_VOICE_GUIDE", z10);
    }

    /* JADX INFO: renamed from: g0 */
    public void m23573g0() {
    }

    /* JADX INFO: renamed from: h */
    public void m23574h(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 2 || i10 == 3) {
            c7269i0.m38141b("motor_NAVI_LAST_QUIET_MODE", i10);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m23577h0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_ORITATION_BTN_NEW_TAG", false);
    }

    /* JADX INFO: renamed from: i */
    public boolean m23580i() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_FIRST_VOICE_GUIDE", false);
    }

    /* JADX INFO: renamed from: i0 */
    public void m23581i0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_rg_float_show_open_guide", true);
    }

    /* JADX INFO: renamed from: j */
    public void m23582j(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        if (1 == i10 || 2 == i10 || 3 == i10) {
            c7269i0.m38141b("motor_NAVI_MODE_DAY_AND_NIGHT", i10);
            C4547a.getInstance().m20138c(i10);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m23585j0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return this.f24642a.m38141b("motor_service_area_tip_display_count", c7269i0.m38131a("motor_service_area_tip_display_count", 0) + 1);
    }

    /* JADX INFO: renamed from: k */
    public boolean m23587k() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_VOICE_RECOMMEN_HAS_CLICKED", false);
    }

    /* JADX INFO: renamed from: k0 */
    public void m23589k0() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_nav_weather_btn_tips_has_show", true);
    }

    /* JADX INFO: renamed from: l */
    public boolean m23592l(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        if (!c7269i0.m38141b("motor_NAVI_TTS_PLAY_MODE", i10)) {
            return true;
        }
        f24641b = i10;
        return true;
    }

    /* JADX INFO: renamed from: l0 */
    public void m23593l0() {
    }

    /* JADX INFO: renamed from: m */
    public void m23595m(int i10) {
        if (this.f24642a == null) {
            return;
        }
        if (i10 == 0 || 1 == i10 || 2 == i10) {
            boolean zM21675b = EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b();
            C7269i0 c7269i0 = this.f24642a;
            if (zM21675b) {
                c7269i0.m38141b("motor_NAVI_POWER_SAVE_MODE", i10);
            } else {
                c7269i0.m38141b("motor_NAVI_POWER_SAVE_MODE", 2);
            }
            BNPowerSaver.getInstance().m20124a(i10);
            C5231f.m24805o().mo24782a(i10);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m23597m0() {
    }

    /* JADX INFO: renamed from: n */
    public int m23598n() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("motor_navi_map_mode", 1);
    }

    /* JADX INFO: renamed from: n0 */
    public void m23601n0() {
    }

    /* JADX INFO: renamed from: o */
    public boolean m23604o(boolean z10) {
        if (this.f24642a == null) {
            return false;
        }
        if (!z10) {
            m23536a(0, "");
        }
        this.f24642a.m38144b("motor_plate_limit_open", z10);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public int m23605p() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("motor_NAVI_MODE_DAY_AND_NIGHT", 1);
    }

    /* JADX INFO: renamed from: q */
    public boolean m23610q(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b("motor_SIMPLE_GUIDE_MODE", i10);
    }

    /* JADX INFO: renamed from: r */
    public void m23612r(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 0 || i10 == 2 || i10 == 1 || i10 == 3) {
            c7269i0.m38141b("motor_NAVI_VOICE_MODE", i10);
        }
    }

    /* JADX INFO: renamed from: s */
    public String m23614s() {
        C7269i0 c7269i0 = this.f24642a;
        return c7269i0 == null ? "" : c7269i0.m38134a("motor_motor_displacement", "");
    }

    /* JADX INFO: renamed from: t */
    public int m23616t() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_motor_plate_type", 0);
    }

    /* JADX INFO: renamed from: u */
    public int m23618u() {
        int i10 = f24641b;
        if (i10 > -1) {
            return i10;
        }
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        int iM38131a = c7269i0.m38131a("motor_NAVI_TTS_PLAY_MODE", 0);
        f24641b = iM38131a;
        return iM38131a;
    }

    /* JADX INFO: renamed from: v */
    public int m23620v() {
        C7269i0 c7269i0;
        return (!EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b() || (c7269i0 = this.f24642a) == null || c7269i0.m38131a("motor_NAVI_POWER_SAVE_MODE", 2) == 2) ? 2 : 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m23623w() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("motor_sp_show_naving_real_enlargement", true);
    }

    /* JADX INFO: renamed from: x */
    public int m23624x() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 3;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_RP_NET_MODE_MOTOR, 1);
    }

    /* JADX INFO: renamed from: y */
    public boolean m23627y(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38144b("motor_sp_show_naving_vector_expand", z10);
    }

    /* JADX INFO: renamed from: z */
    public int m23628z() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_charge_prefer", 1);
    }

    /* JADX INFO: renamed from: e */
    public void m23563e(int i10) {
    }

    /* JADX INFO: renamed from: f */
    public void m23567f(int i10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public int m23570g() {
        return C4820j.m21708c() ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    public int m23562e() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m23566f() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m23571g(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("motor_NAVI_SHOW_NEW_MAP_SWITCH", i10);
    }

    /* JADX INFO: renamed from: A */
    public void m23503A(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_REAL_HISTORY_ITS", z10);
    }

    /* JADX INFO: renamed from: i */
    public void m23578i(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("motor_navi_map_mode", i10);
    }

    /* JADX INFO: renamed from: k */
    public boolean m23588k(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b("motor_NAVI_IS_SHOW_DRIVING_HABIT", z10);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void m23600n(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_SHOW_PHONE_STATE_DECLARE", z10);
    }

    /* JADX INFO: renamed from: p */
    public void m23607p(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_PLAY_BACKGROUND_SPEAK", z10);
    }

    /* JADX INFO: renamed from: q */
    public void m23609q(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_navi_p_v_w_c", z10);
    }

    /* JADX INFO: renamed from: t */
    public void m23617t(boolean z10) {
        m23599n(z10 ? 2 : 3);
    }

    /* JADX INFO: renamed from: w */
    public void m23622w(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_bn_s_b_open", z10);
    }

    /* JADX INFO: renamed from: y */
    public int m23626y() {
        return 1;
    }

    /* JADX INFO: renamed from: s */
    public boolean m23615s(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38144b("motor_sp_show_naving_real_enlargement", z10);
    }

    /* JADX INFO: renamed from: x */
    public void m23625x(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_SHOW_CAR_LOGO_TO_END", z10);
    }

    /* JADX INFO: renamed from: z */
    public void m23629z(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_VOICE_BTN_NEW_TAG", z10);
    }

    /* JADX INFO: renamed from: i */
    public void m23579i(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_VOICE_RECOMMEN_HAS_CLICKED", z10);
    }

    /* JADX INFO: renamed from: k */
    public void m23586k(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 != null) {
            c7269i0.m38141b("motor_plate_guide_show_times", i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m23599n(int i10) {
    }

    /* JADX INFO: renamed from: p */
    public void m23606p(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("motor_NAVI_SORT_DRIVING_HABIT_VALUE", i10);
    }

    /* JADX INFO: renamed from: q */
    public int m23608q() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_navi_orientation_changed_dialog_show_count", 0);
    }

    /* JADX INFO: renamed from: l */
    public int m23590l() {
        return m23531a(false);
    }

    /* JADX INFO: renamed from: h */
    public boolean m23576h() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("motor_NAVI_DIY_VOICE_MODE_OPEN", false);
    }

    /* JADX INFO: renamed from: l */
    public void m23591l(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_SHOW_LOCATION_SHARE_BTN_NEW_TAG", z10);
    }

    /* JADX INFO: renamed from: h */
    public void m23575h(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_FIRST_VOICE_NOTIFY_GUIDE", z10);
    }

    /* JADX INFO: renamed from: u */
    public void m23619u(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_ROADCOND_ON_OFF", z10);
    }

    /* JADX INFO: renamed from: o */
    public int m23602o() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a("motor_motor_type", 2);
    }

    /* JADX INFO: renamed from: o */
    public void m23603o(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("motor_charge_prefer", i10);
    }

    /* JADX INFO: renamed from: r */
    public void m23613r(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_PARK_SEARCH", z10);
    }

    /* JADX INFO: renamed from: r */
    public String m23611r() {
        C7269i0 c7269i0 = this.f24642a;
        return c7269i0 == null ? "" : c7269i0.m38134a("motor_motor_plate", "");
    }

    /* JADX INFO: renamed from: v */
    public void m23621v(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_SAVE_PARKING_SWITCH", z10);
    }

    /* JADX INFO: renamed from: c */
    public int m23550c() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("motor_NAVI_DEFAULT_SORT_VALUE", 1);
    }

    /* JADX INFO: renamed from: c */
    public void m23551c(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("motor_NAVI_DEFAULT_SORT_VALUE", i10);
    }

    /* JADX INFO: renamed from: j */
    public void m23583j(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_rr_is_show_broadcast_content_setting_page", z10);
    }

    /* JADX INFO: renamed from: c */
    public void m23553c(boolean z10) {
    }

    /* JADX INFO: renamed from: j */
    public boolean m23584j() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m23552c(String str) {
        if (this.f24642a == null) {
            return;
        }
        this.f24642a.m38145c("motor_" + str);
    }

    /* JADX INFO: renamed from: m */
    public int m23594m() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a("motor_NAVI_LAST_QUIET_MODE", 2);
    }

    /* JADX INFO: renamed from: m */
    public void m23596m(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_SHOW_MORE_BTN_NEW_TAG", z10);
    }

    /* JADX INFO: renamed from: a */
    public void m23535a(long j10) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m23537a(String str) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38136a("motor_" + str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23536a(int i10, String str) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38141b("motor_local.count.time", i10);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f24642a.m38143b("motor_local.count.title", str);
    }

    /* JADX INFO: renamed from: a */
    public void m23534a() {
        if (this.f24642a == null) {
            return;
        }
        this.f24642a.m38141b("motor_navi_orientation_changed_dialog_show_count", m23608q() + 1);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23538a(String str, int i10, int i11, String str2) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38143b("motor_motor_plate", str);
        this.f24642a.m38141b("motor_motor_plate_type", i10);
        this.f24642a.m38141b("motor_motor_type", i11);
        this.f24642a.m38143b("motor_motor_displacement", str2);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public int m23529a(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        return c7269i0 == null ? i10 : c7269i0.m38131a("motor_last_calc_preference", i10);
    }

    /* JADX INFO: renamed from: a */
    public String m23533a(String str, String str2) {
        if (this.f24642a == null) {
            return str2;
        }
        return this.f24642a.m38134a("motor_" + str, str2);
    }

    /* JADX INFO: renamed from: a */
    public int m23530a(String str, int i10) {
        if (this.f24642a == null) {
            return i10;
        }
        return this.f24642a.m38131a("motor_" + str, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23539a(String str, boolean z10) {
        if (this.f24642a == null) {
            return z10;
        }
        return this.f24642a.m38137a("motor_" + str, z10);
    }

    /* JADX INFO: renamed from: a */
    public long m23532a(String str, long j10) {
        if (this.f24642a == null) {
            return j10;
        }
        return this.f24642a.m38132a("motor_" + str, j10);
    }

    /* JADX INFO: renamed from: b */
    public void m23543b(int i10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("motor_nav_b_c_t", i10);
    }

    /* JADX INFO: renamed from: b */
    public int m23541b() {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("motor_nav_b_c_t", 0);
    }

    /* JADX INFO: renamed from: b */
    public void m23544b(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_AUTO_LEVEL", z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m23547b(String str, String str2) {
        if (this.f24642a == null) {
            return false;
        }
        return this.f24642a.m38143b("motor_" + str, str2);
    }

    /* JADX INFO: renamed from: d */
    public void m23557d(int i10) {
    }

    /* JADX INFO: renamed from: d */
    public void m23559d(boolean z10) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("motor_NAVI_DIY_VOICE_MODE_OPEN", z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m23545b(String str, int i10) {
        if (this.f24642a == null) {
            return false;
        }
        return this.f24642a.m38141b("motor_" + str, i10);
    }

    /* JADX INFO: renamed from: d */
    public long m23556d() {
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public void m23558d(String str) {
        C7269i0 c7269i0 = this.f24642a;
        if (c7269i0 != null) {
            c7269i0.m38143b("motor_navi_vdr_low_notif_SHOW_DATE", str);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m23546b(String str, long j10) {
        if (this.f24642a == null) {
            return false;
        }
        return this.f24642a.m38142b("motor_" + str, j10);
    }

    /* JADX INFO: renamed from: b */
    public String m23542b(String str) {
        return "motor_" + str;
    }
}
