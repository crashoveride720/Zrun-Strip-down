package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ga5 {
    /* JADX INFO: renamed from: a */
    public static final List m49667a(Object obj, long j10) {
        w95 w95Var = (w95) ac5.m46180l(obj, j10);
        if (w95Var.mo53306k()) {
            return w95Var;
        }
        int size = w95Var.size();
        w95 w95VarMo46118d = w95Var.mo46118d(size == 0 ? 10 : size + size);
        ac5.m46181m(obj, j10, w95VarMo46118d);
        return w95VarMo46118d;
    }
}
