package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;
import p370he.C14272g1;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class gb3 {
    /* JADX INFO: renamed from: a */
    public static boolean m49672a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) C19327a0.m93451c().m58502d(b40.f44090qa), str);
    }

    /* JADX INFO: renamed from: b */
    public static void m49673b(InterfaceFutureC16850n interfaceFutureC16850n, xa3 xa3Var) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            jf4.m51336s(ze4.m58686C(interfaceFutureC16850n), new cb3(xa3Var), kq0.f51524h);
        }
    }

    /* JADX INFO: renamed from: c */
    public static h93 m49674c(final xa3 xa3Var) {
        return new h93() { // from class: com.google.android.gms.internal.ads.fb3
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
                    xa3Var.mo48174k();
                }
                return obj;
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static void m49675d(InterfaceFutureC16850n interfaceFutureC16850n, hb3 hb3Var, xa3 xa3Var) {
        m49679h(interfaceFutureC16850n, hb3Var, xa3Var, false);
    }

    /* JADX INFO: renamed from: e */
    public static void m49676e(InterfaceFutureC16850n interfaceFutureC16850n, hb3 hb3Var, xa3 xa3Var) {
        m49679h(interfaceFutureC16850n, hb3Var, xa3Var, true);
    }

    /* JADX INFO: renamed from: f */
    public static void m49677f(InterfaceFutureC16850n interfaceFutureC16850n, hb3 hb3Var, xa3 xa3Var) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            jf4.m51336s(ze4.m58686C(interfaceFutureC16850n), new eb3(hb3Var, xa3Var), kq0.f51524h);
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m49678g(t53 t53Var) {
        int iM75002g = C14272g1.m75002g(t53Var) - 1;
        return (iM75002g == 0 || iM75002g == 1) ? 7 : 23;
    }

    /* JADX INFO: renamed from: h */
    public static void m49679h(InterfaceFutureC16850n interfaceFutureC16850n, hb3 hb3Var, xa3 xa3Var, boolean z10) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            jf4.m51336s(ze4.m58686C(interfaceFutureC16850n), new db3(hb3Var, xa3Var, z10), kq0.f51524h);
        }
    }
}
