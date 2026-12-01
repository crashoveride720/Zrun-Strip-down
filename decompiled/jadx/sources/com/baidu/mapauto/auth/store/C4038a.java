package com.baidu.mapauto.auth.store;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mapauto.auth.base.InterfaceC3935d;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.store.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4038a implements InterfaceC3935d {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f20084a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences.Editor f20085b;

    public C4038a(Context context) {
        SharedPreferences sharedPreferences = context == null ? null : context.getSharedPreferences("license_auth", 0);
        this.f20084a = sharedPreferences;
        this.f20085b = sharedPreferences != null ? sharedPreferences.edit() : null;
    }
}
