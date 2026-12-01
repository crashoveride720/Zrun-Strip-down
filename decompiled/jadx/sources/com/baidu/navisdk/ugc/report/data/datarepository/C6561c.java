package com.baidu.navisdk.ugc.report.data.datarepository;

import android.text.TextUtils;
import android.util.SparseIntArray;
import com.baidu.navisdk.embed.C4662R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6561c {

    /* JADX INFO: renamed from: a */
    private static SparseIntArray f30844a;

    /* JADX INFO: renamed from: b */
    private static SparseIntArray f30845b;

    /* JADX INFO: renamed from: c */
    private static SparseIntArray f30846c;

    /* JADX INFO: renamed from: d */
    private static Map<Integer, String> f30847d;

    /* JADX INFO: renamed from: a */
    private static void m32721a() {
        SparseIntArray sparseIntArray = new SparseIntArray(64);
        f30844a = sparseIntArray;
        sparseIntArray.put(4096, C4662R.drawable.nsdk_ugc_upload);
        f30844a.put(4102, C4662R.drawable.nsdk_rg_ic_ugc_report_innavi);
        f30844a.put(4098, C4662R.drawable.nsdk_ugc_report_camera_icon);
        f30844a.put(4099, C4662R.drawable.nsdk_ugc_report_camera_icon);
        f30844a.put(4100, C4662R.drawable.nsdk_ugc_report_map_point_icon);
        f30844a.put(40, C4662R.drawable.nsdk_type_default_new_road);
        f30844a.put(2, C4662R.drawable.nsdk_type_default_trafic_rule);
        f30844a.put(3, C4662R.drawable.nsdk_type_default_electron_eye);
        f30844a.put(4, C4662R.drawable.nsdk_type_default_trafic_jam);
        f30844a.put(5, C4662R.drawable.nsdk_type_default_trafic_accident);
        f30844a.put(6, C4662R.drawable.nsdk_type_default_road_build);
        f30844a.put(7, C4662R.drawable.nsdk_type_default_road_closed);
        f30844a.put(51, C4662R.drawable.nsdk_type_default_ponding);
        f30844a.put(53, C4662R.drawable.nsdk_type_default_snows);
        f30844a.put(54, C4662R.drawable.nsdk_type_default_freeze);
        f30844a.put(55, C4662R.drawable.nsdk_type_default_fog);
        f30844a.put(61445, C4662R.drawable.nsdk_type_default_trafic_accident);
        f30844a.put(61444, C4662R.drawable.nsdk_type_default_trafic_jam);
        f30844a.put(61449, C4662R.drawable.nsdk_type_default_road_police);
        f30844a.put(61450, C4662R.drawable.nsdk_type_default_dangerous);
        f30844a.put(61446, C4662R.drawable.nsdk_type_default_road_build);
        f30844a.put(61447, C4662R.drawable.nsdk_type_default_road_closed);
        f30844a.put(61491, C4662R.drawable.nsdk_type_default_ponding);
        f30844a.put(61493, C4662R.drawable.nsdk_type_default_snows);
        f30844a.put(61494, C4662R.drawable.nsdk_type_default_freeze);
        f30844a.put(61495, C4662R.drawable.nsdk_type_default_fog);
        f30844a.put(8, C4662R.drawable.nsdk_ugc_default_traffic_regulate);
        f30844a.put(9, C4662R.drawable.nsdk_type_default_road_police);
        f30844a.put(10, C4662R.drawable.nsdk_type_default_dangerous);
        f30844a.put(15, C4662R.drawable.nsdk_type_default_limited_speed);
        f30844a.put(57345, C4662R.drawable.nsdk_ugc_map_main_new_position);
        f30844a.put(57346, C4662R.drawable.nsdk_ugc_map_main_err_position);
        f30844a.put(57347, C4662R.drawable.nsdk_ugc_map_main_check);
        f30844a.put(57351, C4662R.drawable.nsdk_ugc_map_main_store_identification);
        f30844a.put(57353, C4662R.drawable.nsdk_ugc_map_main_road_nonexist);
        f30844a.put(57352, C4662R.drawable.nsdk_ugc_map_main_add_road);
        f30844a.put(57354, C4662R.drawable.nsdk_ugc_map_main_road_name);
        f30844a.put(57355, C4662R.drawable.nsdk_ugc_map_main_traffic_signs_error);
        f30844a.put(57356, C4662R.drawable.nsdk_ugc_map_main_speed_limit);
        f30844a.put(57357, C4662R.drawable.nsdk_ugc_map_main_other_road_problem);
        f30844a.put(57350, C4662R.drawable.nsdk_ugc_map_main_bus_error);
        f30844a.put(57348, C4662R.drawable.nsdk_ugc_map_main_add_road);
        f30844a.put(57349, C4662R.drawable.nsdk_ugc_map_main_road_error_report);
        f30844a.put(3104, C4662R.drawable.nsdk_truck_ugc_icon_stealing_oil);
        f30844a.put(3105, C4662R.drawable.nsdk_truck_ugc_icon_break_rules);
        f30844a.put(3106, C4662R.drawable.nsdk_truck_ugc_icon_discount_oil);
        f30844a.put(3108, C4662R.drawable.nsdk_truck_ugc_icon_repair_maintain);
        f30844a.put(3110, C4662R.drawable.nsdk_truck_ugc_icon_add_water_air);
        f30844a.put(3113, C4662R.drawable.nsdk_truck_ugc_icon_rush_through);
        f30844a.put(3114, C4662R.drawable.nsdk_truck_ugc_icon_food);
        f30844a.put(3115, C4662R.drawable.nsdk_truck_ugc_icon_entertainment);
    }

    /* JADX INFO: renamed from: b */
    public static void m32723b() {
        SparseIntArray sparseIntArray = new SparseIntArray(8);
        f30845b = sparseIntArray;
        sparseIntArray.put(2, C4662R.drawable.nsdk_ugc_report_navi_mayi_ic_forbidden);
        f30845b.put(13, C4662R.drawable.nsdk_route_report_icon_parent_4);
        f30845b.put(40, C4662R.drawable.nsdk_ugc_map_main_road_nonexist);
        f30845b.put(15, C4662R.drawable.nsdk_ugc_map_main_speed_limit);
        f30845b.put(47, C4662R.drawable.nsdk_ugc_report_navi_mayi_chedaoxinxi);
        f30845b.put(12, C4662R.drawable.nsdk_route_report_icon_parent_2);
        f30845b.put(48, C4662R.drawable.nsdk_ugc_report_navi_mayi_ic_lukou);
        f30845b.put(45, C4662R.drawable.nsdk_ugc_map_main_other_road_problem);
    }

    /* JADX INFO: renamed from: c */
    public static void m32725c() {
        SparseIntArray sparseIntArray = new SparseIntArray(32);
        f30846c = sparseIntArray;
        sparseIntArray.put(2, C4662R.drawable.nsdk_ugc_report_navi_mayi_ic_forbidden);
        f30846c.put(13, C4662R.drawable.nsdk_route_report_icon_parent_4);
        f30846c.put(15, C4662R.drawable.nsdk_ugc_map_main_speed_limit);
        f30846c.put(47, C4662R.drawable.nsdk_ugc_report_navi_mayi_chedaoxinxi);
        f30846c.put(12, C4662R.drawable.nsdk_route_report_icon_parent_2);
        f30846c.put(48, C4662R.drawable.nsdk_ugc_report_navi_mayi_ic_lukou);
        f30846c.put(45, C4662R.drawable.nsdk_ugc_map_main_other_road_problem);
        f30846c.put(4, C4662R.drawable.nsdk_type_default_trafic_jam);
        f30846c.put(5, C4662R.drawable.nsdk_type_default_trafic_accident);
        f30846c.put(6, C4662R.drawable.nsdk_type_default_road_build);
        f30846c.put(7, C4662R.drawable.nsdk_type_default_road_closed);
        f30846c.put(8, C4662R.drawable.nsdk_ugc_default_traffic_regulate_color);
        f30846c.put(9, C4662R.drawable.nsdk_type_default_road_police_color);
        f30846c.put(10, C4662R.drawable.nsdk_type_default_dangerous);
        f30846c.put(51, C4662R.drawable.nsdk_type_default_ponding);
        f30846c.put(53, C4662R.drawable.nsdk_type_default_snows);
        f30846c.put(54, C4662R.drawable.nsdk_type_default_freeze);
        f30846c.put(55, C4662R.drawable.nsdk_type_default_fog);
        f30846c.put(3104, C4662R.drawable.nsdk_truck_ugc_icon_stealing_oil);
        f30846c.put(3105, C4662R.drawable.nsdk_truck_ugc_icon_break_rules);
        f30846c.put(3106, C4662R.drawable.nsdk_truck_ugc_icon_discount_oil);
        f30846c.put(3108, C4662R.drawable.nsdk_truck_ugc_icon_repair_maintain);
        f30846c.put(3110, C4662R.drawable.nsdk_truck_ugc_icon_add_water_air);
        f30846c.put(3113, C4662R.drawable.nsdk_truck_ugc_icon_rush_through);
        f30846c.put(3114, C4662R.drawable.nsdk_truck_ugc_icon_food);
        f30846c.put(3115, C4662R.drawable.nsdk_truck_ugc_icon_entertainment);
    }

    /* JADX INFO: renamed from: d */
    private static void m32727d() {
        f30847d = new HashMap();
        ArrayList<C6560b> arrayListM32745e = C6562d.m32736h().m32745e();
        if (arrayListM32745e != null) {
            for (int i10 = 0; i10 < arrayListM32745e.size(); i10++) {
                if (arrayListM32745e.get(i10) != null && arrayListM32745e.get(i10).f30835c != null) {
                    f30847d.put(Integer.valueOf(arrayListM32745e.get(i10).f30834b), arrayListM32745e.get(i10).f30835c);
                }
            }
        }
        ArrayList<C6560b> arrayListM32743c = C6562d.m32736h().m32743c();
        if (arrayListM32743c != null) {
            for (int i11 = 0; i11 < arrayListM32743c.size(); i11++) {
                if (arrayListM32743c.get(i11) != null && arrayListM32743c.get(i11).f30835c != null) {
                    f30847d.put(Integer.valueOf(arrayListM32743c.get(i11).f30834b + 61440), arrayListM32743c.get(i11).f30835c);
                }
            }
        }
        if (C6562d.m32736h().m32738a() != null && !TextUtils.isEmpty(C6562d.m32736h().m32738a().f30862a)) {
            f30847d.put(4096, C6562d.m32736h().m32738a().f30862a);
        }
        if (TextUtils.isEmpty(C6562d.m32736h().m32741b())) {
            return;
        }
        f30847d.put(4102, C6562d.m32736h().m32741b());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX INFO: renamed from: e */
    public static C6563e m32729e(int i10) {
        C6560b c6560b;
        ArrayList<C6560b> arrayListM32744d = C6562d.m32736h().m32744d();
        int i11 = 0;
        while (i11 < arrayListM32744d.size()) {
            if (arrayListM32744d.get(i11).f30834b == i10) {
                c6560b = arrayListM32744d.get(i11);
                if (c6560b == null) {
                    return null;
                }
                return new C6563e(C6562d.m32736h().m32745e(), arrayListM32744d, c6560b, i11);
            }
            i11++;
        }
        i11 = -1;
        c6560b = null;
        if (c6560b == null) {
            return null;
        }
        return new C6563e(C6562d.m32736h().m32745e(), arrayListM32744d, c6560b, i11);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX INFO: renamed from: f */
    public static C6563e m32731f(int i10) {
        C6560b c6560b;
        ArrayList<C6560b> arrayListM32746f = C6562d.m32736h().m32746f();
        if (arrayListM32746f.isEmpty()) {
            return null;
        }
        for (int i11 = 0; i11 < arrayListM32746f.size(); i11++) {
            c6560b = arrayListM32746f.get(i11);
            if (c6560b != null && c6560b.f30834b == i10) {
                if (c6560b == null) {
                    return null;
                }
                return new C6563e(C6562d.m32736h().m32746f(), c6560b, i11);
            }
        }
        c6560b = null;
        if (c6560b == null) {
            return null;
        }
        return new C6563e(C6562d.m32736h().m32746f(), c6560b, i11);
    }

    /* JADX INFO: renamed from: g */
    public static C6563e m32732g(int i10) {
        C6560b c6560b;
        ArrayList<C6560b> arrayListM32745e = C6562d.m32736h().m32745e();
        ArrayList<C6560b> arrayListM32744d = C6562d.m32736h().m32744d();
        if (arrayListM32745e.isEmpty()) {
            return null;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= arrayListM32745e.size()) {
                c6560b = null;
                break;
            }
            c6560b = arrayListM32745e.get(i12);
            if (c6560b != null && c6560b.f30834b == i10) {
                break;
            }
            i12++;
        }
        if (c6560b == null) {
            while (i11 < arrayListM32744d.size()) {
                C6560b c6560b2 = arrayListM32744d.get(i11);
                if (c6560b2 != null && c6560b2.f30834b == i10) {
                    c6560b = c6560b2;
                    break;
                }
                i11++;
            }
            i12 = i11;
        }
        if (c6560b == null) {
            return null;
        }
        return new C6563e(C6562d.m32736h().m32745e(), c6560b, i12);
    }

    /* JADX INFO: renamed from: e */
    public static C6563e m32728e() {
        return new C6563e(C6562d.m32736h().m32746f(), null, -1);
    }

    /* JADX INFO: renamed from: f */
    public static C6563e m32730f() {
        return new C6563e(C6562d.m32736h().m32745e(), C6562d.m32736h().m32744d(), null, -1);
    }

    /* JADX INFO: renamed from: b */
    public static int m32722b(int i10) {
        if (f30845b == null) {
            m32723b();
        }
        return f30845b.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public static String m32726d(int i10) {
        if (f30847d == null) {
            m32727d();
        }
        return f30847d.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public static int m32724c(int i10) {
        if (f30846c == null) {
            m32725c();
        }
        return f30846c.get(i10);
    }

    /* JADX INFO: renamed from: a */
    public static int m32719a(int i10) {
        if (f30844a == null) {
            m32721a();
        }
        return f30844a.get(i10);
    }

    /* JADX INFO: renamed from: a */
    public static int m32720a(int i10, boolean z10) {
        if (i10 == 2) {
            return C4662R.drawable.nsdk_ugc_report_navi_mayi_ic_forbidden;
        }
        if (i10 == 10) {
            return C4662R.drawable.nsdk_type_default_dangerous;
        }
        if (i10 == 15) {
            return C4662R.drawable.nsdk_ugc_map_main_speed_limit;
        }
        if (i10 == 45) {
            return C4662R.drawable.nsdk_ugc_map_main_other_road_problem;
        }
        if (i10 == 12) {
            return C4662R.drawable.nsdk_route_report_icon_parent_2;
        }
        if (i10 == 13) {
            return C4662R.drawable.nsdk_route_report_icon_parent_4;
        }
        if (i10 == 47) {
            return C4662R.drawable.nsdk_ugc_report_navi_mayi_chedaoxinxi;
        }
        if (i10 != 48) {
            switch (i10) {
                case 4:
                    return C4662R.drawable.nsdk_type_default_trafic_jam;
                case 5:
                    return C4662R.drawable.nsdk_type_default_trafic_accident;
                case 6:
                    return C4662R.drawable.nsdk_type_default_road_build;
                case 7:
                    return C4662R.drawable.nsdk_type_default_road_closed;
                case 8:
                    if (z10) {
                        return C4662R.drawable.nsdk_ugc_interaction_big_guanzhi;
                    }
                    return C4662R.drawable.nsdk_ugc_interaction_small_guanzhi;
                default:
                    switch (i10) {
                        case 51:
                            return C4662R.drawable.nsdk_type_default_ponding;
                        case 52:
                            if (z10) {
                                return C4662R.drawable.nsdk_ugc_interaction_big_gonggao;
                            }
                            return C4662R.drawable.nsdk_ugc_interaction_small_gonggao;
                        case 53:
                        case 54:
                            return C4662R.drawable.nsdk_type_default_snows;
                        case 55:
                            return C4662R.drawable.nsdk_type_default_fog;
                        default:
                            if (z10) {
                                return C4662R.drawable.nsdk_ugc_interaction_big_gonggao;
                            }
                            return C4662R.drawable.nsdk_ugc_interaction_small_gonggao;
                    }
            }
        }
        return C4662R.drawable.nsdk_ugc_report_navi_mayi_ic_lukou;
    }
}
