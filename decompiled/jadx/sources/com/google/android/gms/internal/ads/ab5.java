package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p278d8.C13026c;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class ab5 {

    /* JADX INFO: renamed from: b */
    public static final ab5 f42679b = new ab5();

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap f42680a = new ConcurrentHashMap();

    public ab5() {
        c95.m47701a();
    }

    /* JADX INFO: renamed from: a */
    public static ab5 m46159a() {
        return f42679b;
    }

    /* JADX INFO: renamed from: b */
    public final hb5 m46160b(Class cls) {
        Object obj = this.f42680a.get(cls);
        return obj == null ? m46161c(cls) : (hb5) obj;
    }

    /* JADX INFO: renamed from: c */
    public final <T extends l95> hb5<T> m46161c(Class<T> cls) {
        Class<T> cls2;
        hb5<T> hb5VarM56459F;
        int i10 = o75.f53717a;
        if (!l95.class.isAssignableFrom(cls)) {
            C16412h0.m82600a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            pa5 pa5Var = (pa5) l95.m52177U(cls.asSubclass(l95.class)).m52205S();
            if (pa5Var.mo47713k()) {
                hb5VarM56459F = va5.m56895j(jb5.m51227c(), w85.m57287a(), pa5Var.mo47714p());
                cls2 = cls;
            } else {
                cls2 = cls;
                hb5VarM56459F = ua5.m56459F(cls2, pa5Var, xa5.m57783a(), ha5.m50280a(), jb5.m51227c(), pa5Var.zzc() + (-1) != 1 ? w85.m57287a() : null, oa5.m53779a());
            }
            hb5<T> hb5Var = (hb5) this.f42680a.putIfAbsent(cls2, hb5VarM56459F);
            return hb5Var != null ? hb5Var : hb5VarM56459F;
        } catch (Exception e10) {
            C13026c.m70180a("Unable to get message info for ".concat(cls.getName()), e10);
            return null;
        }
    }
}
