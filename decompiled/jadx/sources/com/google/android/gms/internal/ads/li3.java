package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class li3 {

    /* JADX INFO: renamed from: a */
    public static Context f52011a;

    /* JADX INFO: renamed from: b */
    public static volatile ig3 f52012b;

    /* JADX INFO: renamed from: a */
    public static void m52297a(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            f52011a = applicationContext;
            if (applicationContext == null) {
                f52011a = context;
            }
        }
        f52012b = null;
    }

    /* JADX INFO: renamed from: b */
    public static ig3 m52298b() {
        if (f52012b == null && f52011a != null) {
            m52299c();
        }
        return f52012b == null ? ig3.OTHER : f52012b;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m52299c() {
        ig3 ig3Var;
        try {
            if (f52011a == null || f52012b != null) {
                return;
            }
            try {
                int i10 = f52011a.getResources().getConfiguration().uiMode & 15;
                if (i10 != 1) {
                    ig3Var = i10 != 4 ? ig3.OTHER : ig3.CTV;
                } else {
                    ig3Var = ig3.MOBILE;
                }
                f52012b = ig3Var;
            } catch (RuntimeException unused) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
