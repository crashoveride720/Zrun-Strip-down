package com.baidu.navisdk.module.pronavi.model;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.constant.C5236a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5252h {

    /* JADX INFO: renamed from: a */
    private int f25655a = 1;

    /* JADX INFO: renamed from: b */
    private int f25656b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f25657c = false;

    /* JADX INFO: renamed from: d */
    private int f25658d = -1;

    /* JADX INFO: renamed from: e */
    private int f25659e = 1;

    /* JADX INFO: renamed from: f */
    private int f25660f = 1;

    /* JADX INFO: renamed from: g */
    private boolean f25661g = false;

    /* JADX INFO: renamed from: h */
    private boolean f25662h = false;

    /* JADX INFO: renamed from: i */
    private boolean f25663i = true;

    /* JADX INFO: renamed from: j */
    private boolean f25664j = true;

    /* JADX INFO: renamed from: k */
    private String f25665k = null;

    /* JADX INFO: renamed from: l */
    public int f25666l = 2;

    /* JADX INFO: renamed from: m */
    private int f25667m = 2;

    /* JADX INFO: renamed from: n */
    private RoutePlanNode f25668n = null;

    /* JADX INFO: renamed from: o */
    private RoutePlanNode f25669o = null;

    /* JADX INFO: renamed from: p */
    public int[] f25670p = C5236a.f25543a;

    /* JADX INFO: renamed from: a */
    public void m24966a(Bundle bundle, Context context) {
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNavigatorModel", "parseConfig: configParams = null");
                enumC7268i.m38109a("parseConfig: configParams = null", new Throwable(), enumC7268i.m38120d());
                return;
            }
            return;
        }
        this.f25664j = bundle.getBoolean(BNaviCommonParams.ProGuideKey.IS_SUPPORT_FULL_SCREEN, true);
        this.f25655a = bundle.getInt("page_from_vehicle", 1);
        this.f25656b = bundle.getInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE, 0);
        this.f25657c = bundle.getBoolean("page_from_car_link", false);
        this.f25658d = bundle.getInt("car_link_type", 0);
        if (bundle.getBoolean("page_from_hicar", false)) {
            this.f25657c = true;
            this.f25658d = 1;
        }
        int i10 = bundle.getInt("page_from_scene", 1);
        if (this.f25657c) {
            this.f25659e = 2;
            this.f25664j = false;
        } else {
            this.f25659e = i10;
        }
        this.f25660f = this.f25659e;
        if (this.f25656b == 1) {
            this.f25660f = 7;
            this.f25659e = 7;
        }
        this.f25662h = bundle.getString("src_open_api") != null && bundle.getString("src_open_api").equals("huawei.hagservice.onestepreturn");
        String string = bundle.getString("pronav_from_page");
        if ("from_light_navi".equals(string) || "from_moss".equals(string)) {
            this.f25663i = false;
        }
        C5232a.f25529g = (RoutePlanNode) bundle.getSerializable("end_node");
        C5232a.f25523a = bundle.getInt("routeguide_view_mode");
        C5232a.f25524b = bundle.getInt("calroute_done");
        C5232a.f25525c = bundle.getInt("start_x");
        C5232a.f25526d = bundle.getInt("start_y");
        C5232a.f25527e = bundle.getInt("end_x");
        C5232a.f25528f = bundle.getInt("end_y");
        C5232a.f25530h = bundle.getString("start_name");
        C5232a.f25531i = bundle.getString("end_name");
        C5232a.f25532j = bundle.getInt("locate_mode");
        C5232a.f25538p = bundle.getInt("from_page_type", 0);
        C5232a.f25539q = bundle.getBoolean("from_baidumap", false);
        C5232a.f25540r = bundle.getString("source_page", "");
        C5232a.f25541s = bundle.getBoolean("forbids_configuration_change", false);
        if (bundle.containsKey("show_fullview")) {
            C5232a.f25536n = bundle.getBoolean("show_fullview");
        } else {
            C5232a.f25536n = true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNavigatorModel", "pRGLocateMode = " + C5232a.f25532j + ", pRGShowFullview=" + C5232a.f25536n + ", BNavConfig.pPageFrom= " + C5232a.f25538p);
        }
        if (C5232a.f25538p == 6) {
            C4667c.m21096b().m21099a(14, 12);
        }
        if (bundle.containsKey("menu_type")) {
            C5232a.f25533k = bundle.getInt("menu_type");
        }
        if (bundle.containsKey("net_refresh")) {
            C5232a.f25534l = bundle.getBoolean("net_refresh");
        }
        if (bundle.containsKey("road_condition")) {
            C5232a.f25535m = bundle.getBoolean("road_condition");
        }
        if (bundle.containsKey("selected_route_mrsl")) {
            C5232a.f25537o = bundle.getString("selected_route_mrsl");
        } else {
            C5232a.f25537o = null;
        }
        C5232a.f25542t = BNRoutePlaner.getInstance().m20494d() == 39;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNavigatorModel", C5232a.f25533k + ", isVTN=" + C5232a.f25542t);
        }
        this.f25665k = bundle.getString("oa_ext", null);
        this.f25666l = bundle.getInt("pro_navi_model", 2);
        if (C7255b0.m38005s()) {
            this.f25666l = 2;
        }
        this.f25667m = this.f25666l;
        if (bundle.containsKey("b4nav_last_time_calc_dest_uid")) {
            String string2 = bundle.getString("b4nav_last_time_calc_dest_uid");
            if (!TextUtils.isEmpty(string2)) {
                RoutePlanNode routePlanNode = new RoutePlanNode();
                this.f25668n = routePlanNode;
                routePlanNode.setUID(string2);
                this.f25668n.setGeoPoint(new GeoPoint(bundle.getInt("b4nav_last_time_calc_dest_point_x"), bundle.getInt("b4nav_last_time_calc_dest_point_y")));
                this.f25668n.setName(bundle.getString("b4nav_last_time_calc_dest_name"));
            }
        }
        if (bundle.containsKey("b4nav_latest_calc_dest_uid")) {
            String string3 = bundle.getString("b4nav_latest_calc_dest_uid");
            if (TextUtils.isEmpty(string3)) {
                return;
            }
            RoutePlanNode routePlanNode2 = new RoutePlanNode();
            this.f25669o = routePlanNode2;
            routePlanNode2.setUID(string3);
            this.f25669o.setGeoPoint(new GeoPoint(bundle.getInt("b4nav_latest_calc_dest_point_x"), bundle.getInt("b4nav_latest_calc_dest_point_y")));
            this.f25669o.setName(bundle.getString("b4nav_latest_calc_dest_name"));
        }
    }

    /* JADX INFO: renamed from: b */
    public RoutePlanNode m24969b() {
        return this.f25669o;
    }

    /* JADX INFO: renamed from: c */
    public String m24971c() {
        return this.f25665k;
    }

    /* JADX INFO: renamed from: d */
    public int m24972d() {
        return this.f25659e;
    }

    /* JADX INFO: renamed from: e */
    public int m24973e() {
        return this.f25660f;
    }

    /* JADX INFO: renamed from: f */
    public int m24974f() {
        return this.f25656b;
    }

    /* JADX INFO: renamed from: g */
    public int m24975g() {
        return this.f25655a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m24976h() {
        return this.f25667m == 4;
    }

    /* JADX INFO: renamed from: i */
    public boolean m24977i() {
        return this.f25657c;
    }

    /* JADX INFO: renamed from: j */
    public boolean m24978j() {
        return this.f25662h;
    }

    /* JADX INFO: renamed from: k */
    public boolean m24979k() {
        return this.f25657c && this.f25658d == 1;
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public boolean m24980l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m24981m() {
        return this.f25663i;
    }

    /* JADX INFO: renamed from: n */
    public boolean m24982n() {
        return this.f25656b == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m24983o() {
        return this.f25661g;
    }

    /* JADX INFO: renamed from: p */
    public boolean m24984p() {
        return this.f25664j;
    }

    /* JADX INFO: renamed from: q */
    public boolean m24985q() {
        if (C4820j.m21711f() || C4820j.m21712g()) {
            return false;
        }
        return C4623e.f22099f.m20753a().m20751a();
    }

    public String toString() {
        return "BNavigatorModel{mVehicle=" + this.f25655a + ", mSubVehicle=" + this.f25656b + ", isFromCarLink=" + this.f25657c + ", mCarLinkType=" + this.f25658d + ", mSceneType=" + this.f25659e + ", mSceneTypeForStat=" + this.f25660f + ", isOneStepReturn=" + this.f25661g + ", isFromFuYiPing=" + this.f25662h + ", isNeedClearEngine=" + this.f25663i + ", isFullScreen=" + this.f25664j + ", mExt='" + this.f25665k + "', naviMode=" + this.f25666l + ", guideTurnIconIdArray=" + Arrays.toString(this.f25670p) + '}';
    }

    /* JADX INFO: renamed from: b */
    public void m24970b(RoutePlanNode routePlanNode) {
        this.f25669o = routePlanNode;
    }

    /* JADX INFO: renamed from: a */
    public void m24968a(boolean z10) {
        this.f25661g = z10;
    }

    /* JADX INFO: renamed from: a */
    public RoutePlanNode m24965a() {
        return this.f25668n;
    }

    /* JADX INFO: renamed from: a */
    public void m24967a(RoutePlanNode routePlanNode) {
        this.f25668n = routePlanNode;
    }
}
