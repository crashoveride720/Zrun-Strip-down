package com.baidu.navisdk.behavrules.p125sp;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.sp.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4503a {

    /* JADX INFO: renamed from: a */
    private SharedPreferences f21640a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.Editor f21641b;

    public C4503a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f21640a = sharedPreferences;
        this.f21641b = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public void m19852a() {
        this.f21641b.clear();
        this.f21641b.apply();
    }

    /* JADX INFO: renamed from: b */
    public boolean m19854b(String str, int i10) {
        this.f21641b.putInt(str, i10);
        this.f21641b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public long m19850a(String str, long j10) {
        return this.f21640a.getLong(str, j10);
    }

    /* JADX INFO: renamed from: a */
    public int m19849a(String str, int i10) {
        return this.f21640a.getInt(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public void m19853b(String str, long j10) {
        this.f21641b.putLong(str, j10);
        this.f21641b.apply();
    }

    /* JADX INFO: renamed from: a */
    public String m19851a(String str, String str2) {
        return this.f21640a.getString(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m19855b(String str, String str2) {
        this.f21641b.putString(str, str2);
        this.f21641b.apply();
        return true;
    }
}
