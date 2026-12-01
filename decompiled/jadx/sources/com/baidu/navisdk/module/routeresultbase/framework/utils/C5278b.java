package com.baidu.navisdk.module.routeresultbase.framework.utils;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.framework.utils.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5278b {

    /* JADX INFO: renamed from: a */
    public static final int[] f25784a;

    static {
        int i10 = C4662R.drawable.nsdk_map_route_turn_undefine;
        int i11 = C4662R.drawable.nsdk_map_route_turn_front;
        int i12 = C4662R.drawable.nsdk_map_route_turn_right_front;
        int i13 = C4662R.drawable.nsdk_map_route_turn_right;
        int i14 = C4662R.drawable.nsdk_map_route_turn_right_back;
        int i15 = C4662R.drawable.nsdk_map_route_turn_back;
        int i16 = C4662R.drawable.nsdk_map_route_turn_left_back;
        int i17 = C4662R.drawable.nsdk_map_route_turn_left;
        int i18 = C4662R.drawable.nsdk_map_route_turn_left_front;
        int i19 = C4662R.drawable.nsdk_map_route_turn_left_side;
        int i20 = C4662R.drawable.nsdk_map_route_turn_right_side;
        int i21 = C4662R.drawable.nsdk_map_route_turn_branch_left;
        int i22 = C4662R.drawable.nsdk_map_route_turn_branch_center;
        int i23 = C4662R.drawable.nsdk_map_route_turn_branch_right;
        int i24 = C4662R.drawable.nsdk_map_route_turn_ring;
        int i25 = C4662R.drawable.nsdk_map_route_turn_ring_out;
        int i26 = C4662R.drawable.nsdk_map_route_turn_left_side_main;
        int i27 = C4662R.drawable.nsdk_map_route_turn_branch_left_straight;
        int i28 = C4662R.drawable.nsdk_map_route_turn_right_side_main;
        int i29 = C4662R.drawable.nsdk_map_route_turn_branch_right_straight;
        int i30 = C4662R.drawable.nsdk_map_route_start;
        int i31 = C4662R.drawable.nsdk_map_route_end;
        int i32 = C4662R.drawable.nsdk_map_route_turn_via_1;
        int i33 = C4662R.drawable.nsdk_map_route_turn_inferry;
        f25784a = new int[]{i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i22, i19, i20, i30, i31, i32, i32, i32, i32, i33, i33, C4662R.drawable.nsdk_map_route_turn_tollgate, i26, i28, i26, i28, i27, i22, i29, i21, i22, i23, i27, i22, i29, i26, i28, i27, i22, i29, i17, i17, i17, i17, i17, i13, i13, i13, i13, i13};
    }

    /* JADX INFO: renamed from: a */
    public static int m25122a() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            return c4927f.m22505f();
        }
        return 0;
    }
}
