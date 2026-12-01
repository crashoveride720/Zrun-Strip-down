package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class c74 {
    /* JADX INFO: renamed from: a */
    public static z64 m47670a(z64 z64Var) {
        if ((z64Var instanceof b74) || (z64Var instanceof a74)) {
            return z64Var;
        }
        return z64Var instanceof Serializable ? new a74(z64Var) : new b74(z64Var);
    }
}
