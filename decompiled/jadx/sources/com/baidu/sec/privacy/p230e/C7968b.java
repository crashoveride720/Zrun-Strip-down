package com.baidu.sec.privacy.p230e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.sec.privacy.p232f.C7973c;
import com.baidu.sec.privacy.p232f.C7975e;

/* JADX INFO: renamed from: com.baidu.sec.privacy.e.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7968b {

    /* JADX INFO: renamed from: a */
    public static volatile C7968b f38465a;

    /* JADX INFO: renamed from: b */
    public static Context f38466b;

    public C7968b(Context context) {
        f38466b = context;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public NetworkInfo m42748a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f38466b.getSystemService("connectivity");
            if (C7975e.m42808a(f38466b, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7968b m42747a(Context context) {
        if (f38465a == null) {
            synchronized (C7968b.class) {
                f38465a = new C7968b(context);
            }
        }
        return f38465a;
    }
}
