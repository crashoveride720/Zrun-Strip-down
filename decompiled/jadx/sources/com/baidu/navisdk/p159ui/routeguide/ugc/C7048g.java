package com.baidu.navisdk.p159ui.routeguide.ugc;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7048g {

    /* JADX INFO: renamed from: a */
    private SharedPreferences f34323a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.Editor f34324b;

    public C7048g(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f34323a = sharedPreferences;
        this.f34324b = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public void m37567a(String str) {
        this.f34324b.remove(str);
        this.f34324b.apply();
    }
}
