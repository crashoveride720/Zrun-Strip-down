package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class oq5 {

    /* JADX INFO: renamed from: c */
    public static final oq5 f54019c;

    /* JADX INFO: renamed from: a */
    public final String f54020a;

    /* JADX INFO: renamed from: b */
    public final nq5 f54021b;

    static {
        new oq5("");
        f54019c = new oq5("preload");
    }

    public oq5(String str) {
        this.f54020a = str;
        this.f54021b = Build.VERSION.SDK_INT >= 31 ? new nq5() : null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized LogSessionId m53978a() {
        nq5 nq5Var;
        nq5Var = this.f54021b;
        if (nq5Var == null) {
            throw null;
        }
        return nq5Var.f53469a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m53979b(LogSessionId logSessionId) {
        nq5 nq5Var = this.f54021b;
        if (nq5Var == null) {
            throw null;
        }
        g64.m49637h(nq5Var.f53469a.equals(LogSessionId.LOG_SESSION_ID_NONE));
        nq5Var.f53469a = logSessionId;
    }
}
