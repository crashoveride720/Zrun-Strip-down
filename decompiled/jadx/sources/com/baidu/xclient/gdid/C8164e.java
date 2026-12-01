package com.baidu.xclient.gdid;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.xclient.gdid.p235d.C8162a;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.umeng.analytics.pro.C11807bt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8164e {

    /* JADX INFO: renamed from: a */
    public static String f39561a = "sec_gd_config_mshield";

    /* JADX INFO: renamed from: b */
    public static volatile C8164e f39562b;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f39563c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences.Editor f39564d;

    public C8164e() {
        SharedPreferences sharedPreferences = C8161d.f39544b.getSharedPreferences(f39561a, 0);
        this.f39563c = sharedPreferences;
        this.f39564d = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: e */
    public static C8164e m43150e() {
        if (f39562b == null) {
            synchronized (C8164e.class) {
                try {
                    if (f39562b == null) {
                        f39562b = new C8164e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39562b;
    }

    /* JADX INFO: renamed from: A */
    public int m43151A() {
        return m43162b("k_b_app_l_idx", 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m43156a(String str, int i10) {
        this.f39564d.putInt(str, i10);
        this.f39564d.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m43166b(long j10) {
        if (j10 <= 0) {
            return;
        }
        m43157a("k_pull_p_itl", j10);
    }

    /* JADX INFO: renamed from: c */
    public void m43170c(int i10) {
        if (i10 <= 0) {
            return;
        }
        m43156a("k_t_a_p", i10);
    }

    /* JADX INFO: renamed from: d */
    public void m43177d(long j10) {
        if (j10 <= 0) {
            return;
        }
        m43157a("k_re_fing_itl", j10);
    }

    /* JADX INFO: renamed from: f */
    public void m43185f(int i10) {
        if (i10 < 0) {
            return;
        }
        m43159a("k_t_m_s_s", i10 != 0);
    }

    /* JADX INFO: renamed from: g */
    public long m43189g() {
        return m43163b("k_pull_p_itl", C8162a.f39554b * 8);
    }

    /* JADX INFO: renamed from: h */
    public void m43196h(long j10) {
        if (j10 <= 0) {
            return;
        }
        m43157a("K_pi_itl", j10);
    }

    /* JADX INFO: renamed from: i */
    public long m43198i() {
        return m43163b("k_re_fing_itl", C8162a.f39555c);
    }

    /* JADX INFO: renamed from: j */
    public String m43201j() {
        return m43164b("k_cu_p_ver_n", "");
    }

    /* JADX INFO: renamed from: k */
    public String m43204k() {
        String strM43164b = m43164b("k_ply_s_n", "");
        if (!TextUtils.isEmpty(strM43164b)) {
            return new String(Base64.decode(strM43164b, 1));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e", 1);
            jSONObject.put("l", 1);
            jSONObject.put("p", ".zqobbx.pa");
            jSONObject.put(C11807bt.f67025aI, 1);
            jSONObject.put("m", 0);
            jSONObject.put("w", 1);
            jSONObject.put("s", 1);
            jSONObject.put(C11807bt.f67028aL, 0);
            jSONObject.put("y", 20);
            jSONObject.put("z", 20);
            jSONObject.put("x", 0);
            jSONObject.put(C11807bt.f67030aN, 0);
            jSONObject.put("g", 20);
            jSONObject.put("n", 0);
            jSONObject.put(C11807bt.f67031aO, 0);
            jSONObject.put("q", 0);
            jSONObject.put("9", "");
            jSONObject.put("10", "");
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: l */
    public long m43206l() {
        return m43163b("k_last_alm_t", 0L);
    }

    /* JADX INFO: renamed from: m */
    public long m43208m() {
        return m43163b("k_alm_itl", C8162a.f39554b);
    }

    /* JADX INFO: renamed from: n */
    public long m43209n() {
        return m43163b("k_last_pi_t", 0L);
    }

    /* JADX INFO: renamed from: o */
    public long m43210o() {
        return m43163b("K_pi_itl", C8162a.f39554b * 12);
    }

    /* JADX INFO: renamed from: p */
    public String m43211p() {
        return m43164b("k_ext_id4", "");
    }

    /* JADX INFO: renamed from: q */
    public String m43212q() {
        return m43164b("k_gu_all", "");
    }

    /* JADX INFO: renamed from: r */
    public String m43213r() {
        return m43164b("k_rep_al", "");
    }

    /* JADX INFO: renamed from: s */
    public String m43214s() {
        return m43164b("k_rep_f_if", "");
    }

    /* JADX INFO: renamed from: t */
    public String m43215t() {
        return m43164b("k_n_g_d", "");
    }

    /* JADX INFO: renamed from: u */
    public String m43216u() {
        return m43164b("k_ext_j", "");
    }

    /* JADX INFO: renamed from: v */
    public boolean m43217v() {
        return m43220y() == 3;
    }

    /* JADX INFO: renamed from: w */
    public boolean m43218w() {
        int iM43220y = m43220y();
        return iM43220y == 3 || iM43220y == 1;
    }

    /* JADX INFO: renamed from: x */
    public boolean m43219x() {
        int iM43220y = m43220y();
        return iM43220y == 3 || iM43220y == 2;
    }

    /* JADX INFO: renamed from: y */
    public int m43220y() {
        return m43162b("k_mdl_sw", 3);
    }

    /* JADX INFO: renamed from: z */
    public int m43221z() {
        return m43162b("k_app_l_idx", 0);
    }

    /* JADX INFO: renamed from: c */
    public void m43171c(long j10) {
        m43157a("k_last_re_fing_t", j10);
    }

    /* JADX INFO: renamed from: i */
    public void m43199i(int i10) {
        m43156a("k_f_p_idx", i10);
    }

    /* JADX INFO: renamed from: j */
    public void m43202j(int i10) {
        m43156a("k_b_f_p_idx", i10);
    }

    /* JADX INFO: renamed from: l */
    public void m43207l(boolean z10) {
        m43159a("k_is_rp_dnp", z10);
    }

    /* JADX INFO: renamed from: c */
    public void m43172c(String str) {
        m43158a("k_gu_all", str);
    }

    /* JADX INFO: renamed from: i */
    public void m43200i(boolean z10) {
        m43159a("k_is_rep_wf", z10);
    }

    /* JADX INFO: renamed from: j */
    public void m43203j(boolean z10) {
        m43159a("k_ig_u_a", z10);
    }

    /* JADX INFO: renamed from: a */
    public void m43153a(int i10) {
        m43156a("k_mdl_sw", i10);
    }

    /* JADX INFO: renamed from: c */
    public void m43173c(boolean z10) {
        m43159a("k_is_rep_im_e", z10);
    }

    /* JADX INFO: renamed from: a */
    public void m43154a(long j10) {
        m43157a("k_last_pull_pl_t", j10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m43174c() {
        return m43169b("k_is_rp_mgc", false);
    }

    /* JADX INFO: renamed from: g */
    public void m43190g(int i10) {
        m43156a("k_app_l_idx", i10);
    }

    /* JADX INFO: renamed from: a */
    public void m43155a(String str) {
        m43158a("k_cu_p_ver_n", str);
    }

    /* JADX INFO: renamed from: b */
    public final int m43162b(String str, int i10) {
        return this.f39563c.getInt(str, i10);
    }

    /* JADX INFO: renamed from: d */
    public void m43176d(int i10) {
        if (i10 < 0) {
            return;
        }
        m43156a("k_t_ca_p", i10);
    }

    /* JADX INFO: renamed from: g */
    public void m43191g(long j10) {
        m43157a("k_last_pi_t", j10);
    }

    /* JADX INFO: renamed from: h */
    public void m43195h(int i10) {
        m43156a("k_b_app_l_idx", i10);
    }

    /* JADX INFO: renamed from: a */
    public int m43152a() {
        return m43162b("k_f_p_idx", 0);
    }

    /* JADX INFO: renamed from: b */
    public final long m43163b(String str, long j10) {
        return this.f39563c.getLong(str, j10);
    }

    /* JADX INFO: renamed from: d */
    public void m43175d() {
        m43159a("k_is_rp_mgc", !m43174c());
    }

    /* JADX INFO: renamed from: f */
    public long m43184f() {
        return m43163b("k_last_pull_pl_t", 0L);
    }

    /* JADX INFO: renamed from: g */
    public void m43192g(String str) {
        m43158a("k_gd_p", str);
    }

    /* JADX INFO: renamed from: h */
    public long m43194h() {
        return m43163b("k_last_re_fing_t", 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m43157a(String str, long j10) {
        this.f39564d.putLong(str, j10);
        this.f39564d.commit();
    }

    /* JADX INFO: renamed from: b */
    public final String m43164b(String str, String str2) {
        return this.f39563c.getString(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public void m43178d(String str) {
        m43158a("k_rep_al", str);
    }

    /* JADX INFO: renamed from: f */
    public void m43186f(long j10) {
        if (j10 <= 0) {
            return;
        }
        m43157a("k_alm_itl", j10);
    }

    /* JADX INFO: renamed from: g */
    public void m43193g(boolean z10) {
        m43159a("k_is_rep_im_c", z10);
    }

    /* JADX INFO: renamed from: h */
    public void m43197h(boolean z10) {
        m43159a("k_is_rep_o_i", z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m43158a(String str, String str2) {
        this.f39564d.putString(str, str2);
        this.f39564d.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m43165b(int i10) {
        if (i10 <= 0) {
            return;
        }
        m43156a("k_t_c_p", i10);
    }

    /* JADX INFO: renamed from: d */
    public void m43179d(boolean z10) {
        m43159a("k_is_rp_rg_crc", z10);
    }

    /* JADX INFO: renamed from: f */
    public void m43187f(String str) {
        m43158a("k_last_ds_d", str);
    }

    /* JADX INFO: renamed from: a */
    public final void m43159a(String str, boolean z10) {
        this.f39564d.putBoolean(str, z10);
        this.f39564d.commit();
    }

    /* JADX INFO: renamed from: b */
    public int m43161b() {
        return m43162b("k_b_f_p_idx", 0);
    }

    /* JADX INFO: renamed from: f */
    public void m43188f(boolean z10) {
        m43159a("k_is_rep_ad", z10);
    }

    /* JADX INFO: renamed from: a */
    public void m43160a(boolean z10) {
        m43159a("k_is_rep_m", z10);
    }

    /* JADX INFO: renamed from: b */
    public void m43167b(String str) {
        m43158a("k_ply_s_n", str);
    }

    /* JADX INFO: renamed from: b */
    public void m43168b(boolean z10) {
        m43159a("k_is_rep_im_m", z10);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m43169b(String str, boolean z10) {
        return this.f39563c.getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: e */
    public void m43180e(int i10) {
        if (i10 < 0) {
            return;
        }
        m43159a("l_td_t_s", i10 != 0);
    }

    /* JADX INFO: renamed from: e */
    public void m43181e(long j10) {
        m43157a("k_last_alm_t", j10);
    }

    /* JADX INFO: renamed from: e */
    public void m43182e(String str) {
        m43158a("k_rep_f_if", str);
    }

    /* JADX INFO: renamed from: e */
    public void m43183e(boolean z10) {
        m43159a("k_is_rep_lc_4_p", z10);
    }

    /* JADX INFO: renamed from: k */
    public void m43205k(boolean z10) {
        m43159a("k_is_rp_lp", z10);
    }
}
