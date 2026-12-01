package com.baidu.mshield.p102x0.p113l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p102x0.p104d.C4179d;

/* JADX INFO: renamed from: com.baidu.mshield.x0.l.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4200c {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f20843a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences.Editor f20844b;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f20845c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences.Editor f20846d;

    public C4200c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = C4124F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f20843a = platformSharedSharedPreferences;
            this.f20844b = platformSharedSharedPreferences.edit();
            SharedPreferences platformPrivateSharedPreferences = C4124F.getInstance().getPlatformPrivateSharedPreferences(context);
            this.f20845c = platformPrivateSharedPreferences;
            this.f20846d = platformPrivateSharedPreferences.edit();
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18421a(String str) {
        this.f20844b.putString("rpnewuid", str);
        this.f20844b.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m18423b(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f20844b.putString("rpnewuidn", "");
            this.f20844b.commit();
            return;
        }
        try {
            this.f20844b.putString("rpnewuidn", new String(Base64.encode(C4142a.m18003b(str.getBytes("UTF-8"), C4142a.m18001a(24)), 10), "UTF-8"));
            this.f20844b.commit();
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18424c() {
        String string = this.f20843a.getString("rpnewuidn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(C4142a.m18002a(Base64.decode(string, 10), C4142a.m18001a(24)), "UTF-8");
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18427d(String str) {
        this.f20844b.putString("xytk", str);
        this.f20844b.apply();
    }

    /* JADX INFO: renamed from: e */
    public void m18429e(String str) {
        this.f20844b.putString("xytk2", str);
        this.f20844b.apply();
    }

    /* JADX INFO: renamed from: f */
    public void m18431f(String str) {
        this.f20844b.putString("sgud", str);
        this.f20844b.commit();
    }

    /* JADX INFO: renamed from: a */
    public String m18420a() {
        return this.f20843a.getString("s_h_d_id", "");
    }

    /* JADX INFO: renamed from: d */
    public String m18426d() {
        return this.f20843a.getString("xytk", "");
    }

    /* JADX INFO: renamed from: e */
    public String m18428e() {
        return this.f20843a.getString("xytk2", "");
    }

    /* JADX INFO: renamed from: f */
    public String m18430f() {
        return this.f20843a.getString("sgud", "");
    }

    /* JADX INFO: renamed from: c */
    public void m18425c(String str) {
        this.f20846d.putString("p_s_p_c", str);
        this.f20846d.commit();
    }

    /* JADX INFO: renamed from: b */
    public String m18422b() {
        return this.f20843a.getString("rpnewuid", "");
    }
}
