package com.baidu.platform.comapi.bikenavi.p172ui;

import android.text.TextUtils;
import com.baidu.bikenavi.C3594R;

/* JADX INFO: loaded from: classes3.dex */
public class BNavR {

    /* JADX INFO: renamed from: a */
    private static final int[] f36422a = {C3594R.drawable.bn_dest_blue, C3594R.drawable.bn_faraway_route_blue, C3594R.drawable.bn_gps_blue, C3594R.drawable.bn_ladder_blue, C3594R.drawable.bn_overline_bridge_blue, C3594R.drawable.bn_park_blue, C3594R.drawable.bn_reroute_blue, C3594R.drawable.bn_ring_blue, C3594R.drawable.bn_square_blue, C3594R.drawable.bn_start_blue, C3594R.drawable.bn_turn_front_blue, C3594R.drawable.bn_turn_goto_leftroad_front_blue, C3594R.drawable.bn_turn_goto_leftroad_uturn_blue, C3594R.drawable.bn_turn_goto_rightroad_front_blue, C3594R.drawable.bn_turn_goto_rightroad_uturn_blue, C3594R.drawable.bn_turn_left_blue, C3594R.drawable.bn_turn_left_back_blue, C3594R.drawable.bn_turn_left_diagonal_passroad_front_blue, C3594R.drawable.bn_turn_left_diagonal_passroad_left_blue, C3594R.drawable.bn_turn_left_diagonal_passroad_left_back_blue, C3594R.drawable.bn_turn_left_diagonal_passroad_left_front_blue, C3594R.drawable.bn_turn_left_diagonal_passroad_right_blue, C3594R.drawable.bn_turn_left_diagonal_passroad_right_front_blue, C3594R.drawable.bn_turn_left_front_blue, C3594R.drawable.bn_turn_left_front_straight_blue, C3594R.drawable.bn_turn_left_passroad_front_blue, C3594R.drawable.bn_turn_left_passroad_uturn_blue, C3594R.drawable.bn_turn_passroad_left_blue, C3594R.drawable.bn_turn_passroad_right_blue, C3594R.drawable.bn_turn_right_blue, C3594R.drawable.bn_turn_right_back_blue, C3594R.drawable.bn_turn_right_diagonal_passroad_front_blue, C3594R.drawable.bn_turn_right_diagonal_passroad_left_blue, C3594R.drawable.bn_turn_right_diagonal_passroad_left_front_blue, C3594R.drawable.bn_turn_right_diagonal_passroad_right_blue, C3594R.drawable.bn_turn_right_diagonal_passroad_right_back_blue, C3594R.drawable.bn_turn_right_diagonal_passroad_right_front_blue, C3594R.drawable.bn_turn_right_front_blue, C3594R.drawable.bn_turn_right_front_straight_blue, C3594R.drawable.bn_turn_right_passroad_front_blue, C3594R.drawable.bn_turn_right_passroad_uturn_blue, C3594R.drawable.bn_underground_passage_blue, C3594R.drawable.bn_uturn_blue, C3594R.drawable.bn_waypoint_blue, C3594R.drawable.bn_turn_left_3branch_left, C3594R.drawable.bn_turn_left_3branch_mid, C3594R.drawable.bn_turn_left_3branch_right, C3594R.drawable.bn_turn_left_2branch_left, C3594R.drawable.bn_turn_left_2branch_right, C3594R.drawable.bn_turn_right_3branch_left, C3594R.drawable.bn_turn_right_3branch_mid, C3594R.drawable.bn_turn_right_3branch_right, C3594R.drawable.bn_turn_right_2branch_left, C3594R.drawable.bn_turn_right_2branch_right, C3594R.drawable.bn_turn_front_3branch_left, C3594R.drawable.bn_turn_front_3branch_center, C3594R.drawable.bn_turn_front_3branch_right, C3594R.drawable.bn_turn_front_2branch_left, C3594R.drawable.bn_turn_front_2branch_right};

    /* JADX INFO: renamed from: b */
    private static final String[] f36423b = {"bn_dest.png", "bn_faraway_route", "bn_gps.png", "bn_ladder.png", "bn_overline_bridge.png", "bn_park.png", "bn_reroute.png", "bn_ring.png", "bn_square.png", "bn_start.png", "bn_turn_front.png", "bn_turn_goto_leftroad_front.png", "bn_turn_goto_leftroad_uturn.png", "bn_turn_goto_rightroad_front.png", "bn_turn_goto_rightroad_uturn.png", "bn_turn_left.png", "bn_turn_left_back.png", "bn_turn_left_diagonal_passroad_front.png", "bn_turn_left_diagonal_passroad_left.png", "bn_turn_left_diagonal_passroad_left_back.png", "bn_turn_left_diagonal_passroad_left_front.png", "bn_turn_left_diagonal_passroad_right.png", "bn_turn_left_diagonal_passroad_right_front.png", "bn_turn_left_front.png", "bn_turn_left_front_straight.png", "bn_turn_left_passroad_front.png", "bn_turn_left_passroad_uturn.png", "bn_turn_passroad_left.png", "bn_turn_passroad_right.png", "bn_turn_right.png", "bn_turn_right_back.png", "bn_turn_right_diagonal_passroad_front.png", "bn_turn_right_diagonal_passroad_left.png", "bn_turn_right_diagonal_passroad_left_front.png", "bn_turn_right_diagonal_passroad_right.png", "bn_turn_right_diagonal_passroad_right_back.png", "bn_turn_right_diagonal_passroad_right_front.png", "bn_turn_right_front.png", "bn_turn_right_front_straight.png", "bn_turn_right_passroad_front.png", "bn_turn_right_passroad_uturn.png", "bn_underground_passage.png", "bn_uturn.png", "wn_waypoint.png", "bn_turn_left_3branch_left.png", "bn_turn_left_3branch_mid.png", "bn_turn_left_3branch_right.png", "bn_turn_left_2branch_left.png", "bn_turn_left_2branch_right.png", "bn_turn_right_3branch_left.png", "bn_turn_right_3branch_mid.png", "bn_turn_right_3branch_right.png", "bn_turn_right_2branch_left.png", "bn_turn_right_2branch_right.png", "bn_turn_front_3branch_left.png", "bn_turn_front_3branch_center.png", "bn_turn_front_3branch_right.png", "bn_turn_front_2branch_left.png", "bn_turn_front_2branch_right.png"};

    /* JADX INFO: renamed from: c */
    private static final String[] f36424c = {"bsdk_drawable_rg_ic_dest.png", "bsdk_drawable_rg_ic_faraway_route.png", "bsdk_drawable_rg_ic_gps.png", "bsdk_drawable_rg_ic_ladder.png", "bsdk_drawable_rg_ic_overline_bridge.png", "bsdk_drawable_rg_ic_park.png", "bsdk_drawable_rg_ic_reroute.png", "bsdk_drawable_rg_ic_ring.png", "bsdk_drawable_rg_ic_square.png", "bsdk_drawable_rg_ic_start.png", "bsdk_drawable_rg_ic_turn_front.png", "bsdk_drawable_rg_ic_turn_goto_leftroad_front.png", "bsdk_drawable_rg_ic_turn_goto_leftroad_uturn.png", "bsdk_drawable_rg_ic_turn_goto_rightroad_front.png", "bsdk_drawable_rg_ic_turn_goto_rightroad_uturn.png", "bsdk_drawable_rg_ic_turn_left.png", "bsdk_drawable_rg_ic_turn_left_back.png", "bsdk_drawable_rg_ic_turn_left_diagonal_passroad_front.png", "bsdk_drawable_rg_ic_turn_left_diagonal_passroad_left.png", "bsdk_drawable_rg_ic_turn_left_diagonal_passroad_left_back.png", "bsdk_drawable_rg_ic_turn_left_diagonal_passroad_left_front.png", "bsdk_drawable_rg_ic_turn_left_diagonal_passroad_right.png", "bsdk_drawable_rg_ic_turn_left_diagonal_passroad_right_front.png", "bsdk_drawable_rg_ic_turn_left_front.png", "bsdk_drawable_rg_ic_turn_left_front_straight.png", "bsdk_drawable_rg_ic_turn_left_passroad_front.png", "bsdk_drawable_rg_ic_turn_left_passroad_uturn.png", "bsdk_drawable_rg_ic_turn_passroad_left.png", "bsdk_drawable_rg_ic_turn_passroad_right.png", "bsdk_drawable_rg_ic_turn_right.png", "bsdk_drawable_rg_ic_turn_right_back.png", "bsdk_drawable_rg_ic_turn_right_diagonal_passroad_front.png", "bsdk_drawable_rg_ic_turn_right_diagonal_passroad_left.png", "bsdk_drawable_rg_ic_turn_right_diagonal_passroad_left_front.png", "bsdk_drawable_rg_ic_turn_right_diagonal_passroad_right.png", "bsdk_drawable_rg_ic_turn_right_diagonal_passroad_right_back.png", "bsdk_drawable_rg_ic_turn_right_diagonal_passroad_right_front.png", "bsdk_drawable_rg_ic_turn_right_front.png", "bsdk_drawable_rg_ic_turn_right_front_straight.png", "bsdk_drawable_rg_ic_turn_right_passroad_front.png", "bsdk_drawable_rg_ic_turn_right_passroad_uturn.png", "bsdk_drawable_rg_ic_underground_passage.png", "bsdk_drawable_rg_ic_uturn.png", "bsdk_drawable_rg_ic_waypoint.png", "bsdk_drawable_rg_ic_turn_left_3branch_left.png", "bsdk_drawable_rg_ic_turn_left_3branch_mid.png", "bsdk_drawable_rg_ic_turn_left_3branch_right.png", "bsdk_drawable_rg_ic_turn_left_2branch_left.png", "bsdk_drawable_rg_ic_turn_left_2branch_right.png", "bsdk_drawable_rg_ic_turn_right_3branch_left.png", "bsdk_drawable_rg_ic_turn_right_3branch_mid.png", "bsdk_drawable_rg_ic_turn_right_3branch_right.png", "bsdk_drawable_rg_ic_turn_right_2branch_left.png", "bsdk_drawable_rg_ic_turn_right_2branch_right.png", "bsdk_drawable_rg_ic_turn_front_3branch_left.png", "bsdk_drawable_rg_ic_turn_front_3branch_center.png", "bsdk_drawable_rg_ic_turn_front_3branch_right.png", "bsdk_drawable_rg_ic_turn_front_2branch_left.png", "bsdk_drawable_rg_ic_turn_front_2branch_right.png"};

    /* JADX INFO: renamed from: a */
    public static int m40232a(String str) {
        int i10 = C3594R.drawable.bn_start_blue;
        if (!TextUtils.isEmpty(str)) {
            int length = f36423b.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (f36423b[i11].equalsIgnoreCase(str)) {
                    return f36422a[i11];
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static String m40233b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "start.png";
        }
        int length = f36423b.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (f36423b[i10].equalsIgnoreCase(str)) {
                return f36424c[i10];
            }
        }
        return "start.png";
    }
}
