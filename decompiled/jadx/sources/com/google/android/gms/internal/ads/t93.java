package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class t93 {
    /* JADX INFO: renamed from: a */
    public static final z93 m56051a(InterfaceFutureC16850n interfaceFutureC16850n, Object obj, aa3 aa3Var) {
        return new z93(aa3Var, obj, null, aa3.f42648d, Collections.EMPTY_LIST, interfaceFutureC16850n, null);
    }

    /* JADX INFO: renamed from: b */
    public static final z93 m56052b(Callable callable, Object obj, aa3 aa3Var) {
        return m56053c(callable, aa3Var.m46131e(), obj, aa3Var);
    }

    /* JADX INFO: renamed from: c */
    public static final z93 m56053c(Callable callable, tf4 tf4Var, Object obj, aa3 aa3Var) {
        return new z93(aa3Var, obj, null, aa3.f42648d, Collections.EMPTY_LIST, tf4Var.submit(callable), null);
    }

    /* JADX INFO: renamed from: d */
    public static final z93 m56054d(final o93 o93Var, tf4 tf4Var, Object obj, aa3 aa3Var) {
        return m56053c(new Callable() { // from class: com.google.android.gms.internal.ads.s93
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() throws Exception {
                o93Var.mo51853k();
                return null;
            }
        }, tf4Var, obj, aa3Var);
    }
}
