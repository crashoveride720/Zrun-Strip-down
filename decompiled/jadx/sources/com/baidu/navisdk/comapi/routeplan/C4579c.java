package com.baidu.navisdk.comapi.routeplan;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.UIMsg;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4579c {
    /* JADX INFO: renamed from: a */
    public static String m20395a(int i10) {
        int i11;
        if (i10 == 406) {
            i11 = C4662R.string.nsdk_string_rp_toast_fail_calc_cancel;
        } else if (i10 == 423) {
            i11 = C4662R.string.nsdk_string_rp_toast_fail_calc_fail;
        } else if (i10 == 450) {
            i11 = C4662R.string.nsdk_string_rp_toast_network_unconnected;
        } else if (i10 != 9000) {
            switch (i10) {
                case UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE /* 400 */:
                    i11 = C4662R.string.nsdk_string_rp_toast_fail_low_version;
                    break;
                case ARPMessageType.MSG_SWITCH_APP_TYPE /* 401 */:
                    i11 = C4662R.string.nsdk_string_rp_toast_fail_wrong_version;
                    break;
                case 402:
                    i11 = C4662R.string.nsdk_string_rp_toast_fail_no_start;
                    break;
                case 403:
                    i11 = C4662R.string.nsdk_string_rp_toast_fail_no_stop;
                    break;
                case 404:
                    i11 = C4662R.string.nsdk_string_rp_toast_fail_wrong_coord;
                    break;
                default:
                    switch (i10) {
                        case 413:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_start_deviate;
                            break;
                        case 414:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_dest1_deviate;
                            break;
                        case 415:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_dest2_deviate;
                            break;
                        case 416:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_dest3_deviate;
                            break;
                        case 417:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_dest4_deviate;
                            break;
                        case 418:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_dest5_deviate;
                            break;
                        case 419:
                            i11 = C4662R.string.nsdk_string_rp_toast_fail_too_close;
                            break;
                        case 420:
                            i11 = C4662R.string.nsdk_string_rp_toast_data_lack_failed;
                            break;
                        default:
                            i11 = -1;
                            break;
                    }
                    break;
            }
        } else {
            i11 = C4662R.string.nsdk_string_rp_toast_fail_district_error;
        }
        try {
            return i11 != -1 ? JarUtils.getResources().getString(i11) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_toast_calc_route_failed);
        } catch (Exception unused) {
            return "晕，小度不知怎么走了，请重试一次吧~";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m20396b(int i10) {
        int i11;
        if (i10 == 5030) {
            i11 = C4662R.string.nsdk_string_rp_toast_network_unconnected;
        } else if (i10 == 5031) {
            i11 = C4662R.string.nsdk_string_rp_on2off_network_error;
        } else if (i10 != 5200) {
            switch (i10) {
                case 5000:
                    i11 = C4662R.string.nsdk_string_rp_toast_route_node_not_complete;
                    break;
                case 5001:
                    i11 = C4662R.string.nsdk_string_rp_start_or_dest_invalid;
                    break;
                case 5002:
                    i11 = C4662R.string.nsdk_string_rp_toast_fail_too_close;
                    break;
                default:
                    switch (i10) {
                        case 5050:
                            i11 = C4662R.string.nsdk_string_rp_toast_calc_route_failed;
                            break;
                        case 5051:
                            i11 = C4662R.string.nsdk_string_rp_toast_set_start_failed;
                            break;
                        case 5052:
                            i11 = C4662R.string.nsdk_string_rp_toast_set_end_failed;
                            break;
                        case 5053:
                            i11 = C4662R.string.nsdk_string_rp_toast_offline_avoid_tafficjam_error;
                            break;
                        default:
                            i11 = -1;
                            break;
                    }
                    break;
            }
        } else {
            i11 = C4662R.string.nsdk_string_rp_toast_loc_invalid;
        }
        try {
            return i11 != -1 ? JarUtils.getResources().getString(i11) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_toast_calc_route_failed);
        } catch (Exception unused) {
            return "";
        }
    }
}
