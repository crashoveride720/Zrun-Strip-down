package com.baidu.sec.privacy.p230e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.sec.privacy.p229d.C7965a;
import com.baidu.sec.privacy.p232f.C7973c;

/* JADX INFO: renamed from: com.baidu.sec.privacy.e.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7969c {

    /* JADX INFO: renamed from: a */
    public static volatile C7969c f38467a;

    /* JADX INFO: renamed from: b */
    public static Context f38468b;

    public C7969c(Context context) {
        f38468b = context;
    }

    /* JADX INFO: renamed from: a */
    public PackageInfo m42750a(String str, int i10) throws PackageManager.NameNotFoundException {
        try {
            if (C7965a.m42702b(19)) {
                return f38468b.getPackageManager().getPackageInfo(str, i10);
            }
            return null;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7969c m42749a(Context context) {
        if (f38467a == null) {
            synchronized (C7969c.class) {
                f38467a = new C7969c(context);
            }
        }
        return f38467a;
    }
}
