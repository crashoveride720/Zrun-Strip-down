package com.baidu.mshield.p114x6.p115b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p114x6.p119f.C4223f;

/* JADX INFO: renamed from: com.baidu.mshield.x6.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4203a {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f20849a;

    public C4203a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f20849a = sharedPreferences;
            sharedPreferences.edit();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m18435a(String str) {
        return this.f20849a.getString(str, "");
    }
}
