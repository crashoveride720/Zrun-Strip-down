package com.baidu.navisdk.p159ui.routeguide.brule.data;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.routepreference.C5271i;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.data.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6792b implements InterfaceC4485c {
    /* JADX INFO: renamed from: a */
    private String m34282a(C5249e c5249e, String str) {
        if (c5249e == null) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "distanceform":
                return c5249e.m24885o() + c5249e.m24886p();
            case "lat":
                return String.valueOf(c5249e.m24882l().getLatitudeE6());
            case "lng":
                return String.valueOf(c5249e.m24882l().getLongitudeE6());
            case "uid":
                return "";
            case "name":
                return c5249e.m24880j();
            case "type":
                return String.valueOf(c5249e.m24889s());
            case "types":
                List<Integer> listM24887q = c5249e.m24887q();
                StringBuilder sb2 = new StringBuilder();
                if (listM24887q != null) {
                    Iterator<Integer> it = listM24887q.iterator();
                    while (it.hasNext()) {
                        sb2.append(m34287a(it.next().intValue()));
                        sb2.append(SystemInfoUtil.COMMA);
                    }
                }
                return sb2.toString();
            case "distance":
                return String.valueOf(c5249e.m24883m());
            case "typesname":
                List<Integer> listM24887q2 = c5249e.m24887q();
                StringBuilder sb3 = new StringBuilder();
                if (listM24887q2 != null) {
                    Iterator<Integer> it2 = listM24887q2.iterator();
                    while (it2.hasNext()) {
                        sb3.append(C5249e.m24845h(it2.next().intValue()));
                        sb3.append(SystemInfoUtil.COMMA);
                    }
                }
                return sb3.toString();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private C5249e m34284b(String str, int i10) {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.equals(str, "toll")) {
            i11 = 1;
        } else if (TextUtils.equals(str, "entry")) {
            i11 = 2;
        } else if (TextUtils.equals(str, "exit")) {
            i11 = 3;
        } else if (TextUtils.equals(str, "normal_service")) {
            i11 = 4;
        } else if (TextUtils.equals(str, "fast_way_exit")) {
            i11 = 5;
        } else if (TextUtils.equals(str, "charge_station")) {
            i11 = 6;
        } else if (TextUtils.equals(str, "charge_service")) {
            i11 = 7;
        } else {
            if (!TextUtils.equals(str, "direction")) {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNRGBRuleDataCenter", "findServiceAreaBean() error, key = " + str + " target = " + i10);
                }
                return null;
            }
            i11 = 1000;
        }
        C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
        if (c5466iM37233a == null) {
            return null;
        }
        ArrayList<C5249e> arrayListM26468a = c5466iM37233a.m26468a(true);
        for (int i12 = 0; i12 < arrayListM26468a.size(); i12++) {
            C5249e c5249e = arrayListM26468a.get(i12);
            if (c5249e.m24889s() == i11) {
                return c5249e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private String m34286c(String str) {
        C5249e c5249eM34281a;
        if (!TextUtils.isEmpty(str) && str.startsWith("service")) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length >= 3 && TextUtils.equals(strArrSplit[1], "cur")) {
                return m34282a(C6784b.m34169g0().m34239p().mo21255a(), strArrSplit[2]);
            }
            if (strArrSplit.length >= 4 && TextUtils.equals(strArrSplit[1], "next") && (c5249eM34281a = m34281a(strArrSplit[2], 1)) != null) {
                return m34282a(c5249eM34281a, strArrSplit[3]);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private String m34285b(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("approach_num")) {
            String[] strArrSplit = str.split("\\|");
            ArrayList<C5119a> arrayListM23671b = EnumC5120b.INSTANCE.m23671b();
            if (strArrSplit.length == 1) {
                return String.valueOf(arrayListM23671b.size());
            }
            if (strArrSplit.length == 2 && TextUtils.equals(strArrSplit[1], "charge")) {
                C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
                return (c5466iM37233a == null || c5466iM37233a.m26490j()) ? "1" : "0";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private int m34283b() {
        Bundle bundleM36437h = C6929b0.m36405D().m36437h();
        return (int) (((long) ((bundleM36437h == null || !bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist)) ? 0 : bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist))) + BNRouteGuider.getInstance().getCurrentRouteDrvieDistance());
    }

    /* JADX INFO: renamed from: a */
    public String m34287a(int i10) {
        if (i10 == 1) {
            return "petrol_station";
        }
        if (i10 == 2) {
            return "charge_station";
        }
        if (i10 == 4) {
            return "gas";
        }
        if (i10 == 8) {
            return "park";
        }
        if (i10 == 16) {
            return "garage";
        }
        if (i10 == 32) {
            return "dining";
        }
        if (i10 == 64) {
            return "toilet";
        }
        if (i10 == 128) {
            return "shop";
        }
        if (i10 != 256) {
            return null;
        }
        return "recreation";
    }

    @Override // com.baidu.navisdk.behavrules.data.InterfaceC4485c
    /* JADX INFO: renamed from: a */
    public String mo19807a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.equals(str, "total_distance")) {
            return String.valueOf(m34283b());
        }
        if (str.startsWith("approach_num")) {
            return m34285b(str);
        }
        if (str.startsWith("service")) {
            return m34286c(str);
        }
        if (TextUtils.equals(str, "is_enlarge_status")) {
            return String.valueOf(C6828x.m34987a().m35354u0());
        }
        if (TextUtils.equals(str, "is_hd_status")) {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            return c5978bM34245v == null ? SpeechSynthesizer.PARAM_CLOSE_UPLOG : String.valueOf(c5978bM34245v.m29099U());
        }
        if (TextUtils.equals(str, "support_new_btn")) {
            return String.valueOf(true);
        }
        if (TextUtils.equals(str, "cur_route_plan_pref")) {
            return String.valueOf(C5264c.m25060f(C5369b.m25766i().mo21370c()));
        }
        if (TextUtils.equals(str, "cur_route_plan_pref_name")) {
            return String.valueOf(C5271i.m25081i().m25087b());
        }
        zM27397g = false;
        boolean zM27397g = false;
        if (TextUtils.equals(str, "route_has_toll_station")) {
            return String.valueOf(m34284b("toll", 0) != null);
        }
        if (TextUtils.equals(str, "is_over_speed")) {
            C5978b c5978bM34245v2 = C6784b.m34169g0().m34245v();
            C5618y c5618y = c5978bM34245v2 != null ? (C5618y) c5978bM34245v2.mo25969c(C5618y.class) : null;
            if (c5618y != null && c5618y.m27381d().getValue() != null) {
                zM27397g = c5618y.m27381d().getValue().m27397g();
            }
            return String.valueOf(zM27397g);
        }
        if (TextUtils.equals(str, "jamming_road_dist")) {
            C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
            if (c5758aM34233j == null) {
                return "0";
            }
            C4330h c4330hM19126a = c5758aM34233j.m20786j().m19141e("BNRoadConditionService").m19123a(4).m19126a();
            return String.valueOf(c4330hM19126a != null ? c4330hM19126a.m19166c("resultA") : 0);
        }
        if (TextUtils.equals(str, "is_j_nav")) {
            return String.valueOf(C6784b.m34169g0().m34182L());
        }
        if (!TextUtils.equals(str, "orientation")) {
            return null;
        }
        if (C6378a.f29433a.m31105g() == 2) {
            return String.valueOf(2);
        }
        return String.valueOf(1);
    }

    /* JADX INFO: renamed from: a */
    private C5249e m34281a(String str, int i10) {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.equals(str, "toilet")) {
            i11 = 64;
        } else if (TextUtils.equals(str, "charge_station")) {
            i11 = 2;
        } else if (TextUtils.equals(str, "dining")) {
            i11 = 32;
        } else if (TextUtils.equals(str, "petrol_station")) {
            i11 = 1;
        } else if (TextUtils.equals(str, "recreation")) {
            i11 = 256;
        } else {
            if (!TextUtils.equals(str, "default")) {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNRGBRuleDataCenter", "findServiceAreaBean() error, key = " + str + " target = " + i10);
                }
                return null;
            }
            i11 = 0;
        }
        C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
        if (c5466iM37233a == null) {
            return null;
        }
        ArrayList<C5249e> arrayListM26468a = c5466iM37233a.m26468a(true);
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < arrayListM26468a.size(); i12++) {
            C5249e c5249e = arrayListM26468a.get(i12);
            if (c5249e.m24889s() == 4 || c5249e.m24889s() == 7) {
                arrayList.add(c5249e);
            }
        }
        while (i10 < arrayList.size()) {
            C5249e c5249e2 = (C5249e) arrayList.get(i10);
            if (i11 == 0 || c5249e2.m24887q().contains(Integer.valueOf(i11))) {
                return c5249e2;
            }
            i10++;
        }
        return null;
    }

    @Override // com.baidu.navisdk.behavrules.data.InterfaceC4485c
    /* JADX INFO: renamed from: a */
    public String mo19806a() {
        return "nav_car";
    }
}
