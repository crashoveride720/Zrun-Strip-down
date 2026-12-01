package com.baidu.mshield.p102x0.p113l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.l.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4198a {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f20833a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences.Editor f20834b;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f20835c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences f20836d;

    /* JADX INFO: renamed from: e */
    public SharedPreferences.Editor f20837e;

    public C4198a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f20833a = sharedPreferences;
            this.f20834b = sharedPreferences.edit();
            this.f20835c = context.getSharedPreferences("msre_po_rt", 4);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("msfffppcfg", 4);
            this.f20836d = sharedPreferences2;
            this.f20837e = sharedPreferences2.edit();
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18384a(boolean z10) {
        this.f20834b.putBoolean("s_ph_pl", z10);
        this.f20834b.putLong("s_p_p_t", System.currentTimeMillis());
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m18387b(int i10) {
        this.f20834b.putInt("cloud_sw", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: c */
    public void m18394c(String str, String str2) {
        this.f20834b.putString("re_net_ali4_" + str, str2);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: d */
    public String m18395d(String str) {
        return this.f20833a.getString("re_net_ali4_" + str, "");
    }

    /* JADX INFO: renamed from: e */
    public List<C4199b> m18399e() {
        String string = this.f20835c.getString("re_con", "");
        C4134a.m17967b("re_con==" + string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : string.split("\\|\\|")) {
                if (!TextUtils.isEmpty(str)) {
                    C4199b c4199bM18419a = C4199b.m18419a(str);
                    if (c4199bM18419a == null) {
                        C4134a.m17967b("re_con==empty");
                    } else {
                        C4134a.m17967b("re_con==" + c4199bM18419a.toString());
                        arrayList.add(c4199bM18419a);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m18405f(long j10) {
        this.f20837e.putLong("g_u_tk_ti", j10);
        this.f20837e.apply();
    }

    /* JADX INFO: renamed from: g */
    public int m18407g() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strM18391c = m18391c("plc03");
            if (!TextUtils.isEmpty(strM18391c) && (jSONObjectOptJSONObject = new JSONObject(strM18391c).optJSONObject("5")) != null) {
                return jSONObjectOptJSONObject.optInt("1", 1);
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public long m18410h() {
        return this.f20833a.getLong("l_apd_ti", 0L);
    }

    /* JADX INFO: renamed from: i */
    public long m18411i() {
        return this.f20833a.getLong("la_ice_in_t", 0L);
    }

    /* JADX INFO: renamed from: j */
    public long m18412j() {
        return this.f20833a.getLong("pl_l_p_p_t", 0L);
    }

    /* JADX INFO: renamed from: k */
    public String m18413k() {
        return this.f20835c.getString("re_a_lc", "");
    }

    /* JADX INFO: renamed from: l */
    public int m18414l() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strM18391c = m18391c("plc62");
            if (!TextUtils.isEmpty(strM18391c) && (jSONObjectOptJSONObject = new JSONObject(strM18391c).optJSONObject("3")) != null) {
                return jSONObjectOptJSONObject.optInt(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 1);
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        return 1;
    }

    /* JADX INFO: renamed from: m */
    public int m18415m() {
        return this.f20833a.getInt("pl_p_p_itl", 180);
    }

    /* JADX INFO: renamed from: n */
    public long m18416n() {
        return this.f20833a.getLong("s_al_tri_t", 0L);
    }

    /* JADX INFO: renamed from: o */
    public long m18417o() {
        return this.f20836d.getLong("g_u_tk_ti", 0L);
    }

    /* JADX INFO: renamed from: p */
    public String m18418p() {
        return this.f20833a.getString("xgz_wl_sha1", "");
    }

    /* JADX INFO: renamed from: b */
    public String m18386b(String str) {
        return this.f20833a.getString(str, "");
    }

    /* JADX INFO: renamed from: f */
    public void m18404f(int i10) {
        this.f20834b.putInt("wm_d_c_s", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m18389b(String str, String str2) {
        this.f20834b.putString(str, str2);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: f */
    public void m18406f(String str) {
        this.f20834b.putString("a_de_ti_in_tm", str);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: b */
    public int m18385b() {
        return this.f20833a.getInt("apd_inte", 24);
    }

    /* JADX INFO: renamed from: b */
    public void m18388b(long j10) {
        this.f20834b.putLong("la_ice_in_t", j10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: f */
    public int m18403f() {
        return this.f20833a.getInt("ice_inv_int", 60);
    }

    /* JADX INFO: renamed from: d */
    public void m18396d(int i10) {
        this.f20834b.putInt("pl_p_p_itl", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18383a(String str, String str2) {
        this.f20834b.putString(str, str2);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: c */
    public void m18393c(long j10) {
        this.f20834b.putLong("pl_l_p_p_t", j10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: d */
    public void m18397d(long j10) {
        this.f20834b.putLong("po_fe_su_la_tm", j10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: a */
    public String m18379a() {
        return this.f20835c.getString("li_pk_s", "");
    }

    /* JADX INFO: renamed from: a */
    public String m18380a(String str) {
        return this.f20835c.getString("al_da" + str, "");
    }

    /* JADX INFO: renamed from: c */
    public String m18391c(String str) {
        return this.f20833a.getString(str, "");
    }

    /* JADX INFO: renamed from: d */
    public boolean m18398d() {
        return this.f20833a.getInt("cloud_sw", 0) == 1;
    }

    /* JADX INFO: renamed from: a */
    public void m18381a(int i10) {
        this.f20834b.putInt("apd_inte", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: c */
    public String m18390c() {
        return this.f20835c.getString("re_a_cv", "");
    }

    /* JADX INFO: renamed from: c */
    public void m18392c(int i10) {
        this.f20834b.putInt("ice_inv_int", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m18382a(long j10) {
        this.f20834b.putLong("l_apd_ti", j10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: g */
    public void m18408g(int i10) {
        this.f20834b.putInt("wm_in_ma_cco", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: g */
    public void m18409g(String str) {
        this.f20834b.putString("se-s-v", str);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: e */
    public void m18400e(int i10) {
        this.f20834b.putInt("rst", i10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: e */
    public void m18401e(long j10) {
        this.f20834b.putLong("s_al_tri_t", j10);
        this.f20834b.commit();
    }

    /* JADX INFO: renamed from: e */
    public void m18402e(String str) {
        this.f20834b.putString("apd_taid", str);
        this.f20834b.commit();
    }
}
