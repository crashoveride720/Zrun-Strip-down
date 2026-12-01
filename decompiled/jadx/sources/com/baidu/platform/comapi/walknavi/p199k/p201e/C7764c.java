package com.baidu.platform.comapi.walknavi.p199k.p201e;

import android.text.TextUtils;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.e.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7764c {

    /* JADX INFO: renamed from: a */
    private static final int[] f37669a = {C3594R.drawable.wn_dest, C3594R.drawable.wn_faraway_route, C3594R.drawable.wn_gps, C3594R.drawable.wn_ladder, C3594R.drawable.wn_overline_bridge, C3594R.drawable.wn_park, C3594R.drawable.wn_reroute, C3594R.drawable.wn_ring, C3594R.drawable.wn_square, C3594R.drawable.wn_start, C3594R.drawable.wn_turn_front, C3594R.drawable.wn_turn_goto_leftroad_front, C3594R.drawable.wn_turn_goto_leftroad_uturn, C3594R.drawable.wn_turn_goto_rightroad_front, C3594R.drawable.wn_turn_goto_rightroad_uturn, C3594R.drawable.wn_turn_left, C3594R.drawable.wn_turn_left_back, C3594R.drawable.wn_turn_left_diagonal_passroad_front, C3594R.drawable.wn_turn_left_diagonal_passroad_left, C3594R.drawable.wn_turn_left_diagonal_passroad_left_back, C3594R.drawable.wn_turn_left_diagonal_passroad_left_front, C3594R.drawable.wn_turn_left_diagonal_passroad_right, C3594R.drawable.wn_turn_left_diagonal_passroad_right_front, C3594R.drawable.wn_turn_left_front, C3594R.drawable.wn_turn_left_front_straight, C3594R.drawable.wn_turn_left_passroad_front, C3594R.drawable.wn_turn_left_passroad_uturn, C3594R.drawable.wn_turn_passroad_left, C3594R.drawable.wn_turn_passroad_right, C3594R.drawable.wn_turn_right, C3594R.drawable.wn_turn_right_back, C3594R.drawable.wn_turn_right_diagonal_passroad_front, C3594R.drawable.wn_turn_right_diagonal_passroad_left, C3594R.drawable.wn_turn_right_diagonal_passroad_left_front, C3594R.drawable.wn_turn_right_diagonal_passroad_right, C3594R.drawable.wn_turn_right_diagonal_passroad_right_back, C3594R.drawable.wn_turn_right_diagonal_passroad_right_front, C3594R.drawable.wn_turn_right_front, C3594R.drawable.wn_turn_right_front_straight, C3594R.drawable.wn_turn_right_passroad_front, C3594R.drawable.wn_turn_right_passroad_uturn, C3594R.drawable.wn_underground_passage, C3594R.drawable.wn_uturn, C3594R.drawable.wn_waypoint, C3594R.drawable.wn_left_three_left_side, C3594R.drawable.wn_left_three_middle, C3594R.drawable.wn_left_three_right_side, C3594R.drawable.wn_left_two_left_side, C3594R.drawable.wn_left_two_right_side, C3594R.drawable.wn_right_three_left_side, C3594R.drawable.wn_right_three_middle, C3594R.drawable.wn_right_three_right_side, C3594R.drawable.wn_right_two_left_side, C3594R.drawable.wn_right_two_right_side, C3594R.drawable.wn_three_left_side, C3594R.drawable.wn_three_middle, C3594R.drawable.wn_three_right_side, C3594R.drawable.wn_two_left_side, C3594R.drawable.wn_two_right_side, C3594R.drawable.wn_ship, C3594R.drawable.wn_door, C3594R.drawable.wn_elevator, C3594R.drawable.wn_stair, C3594R.drawable.wn_escalator, C3594R.drawable.wn_securitycheck, C3594R.drawable.wn_indoor_bianjie, C3594R.drawable.wn_out_overline_bridge, C3594R.drawable.wn_pass_overline_bridge, C3594R.drawable.wn_pass_underground_passege, C3594R.drawable.wn_out_underground_passege, C3594R.drawable.wn_indoor_walk_gray, C3594R.drawable.wn_subway_gray};

    /* JADX INFO: renamed from: b */
    private static final int[] f37670b = {C3594R.drawable.wn_dest_blue, C3594R.drawable.wn_faraway_route_blue, C3594R.drawable.wn_gps_blue, C3594R.drawable.wn_ladder_blue, C3594R.drawable.wn_overline_bridge_blue, C3594R.drawable.wn_park_blue, C3594R.drawable.wn_reroute_blue, C3594R.drawable.wn_ring_blue, C3594R.drawable.wn_square_blue, C3594R.drawable.wn_start_blue, C3594R.drawable.wn_turn_front_blue, C3594R.drawable.wn_turn_goto_leftroad_front_blue, C3594R.drawable.wn_turn_goto_leftroad_uturn_blue, C3594R.drawable.wn_turn_goto_rightroad_front_blue, C3594R.drawable.wn_turn_goto_rightroad_uturn_blue, C3594R.drawable.wn_turn_left_blue, C3594R.drawable.wn_turn_left_back_blue, C3594R.drawable.wn_turn_left_diagonal_passroad_front_blue, C3594R.drawable.wn_turn_left_diagonal_passroad_left_blue, C3594R.drawable.wn_turn_left_diagonal_passroad_left_back_blue, C3594R.drawable.wn_turn_left_diagonal_passroad_left_front_blue, C3594R.drawable.wn_turn_left_diagonal_passroad_right_blue, C3594R.drawable.wn_turn_left_diagonal_passroad_right_front_blue, C3594R.drawable.wn_turn_left_front_blue, C3594R.drawable.wn_turn_left_front_straight_blue, C3594R.drawable.wn_turn_left_passroad_front_blue, C3594R.drawable.wn_turn_left_passroad_uturn_blue, C3594R.drawable.wn_turn_passroad_left_blue, C3594R.drawable.wn_turn_passroad_right_blue, C3594R.drawable.wn_turn_right_blue, C3594R.drawable.wn_turn_right_back_blue, C3594R.drawable.wn_turn_right_diagonal_passroad_front_blue, C3594R.drawable.wn_turn_right_diagonal_passroad_left_blue, C3594R.drawable.wn_turn_right_diagonal_passroad_left_front_blue, C3594R.drawable.wn_turn_right_diagonal_passroad_right_blue, C3594R.drawable.wn_turn_right_diagonal_passroad_right_back_blue, C3594R.drawable.wn_turn_right_diagonal_passroad_right_front_blue, C3594R.drawable.wn_turn_right_front_blue, C3594R.drawable.wn_turn_right_front_straight_blue, C3594R.drawable.wn_turn_right_passroad_front_blue, C3594R.drawable.wn_turn_right_passroad_uturn_blue, C3594R.drawable.wn_underground_passage_blue, C3594R.drawable.wn_uturn_blue, C3594R.drawable.wn_waypoint_blue, C3594R.drawable.wn_ship_blue, C3594R.drawable.wn_door_blue, C3594R.drawable.wn_elevator_blue, C3594R.drawable.wn_stair_blue, C3594R.drawable.wn_escalator_blue, C3594R.drawable.wn_securitycheck_blue};

    /* JADX INFO: renamed from: c */
    private static final int[] f37671c;

    /* JADX INFO: renamed from: d */
    private static final String[] f37672d;

    /* JADX INFO: renamed from: e */
    private static final String[] f37673e;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.e.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f37674a;

        static {
            int[] iArr = new int[RouteGuideKind.values().length];
            f37674a = iArr;
            try {
                iArr[RouteGuideKind.NE_Maneuver_Kind_OverlineBridge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_UndergroundPassage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Park.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Square.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Ladder.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Ferry.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Bridge.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Ring.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_SideWalk.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Sightseeing_Bus.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37674a[RouteGuideKind.NE_Maneuver_Kind_Telpher.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    static {
        int i10 = C3594R.drawable.wn_dest_white;
        int i11 = C3594R.drawable.wn_faraway_route_white;
        int i12 = C3594R.drawable.wn_gps_white;
        int i13 = C3594R.drawable.wn_ladder_white;
        int i14 = C3594R.drawable.wn_overline_bridge_white;
        int i15 = C3594R.drawable.wn_park_white;
        int i16 = C3594R.drawable.wn_reroute_white;
        int i17 = C3594R.drawable.wn_ring_white;
        int i18 = C3594R.drawable.wn_square_white;
        int i19 = C3594R.drawable.wn_start_white;
        int i20 = C3594R.drawable.wn_turn_front_white;
        int i21 = C3594R.drawable.wn_turn_goto_leftroad_front_white;
        int i22 = C3594R.drawable.wn_turn_goto_leftroad_uturn_white;
        int i23 = C3594R.drawable.wn_turn_goto_rightroad_front_white;
        int i24 = C3594R.drawable.wn_turn_goto_rightroad_uturn_white;
        int i25 = C3594R.drawable.wn_turn_left_white;
        int i26 = C3594R.drawable.wn_turn_left_back_white;
        int i27 = C3594R.drawable.wn_turn_left_diagonal_passroad_front_white;
        int i28 = C3594R.drawable.wn_turn_left_diagonal_passroad_left_white;
        int i29 = C3594R.drawable.wn_turn_left_diagonal_passroad_left_back_white;
        int i30 = C3594R.drawable.wn_turn_left_diagonal_passroad_left_front_white;
        int i31 = C3594R.drawable.wn_turn_left_diagonal_passroad_right_white;
        int i32 = C3594R.drawable.wn_turn_left_diagonal_passroad_right_front_white;
        int i33 = C3594R.drawable.wn_turn_left_front_white;
        int i34 = C3594R.drawable.wn_turn_left_front_straight_white;
        int i35 = C3594R.drawable.wn_turn_left_passroad_front_white;
        int i36 = C3594R.drawable.wn_turn_left_passroad_uturn_white;
        int i37 = C3594R.drawable.wn_turn_passroad_left_white;
        int i38 = C3594R.drawable.wn_turn_passroad_right_white;
        int i39 = C3594R.drawable.wn_turn_right_white;
        int i40 = C3594R.drawable.wn_turn_right_back_white;
        int i41 = C3594R.drawable.wn_turn_right_diagonal_passroad_front_white;
        int i42 = C3594R.drawable.wn_turn_right_diagonal_passroad_left_white;
        int i43 = C3594R.drawable.wn_turn_right_diagonal_passroad_left_front_white;
        int i44 = C3594R.drawable.wn_turn_right_diagonal_passroad_right_white;
        int i45 = C3594R.drawable.wn_turn_right_diagonal_passroad_right_back_white;
        int i46 = C3594R.drawable.wn_turn_right_diagonal_passroad_right_front_white;
        int i47 = C3594R.drawable.wn_turn_right_front_white;
        int i48 = C3594R.drawable.wn_turn_right_front_straight_white;
        int i49 = C3594R.drawable.wn_turn_right_passroad_front_white;
        int i50 = C3594R.drawable.wn_turn_right_passroad_uturn_white;
        int i51 = C3594R.drawable.wn_underground_passage_white;
        int i52 = C3594R.drawable.wn_uturn_white;
        int i53 = C3594R.drawable.wn_waypoint_white;
        int i54 = C3594R.drawable.wn_left_three_left_side_white;
        int i55 = C3594R.drawable.wn_left_three_middle_white;
        int i56 = C3594R.drawable.wn_left_three_right_side_white;
        int i57 = C3594R.drawable.wn_left_two_left_side_white;
        int i58 = C3594R.drawable.wn_left_two_right_side_white;
        int i59 = C3594R.drawable.wn_right_three_left_side_white;
        int i60 = C3594R.drawable.wn_right_three_middle_white;
        int i61 = C3594R.drawable.wn_right_three_right_side_white;
        f37671c = new int[]{i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, i37, i38, i39, i40, i41, i42, i43, i44, i45, i46, i47, i48, i49, i50, i51, i52, i53, i54, i55, i56, i57, i58, i59, i60, i61, C3594R.drawable.wn_right_two_left_side_white, i61, C3594R.drawable.wn_three_left_side_white, C3594R.drawable.wn_three_middle_white, C3594R.drawable.wn_three_right_side_white, C3594R.drawable.wn_two_left_side_white, C3594R.drawable.wn_two_right_side_white, C3594R.drawable.wn_ship_white, C3594R.drawable.wn_door_white, C3594R.drawable.wn_elevator_white, C3594R.drawable.wn_stair_white, C3594R.drawable.wn_escalator_white, C3594R.drawable.wn_securitycheck_white, C3594R.drawable.wn_indoor_bianjie_white, C3594R.drawable.wn_out_overline_bridge_white, C3594R.drawable.wn_pass_overline_bridge_white, C3594R.drawable.wn_pass_underground_passege_white, C3594R.drawable.wn_out_underground_passege_white, C3594R.drawable.wn_indoor_walk, C3594R.drawable.wn_subway};
        f37672d = new String[]{"wn_dest.png", "wn_faraway_route", "wn_gps.png", "wn_ladder.png", "wn_overline_bridge.png", "wn_park.png", "wn_reroute.png", "wn_ring.png", "wn_square.png", "wn_start.png", "wn_turn_front.png", "wn_turn_goto_leftroad_front.png", "wn_turn_goto_leftroad_uturn.png", "wn_turn_goto_rightroad_front.png", "wn_turn_goto_rightroad_uturn.png", "wn_turn_left.png", "wn_turn_left_back.png", "wn_turn_left_diagonal_passroad_front.png", "wn_turn_left_diagonal_passroad_left.png", "wn_turn_left_diagonal_passroad_left_back.png", "wn_turn_left_diagonal_passroad_left_front.png", "wn_turn_left_diagonal_passroad_right.png", "wn_turn_left_diagonal_passroad_right_front.png", "wn_turn_left_front.png", "wn_turn_left_front_straight.png", "wn_turn_left_passroad_front.png", "wn_turn_left_passroad_uturn.png", "wn_turn_passroad_left.png", "wn_turn_passroad_right.png", "wn_turn_right.png", "wn_turn_right_back.png", "wn_turn_right_diagonal_passroad_front.png", "wn_turn_right_diagonal_passroad_left.png", "wn_turn_right_diagonal_passroad_left_front.png", "wn_turn_right_diagonal_passroad_right.png", "wn_turn_right_diagonal_passroad_right_back.png", "wn_turn_right_diagonal_passroad_right_front.png", "wn_turn_right_front.png", "wn_turn_right_front_straight.png", "wn_turn_right_passroad_front.png", "wn_turn_right_passroad_uturn.png", "wn_underground_passage.png", "wn_uturn.png", "wn_waypoint.png", "wn_turn_left_3branch_left.png", "wn_turn_left_3branch_mid.png", "wn_turn_left_3branch_right.png", "wn_turn_left_2branch_left.png", "wn_turn_left_2branch_right.png", "wn_turn_right_3branch_left.png", "wn_turn_right_3branch_mid.png", "wn_turn_right_3branch_right.png", "wn_turn_right_2branch_left.png", "wn_turn_right_2branch_right.png", "wn_turn_front_3branch_left.png", "wn_turn_front_3branch_center.png", "wn_turn_front_3branch_right.png", "wn_turn_front_2branch_left.png", "wn_turn_front_2branch_right.png", "wn_ship.png", "wn_door.png", "wn_elevator.png", "wn_stair.png", "wn_escalator.png", "wn_security_check.png", "wn_indoor_bianjie.png", "wn_out_overline_bridge.png", "wn_pass_overline_bridge.png", "wn_pass_underground_passege.png", "wn_out_underground_passege.png", "wn_indoor_walk.png", "wn_subway.png"};
        f37673e = new String[]{"wsdk_drawable_rg_ic_dest.png", "wsdk_drawable_rg_ic_faraway_route.png", "wsdk_drawable_rg_ic_gps.png", "wsdk_drawable_rg_ic_ladder.png", "wsdk_drawable_rg_ic_overline_bridge.png", "wsdk_drawable_rg_ic_park.png", "wsdk_drawable_rg_ic_reroute.png", "wsdk_drawable_rg_ic_ring.png", "wsdk_drawable_rg_ic_square.png", "wsdk_drawable_rg_ic_start.png", "wsdk_drawable_rg_ic_turn_front.png", "wsdk_drawable_rg_ic_turn_goto_leftroad_front.png", "wsdk_drawable_rg_ic_turn_goto_leftroad_uturn.png", "wsdk_drawable_rg_ic_turn_goto_rightroad_front.png", "wsdk_drawable_rg_ic_turn_goto_rightroad_uturn.png", "wsdk_drawable_rg_ic_turn_left.png", "wsdk_drawable_rg_ic_turn_left_back.png", "wsdk_drawable_rg_ic_turn_left_diagonal_passroad_front.png", "wsdk_drawable_rg_ic_turn_left_diagonal_passroad_left.png", "wsdk_drawable_rg_ic_turn_left_diagonal_passroad_left_back.png", "wsdk_drawable_rg_ic_turn_left_diagonal_passroad_left_front.png", "wsdk_drawable_rg_ic_turn_left_diagonal_passroad_right.png", "wsdk_drawable_rg_ic_turn_left_diagonal_passroad_right_front.png", "wsdk_drawable_rg_ic_turn_left_front.png", "wsdk_drawable_rg_ic_turn_left_front_straight.png", "wsdk_drawable_rg_ic_turn_left_passroad_front.png", "wsdk_drawable_rg_ic_turn_left_passroad_uturn.png", "wsdk_drawable_rg_ic_turn_passroad_left.png", "wsdk_drawable_rg_ic_turn_passroad_right.png", "wsdk_drawable_rg_ic_turn_right.png", "wsdk_drawable_rg_ic_turn_right_back.png", "wsdk_drawable_rg_ic_turn_right_diagonal_passroad_front.png", "wsdk_drawable_rg_ic_turn_right_diagonal_passroad_left.png", "wsdk_drawable_rg_ic_turn_right_diagonal_passroad_left_front.png", "wsdk_drawable_rg_ic_turn_right_diagonal_passroad_right.png", "wsdk_drawable_rg_ic_turn_right_diagonal_passroad_right_back.png", "wsdk_drawable_rg_ic_turn_right_diagonal_passroad_right_front.png", "wsdk_drawable_rg_ic_turn_right_front.png", "wsdk_drawable_rg_ic_turn_right_front_straight.png", "wsdk_drawable_rg_ic_turn_right_passroad_front.png", "wsdk_drawable_rg_ic_turn_right_passroad_uturn.png", "wsdk_drawable_rg_ic_underground_passage.png", "wsdk_drawable_rg_ic_uturn.png", "wsdk_drawable_rg_ic_waypoint.png", "wsdk_drawable_rg_ic_left_three_left_side.png", "wsdk_drawable_rg_ic_left_three_middle.png", "wsdk_drawable_rg_ic_left_three_right_side.png", "wsdk_drawable_rg_ic_left_two_left_side.png", "wsdk_drawable_rg_ic_left_two_right_side.png", "wsdk_drawable_rg_ic_right_three_left_side.png", "wsdk_drawable_rg_ic_right_three_middle.png", "wsdk_drawable_rg_ic_right_three_right_side.png", "wsdk_drawable_rg_ic_right_two_left_side.png", "wsdk_drawable_rg_ic_right_two_right_side.png", "wsdk_drawable_rg_ic_three_left_side.png", "wsdk_drawable_rg_ic_three_middle.png", "wsdk_drawable_rg_ic_three_right_side.png", "wsdk_drawable_rg_ic_two_left_side.png", "wsdk_drawable_rg_ic_two_right_side.png", "wsdk_drawable_rg_ic_ship.png", "wsdk_drawable_rg_ic_door.png", "wsdk_drawable_rg_ic_elevator.png", "wsdk_drawable_rg_ic_stair.png", "wsdk_drawable_rg_ic_escalator.png", "wsdk_drawable_rg_ic_securitycheck.png", "wsdk_drawable_rg_ic_indoor_bianjie.png", "wsdk_drawable_rg_ic_out_overline_bridge.png", "wsdk_drawable_rg_ic_pass_overline_bridge.png", "wsdk_drawable_rg_ic_pass_underground_passege.png", "wsdk_drawable_rg_ic_out_underground_passege.png", "wsdk_drawable_rg_ic_indoor_walk.png", "wsdk_drawable_rg_ic_subway.png"};
    }

    /* JADX INFO: renamed from: a */
    public static int[] m41670a(RouteGuideKind routeGuideKind) {
        int[] iArr = new int[2];
        switch (a.f37674a[routeGuideKind.ordinal()]) {
            case 1:
                iArr[0] = C3594R.drawable.wsdk_walk_type_1_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_1_down;
                break;
            case 2:
                iArr[0] = C3594R.drawable.wsdk_walk_type_2_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_2_down;
                break;
            case 3:
                iArr[0] = C3594R.drawable.wsdk_walk_type_3_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_3_down;
                break;
            case 4:
                iArr[0] = C3594R.drawable.wsdk_walk_type_4_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_4_down;
                break;
            case 5:
                iArr[0] = C3594R.drawable.wsdk_walk_type_5_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_5_down;
                break;
            case 6:
                iArr[0] = C3594R.drawable.wsdk_walk_type_6_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_6_down;
                break;
            case 7:
                iArr[0] = C3594R.drawable.wsdk_walk_type_8_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_8_down;
                break;
            case 8:
                iArr[0] = C3594R.drawable.wsdk_walk_type_9_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_9_down;
                break;
            case 9:
                iArr[0] = C3594R.drawable.wsdk_walk_type_10_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_10_down;
                break;
            case 10:
                iArr[0] = C3594R.drawable.wsdk_walk_type_13_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_13_down;
                break;
            case 11:
                iArr[0] = C3594R.drawable.wsdk_walk_type_14_up;
                iArr[1] = C3594R.drawable.wsdk_walk_type_14_down;
                break;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static int m41671b(String str) {
        if (!TextUtils.isEmpty(str)) {
            int length = f37672d.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (f37672d[i10].equalsIgnoreCase(str)) {
                    int[] iArr = f37669a;
                    if (i10 < iArr.length) {
                        return iArr[i10];
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m41672c(String str) {
        int i10 = C3594R.drawable.wn_start_white;
        if (!TextUtils.isEmpty(str)) {
            int length = f37672d.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (f37672d[i11].equalsIgnoreCase(str)) {
                    return f37671c[i11];
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m41669a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "start.png";
        }
        int length = f37672d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (f37672d[i10].equalsIgnoreCase(str)) {
                return f37673e[i10];
            }
        }
        return "start.png";
    }
}
