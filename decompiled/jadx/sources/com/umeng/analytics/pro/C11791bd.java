package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.umeng.umcrash.UMCrash;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bd */
/* JADX INFO: loaded from: classes3.dex */
public class C11791bd {

    /* JADX INFO: renamed from: A */
    public static final String f66923A = "rtd";

    /* JADX INFO: renamed from: B */
    public static final String f66924B = "lepd";

    /* JADX INFO: renamed from: C */
    public static final String f66925C = "ccfg";

    /* JADX INFO: renamed from: D */
    private static Map<String, String> f66926D = null;

    /* JADX INFO: renamed from: E */
    private static String f66927E = null;

    /* JADX INFO: renamed from: a */
    public static final String f66928a = "env";

    /* JADX INFO: renamed from: b */
    public static final String f66929b = "exp";

    /* JADX INFO: renamed from: c */
    public static final String f66930c = "imp";

    /* JADX INFO: renamed from: d */
    public static final String f66931d = "ua";

    /* JADX INFO: renamed from: e */
    public static final String f66932e = "zc";

    /* JADX INFO: renamed from: f */
    public static final String f66933f = "id";

    /* JADX INFO: renamed from: g */
    public static final String f66934g = "zf";

    /* JADX INFO: renamed from: h */
    public static final String f66935h = "exid";

    /* JADX INFO: renamed from: i */
    public static final String f66936i = "ucc";

    /* JADX INFO: renamed from: j */
    public static final String f66937j = "ugc";

    /* JADX INFO: renamed from: k */
    public static final String f66938k = "usi";

    /* JADX INFO: renamed from: l */
    public static final String f66939l = "uso";

    /* JADX INFO: renamed from: m */
    public static final String f66940m = "user";

    /* JADX INFO: renamed from: n */
    public static final String f66941n = "uspi";

    /* JADX INFO: renamed from: o */
    public static final String f66942o = "dtfn";

    /* JADX INFO: renamed from: p */
    public static final String f66943p = "pr";

    /* JADX INFO: renamed from: q */
    public static final String f66944q = "upg";

    /* JADX INFO: renamed from: r */
    public static final String f66945r = "pri";

    /* JADX INFO: renamed from: s */
    public static final String f66946s = "probe";

    /* JADX INFO: renamed from: t */
    public static final String f66947t = "bl";

    /* JADX INFO: renamed from: u */
    public static final String f66948u = "wl";

    /* JADX INFO: renamed from: v */
    public static final String f66949v = "subp";

    /* JADX INFO: renamed from: w */
    public static final String f66950w = "subua";

    /* JADX INFO: renamed from: x */
    public static final String f66951x = "sta";

    /* JADX INFO: renamed from: y */
    public static final String f66952y = "emi";

    /* JADX INFO: renamed from: z */
    public static final String f66953z = "sli";

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bd$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11791bd f66954a = new C11791bd();

        private a() {
        }
    }

    static {
        HashMap map = new HashMap();
        f66926D = map;
        f66927E = "";
        map.put(f66928a, "envelope");
        f66926D.put(f66929b, ".umeng");
        f66926D.put(f66930c, ".imprint");
        f66926D.put(f66931d, "ua.db");
        f66926D.put(f66932e, "umeng_zero_cache.db");
        f66926D.put("id", "umeng_it.cache");
        f66926D.put(f66934g, "umeng_zcfg_flag");
        f66926D.put(f66935h, "exid.dat");
        f66926D.put(f66936i, "umeng_common_config");
        f66926D.put(f66937j, "umeng_general_config");
        f66926D.put(f66938k, UMCrash.KEY_CALLBACK_SESSION_ID);
        f66926D.put(f66939l, "umeng_sp_oaid");
        f66926D.put(f66940m, "mobclick_agent_user_");
        f66926D.put(f66941n, "umeng_subprocess_info");
        f66926D.put(f66942o, "delayed_transmission_flag_new");
        f66926D.put("pr", "umeng_policy_result_flag");
        f66926D.put(f66944q, "um_policy_grant");
        f66926D.put(f66945r, "um_pri");
        f66926D.put(f66946s, "UM_PROBE_DATA");
        f66926D.put(f66947t, "ekv_bl");
        f66926D.put(f66948u, "ekv_wl");
        f66926D.put(f66949v, C11870g.f67466a);
        f66926D.put(f66950w, "ua_");
        f66926D.put(f66951x, "stateless");
        f66926D.put(f66952y, ".emitter");
        f66926D.put(f66953z, "um_slmode_sp");
        f66926D.put(f66923A, "um_rtd_conf");
        f66926D.put(f66924B, "");
        f66926D.put(f66925C, ".dmpvedpogjhejs.cfg");
    }

    /* JADX INFO: renamed from: a */
    public void m64670a(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(f66927E)) {
            if (str.length() > 3) {
                f66927E = str.substring(0, 3).concat(JNISearchConst.LAYER_ID_DIVIDER);
            } else {
                f66927E = str.concat(JNISearchConst.LAYER_ID_DIVIDER);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m64671b(String str) {
        if (!f66926D.containsKey(str)) {
            return "";
        }
        String str2 = f66926D.get(str);
        if (f66929b.equalsIgnoreCase(str) || f66930c.equalsIgnoreCase(str) || f66952y.equalsIgnoreCase(str)) {
            return "." + f66927E + str2.substring(1);
        }
        return f66927E + str2;
    }

    private C11791bd() {
    }

    /* JADX INFO: renamed from: a */
    public void m64669a() {
        f66927E = "";
    }

    /* JADX INFO: renamed from: b */
    public static C11791bd m64668b() {
        return a.f66954a;
    }
}
