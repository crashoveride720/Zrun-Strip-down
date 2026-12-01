package com.baidu.platform.comapi.wnplatform.p215i;

import com.baidu.entity.p068pb.PoiResult;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.i.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7814d {

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.i.d$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f38087a;

        static {
            int[] iArr = new int[RouteGuideKind.values().length];
            f38087a = iArr;
            try {
                iArr[RouteGuideKind.NE_Maneuver_Kind_Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Right_Front.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Right_Back.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Left_Back.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Left.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Left_Front.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Left_Front_Straight.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Right_Front_Straight.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Front.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Left_PassRoad_Front.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Front.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Right_PassRoad_Front.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Left_PassRoad_UTurn.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Right_PassRoad_UTurn.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Right_Front.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Left_Front.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Left_Back.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Left_Front.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Right_Front.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Right_Back.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Left.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Left.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_PassRoad_Left.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_PassRoad_Right.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Right.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Right.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Goto_Left_Road.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Goto_Right_Road.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Goto_Left_Road_UTurn.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Goto_Right_Road_UTurn.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Start.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Dest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_OverlineBridge.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_UndergroundPassage.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Ring.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Park.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Square.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Ladder.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Waypoint.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_LEFT_THREE_LEFT.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_LEFT_THREE_MID.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_LEFT_THREE_RIGHT.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_LEFT_TWO_LEFT.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_LEFT_TWO_RIGHT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_RIGHT_THREE_LEFT.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_RIGHT_THREE_MID.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_RIGHT_THREE_RIGHT.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_RIGHT_TWO_LEFT.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_TURN_RIGHT_TWO_RIGHT.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_STRAIGHT_THREE_LEFT.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_STRAIGHT_THREE_MID.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_STRAIGHT_THREE_RIGHT.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_STRAIGHT_TWO_LEFT.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f38087a[RouteGuideKind.NE_WTT_NAV_STRAIGHT_TWO_RIGHT.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Ferry.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_in_Door.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_out_Door.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Elevator.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Stair.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Escalator.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_Security_Check.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_IndoorStart.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_IndoorDest.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_OutOverlineBridge.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_PassOverlineBridge.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_PassUndergroundPassage.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_OutUndergroundPassage.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f38087a[RouteGuideKind.NE_Maneuver_Kind_IndoorWalking.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f38087a[RouteGuideKind.NE_MANEUVER_KIND_SUBWAYSTATION.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f38087a[RouteGuideKind.NE_MANEUVER_KIND_PASSSUBWAYSTATION.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f38087a[RouteGuideKind.NE_MANEUVER_KIND_OUTSUBWAYSTATION.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42062a(RouteGuideKind routeGuideKind) {
        switch (a.f38087a[routeGuideKind.ordinal()]) {
            case 1:
                return "bn_turn_front.png";
            case 2:
                return "bn_turn_right_front.png";
            case 3:
                return "bn_turn_right.png";
            case 4:
                return "bn_turn_right_back.png";
            case 5:
                return "bn_turn_left_back.png";
            case 6:
                return "bn_turn_left.png";
            case 7:
                return "bn_turn_left_front.png";
            case 8:
                return "bn_turn_left_front_straight.png";
            case 9:
                return "bn_turn_right_front_straight.png";
            case 10:
            case 11:
                return "bn_turn_left_passroad_front.png";
            case 12:
            case 13:
                return "bn_turn_right_passroad_front.png";
            case 14:
                return "bn_turn_left_passroad_uturn.png";
            case 15:
                return "bn_turn_right_passroad_uturn.png";
            case 16:
                return "bn_turn_left_diagonal_passroad_right_front.png";
            case 17:
                return "bn_turn_left_diagonal_passroad_left_front.png";
            case 18:
                return "bn_turn_left_diagonal_passroad_left_back.png";
            case 19:
                return "bn_turn_right_diagonal_passroad_left_front.png";
            case 20:
                return "bn_turn_right_diagonal_passroad_right_front.png";
            case 21:
                return "bn_turn_right_diagonal_passroad_right_back.png";
            case 22:
            case 23:
            case 24:
                return "bn_turn_passroad_left.png";
            case 25:
            case 26:
            case 27:
                return "bn_turn_passroad_right.png";
            case 28:
                return "bn_turn_goto_leftroad_front.png";
            case 29:
                return "bn_turn_goto_rightroad_front.png";
            case 30:
                return "bn_turn_goto_leftroad_uturn.png";
            case 31:
                return "bn_turn_goto_rightroad_uturn.png";
            case 32:
                return "bn_start.png";
            case 33:
                return "bn_dest.png";
            case 34:
                return "bn_overline_bridge.png";
            case 35:
                return "bn_underground_passage.png";
            case 36:
                return "bn_ring.png";
            case 37:
                return "bn_park.png";
            case 38:
                return "bn_square.png";
            case 39:
                return "bn_ladder.png";
            case 40:
                return "bn_waypoint.png";
            case 41:
                return "bn_turn_left_3branch_left.png";
            case 42:
                return "bn_turn_left_3branch_mid.png";
            case 43:
                return "bn_turn_left_3branch_right.png";
            case 44:
                return "bn_turn_left_2branch_left.png";
            case 45:
                return "bn_turn_left_2branch_right.png";
            case 46:
                return "bn_turn_right_3branch_left.png";
            case 47:
                return "bn_turn_right_3branch_mid.png";
            case 48:
                return "bn_turn_right_3branch_right.png";
            case 49:
                return "bn_turn_right_2branch_left.png";
            case 50:
                return "bn_turn_right_2branch_right.png";
            case 51:
                return "bn_turn_front_3branch_left.png";
            case 52:
                return "bn_turn_front_3branch_center.png";
            case 53:
                return "bn_turn_front_3branch_right.png";
            case 54:
                return "bn_turn_front_2branch_left.png";
            case 55:
                return "bn_turn_front_2branch_right.png";
            case 56:
                return "wn_ship.png";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m42063b(RouteGuideKind routeGuideKind) {
        switch (a.f38087a[routeGuideKind.ordinal()]) {
            case 1:
                return "wn_turn_front.png";
            case 2:
                return "wn_turn_right_front.png";
            case 3:
                return "wn_turn_right.png";
            case 4:
                return "wn_turn_right_back.png";
            case 5:
                return "wn_turn_left_back.png";
            case 6:
                return "wn_turn_left.png";
            case 7:
                return "wn_turn_left_front.png";
            case 8:
                return "wn_turn_left_front_straight.png";
            case 9:
                return "wn_turn_right_front_straight.png";
            case 10:
            case 11:
                return "wn_turn_left_passroad_front.png";
            case 12:
            case 13:
                return "wn_turn_right_passroad_front.png";
            case 14:
                return "wn_turn_left_passroad_uturn.png";
            case 15:
                return "wn_turn_right_passroad_uturn.png";
            case 16:
                return "wn_turn_left_diagonal_passroad_right_front.png";
            case 17:
                return "wn_turn_left_diagonal_passroad_left_front.png";
            case 18:
                return "wn_turn_left_diagonal_passroad_left_back.png";
            case 19:
                return "wn_turn_right_diagonal_passroad_left_front.png";
            case 20:
                return "wn_turn_right_diagonal_passroad_right_front.png";
            case 21:
                return "wn_turn_right_diagonal_passroad_right_back.png";
            case 22:
            case 23:
            case 24:
                return "wn_turn_passroad_left.png";
            case 25:
            case 26:
            case 27:
                return "wn_turn_passroad_right.png";
            case 28:
                return "wn_turn_goto_leftroad_front.png";
            case 29:
                return "wn_turn_goto_rightroad_front.png";
            case 30:
                return "wn_turn_goto_leftroad_uturn.png";
            case 31:
                return "wn_turn_goto_rightroad_uturn.png";
            case 32:
                return "wn_start.png";
            case 33:
                return "wn_dest.png";
            case 34:
                return "wn_overline_bridge.png";
            case 35:
                return "wn_underground_passage.png";
            case 36:
                return "wn_ring.png";
            case 37:
                return "wn_park.png";
            case 38:
                return "wn_square.png";
            case 39:
                return "wn_ladder.png";
            case 40:
                return "wn_waypoint.png";
            case 41:
                return "wn_turn_left_3branch_left.png";
            case 42:
                return "wn_turn_left_3branch_mid.png";
            case 43:
                return "wn_turn_left_3branch_right.png";
            case 44:
                return "wn_turn_left_2branch_left.png";
            case 45:
                return "wn_turn_left_2branch_right.png";
            case 46:
                return "wn_turn_right_3branch_left.png";
            case 47:
                return "wn_turn_right_3branch_mid.png";
            case 48:
                return "wn_turn_right_3branch_right.png";
            case 49:
                return "wn_turn_right_2branch_left.png";
            case 50:
                return "wn_turn_right_2branch_right.png";
            case 51:
                return "wn_turn_front_3branch_left.png";
            case 52:
                return "wn_turn_front_3branch_center.png";
            case 53:
                return "wn_turn_front_3branch_right.png";
            case 54:
                return "wn_turn_front_2branch_left.png";
            case 55:
                return "wn_turn_front_2branch_right.png";
            case 56:
                return "wn_ship.png";
            case 57:
            case 58:
                return "wn_door.png";
            case 59:
                return "wn_elevator.png";
            case 60:
                return "wn_stair.png";
            case 61:
                return "wn_escalator.png";
            case 62:
                return "wn_security_check.png";
            case 63:
            case 64:
                return "wn_indoor_bianjie.png";
            case 65:
                return "wn_out_overline_bridge.png";
            case 66:
                return "wn_pass_overline_bridge.png";
            case 67:
                return "wn_pass_underground_passege.png";
            case 68:
                return "wn_out_underground_passege.png";
            case 69:
                return "wn_indoor_walk.png";
            case 70:
            case 71:
            case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                return "wn_subway.png";
            default:
                return "";
        }
    }
}
