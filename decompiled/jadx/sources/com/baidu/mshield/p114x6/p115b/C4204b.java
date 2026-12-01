package com.baidu.mshield.p114x6.p115b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.p114x6.p119f.C4223f;

/* JADX INFO: renamed from: com.baidu.mshield.x6.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4204b {

    /* JADX INFO: renamed from: a */
    public static String f20850a = "kship";

    /* JADX INFO: renamed from: b */
    public static String f20851b = "kshinp";

    /* JADX INFO: renamed from: c */
    public static String f20852c = "krti";

    /* JADX INFO: renamed from: d */
    public static String f20853d = "ksdci";

    /* JADX INFO: renamed from: e */
    public static String f20854e = "kwfi";

    /* JADX INFO: renamed from: f */
    public static String f20855f = "kbti";

    /* JADX INFO: renamed from: g */
    public static String f20856g = "kssi";

    /* JADX INFO: renamed from: h */
    public static String f20857h = "ktpti";

    /* JADX INFO: renamed from: i */
    public static String f20858i = "kusbi";

    /* JADX INFO: renamed from: j */
    public static String f20859j = "kdkdi";

    /* JADX INFO: renamed from: k */
    public static String f20860k = "kcpui";

    /* JADX INFO: renamed from: l */
    public static String f20861l = "ksci";

    /* JADX INFO: renamed from: m */
    public static String f20862m = "kfstl";

    /* JADX INFO: renamed from: n */
    public static String f20863n = "kvti";

    /* JADX INFO: renamed from: o */
    public static String f20864o = "kvtij";

    /* JADX INFO: renamed from: p */
    public static String f20865p = "kopgl";

    /* JADX INFO: renamed from: q */
    public static String f20866q = "kpalwp";

    /* JADX INFO: renamed from: r */
    public static String f20867r = "kstafac";

    /* JADX INFO: renamed from: s */
    public static String f20868s = "ksglcid";

    /* JADX INFO: renamed from: t */
    public static String f20869t = "kshwoaid";

    /* JADX INFO: renamed from: u */
    public static String f20870u = "kxceck";

    /* JADX INFO: renamed from: v */
    public SharedPreferences f20871v;

    /* JADX INFO: renamed from: w */
    public SharedPreferences.Editor f20872w;

    @SuppressLint({"InlinedApi"})
    public C4204b(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msfffppcfg", 4);
            this.f20871v = sharedPreferences;
            this.f20872w = sharedPreferences.edit();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: A */
    public String m18436A() {
        return this.f20871v.getString("global_xid", "");
    }

    /* JADX INFO: renamed from: B */
    public String m18437B() {
        return this.f20871v.getString("h_ca_to_in", "");
    }

    /* JADX INFO: renamed from: C */
    public boolean m18438C() {
        return this.f20871v.getBoolean("kicfr", false);
    }

    /* JADX INFO: renamed from: D */
    public long m18439D() {
        return this.f20871v.getLong("l_bd_r_t", 0L);
    }

    /* JADX INFO: renamed from: E */
    public String m18440E() {
        return this.f20871v.getString("g_l_p_tar", "");
    }

    /* JADX INFO: renamed from: F */
    public int m18441F() {
        return this.f20871v.getInt("l_to_re_re", 0);
    }

    /* JADX INFO: renamed from: G */
    public String m18442G() {
        return this.f20871v.getString("l_to_re_t_re", "");
    }

    /* JADX INFO: renamed from: H */
    public int m18443H() {
        return this.f20871v.getInt("s_to_re_co", 0);
    }

    /* JADX INFO: renamed from: I */
    public long m18444I() {
        return this.f20871v.getLong("s_to_re_ot", 0L);
    }

    /* JADX INFO: renamed from: J */
    public int m18445J() {
        return this.f20871v.getInt("s_zid_lc_s", 1);
    }

    /* JADX INFO: renamed from: K */
    public long m18446K() {
        return this.f20871v.getLong("s_zid_lc_t", 0L);
    }

    /* JADX INFO: renamed from: L */
    public String m18447L() {
        return this.f20871v.getString("g_ma_m", "");
    }

    /* JADX INFO: renamed from: M */
    public String m18448M() {
        return this.f20871v.getString("g_mo_m", "");
    }

    /* JADX INFO: renamed from: N */
    public String m18449N() {
        return this.f20871v.getString("m_s_i_cc_id", "");
    }

    /* JADX INFO: renamed from: O */
    public String m18450O() {
        return this.f20871v.getString("m_s_i_id", "");
    }

    /* JADX INFO: renamed from: P */
    public String m18451P() {
        return this.f20871v.getString("g_b_o_b_s", "");
    }

    /* JADX INFO: renamed from: Q */
    public String m18452Q() {
        return this.f20871v.getString("global_o_xid", "");
    }

    /* JADX INFO: renamed from: a */
    public void m18457a(long j10, boolean z10) {
        String str = z10 ? "1" : "0";
        try {
            this.f20872w.putString("g_l_p_tar", j10 + "#" + str);
            m18512q();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18464b(String str) {
        try {
            if (TextUtils.isEmpty(this.f20871v.getString(str, ""))) {
                return;
            }
            this.f20872w.remove(str);
            m18512q();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18466c() {
        return this.f20871v.getString("re_stc_s_t", "");
    }

    /* JADX INFO: renamed from: d */
    public void m18472d(int i10) {
        this.f20872w.putInt("l_to_re_re", i10);
        m18512q();
        m18456a(System.currentTimeMillis(), i10 > 0 ? 1 : 0);
    }

    /* JADX INFO: renamed from: e */
    public String m18476e() {
        return this.f20871v.getString("g_rv_m", "");
    }

    /* JADX INFO: renamed from: f */
    public void m18482f(boolean z10) {
        this.f20872w.putBoolean("is_x_r_f_2_1_0", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: g */
    public String m18484g() {
        try {
            String string = this.f20871v.getString("tk_rm_py", "");
            return TextUtils.isEmpty(string) ? "" : C4223f.m18631a(string);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public void m18490h(String str) {
        this.f20872w.putString("g_e_s_m", str);
        this.f20872w.commit();
    }

    /* JADX INFO: renamed from: i */
    public void m18493i(String str) {
        this.f20872w.putString("global_xid", str);
        m18512q();
    }

    /* JADX INFO: renamed from: j */
    public String m18494j() {
        return this.f20871v.getString("s_to_re_d", "");
    }

    /* JADX INFO: renamed from: k */
    public int m18497k() {
        return this.f20871v.getInt("s_to_re_li", 10);
    }

    /* JADX INFO: renamed from: l */
    public void m18500l(int i10) {
        this.f20872w.putInt("g_z_c_f_q", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: m */
    public void m18504m(int i10) {
        this.f20872w.putInt("y_z_c_s", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: n */
    public void m18506n(String str) {
        this.f20872w.putString("m_s_i_cc_id", str);
        m18512q();
    }

    /* JADX INFO: renamed from: o */
    public int m18508o() {
        return this.f20871v.getInt("g_z_c_f_q", 60);
    }

    /* JADX INFO: renamed from: p */
    public void m18511p(String str) {
        this.f20872w.putString("g_b_o_b_s", str);
        m18512q();
    }

    /* JADX INFO: renamed from: q */
    public final void m18512q() {
        try {
            this.f20872w.commit();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m18515r(String str) {
        this.f20872w.putString("pu_py_t", str);
        this.f20872w.commit();
    }

    /* JADX INFO: renamed from: s */
    public void m18517s(String str) {
        this.f20872w.putString("re_stc_s_t", str);
        this.f20872w.commit();
    }

    /* JADX INFO: renamed from: t */
    public void m18519t(String str) {
        this.f20872w.putString("g_rn_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: u */
    public void m18521u(String str) {
        this.f20872w.putString("g_rv_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: v */
    public void m18523v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f20872w.putString("tk_rm_py", C4223f.m18641b(str));
            this.f20872w.commit();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m18525w(String str) {
        this.f20872w.putString("s_to_dy_d", str);
        m18512q();
    }

    /* JADX INFO: renamed from: x */
    public void m18527x(String str) {
        this.f20872w.putString("s_to_re_d", str);
        m18512q();
    }

    /* JADX INFO: renamed from: y */
    public void m18529y(String str) {
        this.f20872w.putString("g_l_b_x_v", str);
        m18512q();
    }

    /* JADX INFO: renamed from: z */
    public boolean m18530z() {
        return this.f20871v.getBoolean("i_ft_tm_z", true);
    }

    /* JADX INFO: renamed from: c */
    public void m18467c(int i10) {
        this.f20872w.putInt("k_em_t_a", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: e */
    public void m18479e(boolean z10) {
        this.f20872w.putBoolean("is_sim_changed_today", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: f */
    public boolean m18483f() {
        return this.f20871v.getBoolean("s_s_c_f", false);
    }

    /* JADX INFO: renamed from: i */
    public int m18491i() {
        return this.f20871v.getInt("s_to_dy_op", 0);
    }

    /* JADX INFO: renamed from: j */
    public void m18496j(String str) {
        this.f20872w.putString("h_ca_to_in", str);
        m18512q();
    }

    /* JADX INFO: renamed from: k */
    public void m18499k(String str) {
        this.f20872w.putString("g_b_z_o_c_t_d", str);
        m18512q();
    }

    /* JADX INFO: renamed from: l */
    public boolean m18502l() {
        return this.f20871v.getBoolean("is_x_r_f_2_1_0", false);
    }

    /* JADX INFO: renamed from: m */
    public int m18503m() {
        return this.f20871v.getInt("s_zid_cf", 0);
    }

    /* JADX INFO: renamed from: n */
    public boolean m18507n() {
        return this.f20871v.getBoolean("s_z_d_c_f", false);
    }

    /* JADX INFO: renamed from: o */
    public void m18509o(String str) {
        this.f20872w.putString("m_s_i_id", str);
        m18512q();
    }

    /* JADX INFO: renamed from: p */
    public void m18510p() {
        m18464b("tk_rm_py");
    }

    /* JADX INFO: renamed from: q */
    public void m18513q(String str) {
        this.f20872w.putString("global_o_xid", str);
        m18512q();
    }

    /* JADX INFO: renamed from: t */
    public String m18518t() {
        return this.f20871v.getString("g_bvr_m", "");
    }

    /* JADX INFO: renamed from: u */
    public String m18520u() {
        return this.f20871v.getString("g_b_g_b_s", "");
    }

    /* JADX INFO: renamed from: w */
    public int m18524w() {
        return this.f20871v.getInt("s_c_f_o_ttc", 10);
    }

    /* JADX INFO: renamed from: x */
    public String m18526x() {
        return this.f20871v.getString("g_d_d_v", "");
    }

    /* JADX INFO: renamed from: y */
    public String m18528y() {
        return this.f20871v.getString("g_e_s_m", "");
    }

    /* JADX INFO: renamed from: f */
    public void m18481f(String str) {
        this.f20872w.putString("g_b_g_b_s", str);
        m18512q();
    }

    /* JADX INFO: renamed from: i */
    public void m18492i(int i10) {
        this.f20872w.putInt("s_to_dy_op", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: l */
    public void m18501l(String str) {
        this.f20872w.putString("g_ma_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: m */
    public void m18505m(String str) {
        this.f20872w.putString("g_mo_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: c */
    public void m18469c(String str) {
        this.f20872w.putString("g_a_i_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: e */
    public void m18478e(String str) {
        this.f20872w.putString("g_bvr_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: h */
    public void m18489h(int i10) {
        this.f20872w.putInt("s_sd_al_i", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: j */
    public void m18495j(int i10) {
        this.f20872w.putInt("s_to_re_li", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: k */
    public void m18498k(int i10) {
        this.f20872w.putInt("s_zid_cf", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: r */
    public String m18514r() {
        return this.f20871v.getString("g_a_i_m", "");
    }

    /* JADX INFO: renamed from: s */
    public String m18516s() {
        return this.f20871v.getString("g_bu_m", "");
    }

    /* JADX INFO: renamed from: f */
    public void m18480f(int i10) {
        this.f20872w.putInt("s_nc_al_i", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: c */
    public void m18470c(boolean z10) {
        this.f20872w.putBoolean("s_ai_n_c_f", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: e */
    public void m18477e(int i10) {
        this.f20872w.putInt("s_to_re_co", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: h */
    public String m18488h() {
        return this.f20871v.getString("s_to_dy_d", "");
    }

    /* JADX INFO: renamed from: c */
    public void m18468c(long j10) {
        this.f20872w.putLong("s_zid_lc_t", j10);
        m18512q();
    }

    /* JADX INFO: renamed from: d */
    public void m18475d(boolean z10) {
        this.f20872w.putBoolean("s_s_c_f", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: d */
    public void m18473d(long j10) {
        this.f20872w.putLong("g_u_tk_ti", j10);
        this.f20872w.commit();
    }

    /* JADX INFO: renamed from: d */
    public void m18474d(String str) {
        this.f20872w.putString("g_bu_m", str);
        m18512q();
    }

    /* JADX INFO: renamed from: g */
    public void m18487g(boolean z10) {
        this.f20872w.putBoolean("s_z_d_c_f", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: d */
    public String m18471d() {
        return this.f20871v.getString("g_rn_m", "");
    }

    /* JADX INFO: renamed from: g */
    public void m18485g(int i10) {
        this.f20872w.putInt("s_pc_al_i", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: v */
    public int m18522v() {
        return this.f20871v.getInt("s_c_f_o_qec", 0);
    }

    /* JADX INFO: renamed from: b */
    public void m18463b(long j10) {
        this.f20872w.putLong("s_to_re_ot", j10);
        m18512q();
    }

    /* JADX INFO: renamed from: g */
    public void m18486g(String str) {
        this.f20872w.putString("g_d_d_v", str);
        m18512q();
    }

    /* JADX INFO: renamed from: b */
    public void m18462b(int i10) {
        this.f20872w.putInt("s_c_f_o_ttc", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: b */
    public int m18461b() {
        return this.f20871v.getInt("s_pc_al_i", 360);
    }

    /* JADX INFO: renamed from: b */
    public void m18465b(boolean z10) {
        this.f20872w.putBoolean("kicfr", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: a */
    public void m18458a(String str, String str2) {
        this.f20872w.putString(str, str2);
        m18512q();
    }

    /* JADX INFO: renamed from: a */
    public String m18453a(String str) {
        return this.f20871v.getString(str, "");
    }

    /* JADX INFO: renamed from: a */
    public void m18459a(boolean z10) {
        this.f20872w.putBoolean("i_ft_tm_z", z10);
        m18512q();
    }

    /* JADX INFO: renamed from: a */
    public void m18455a(long j10) {
        this.f20872w.putLong("l_bd_r_t", j10);
        m18512q();
    }

    /* JADX INFO: renamed from: a */
    public boolean m18460a() {
        return this.f20871v.getBoolean("s_ai_n_c_f", false);
    }

    /* JADX INFO: renamed from: a */
    public void m18454a(int i10) {
        this.f20872w.putInt("s_c_f_o_qec", i10);
        m18512q();
    }

    /* JADX INFO: renamed from: a */
    public void m18456a(long j10, int i10) {
        try {
            this.f20872w.putString("l_to_re_t_re", j10 + "#" + i10);
            m18512q();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
