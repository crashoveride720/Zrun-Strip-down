package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p095rp.p096b.C4153a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4168g;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.jieli.component.utils.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mshield.sharedpreferences.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4159a {

    /* JADX INFO: renamed from: a */
    public static C4159a f20719a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences f20720b;

    /* JADX INFO: renamed from: c */
    public SharedPreferences.Editor f20721c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences f20722d;

    /* JADX INFO: renamed from: e */
    public SharedPreferences.Editor f20723e;

    /* JADX INFO: renamed from: f */
    public SharedPreferences f20724f;

    /* JADX INFO: renamed from: g */
    public SharedPreferences.Editor f20725g;

    /* JADX INFO: renamed from: h */
    public Context f20726h;

    /* JADX INFO: renamed from: i */
    public int f20727i;

    /* JADX INFO: renamed from: j */
    public String f20728j = null;

    /* JADX INFO: renamed from: k */
    public Map<String, SharedPreferences> f20729k = new HashMap();

    public C4159a(Context context) {
        this.f20726h = context;
        this.f20727i = C4162a.m18194h(context);
        C4134a.m17967b("checking platformName:mshield_SOFIRE");
        m18137i();
        SharedPreferencesC4161c sharedPreferencesC4161c = new SharedPreferencesC4161c(this.f20726h, this.f20727i == 1 ? context.getSharedPreferences("leroadmshieldcfg", 0) : null, "leroadmshieldcfg", false, this.f20727i);
        this.f20720b = sharedPreferencesC4161c;
        this.f20721c = sharedPreferencesC4161c.edit();
        SharedPreferencesC4161c sharedPreferencesC4161c2 = new SharedPreferencesC4161c(this.f20726h, (this.f20727i == 1 && TextUtils.isEmpty(this.f20728j)) ? context.getSharedPreferences("leroadcfg", 0) : null, "leroadcfg", true, this.f20727i, this.f20728j);
        this.f20722d = sharedPreferencesC4161c2;
        this.f20723e = sharedPreferencesC4161c2.edit();
        SharedPreferencesC4161c sharedPreferencesC4161c3 = new SharedPreferencesC4161c(this.f20726h, this.f20727i == 1 ? context.getSharedPreferences("msre_po_rt", 0) : null, "msre_po_rt", false, this.f20727i);
        this.f20724f = sharedPreferencesC4161c3;
        this.f20725g = sharedPreferencesC4161c3.edit();
    }

    /* JADX INFO: renamed from: A */
    public int m18090A() {
        return this.f20720b.getInt("wi_fa_pu_cl", 0);
    }

    /* JADX INFO: renamed from: B */
    public long m18091B() {
        return this.f20724f.getLong("re_net_pu_de", 0L);
    }

    /* JADX INFO: renamed from: C */
    public String m18092C() {
        return this.f20724f.getString("re_net_ali2_version", "");
    }

    /* JADX INFO: renamed from: D */
    public int m18093D() {
        return this.f20724f.getInt("re_net_dy_lt", 50);
    }

    /* JADX INFO: renamed from: E */
    public int m18094E() {
        return this.f20724f.getInt("g_r_d_d_n", 0);
    }

    /* JADX INFO: renamed from: F */
    public int m18095F() {
        return this.f20724f.getInt("re_net_wt", 3);
    }

    /* JADX INFO: renamed from: G */
    public long m18096G() {
        return this.f20724f.getLong("re_last_ofline_time", 0L);
    }

    /* JADX INFO: renamed from: H */
    public int m18097H() {
        return this.f20724f.getInt("re_net_one_lt", 5);
    }

    /* JADX INFO: renamed from: I */
    public int m18098I() {
        return this.f20724f.getInt("re_net_over", 7);
    }

    /* JADX INFO: renamed from: J */
    public int m18099J() {
        boolean zEquals = "com.baidu.BaiduMap.meizu".equals(this.f20726h.getPackageName());
        SharedPreferences sharedPreferences = this.f20724f;
        if (zEquals) {
            return sharedPreferences.getInt("re_net_hr", 24);
        }
        int i10 = sharedPreferences.getInt("re_net_hr", 3);
        try {
            String[] strArrM18195i = C4162a.m18195i(this.f20726h);
            if (strArrM18195i.length != 2 || TextUtils.isEmpty(strArrM18195i[0]) || TextUtils.isEmpty(strArrM18195i[1]) || !"200080".equals(strArrM18195i[0]) || !Constants.PACKAGE_NAME_MAP_BAIDU.equals(this.f20726h.getPackageName()) || i10 >= 24) {
                return i10;
            }
            return 24;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: K */
    public String m18100K() {
        return this.f20720b.getString("svi_n_wm", "");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public Bundle m18102a(Bundle bundle) {
        try {
            String string = bundle.getString("operation");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            if ("querySharedHandler".equals(string)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("handle_platform", "mshield");
                return bundle2;
            }
            String string2 = bundle.getString("pref_name");
            if (TextUtils.isEmpty(string2)) {
                return null;
            }
            String string3 = bundle.getString("key");
            if (TextUtils.isEmpty(string3)) {
                return null;
            }
            C4134a.m17967b("handleRemoteCall:" + string + JNISearchConst.LAYER_ID_DIVIDER + string2 + JNISearchConst.LAYER_ID_DIVIDER + string3);
            SharedPreferences sharedPreferencesM18101a = m18101a(string2);
            if (!string.startsWith("get")) {
                if (string.startsWith("put")) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesM18101a.edit();
                    C4134a.m17967b("handleRemoteCall put:".concat(string));
                    switch (string.hashCode()) {
                        case -976920992:
                            if (string.equals("putInt")) {
                                editorEdit.putInt(string3, bundle.getInt("value"));
                            }
                            break;
                        case -462997504:
                            if (string.equals("putString")) {
                                editorEdit.putString(string3, bundle.getString("value"));
                            }
                            break;
                        case -219689429:
                            if (string.equals("putLong")) {
                                editorEdit.putLong(string3, bundle.getLong("value"));
                            }
                            break;
                        case 478450201:
                            if (string.equals("putBoolean")) {
                                editorEdit.putBoolean(string3, bundle.getBoolean("value"));
                            }
                            break;
                        case 1773932685:
                            if (string.equals("putFloat")) {
                                editorEdit.putFloat(string3, bundle.getFloat("value"));
                            }
                            break;
                    }
                    editorEdit.apply();
                }
                return null;
            }
            String string4 = bundle.getString("defult_value");
            if (!"getString".equals(string) && TextUtils.isEmpty(string4)) {
                return null;
            }
            C4134a.m17967b("handleRemoteCall get:" + string + "_defValue=" + string4);
            if (sharedPreferencesM18101a == null) {
                return null;
            }
            Bundle bundle3 = new Bundle();
            switch (string) {
                case "getInt":
                    bundle3.putInt("result", sharedPreferencesM18101a.getInt(string3, Integer.parseInt(string4)));
                case "getLong":
                    bundle3.putLong("result", sharedPreferencesM18101a.getLong(string3, Long.parseLong(string4)));
                    return bundle3;
                case "getString":
                    bundle3.putString("result", sharedPreferencesM18101a.getString(string3, string4));
                    return bundle3;
                case "getBoolean":
                    bundle3.putBoolean("result", sharedPreferencesM18101a.getBoolean(string3, Boolean.parseBoolean(string4)));
                    return bundle3;
                case "getFloat":
                    bundle3.putFloat("result", sharedPreferencesM18101a.getFloat(string3, Float.parseFloat(string4)));
                    return bundle3;
                default:
                    if (string.equals("getInt")) {
                        bundle3.putInt("result", sharedPreferencesM18101a.getInt(string3, Integer.parseInt(string4)));
                    }
                    return bundle3;
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18114b(String str, String str2) {
        this.f20725g.putString("in_da" + str, str2);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: c */
    public SharedPreferences m18116c(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            synchronized (this.f20729k) {
                try {
                    sharedPreferences = this.f20729k.get(str);
                    if (sharedPreferences == null) {
                        SharedPreferencesC4161c sharedPreferencesC4161c = new SharedPreferencesC4161c(this.f20726h, this.f20727i == 1 ? this.f20726h.getSharedPreferences(str, 0) : null, str, false, this.f20727i);
                        this.f20729k.put(str, sharedPreferencesC4161c);
                        sharedPreferences = sharedPreferencesC4161c;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return sharedPreferences;
        } catch (Throwable th3) {
            C4162a.m18186a(th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18124d(String str, String str2) {
        this.f20721c.putString("svi_n_wm", str + "-" + str2);
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: e */
    public boolean m18127e(String str) {
        return this.f20724f.getBoolean("re_net_ins_" + str, false);
    }

    /* JADX INFO: renamed from: f */
    public void m18129f(int i10) {
        this.f20725g.putInt("re_net_dy_lt", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: g */
    public void m18133g(String str) {
        this.f20723e.putString("rpandid", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: h */
    public void m18136h(String str) {
        this.f20723e.putString("xyus", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: i */
    public void m18137i() {
        Bundle bundle = new Bundle();
        bundle.putString("operation", "querySharedHandler");
        Bundle bundleM18235a = C4168g.m18235a(this.f20726h, "CallPreferences", bundle, false, "3.5.8.0", true);
        if (bundleM18235a != null) {
            this.f20728j = bundleM18235a.getString("handle_platform");
            C4134a.m17967b("get can handle shared platform:" + this.f20728j);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18140j() {
        this.f20721c.putLong("pu_cl_fd", System.currentTimeMillis());
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: k */
    public void m18143k() {
        this.f20721c.putLong("se_ae_fd", System.currentTimeMillis());
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: l */
    public void m18148l(String str) {
        this.f20723e.putString("rpmacadd", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: m */
    public void m18151m(String str) {
        this.f20723e.putString("xytk_m", str);
        this.f20723e.apply();
    }

    /* JADX INFO: renamed from: n */
    public void m18153n(int i10) {
        this.f20725g.putInt("up_nu_co", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: o */
    public void m18157o(String str) {
        this.f20723e.putString("sgud", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: p */
    public List<C4153a> m18158p() {
        C4153a c4153aM18048a;
        String string = this.f20724f.getString("re_con", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : string.split("\\|\\|")) {
            if (!TextUtils.isEmpty(str) && (c4153aM18048a = C4153a.m18048a(str)) != null) {
                arrayList.add(c4153aM18048a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public String m18159q() {
        return this.f20722d.getString("xyusec", "");
    }

    /* JADX INFO: renamed from: r */
    public String m18160r() {
        return this.f20722d.getString("xygls", "");
    }

    /* JADX INFO: renamed from: s */
    public String m18161s() {
        return this.f20722d.getString("rpiiem", "");
    }

    /* JADX INFO: renamed from: t */
    public String m18162t() {
        return this.f20724f.getString("re_a_lc", "");
    }

    /* JADX INFO: renamed from: u */
    public String m18163u() {
        return this.f20722d.getString("rpmacadd", "");
    }

    /* JADX INFO: renamed from: v */
    public String m18164v() {
        return this.f20722d.getString("xytk_m", "");
    }

    /* JADX INFO: renamed from: w */
    public SharedPreferences m18165w() {
        return this.f20720b;
    }

    /* JADX INFO: renamed from: x */
    public SharedPreferences m18166x() {
        return this.f20722d;
    }

    /* JADX INFO: renamed from: y */
    public long m18167y() {
        long j10 = this.f20720b.getLong("pu_cl_fd", 0L);
        if (j10 != 0) {
            return j10;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m18140j();
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: z */
    public int m18168z() {
        return this.f20720b.getInt("mo_fa_pu_cl", 0);
    }

    /* JADX INFO: renamed from: f */
    public String m18128f() {
        return this.f20722d.getString("sgud", "");
    }

    /* JADX INFO: renamed from: g */
    public int m18131g() {
        return this.f20724f.getInt("up_nu_co", 50);
    }

    /* JADX INFO: renamed from: h */
    public int m18134h() {
        return this.f20724f.getInt("up_nu_li", 100);
    }

    /* JADX INFO: renamed from: l */
    public void m18147l(int i10) {
        this.f20725g.putInt("re_net_hr_bc", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: m */
    public String m18149m() {
        return this.f20722d.getString("rpandid", "");
    }

    /* JADX INFO: renamed from: n */
    public void m18154n(String str) {
        this.f20725g.putString("re_net_ali2_version", str);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: o */
    public void m18156o(int i10) {
        this.f20725g.putInt("up_nu_li", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: f */
    public void m18130f(String str) {
        this.f20725g.putString("li_pk_s", str);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: g */
    public void m18132g(int i10) {
        this.f20725g.putInt("g_r_d_d_n", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: h */
    public void m18135h(int i10) {
        this.f20725g.putInt("re_net_wt", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: m */
    public void m18150m(int i10) {
        this.f20725g.putInt("re_net_hr", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: l */
    public int m18146l() {
        return this.f20720b.getInt("mo_ae_fa_ct", 0);
    }

    /* JADX INFO: renamed from: n */
    public String m18152n() {
        return this.f20722d.getString("xyus", "");
    }

    /* JADX INFO: renamed from: o */
    public String m18155o() {
        return this.f20724f.getString("re_a_cv", "");
    }

    /* JADX INFO: renamed from: j */
    public void m18142j(String str) {
        this.f20723e.putString("xygls", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: k */
    public void m18145k(String str) {
        this.f20723e.putString("rpiiem", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: j */
    public void m18141j(int i10) {
        this.f20725g.putInt("re_net_one_lt", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: k */
    public void m18144k(int i10) {
        this.f20725g.putInt("re_net_over", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: e */
    public void m18126e(int i10) {
        this.f20721c.putInt("wi_fa_pu_cl", i10);
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: e */
    public String m18125e() {
        return this.f20722d.getString("xytk", "");
    }

    /* JADX INFO: renamed from: b */
    public void m18112b(int i10) {
        this.f20721c.putInt("mo_fa_pu_ap", i10);
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m18113b(long j10) {
        this.f20725g.putLong("re_last_ofline_time", j10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: b */
    public String m18111b(String str) {
        return this.f20724f.getString("al_da" + str, "");
    }

    /* JADX INFO: renamed from: b */
    public long m18110b() {
        long j10 = this.f20720b.getLong("se_ae_fd", 0L);
        if (j10 != 0) {
            return j10;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m18143k();
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: d */
    public long m18120d() {
        return this.f20724f.getLong("re_day_len", 0L);
    }

    /* JADX INFO: renamed from: d */
    public void m18122d(int i10) {
        this.f20721c.putInt("mo_fa_pu_cl", i10);
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: d */
    public String m18121d(String str) {
        return this.f20724f.getString("re_net_ali2_" + str, "");
    }

    /* JADX INFO: renamed from: d */
    public void m18123d(long j10) {
        this.f20725g.putLong("re_day_len", j10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: i */
    public void m18138i(int i10) {
        this.f20725g.putInt("re_net_ty", i10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: i */
    public void m18139i(String str) {
        this.f20723e.putString("xyusec", str);
        this.f20723e.commit();
    }

    /* JADX INFO: renamed from: c */
    public long m18115c() {
        return this.f20724f.getLong("re_day_b_t", 0L);
    }

    /* JADX INFO: renamed from: c */
    public void m18117c(int i10) {
        this.f20721c.putInt("wi_fa_pu_ap", i10);
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: c */
    public void m18119c(String str, String str2) {
        this.f20725g.putString("re_net_ali2_" + str, str2);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: c */
    public void m18118c(long j10) {
        this.f20725g.putLong("re_day_b_t", j10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4159a m18089a(Context context) {
        try {
            if (context == null) {
                return f20719a;
            }
            if (f20719a == null) {
                f20719a = new C4159a(context);
            }
            return f20719a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m18103a() {
        return this.f20720b.getString("svi_wm", "");
    }

    /* JADX INFO: renamed from: a */
    public final SharedPreferences m18101a(String str) {
        if (str.equals("leroadmshieldcfg")) {
            return this.f20720b;
        }
        if (str.equals("leroadcfg")) {
            return this.f20722d;
        }
        if (str.equals("msre_po_rt")) {
            return this.f20724f;
        }
        return m18116c(str);
    }

    /* JADX INFO: renamed from: a */
    public void m18104a(int i10) {
        this.f20721c.putInt("mo_ae_fa_ct", i10);
        this.f20721c.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18106a(C4153a c4153a) {
        if (c4153a == null) {
            return;
        }
        String string = this.f20724f.getString("re_con", "");
        this.f20725g.putString("re_con", string + "||" + C4153a.m18049a(c4153a));
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18109a(List<C4153a> list, C4153a c4153a) {
        int iIndexOf;
        C4153a c4153a2;
        if (c4153a == null || list == null || (iIndexOf = list.indexOf(c4153a)) == -1 || (c4153a2 = list.get(iIndexOf)) == null) {
            return;
        }
        this.f20725g.putString("re_con", this.f20724f.getString("re_con", "").replace(C4153a.m18049a(c4153a2), C4153a.m18049a(c4153a)));
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18108a(String str, boolean z10) {
        this.f20725g.putBoolean("re_net_ins_" + str, z10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18105a(long j10) {
        this.f20725g.putLong("re_net_pu_de", j10);
        this.f20725g.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18107a(String str, String str2) {
        this.f20725g.putString("al_da" + str, str2);
        this.f20725g.commit();
    }
}
