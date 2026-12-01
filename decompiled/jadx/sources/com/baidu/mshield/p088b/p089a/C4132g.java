package com.baidu.mshield.p088b.p089a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.sec.privacy.p230e.C7967a;
import com.baidu.sec.privacy.p232f.C7973c;
import com.baidu.sec.privacy.p232f.C7977g;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.mshield.b.a.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4132g {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, String> f20662a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static String m17955a(String str) {
        try {
            HashMap<String, String> map = f20662a;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C7973c.m42769a(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m17958b(Context context) {
        try {
            String strM17954a = m17954a(context);
            if (TextUtils.isEmpty(strM17954a)) {
                return "";
            }
            if (strM17954a.equalsIgnoreCase("HUAWEI")) {
                return "EmotionUI";
            }
            if (strM17954a.equalsIgnoreCase("HONOR")) {
                return "MagicUI";
            }
            if (strM17954a.equalsIgnoreCase("XIAOMI")) {
                return C7977g.m42817a("ro.miui.ui.version.name", "MIUI");
            }
            if (strM17954a.equalsIgnoreCase("OPPO")) {
                return "ColorOS";
            }
            if (strM17954a.equalsIgnoreCase("VIVO")) {
                return C7977g.m42817a("ro.vivo.os.name", "Funtouch");
            }
            if (strM17954a.equalsIgnoreCase("BBK")) {
                return "BBK";
            }
            if (strM17954a.equalsIgnoreCase("MEIZU")) {
                return C7977g.m42817a("ro.build.user", "Flyme");
            }
            if (strM17954a.equalsIgnoreCase("samsung")) {
                return "SAMSUNG";
            }
            if (strM17954a.equalsIgnoreCase("GiONEE")) {
                return C7977g.m42817a("ro.build.display.id", "Amigo");
            }
            if (strM17954a.equalsIgnoreCase("ZTE")) {
                String strM17953a = m17953a();
                return (TextUtils.isEmpty(strM17953a) || !strM17953a.equalsIgnoreCase("X9180")) ? C7977g.m42817a("ro.build.nubia.rom.name", "ZTE") : "Bliss";
            }
            if (strM17954a.equalsIgnoreCase("LeMobile") || strM17954a.equalsIgnoreCase("Letv")) {
                return "EUI";
            }
            if (strM17954a.equalsIgnoreCase("LENOVO")) {
                return "LENOVO";
            }
            if (strM17954a.equalsIgnoreCase("YuLong")) {
                return "COOLUI";
            }
            if (strM17954a.equalsIgnoreCase("OnePlus")) {
                return "H2OS";
            }
            if (strM17954a.equalsIgnoreCase("QiKU")) {
                return "QIKU";
            }
            if (strM17954a.equalsIgnoreCase("nubia")) {
                return C7977g.m42817a("ro.build.nubia.rom.name", "NUBIAUI");
            }
            if (strM17954a.equalsIgnoreCase("motorola")) {
                return "MOTOROLA";
            }
            if (strM17954a.equalsIgnoreCase("HTC")) {
                return "HTC Sense";
            }
            if (strM17954a.equalsIgnoreCase("ZUK")) {
                return "ZUI";
            }
            if (strM17954a.equalsIgnoreCase("coolpad")) {
                return "COOLPAD";
            }
            if (strM17954a.equalsIgnoreCase("360")) {
                return C7977g.m42817a("ro.build.uiversion", "360");
            }
            if (strM17954a.equalsIgnoreCase("K-Touch")) {
                return "KTOUCH";
            }
            if (strM17954a.equalsIgnoreCase("MeiTu")) {
                return C7977g.m42817a("ro.build.user", "MEITU");
            }
            if (strM17954a.equalsIgnoreCase("DOOV")) {
                return C7977g.m42817a("ro.fota.oem", "DOOV");
            }
            if (strM17954a.equalsIgnoreCase("TCL")) {
                return "TCL";
            }
            if (strM17954a.equalsIgnoreCase("Yota Devices Limited")) {
                return "Yota";
            }
            if (strM17954a.equalsIgnoreCase("lge")) {
                return C7977g.m42817a("ro.build.product", "LGE");
            }
            if (strM17954a.equalsIgnoreCase("hisense")) {
                return "VISION";
            }
            if (strM17954a.equalsIgnoreCase("Changhong")) {
                return "CHANGHONG";
            }
            if (strM17954a.equalsIgnoreCase("Sony")) {
                return "Sony";
            }
            if (strM17954a.equalsIgnoreCase("smartisan")) {
                return "smartisan";
            }
            if (strM17954a.equalsIgnoreCase("NM")) {
                return "newman";
            }
            return strM17954a.equalsIgnoreCase("REALME") ? "realmeUI" : "";
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m17960c(Context context) {
        try {
            String strM17954a = m17954a(context);
            String strM42817a = C7977g.m42817a("ro.build.display.id", "");
            if (!TextUtils.isEmpty(strM17954a)) {
                if (strM17954a.equalsIgnoreCase("HUAWEI")) {
                    return C7977g.m42817a("ro.build.version.emui", strM42817a);
                }
                if (strM17954a.equalsIgnoreCase("XIAOMI")) {
                    return C7977g.m42817a("ro.build.version.incremental", strM42817a);
                }
                if (strM17954a.equalsIgnoreCase("OPPO")) {
                    return C7977g.m42817a("ro.build.version.opporom", strM42817a);
                }
                if (strM17954a.equalsIgnoreCase("VIVO")) {
                    return C7977g.m42817a("ro.vivo.rom.version", strM42817a);
                }
                if (strM17954a.equalsIgnoreCase("BBK")) {
                    return C7977g.m42817a("ro.build.version.bbk", strM42817a);
                }
                if (strM17954a.equalsIgnoreCase("MEIZU")) {
                    return C7977g.m42817a("ro.build.version.incremental", strM42817a);
                }
                if (!strM17954a.equalsIgnoreCase("SAMSUNG") && !strM17954a.equalsIgnoreCase("GiONEE")) {
                    if (strM17954a.equalsIgnoreCase("ZTE")) {
                        String strM42817a2 = C7977g.m42817a("ro.build.rom.id", strM42817a);
                        if (!strM42817a.equals(strM42817a2)) {
                            return strM42817a2;
                        }
                        String strM42817a3 = C7977g.m42817a("apps.setting.product.release", strM42817a);
                        return strM42817a.equals(strM42817a3) ? C7977g.m42817a("ro.bliss.display.version", strM42817a) : strM42817a3;
                    }
                    if (!strM17954a.equalsIgnoreCase("LeMobile") && !strM17954a.equalsIgnoreCase("Letv")) {
                        if (strM17954a.equalsIgnoreCase("LENOVO")) {
                            String strM17953a = m17953a();
                            if (!TextUtils.isEmpty(strM17953a)) {
                                if (strM17953a.equalsIgnoreCase("Lenovo A5800-D")) {
                                    return C7977g.m42817a("ro.build.cmccdisplay.id", strM42817a);
                                }
                                if (strM17953a.equalsIgnoreCase("Lenovo K900")) {
                                    return C7977g.m42817a("ro.build.version.incremental", strM42817a);
                                }
                            }
                        } else if (!strM17954a.equalsIgnoreCase("YuLong")) {
                            if (strM17954a.equalsIgnoreCase("OnePlus")) {
                                return C7977g.m42817a("ro.rom.version", strM42817a);
                            }
                            if (strM17954a.equalsIgnoreCase("QiKU")) {
                                return C7977g.m42817a("ro.build.uiversion", strM42817a);
                            }
                            if (strM17954a.equalsIgnoreCase("nubia")) {
                                return C7977g.m42817a("ro.build.rom.id", strM42817a);
                            }
                            if (!strM17954a.equalsIgnoreCase("motorola")) {
                                if (strM17954a.equalsIgnoreCase("HTC")) {
                                    return C7977g.m42817a("ro.build.sense.version", strM42817a);
                                }
                                if (strM17954a.equalsIgnoreCase("ZUK")) {
                                    return C7977g.m42817a("ro.build.version.incremental", strM42817a);
                                }
                                if (strM17954a.equalsIgnoreCase("K-Touch")) {
                                    return C7977g.m42817a("ro.yunos.version", strM42817a);
                                }
                                if (strM17954a.equalsIgnoreCase("MeiTu")) {
                                    return C7977g.m42817a("ro.build.version.meios", strM42817a);
                                }
                                if (strM17954a.equalsIgnoreCase("DOOV")) {
                                    return C7977g.m42817a("ro.fota.version", strM42817a);
                                }
                                if (strM17954a.equalsIgnoreCase("hisense")) {
                                    String strM17953a2 = m17953a();
                                    if (!TextUtils.isEmpty(strM17953a2)) {
                                        if (strM17953a2.equalsIgnoreCase("hisense e76")) {
                                            return C7977g.m42817a("ro.hs.ui.style", strM42817a);
                                        }
                                        if (strM17953a2.equalsIgnoreCase("hisense e51-m")) {
                                            return C7977g.m42817a("hw.cabl.version", strM42817a);
                                        }
                                    }
                                } else {
                                    if (strM17954a.equalsIgnoreCase("Changhong")) {
                                        return C7977g.m42817a("ro.fota.version", strM42817a);
                                    }
                                    if (strM17954a.equalsIgnoreCase("smartisan")) {
                                        return C7977g.m42817a("ro.smartisan.version", strM42817a);
                                    }
                                    if (strM17954a.equalsIgnoreCase("NM")) {
                                        return C7977g.m42817a("ro.xh.display.version", strM42817a);
                                    }
                                    if (strM17954a.equalsIgnoreCase("HONOR")) {
                                        return C7977g.m42817a("ro.build.version.emui", strM42817a);
                                    }
                                    if (strM17954a.equalsIgnoreCase("REALME")) {
                                        return C7977g.m42817a("ro.build.version.opporom", strM42817a);
                                    }
                                }
                            }
                        }
                    }
                    return C7977g.m42817a("ro.letv.release.version", strM42817a);
                }
            }
            return strM42817a;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17953a() {
        return m17955a("mod");
    }

    /* JADX INFO: renamed from: a */
    public static String m17954a(Context context) {
        return C7967a.m42712a(context).m42725b();
    }

    /* JADX INFO: renamed from: a */
    public static void m17956a(HashMap<String, String> map) {
        if (map != null) {
            HashMap<String, String> map2 = f20662a;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m17957b() {
        return m17955a("arv");
    }

    /* JADX INFO: renamed from: b */
    public static void m17959b(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f20662a) {
                    try {
                        for (String str : map.keySet()) {
                            f20662a.put(str, map.get(str));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C7973c.m42769a(th3);
            }
        }
    }
}
