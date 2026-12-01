package com.baidu.platform.comapi.walknavi.p186g.p187i;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7720d {

    /* JADX INFO: renamed from: a */
    private final Context f37464a;

    public C7720d(Context context) {
        this.f37464a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m41318a(String str, String str2) {
        try {
            m41316a().edit().putString(str, str2).apply();
        } catch (Exception unused) {
            C7740a.m41416a("saveLocalResourcePath exception");
        }
    }

    /* JADX INFO: renamed from: a */
    public String m41317a(String str) {
        return m41316a().getString(str, "");
    }

    /* JADX INFO: renamed from: a */
    private SharedPreferences m41316a() {
        return this.f37464a.getSharedPreferences("ar_resource_info", 0);
    }
}
