package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class h40 {
    /* JADX INFO: renamed from: a */
    public static final void m50159a(g40 g40Var, e40 e40Var) {
        if (e40Var.m48511b() == null) {
            C16412h0.m82600a("Context can't be null. Please set up context in CsiConfiguration.");
        } else if (TextUtils.isEmpty(e40Var.m48512c())) {
            C16412h0.m82600a("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        } else {
            g40Var.m49585a(e40Var.m48511b(), e40Var.m48512c(), e40Var.m48510a(), e40Var.m48513d());
        }
    }
}
