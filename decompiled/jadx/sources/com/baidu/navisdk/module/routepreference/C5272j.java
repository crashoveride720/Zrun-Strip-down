package com.baidu.navisdk.module.routepreference;

import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5272j {

    /* JADX INFO: renamed from: a */
    public String f25758a;

    /* JADX INFO: renamed from: b */
    public int f25759b;

    /* JADX INFO: renamed from: c */
    public int f25760c;

    /* JADX INFO: renamed from: d */
    public int f25761d;

    public C5272j(String str, int i10) {
        this.f25758a = str;
        this.f25759b = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m25093a() {
        int i10 = this.f25759b;
        if (i10 == 1) {
            return C4662R.drawable.nsdk_drawable_route_sort_default_normal;
        }
        if (i10 == 4) {
            return C4662R.drawable.nsdk_drawable_route_sort_nohighway_normal;
        }
        if (i10 == 8) {
            return C4662R.drawable.nsdk_drawable_route_sort_notoll_normal;
        }
        if (i10 == 16) {
            return C4662R.drawable.nsdk_drawable_route_sort_avoid_traffic_jam_normal;
        }
        if (i10 == 128) {
            return C4662R.drawable.nsdk_drawable_route_sort_distance_first_normal;
        }
        if (i10 == 256) {
            return C4662R.drawable.nsdk_drawable_route_sort_time_first_normal;
        }
        if (i10 != 512) {
            return i10 != 1024 ? C4662R.drawable.nsdk_drawable_route_sort_default_normal : C4662R.drawable.nsdk_drawable_route_sort_notoll_normal;
        }
        return C4662R.drawable.nsdk_drawable_route_sort_road_first_normal;
    }

    /* JADX INFO: renamed from: b */
    public int m25094b() {
        int i10 = this.f25759b;
        if (i10 == 1) {
            return C4662R.drawable.nsdk_drawable_route_sort_default_selected;
        }
        if (i10 == 4) {
            return C4662R.drawable.nsdk_drawable_route_sort_nohighway_selected;
        }
        if (i10 == 8) {
            return C4662R.drawable.nsdk_drawable_route_sort_notoll_selected;
        }
        if (i10 == 16) {
            return C4662R.drawable.nsdk_drawable_route_sort_avoid_traffic_jam_selected;
        }
        if (i10 == 128) {
            return C4662R.drawable.nsdk_drawable_route_sort_distance_first_selected;
        }
        if (i10 == 256) {
            return C4662R.drawable.nsdk_drawable_route_sort_time_first_selected;
        }
        if (i10 != 512) {
            return i10 != 1024 ? C4662R.drawable.nsdk_drawable_route_sort_default_selected : C4662R.drawable.nsdk_drawable_route_sort_notoll_selected;
        }
        return C4662R.drawable.nsdk_drawable_route_sort_road_first_selected;
    }

    /* JADX INFO: renamed from: c */
    public int m25095c() {
        int i10 = this.f25759b;
        if (i10 == 1) {
            return C4662R.drawable.nsdk_drawable_route_sort_default_white;
        }
        if (i10 == 4) {
            return C4662R.drawable.nsdk_drawable_route_sort_nohighway_white;
        }
        if (i10 == 8) {
            return C4662R.drawable.nsdk_drawable_route_sort_notoll_white;
        }
        if (i10 == 16) {
            return C4662R.drawable.nsdk_drawable_route_sort_avoid_traffic_jam_white;
        }
        if (i10 == 256) {
            return C4662R.drawable.nsdk_drawable_route_sort_time_first_white;
        }
        if (i10 != 512) {
            return i10 != 1024 ? C4662R.drawable.nsdk_drawable_route_sort_default_white : C4662R.drawable.nsdk_drawable_route_sort_notoll_white;
        }
        return C4662R.drawable.nsdk_drawable_route_sort_road_first_white;
    }
}
