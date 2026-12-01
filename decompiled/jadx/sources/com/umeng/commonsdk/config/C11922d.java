package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.commonsdk.config.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11922d {

    /* JADX INFO: renamed from: a */
    public static final long f67936a = 1000;

    /* JADX INFO: renamed from: b */
    public static final String f67937b = "_LAST_FIELD";

    /* JADX INFO: renamed from: c */
    public static final String f67938c = "3749699455";

    /* JADX INFO: renamed from: d */
    public static final String f67939d = "2130669566";

    /* JADX INFO: renamed from: e */
    public static final String f67940e = "262139";

    /* JADX INFO: renamed from: f */
    public static final String f67941f = "1983";

    /* JADX INFO: renamed from: g */
    public static final int f67942g = 64;

    /* JADX INFO: renamed from: l */
    private static Map<String, String[]> f67947l = new HashMap();

    /* JADX INFO: renamed from: h */
    public static String[] f67943h = new String[a.values().length];

    /* JADX INFO: renamed from: i */
    public static String[] f67944i = new String[b.values().length];

    /* JADX INFO: renamed from: j */
    public static String[] f67945j = new String[c.values().length];

    /* JADX INFO: renamed from: k */
    public static String[] f67946k = new String[d.values().length];

    /* JADX INFO: renamed from: com.umeng.commonsdk.config.d$a */
    public enum a {
        header_utoken,
        header_cpu,
        header_mccmnc,
        header_sub_os_name,
        header_sub_os_version,
        header_device_type,
        header_device_id_imei,
        header_device_id_mac,
        header_device_id_android_id,
        header_device_id_serialNo,
        header_bulid,
        header_os_version,
        header_resolution,
        header_mc,
        header_timezone,
        header_local_info,
        header_carrier,
        header_access,
        header_tracking_imei,
        header_tracking_android_id,
        header_tracking_utdid,
        header_tracking_idmd5,
        header_tracking_idfa,
        header_tracking_mac,
        header_tracking_serial,
        header_tracking_uuid,
        header_tracking_uop,
        header_tracking_oldumid,
        header_tracking_newumid,
        header_ekv_send_on_exit,
        header_device_oaid,
        header_local_ip,
        header_foreground_count,
        header_first_resume,
        header_sub_os_info,
        header_ntf_switch,
        header_ringer_mode,
        _LAST_FIELD
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.config.d$b */
    public enum b {
        inner_rs,
        inner_by,
        inner_gp,
        inner_to,
        inner_mo,
        inner_ca,
        inner_fl,
        inner_gdf_r,
        inner_thm_z,
        inner_dsk_s,
        inner_sd,
        inner_build,
        inner_sr,
        inner_scr,
        inner_sinfo,
        inner_winfo,
        inner_input,
        inner_bt,
        inner_mem,
        inner_cpu,
        inner_rom,
        inner_bstn,
        inner_cam,
        inner_appls,
        inner_lbs,
        internal_run_server,
        internal_imsi,
        internal_meid,
        tp_tp,
        inner_imei2,
        inner_iccid,
        inner_batt2,
        inner_build2,
        inner_cpu2,
        ccg_switch,
        check_system_app,
        check_pus_permission,
        ekv_smart_check,
        _LAST_FIELD
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.config.d$c */
    public enum c {
        push_cpu,
        push_imei,
        push_mac,
        push_android_id,
        push_serialNo,
        push_settings_android_id,
        push_network_access_mode,
        push_on_line,
        push_time_zone,
        push_locale_info,
        push_resolution,
        push_operator,
        push_utdid,
        push_service_work,
        push_service_name,
        push_intent_exist,
        push_data_data,
        push_notification_enabled,
        _LAST_FIELD
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.config.d$d */
    public enum d {
        share_device_id,
        share_imsi,
        share_iccid,
        share_sn,
        share_net_accmode,
        share_android_id,
        share_wifi_mac,
        share_sd_size,
        share_ssid,
        share_resolution,
        share_conn_type,
        _LAST_FIELD
    }

    static {
        String[] strArr = f67943h;
        if (strArr != null && strArr.length > 0) {
            for (int i10 = 0; i10 < a.values().length; i10++) {
                f67943h[i10] = a.values()[i10].toString();
            }
            Map<String, String[]> map = f67947l;
            if (map != null) {
                map.put(a.class.getName(), f67943h);
            }
        }
        String[] strArr2 = f67944i;
        if (strArr2 != null && strArr2.length > 0) {
            for (int i11 = 0; i11 < b.values().length; i11++) {
                f67944i[i11] = b.values()[i11].toString();
            }
            Map<String, String[]> map2 = f67947l;
            if (map2 != null) {
                map2.put(b.class.getName(), f67944i);
            }
        }
        String[] strArr3 = f67945j;
        if (strArr3 != null && strArr3.length > 0) {
            for (int i12 = 0; i12 < c.values().length; i12++) {
                f67945j[i12] = c.values()[i12].toString();
            }
            Map<String, String[]> map3 = f67947l;
            if (map3 != null) {
                map3.put(c.class.getName(), f67945j);
            }
        }
        String[] strArr4 = f67946k;
        if (strArr4 == null || strArr4.length <= 0) {
            return;
        }
        for (int i13 = 0; i13 < d.values().length; i13++) {
            f67946k[i13] = d.values()[i13].toString();
        }
        Map<String, String[]> map4 = f67947l;
        if (map4 != null) {
            map4.put(d.class.getName(), f67946k);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65370a(String str) {
        return (str == null || str.length() <= 0 || f67937b.equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static String[] m65371b(String str) {
        if (str == null || str.length() <= 0 || !f67947l.containsKey(str)) {
            return null;
        }
        return f67947l.get(str);
    }
}
