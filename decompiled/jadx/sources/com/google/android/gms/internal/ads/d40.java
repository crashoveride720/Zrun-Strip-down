package com.google.android.gms.internal.ads;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes4.dex */
public final class d40 {
    /* JADX INFO: renamed from: a */
    public static Object m48051a(z64 z64Var) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            return z64Var.mo46013k();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
