package com.baidu.navisdk.p159ui.routeguide.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.abtest.model.C4940i;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.p163ar.C6732a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5434b;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5885b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.hjq.permissions.Permission;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7050b {

    /* JADX INFO: renamed from: a */
    private static final C4723c f34326a = new C4723c();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.b$a */
    public class a implements C7289s0.b {
        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            if (i10 == 3008) {
                if (!z10) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有蓝牙权限，请打开后重试");
                } else {
                    C4665a.m20958c().m20961b().startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m37580a(int i10) {
        switch (i10) {
            case 1:
                return "小度";
            case 2:
                return "码表";
            case 3:
                return "区间测速";
            case 4:
                return "主辅路";
            case 5:
                return "桥上桥下";
            case 6:
                return "导航保障";
            case 7:
                return "行程分享";
            case 8:
                return "UGC";
            case 9:
                return "moss";
            case 10:
                return "景区播报";
            case 11:
                return " 路况开关";
            case 12:
                return "播报模式";
            case 13:
            case 20:
            case 28:
            case 29:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 49:
            default:
                return "按钮:" + i10;
            case 14:
                return "路线刷新";
            case 15:
                return "离转正";
            case 16:
                return "放大缩小";
            case 17:
                return "导航设置";
            case 18:
                return "天气面板";
            case 19:
                return "服务器面板";
            case 21:
                return "天气";
            case 22:
                return "全览";
            case 23:
                return "路况条";
            case 24:
                return "mini 小窗";
            case 25:
                return "车道级双图";
            case 26:
                return "退出车道级";
            case 27:
                return "voiceAid";
            case 30:
                return "新能源充电站";
            case 31:
                return "AR切到经典导航";
            case 32:
                return "AR横竖屏切换";
            case 33:
                return "AR全屏分屏切换";
            case 34:
                return "AR退出导航";
            case 40:
                return "固定按钮集";
            case 41:
                return "动态按钮集";
            case 42:
                return "智能高速速度面板";
            case 43:
                return "智能高速区间测速面板";
            case 46:
                return "智能车位信息面板";
            case 47:
                return "新能源充电站面板";
            case 48:
                return "3d区间测速面板";
            case 50:
                return "普通车位信息面板";
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m37584b(boolean z10) {
        if (z10) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_height);
        }
        return C6378a.f29433a.m31110k() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_eta_height) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_btn_collect_view_height) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_height_land);
    }

    /* JADX INFO: renamed from: c */
    public static String m37591c(int i10) {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(4, i10, bundle);
        String string = bundle.getString("usWayRoadName");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "getSpeakAfterCal speak = " + string + " bundle = " + bundle);
        }
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static void m37594d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "setInitHDMapModeToRGEngine: ");
        }
        boolean z11 = false;
        boolean z12 = BNCommSettingManager.getInstance().isHdNaviEnable() && m37613u();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "setInitHDMapModeToRGEngine: " + z12 + ",isMockGuide: " + C7255b0.m38005s() + SystemInfoUtil.COMMA + C5044f.m23195c().f24096H.f24435c);
        }
        boolean zM38005s = C7255b0.m38005s();
        if (zM38005s && BNSettingManager.getBoolean(SettingParams.Key.MOCK_NAVI_SUPPORT_HD_NAVI, false)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNProNaviInnerUtil", "setInitHDMapModeToRGEngine: MOCK_NAVI_SUPPORT_HD_NAVI");
            }
            zM38005s = false;
        }
        if (!z10 && !zM38005s && !C5044f.m23195c().f24096H.f24435c) {
            z11 = z12;
        }
        BNRouteGuider.getInstance().setHdLaneMapMode(z11);
    }

    /* JADX INFO: renamed from: e */
    public static void m37597e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "setInitNormalHDMapModeToRGEngine: isArNavi = " + z10);
        }
        boolean zM37613u = m37613u();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "setInitNormalHDMapModeToRGEngine: isSupportHDHdLaneMapMode = " + zM37613u + ",isMockGuide: " + C7255b0.m38005s() + SystemInfoUtil.COMMA + C5044f.m23195c().f24108T.f24380b + SystemInfoUtil.COMMA + C4940i.m22613v());
        }
        boolean zM38005s = C7255b0.m38005s();
        if (zM38005s && enumC7268i.m38120d() && enumC7268i.m38117c()) {
            zM38005s = false;
        }
        if (zM38005s || C5044f.m23195c().f24108T.f24380b || !EnumC4802b.FUNC_NORMAL_HD_NAVI_SETTING_ITEM.m21675b() || !C4940i.m22613v()) {
            zM37613u = false;
        }
        BNRouteGuider.getInstance().setCommonRoadHDLaneMapMode(z10 ? false : zM37613u);
    }

    /* JADX INFO: renamed from: f */
    public static int m37598f() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_80dp);
    }

    /* JADX INFO: renamed from: g */
    public static int m37599g() {
        return m37596e() - (m37585b(false, C6378a.f29433a.m31110k()) * 2);
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC5885b m37600h() {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null) {
            return c7008cM34236m.m37252h();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static int m37601i() {
        C5252h c5252hM34240q = C6784b.m34169g0().m34240q();
        if (c5252hM34240q == null) {
            return 15;
        }
        c5252hM34240q.m24975g();
        return 15;
    }

    /* JADX INFO: renamed from: j */
    public static C4723c m37602j() {
        C6732a c6732aM37242a;
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        return (c7008cM34236m == null || (c6732aM37242a = c7008cM34236m.m37242a(false)) == null || !c6732aM37242a.mo21337c()) ? f34326a : c6732aM37242a.mo21341b();
    }

    /* JADX INFO: renamed from: k */
    public static int m37603k() {
        return C6378a.f29433a.m31089a() - m37604l();
    }

    /* JADX INFO: renamed from: l */
    public static int m37604l() {
        return m37605m() + (C6784b.m34169g0().m34244u().mo21352h() ? ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c()) : 0);
    }

    /* JADX INFO: renamed from: m */
    public static int m37605m() {
        return C5121a.m23683e().m23694d() + C7080b.m37804d(C4662R.dimen.navi_dimens_10dp);
    }

    /* JADX INFO: renamed from: n */
    public static int m37606n() {
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_control_panel_btn_height_new);
    }

    /* JADX INFO: renamed from: o */
    public static int m37607o() {
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_width);
    }

    /* JADX INFO: renamed from: p */
    public static int m37608p() {
        return ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
    }

    /* JADX INFO: renamed from: q */
    public static boolean m37609q() {
        C7008c c7008cM34236m;
        C6732a c6732aM37242a;
        return m37612t() && (c7008cM34236m = C6784b.m34169g0().m34236m()) != null && (c6732aM37242a = c7008cM34236m.m37242a(false)) != null && c6732aM37242a.mo21337c();
    }

    /* JADX INFO: renamed from: r */
    public static boolean m37610r() {
        C6732a c6732aM37242a;
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        return (c7008cM34236m == null || (c6732aM37242a = c7008cM34236m.m37242a(false)) == null || !c6732aM37242a.mo21337c()) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m37611s() {
        C6732a c6732aM37242a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "isDefaultGuidePanelMode isIndoorParkNavi:" + C6813d.m34556K().m34633l() + ",getSimpleGuideMode:" + BNCommSettingManager.getInstance().getSimpleGuideMode() + "isEnable:" + EnumC4802b.FUNC_SIMPLE_GUIDE_MODE.m21675b());
        }
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null && (c6732aM37242a = c7008cM34236m.m37242a(false)) != null && c6732aM37242a.mo21337c()) {
            return false;
        }
        if (!C6813d.m34556K().m34633l()) {
            return true;
        }
        C6378a c6378a = C6378a.f29433a;
        return c6378a.m31110k() && !c6378a.m31112m();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m37612t() {
        return true;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m37613u() {
        return true;
    }

    /* JADX INFO: renamed from: v */
    public static void m37614v() {
        m37594d(false);
    }

    /* JADX INFO: renamed from: w */
    public static void m37615w() {
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getFirstRouteGuideInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "isFirstDataOk --> getFirstRouteGuideInfo bundle = " + bundle);
        }
        C6929b0.m36405D().m36415a(bundle);
        C7054f.f34366a.m37680a(C6784b.m34169g0().m34233j(), "RGRouteGuideService", 600015, bundle);
    }

    /* JADX INFO: renamed from: b */
    public static int m37585b(boolean z10, boolean z11) {
        if (z11) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left);
    }

    /* JADX INFO: renamed from: c */
    public static void m37592c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNProNaviInnerUtil", "initOpenOneMapModeToMap: " + z10);
        }
        BNMapController.getInstance().setOpenOneMapMode(!z10);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5434b m37587b() {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null) {
            return c7008cM34236m.m37248d();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C4723c m37586b(int i10) {
        C6732a c6732aM37242a;
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null && i10 == 2 && (c6732aM37242a = c7008cM34236m.m37242a(false)) != null && c6732aM37242a.mo21337c()) {
            return c6732aM37242a.mo21341b();
        }
        return f34326a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5954b m37590c() {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null) {
            return c7008cM34236m.m37244b(true);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m37589c(boolean z10, boolean z11) {
        if (!z10 && z11) {
            return C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_multi_route_tab_height);
        }
        return C7080b.m37805e(C4662R.dimen.nsdk_rg_multi_route_height);
    }

    /* JADX INFO: renamed from: c */
    public static int m37588c(C5978b c5978b) {
        C5548c c5548c;
        if (c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || !c5548c.m27099k()) {
            return 0;
        }
        return m37589c(true, c5978b.m26182G());
    }

    /* JADX INFO: renamed from: b */
    public static int m37583b(C5978b c5978b) {
        C5548c c5548c;
        if (c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || !c5548c.m27099k()) {
            return 0;
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37582a(String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e("BNProNaviInnerUtil", "exitNormalAndHDNavi: " + str);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m37578a(boolean z10, boolean z11) {
        if (z11) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_left_panel_margin_left) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left);
    }

    /* JADX INFO: renamed from: d */
    public static int m37593d() {
        if (m37595d(m37602j().f22389c)) {
            return 1;
        }
        return BNCommSettingManager.getInstance().getFloatMode();
    }

    /* JADX INFO: renamed from: a */
    public static int m37573a(Activity activity) {
        int iM31099d = C6378a.f29433a.m31099d();
        return C6784b.m34169g0().m34244u().mo21352h() ? iM31099d + ScreenUtil.getInstance().getStatusBarHeight(activity) : iM31099d;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m37595d(int i10) {
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: a */
    public static long m37579a() {
        return 10000L;
    }

    /* JADX INFO: renamed from: a */
    public static int m37576a(boolean z10) {
        C6732a c6732aM37242a;
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m == null || (c6732aM37242a = c7008cM34236m.m37242a(false)) == null || !c6732aM37242a.mo21337c()) {
            return 0;
        }
        return c6732aM37242a.mo21336a(z10);
    }

    /* JADX INFO: renamed from: a */
    public static int m37577a(boolean z10, C4723c c4723c) {
        if (c4723c == null) {
            c4723c = m37602j();
        }
        if (c4723c == null || c4723c.f22389c != 2) {
            return 0;
        }
        return z10 ? c4723c.f22390d : c4723c.f22391e;
    }

    /* JADX INFO: renamed from: a */
    public static int m37575a(C5978b c5978b, boolean z10) {
        C5548c c5548c;
        if (c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || !c5548c.m27099k()) {
            return 0;
        }
        return m37589c(z10, c5978b.m26182G());
    }

    /* JADX INFO: renamed from: a */
    public static int m37574a(C5978b c5978b) {
        if (c5978b == null || ((C5612w) c5978b.mo25969c(C5612w.class)).m27363f() != 3) {
            return 0;
        }
        return C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_tab_extra_margin_bottom_arc_road);
    }

    /* JADX INFO: renamed from: e */
    public static int m37596e() {
        if (C6378a.f29433a.m31110k()) {
            return JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31117c());
        }
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_land_left_panel_width_new);
    }

    /* JADX INFO: renamed from: a */
    public static void m37581a(Context context) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNProNaviInnerUtil", "startBluetoothSetting->");
        }
        if (Build.VERSION.SDK_INT >= 31 && context.checkSelfPermission(Permission.BLUETOOTH_CONNECT) != 0) {
            C7289s0.m38274b().m38276a(3008, new a());
        } else {
            C4665a.m20958c().m20961b().startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
        }
    }
}
