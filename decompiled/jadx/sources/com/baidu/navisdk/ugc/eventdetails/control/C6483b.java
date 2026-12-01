package com.baidu.navisdk.ugc.eventdetails.control;

import android.util.SparseIntArray;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.p055ar.base.MsgField;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6483b {

    /* JADX INFO: renamed from: a */
    private static SparseIntArray f30029a;

    /* JADX INFO: renamed from: b */
    private static int[] f30030b;

    /* JADX WARN: Code duplicated, block: B:46:0x0051  */
    /* JADX WARN: Code duplicated, block: B:48:0x0054  */
    /* JADX INFO: renamed from: a */
    public static int m31801a(int i10) {
        if (i10 != 4309) {
            if (i10 != 4310) {
                if (i10 == 5013) {
                    return C4662R.drawable.nsdk_ic_vrrious_camera;
                }
                if (i10 == 5014) {
                    return C4662R.drawable.nsdk_ic_vrrious_police_check;
                }
                switch (i10) {
                    case 2102:
                        return C4662R.drawable.nsdk_ic_speed_fast;
                    case 2103:
                        return C4662R.drawable.nsdk_ic_speed_fast;
                    case MsgField.MSG_ID_TRACK_MODEL_CAN_DISAPPEARING /* 2104 */:
                        return C4662R.drawable.nsdk_ic_speed_fast;
                    case MsgField.MSG_ID_TRACK_MSG_ID_TRACK_LOST /* 2105 */:
                        return C4662R.drawable.nsdk_ic_speed_tortoise;
                    default:
                        switch (i10) {
                            case 2110:
                                return C4662R.drawable.nsdk_ic_speed_tortoise;
                            case 2111:
                                return C4662R.drawable.nsdk_ic_speed_tortoise;
                            case 2112:
                                return C4662R.drawable.nsdk_ic_speed_tortoise;
                            default:
                                switch (i10) {
                                    case 2120:
                                        return C4662R.drawable.nsdk_ic_speed_tortoise;
                                    case 2121:
                                        return C4662R.drawable.nsdk_ic_speed_fast;
                                    case 2122:
                                        return C4662R.drawable.nsdk_ic_speed_fast;
                                    default:
                                        switch (i10) {
                                            case MsgField.MSG_ON_CREATE_CASE_END /* 2201 */:
                                                return C4662R.drawable.nsdk_ic_lot_of_trucks;
                                            case 2202:
                                            case 2205:
                                                return C4662R.drawable.nsdk_ic_man;
                                            case 2203:
                                            case 2204:
                                                return C4662R.drawable.nsdk_ic_zhai_yellow;
                                            case 2206:
                                                return C4662R.drawable.nsdk_ic_panshanlu;
                                            default:
                                                switch (i10) {
                                                    case 3101:
                                                        return C4662R.drawable.nsdk_ic_yongdu;
                                                    case Constant.RESULT_CODE_4301 /* 4301 */:
                                                    case 5007:
                                                        return C4662R.drawable.nsdk_ic_panel_pathway;
                                                    case 5000:
                                                        return C4662R.drawable.nsdk_ic_panel_limit_go_straight;
                                                    case 5001:
                                                        break;
                                                    case 5002:
                                                        return C4662R.drawable.nsdk_ic_panel_limit_turn_right;
                                                    case 5003:
                                                        break;
                                                    case 5004:
                                                        return C4662R.drawable.nsdk_ic_panel_mg_regulation_driver;
                                                    case 5005:
                                                        return C4662R.drawable.nsdk_ic_panel_mg_bicycle_lane;
                                                    case 5006:
                                                        return C4662R.drawable.nsdk_ic_panel_mg_emergency_gate;
                                                    case 5008:
                                                        return C4662R.drawable.nsdk_ic_panel_mg_nunmpy;
                                                    case 5009:
                                                        return C4662R.drawable.nsdk_ic_panel_mg_cross_mutilane;
                                                    default:
                                                        switch (i10) {
                                                            case Constant.RESULT_CODE_4304 /* 4304 */:
                                                                return C4662R.drawable.nsdk_ugc_interaction_small_fenglu;
                                                            case Constant.RESULT_CODE_4305 /* 4305 */:
                                                                return C4662R.drawable.nsdk_ic_panel_limit_turn_right;
                                                            case 4306:
                                                                return C4662R.drawable.nsdk_ic_panel_limit_go_straight;
                                                            default:
                                                                switch (i10) {
                                                                    case 4312:
                                                                        return C4662R.drawable.nsdk_ic_limit_height;
                                                                    case 4313:
                                                                        return C4662R.drawable.nsdk_ic_limit_width;
                                                                    case 4314:
                                                                        return C4662R.drawable.nsdk_ic_limit_weight;
                                                                    case 4315:
                                                                        return C4662R.drawable.nsdk_ugc_icon_truck_cannot_driving;
                                                                    default:
                                                                        switch (i10) {
                                                                            case 4321:
                                                                                return C4662R.drawable.nsdk_ic_panel_pathway_jolt;
                                                                            case 4322:
                                                                                return C4662R.drawable.nsdk_ic_panel_pathway_not_lay;
                                                                            case 4323:
                                                                                return C4662R.drawable.nsdk_ic_panel_pathway_not_light;
                                                                            default:
                                                                                return 0;
                                                                        }
                                                                }
                                                        }
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            return C4662R.drawable.nsdk_ic_panel_limit_turn_round;
        }
        return C4662R.drawable.nsdk_ic_panel_limit_turn_lef;
    }

    /* JADX INFO: renamed from: b */
    public static int m31803b(int i10) {
        m31807d();
        SparseIntArray sparseIntArray = f30029a;
        if (sparseIntArray != null) {
            return sparseIntArray.get(i10, 1);
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    private static void m31805c() {
        if (f30030b == null) {
            f30030b = new int[]{5000, 5001, 5002, 5003, 5004, 5005, 5006, 5007, 5008, 5009, MsgField.MSG_SESSION_INVALID, MsgField.MSG_VPS_STATISTIC, Constant.RESULT_CODE_4301, 4306, 4309, Constant.RESULT_CODE_4305, 4310, Constant.RESULT_CODE_4304, 4321, 4322, 4323, 2102, 2103, MsgField.MSG_ID_TRACK_MODEL_CAN_DISAPPEARING, MsgField.MSG_ID_TRACK_MSG_ID_TRACK_LOST, 2110, 2111, 2112, 2120, 2121, 2122, MsgField.MSG_ON_CREATE_CASE_END, 4312, 4313, 4314, 4315, 2202, 5014, 5013, 2205, 2203, 2206, 2204};
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m31808d(int i10) {
        if (i10 == 4309 || i10 == 4310 || i10 == 5013 || i10 == 5014) {
            return true;
        }
        switch (i10) {
            case 2102:
            case 2103:
            case MsgField.MSG_ID_TRACK_MODEL_CAN_DISAPPEARING /* 2104 */:
            case MsgField.MSG_ID_TRACK_MSG_ID_TRACK_LOST /* 2105 */:
                return true;
            default:
                switch (i10) {
                    case 2110:
                    case 2111:
                    case 2112:
                        return true;
                    default:
                        switch (i10) {
                            case 2120:
                            case 2121:
                            case 2122:
                                return true;
                            default:
                                switch (i10) {
                                    case MsgField.MSG_ON_CREATE_CASE_END /* 2201 */:
                                    case 2202:
                                    case 2203:
                                    case 2204:
                                    case 2205:
                                    case 2206:
                                        return true;
                                    default:
                                        switch (i10) {
                                            case Constant.RESULT_CODE_4301 /* 4301 */:
                                            case 5000:
                                            case 5001:
                                            case 5002:
                                            case 5003:
                                            case 5004:
                                            case 5005:
                                            case 5006:
                                            case 5007:
                                            case 5008:
                                            case 5009:
                                            case MsgField.MSG_SESSION_INVALID /* 50010 */:
                                            case MsgField.MSG_VPS_STATISTIC /* 50011 */:
                                                return true;
                                            default:
                                                switch (i10) {
                                                    case Constant.RESULT_CODE_4304 /* 4304 */:
                                                    case Constant.RESULT_CODE_4305 /* 4305 */:
                                                    case 4306:
                                                        return true;
                                                    default:
                                                        switch (i10) {
                                                            case 4312:
                                                            case 4313:
                                                            case 4314:
                                                            case 4315:
                                                                return true;
                                                            default:
                                                                switch (i10) {
                                                                    case 4321:
                                                                    case 4322:
                                                                    case 4323:
                                                                        return true;
                                                                    default:
                                                                        return false;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: b */
    private static int[] m31804b() {
        return new int[]{MsgField.IMSG_MODE_SHOWING};
    }

    /* JADX INFO: renamed from: c */
    public static boolean m31806c(int i10) {
        m31805c();
        for (int i11 : f30030b) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static void m31807d() {
        if (f30029a == null) {
            f30029a = new SparseIntArray();
            for (int i10 : m31804b()) {
                f30029a.put(i10, 2);
            }
            for (int i11 : m31802a()) {
                f30029a.put(i11, 3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int[] m31802a() {
        return new int[]{3101, Constant.RESULT_CODE_4301, 4306, 4309, Constant.RESULT_CODE_4305, 4310, Constant.RESULT_CODE_4304, 4312, 4313, 4314, 4315, 4321, 4322, 4323, 5000, 5001, 5002, 5003, 5004, 5005, 5006, 5007, 5008, 5009, MsgField.MSG_SESSION_INVALID, MsgField.MSG_VPS_STATISTIC, 2102, 2103, MsgField.MSG_ID_TRACK_MODEL_CAN_DISAPPEARING, MsgField.MSG_ID_TRACK_MSG_ID_TRACK_LOST, 2110, 2111, 2112, 2120, 2121, 2122, MsgField.MSG_ON_CREATE_CASE_END, 2202, 5013, 5014, 2205, 2203, 2206, 2204};
    }
}
