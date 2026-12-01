package com.baidu.navisdk.asr.query.p124sp;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.query.sp.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4358a {

    /* JADX INFO: renamed from: a */
    private SharedPreferences f21350a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.Editor f21351b;

    public C4358a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f21350a = sharedPreferences;
        this.f21351b = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public void m19376a() {
        this.f21351b.clear();
        this.f21351b.apply();
    }

    /* JADX INFO: renamed from: b */
    public boolean m19378b(String str, int i10) {
        this.f21351b.putInt(str, i10);
        this.f21351b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public int m19374a(String str, int i10) {
        return this.f21350a.getInt(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m19377a(String str) {
        this.f21351b.remove(str);
        this.f21351b.apply();
    }

    /* JADX INFO: renamed from: b */
    public boolean m19379b(String str, String str2) {
        this.f21351b.putString(str, str2);
        this.f21351b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public String m19375a(String str, String str2) {
        return this.f21350a.getString(str, str2);
    }
}
