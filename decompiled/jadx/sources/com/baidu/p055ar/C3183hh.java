package com.baidu.p055ar;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.baidu.ar.hh */
/* JADX INFO: loaded from: classes.dex */
public class C3183hh {
    private final Context mContext;

    public C3183hh(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: renamed from: eY */
    private SharedPreferences m13934eY() {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("fea_res_info", 0);
    }

    /* JADX INFO: renamed from: aZ */
    public void m13935aZ(String str) {
        SharedPreferences sharedPreferencesM13934eY = m13934eY();
        if (sharedPreferencesM13934eY == null || sharedPreferencesM13934eY.edit() == null) {
            return;
        }
        sharedPreferencesM13934eY.edit().putString("fea_res_md5", str).apply();
    }

    /* JADX INFO: renamed from: eX */
    public String m13936eX() {
        SharedPreferences sharedPreferencesM13934eY = m13934eY();
        return sharedPreferencesM13934eY == null ? "" : sharedPreferencesM13934eY.getString("fea_res_md5", "");
    }
}
