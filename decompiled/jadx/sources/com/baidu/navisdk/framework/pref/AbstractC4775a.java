package com.baidu.navisdk.framework.pref;

import android.content.SharedPreferences;
import com.baidu.navisdk.framework.C4665a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.pref.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4775a {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f22455a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences.Editor f22456b;

    public AbstractC4775a() {
        new HashMap();
        SharedPreferences sharedPreferences = C4665a.m20958c().m20959a().getSharedPreferences(mo21415a(), 0);
        this.f22455a = sharedPreferences;
        this.f22456b = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo21415a();

    /* JADX INFO: renamed from: a */
    public boolean m21417a(String str, boolean z10) {
        return this.f22455a.getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m21419b(String str, boolean z10) {
        this.f22456b.putBoolean(str, z10);
        this.f22456b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public String m21416a(String str, String str2) {
        return this.f22455a.getString(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m21418b(String str, String str2) {
        this.f22456b.putString(str, str2);
        this.f22456b.apply();
        return true;
    }
}
