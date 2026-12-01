package com.baidu.mshield;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.sharedpreferences.C4159a;

/* JADX INFO: renamed from: com.baidu.mshield.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4123a {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f20656a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences.Editor f20657b;

    public C4123a(Context context) {
        try {
            SharedPreferences sharedPreferencesM18116c = C4159a.m18089a(context).m18116c("msgzpfc");
            this.f20656a = sharedPreferencesM18116c;
            this.f20657b = sharedPreferencesM18116c.edit();
        } catch (Throwable th2) {
            C4134a.m17968c(th2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17923a(String str, int i10) {
        this.f20657b.putInt("wm_in_cco" + str, i10);
        this.f20657b.commit();
    }

    /* JADX INFO: renamed from: b */
    public int m17925b() {
        return this.f20656a.getInt("wm_in_ma_cco", 3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m17924a() {
        return this.f20656a.getInt("cloud_sw", 0) == 1;
    }

    /* JADX INFO: renamed from: a */
    public int m17922a(String str) {
        return this.f20656a.getInt("wm_in_cco" + str, 0);
    }
}
