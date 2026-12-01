package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.l */
/* JADX INFO: loaded from: classes3.dex */
public class C6941l {

    /* JADX INFO: renamed from: d */
    private static boolean f33674d = false;

    /* JADX INFO: renamed from: e */
    public static int f33675e;

    /* JADX INFO: renamed from: f */
    private static final int[] f33676f = {C4662R.string.nsdk_string_rg_nav_direction_north, C4662R.string.nsdk_string_rg_nav_direction_northeast, C4662R.string.nsdk_string_rg_nav_direction_east, C4662R.string.nsdk_string_rg_nav_direction_southeast, C4662R.string.nsdk_string_rg_nav_direction_south, C4662R.string.nsdk_string_rg_nav_direction_southwest, C4662R.string.nsdk_string_rg_nav_direction_west, C4662R.string.nsdk_string_rg_nav_direction_northwest};

    /* JADX INFO: renamed from: g */
    private static C6941l f33677g = null;

    /* JADX INFO: renamed from: a */
    private boolean f33678a = false;

    /* JADX INFO: renamed from: b */
    private boolean f33679b = false;

    /* JADX INFO: renamed from: c */
    private boolean f33680c = false;

    /* JADX INFO: renamed from: b */
    private int m36595b(int i10) {
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_back) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_back;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_branch_center) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_center;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_dest) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_dest;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_front) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_front;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_back) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_back;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_front) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_front;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_side) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_side;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_side_ic) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_side_ic;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_side_main) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_side_main;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_side) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_side;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_back) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_back;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_front) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_front;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_side_ic) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_side_ic;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_side_main) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_side_main;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_branch_left_straight) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_left_straight;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_branch_right_straight) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_right_straight;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_tollgate) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_tollgate;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_2branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_2branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_2branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_2branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_3branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_3branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_3branch_middle) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_3branch_middle;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_left_3branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_3branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_2branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_2branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_2branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_2branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_3branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_3branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_3branch_middle) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_3branch_middle;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_right_3branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_3branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_front_2branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_left_side;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_front_2branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_right_side;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_front_3branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_front_3branch_middle) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_center;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_front_3branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_lf_2branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_lf_2branch_left;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_lf_2branch_right) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_lf_2branch_right;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_rf_2branch_left) {
            return C4662R.drawable.nsdk_drawable_rg_hud_turn_rf_2branch_left;
        }
        return i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_rf_2branch_right ? C4662R.drawable.nsdk_drawable_rg_hud_turn_rf_2branch_right : i10;
    }

    /* JADX INFO: renamed from: d */
    public static void m36596d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHUDDataModel", "setHighWayModel: " + z10);
        }
        f33674d = z10;
    }

    /* JADX INFO: renamed from: f */
    public static C6941l m36597f() {
        if (f33677g == null) {
            f33677g = new C6941l();
        }
        return f33677g;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m36598g() {
        return f33674d;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m36600a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHUDDataModel", "highWayDataToHUD");
        }
        Bundle bundle2 = new Bundle();
        int i10 = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitDirection, -1);
        if (i10 != -1) {
            bundle2.putInt(RouteGuideParams.RGKey.HUDInfo.ExitDirection, i10);
        }
        int i11 = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist);
        if (i11 >= 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey ExitRemainDist");
            }
            bundle2.putInt(RouteGuideParams.RGKey.HUDInfo.EixtRemainDistance, i11);
        }
        String string = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitNextRoadName);
        if (string != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey ExitNextRoad");
            }
            bundle2.putString(RouteGuideParams.RGKey.HUDInfo.ExitNextRoad, string);
        }
        String string2 = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitICCode);
        if (!C7283p0.m38228d(string2)) {
            bundle2.putString(RouteGuideParams.RGKey.HUDInfo.ExitICode, string2);
        }
        String string3 = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitDirectionName);
        if (!C7283p0.m38228d(string3)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey ExitDirectionName");
            }
            bundle2.putString(RouteGuideParams.RGKey.HUDInfo.ExitDirectionName, string3);
        }
        bundle2.putBoolean(RouteGuideParams.RGKey.HUDInfo.HighAlong, bundle.getBoolean(RouteGuideParams.RGKey.HighWayInfo.HideInfo));
        bundle2.putInt(RouteGuideParams.RGKey.HUDInfo.UpdateType, 2);
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public boolean m36606c() {
        return this.f33680c;
    }

    /* JADX INFO: renamed from: e */
    public void m36608e() {
        this.f33678a = false;
        f33674d = false;
        this.f33680c = false;
        f33675e = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m36605c(boolean z10) {
        this.f33680c = z10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m36607d() {
        return this.f33678a;
    }

    /* JADX INFO: renamed from: a */
    public static int m36593a(int i10, int i11) {
        if (i11 <= 0) {
            return 100;
        }
        if (i10 <= 0) {
            return 0;
        }
        if (i10 >= i11) {
            return 100;
        }
        int i12 = (i10 * 100) / i11;
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    /* JADX INFO: renamed from: a */
    public static String m36594a(int i10) {
        if (i10 >= 1000) {
            return String.valueOf(i10 / 1000);
        }
        if (i10 < 50) {
            return String.valueOf(0);
        }
        if (i10 >= 950) {
            return String.valueOf(1);
        }
        if ((i10 + 100) % 100 >= 50) {
            i10 += 50;
        }
        return String.format(Locale.getDefault(), "%.1f", Float.valueOf(i10 / 1000.0f));
    }

    /* JADX INFO: renamed from: a */
    public Bundle m36599a() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getHUDData(bundle);
        Bundle bundle2 = new Bundle();
        int i10 = bundle.getInt(RouteGuideParams.RGKey.HUDInfo.Direction);
        if (i10 > -1) {
            int[] iArr = f33676f;
            if (i10 < iArr.length) {
                bundle2.putString(RouteGuideParams.RGKey.HUDInfo.Direction, JarUtils.getResources().getString(iArr[i10]));
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: a */
    public void m36601a(boolean z10) {
        this.f33679b = z10;
    }

    /* JADX INFO: renamed from: b */
    public void m36603b(boolean z10) {
        this.f33678a = z10;
    }

    /* JADX INFO: renamed from: b */
    public Bundle m36602b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHUDDataModel", "simpleGuideToHUD");
        }
        Bundle bundle2 = new Bundle();
        int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
        if (i10 >= 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey RemainDist");
            }
            bundle2.putInt(RouteGuideParams.RGKey.HUDInfo.RemainDist, i10);
        }
        if (bundle.containsKey("resid")) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey ResId");
            }
            bundle2.putInt(RouteGuideParams.RGKey.HUDInfo.ResId, m36595b(bundle.getInt("resid")));
        }
        if (bundle.containsKey("road_name")) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey RoadName");
            }
            bundle2.putString(RouteGuideParams.RGKey.HUDInfo.NextRoad, bundle.getString("road_name"));
        }
        bundle2.putString(RouteGuideParams.RGKey.HUDInfo.Direction, m36597f().m36599a().getString(RouteGuideParams.RGKey.HUDInfo.Direction));
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey CurRoadName");
            }
            bundle2.putString(RouteGuideParams.RGKey.HUDInfo.CurrentRoad, bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.Straight)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("hud", "containKey Straight");
            }
            bundle2.putBoolean(RouteGuideParams.RGKey.HUDInfo.Straight, bundle.getBoolean(RouteGuideParams.RGKey.SimpleGuideInfo.Straight));
        }
        bundle2.putInt(RouteGuideParams.RGKey.HUDInfo.UpdateType, 1);
        return bundle2;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36604b() {
        return this.f33679b;
    }
}
