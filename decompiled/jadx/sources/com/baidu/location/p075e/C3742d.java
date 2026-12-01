package com.baidu.location.p075e;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: com.baidu.location.e.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3742d {

    /* JADX INFO: renamed from: a */
    public static String f17729a = "loc.map.baidu.com";

    /* JADX INFO: renamed from: b */
    public static String f17730b = "https://blg.map.baidu.com/map_loc_debug/debug_url.json";

    /* JADX INFO: renamed from: c */
    public static String f17731c = "https://loc.map.baidu.com/sdk_ep.php";

    /* JADX INFO: renamed from: d */
    public static String f17732d = "https://loc.map.baidu.com/tcu.php";

    /* JADX INFO: renamed from: e */
    public static String f17733e = "https://loc.map.baidu.com/sdk.php";

    /* JADX INFO: renamed from: f */
    public static String f17734f = "https://loc.map.baidu.com/cfgs/loc/commcfgs";

    /* JADX INFO: renamed from: g */
    public static String f17735g = "https://client.map.baidu.com/phpui2/?";

    /* JADX INFO: renamed from: h */
    public static String f17736h = "https://loc.map.baidu.com/cfgs/indoorloc/indoorroadnet";

    /* JADX INFO: renamed from: i */
    public static String f17737i = "https://aispace.baidu.com/cfgs/indoorloc/indoorbldgrects";

    /* JADX INFO: renamed from: j */
    public static String f17738j = "https://parking.baidu.com/parking/api/parkingdata/getcarportlistforlocation?";

    /* JADX INFO: renamed from: k */
    public static String f17739k = "https://daup.map.baidu.com/cltr/rcvr";

    /* JADX INFO: renamed from: l */
    public static String f17740l = "https://loc.map.baidu.com/vdr_yawcheck";

    /* JADX INFO: renamed from: m */
    public static String f17741m = "https://ofloc.map.baidu.com/locnd";

    /* JADX INFO: renamed from: n */
    public static String f17742n = "https://ofloc.map.baidu.com/locnu";

    /* JADX INFO: renamed from: o */
    public static String f17743o = "https://aispace.baidu.com/aispacelbs/receiver/recordlog";

    /* JADX INFO: renamed from: p */
    public static String f17744p = "https://ofloc.map.baidu.com/LocBrokerService/do_loc_map_match";

    /* JADX INFO: renamed from: q */
    public static String f17745q = "https://ofloc.map.baidu.com/PlanarStartService/detect_parking_exits";

    /* JADX INFO: renamed from: r */
    public static String f17746r = "https://loc.map.baidu.com/gpsz";

    /* JADX INFO: renamed from: s */
    public static String f17747s = "https://loc.map.baidu.com/indoorlocbuildinginfo.php";

    /* JADX INFO: renamed from: t */
    public static String f17748t = "https://loc.map.baidu.com/cc.php";

    /* JADX INFO: renamed from: a */
    public static void m16450a() {
        for (Field field : C3742d.class.getDeclaredFields()) {
            if (field.getType().equals(String.class) && Modifier.isStatic(field.getModifiers())) {
                try {
                    field.set(null, field.get(null).toString().replace("//" + f17729a, "//cnloc.map.baidu.com"));
                } catch (Exception unused) {
                }
            }
        }
    }
}
