package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class tq4 {

    /* JADX INFO: renamed from: b */
    public static final tq4 f57141b = new tq4();

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap f57142a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static tq4 m56322a() {
        return f57141b;
    }

    /* JADX INFO: renamed from: b */
    public final void m56323b(sq4 sq4Var, Class cls) throws GeneralSecurityException {
        sq4 sq4Var2 = (sq4) this.f57142a.putIfAbsent(cls, sq4Var);
        if (sq4Var2 == null || sq4Var2.equals(sq4Var)) {
            return;
        }
        C3558d.m15416a("Different key creator for parameters class already inserted");
    }
}
