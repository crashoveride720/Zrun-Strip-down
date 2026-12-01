package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes4.dex */
public final class le1 {
    /* JADX INFO: renamed from: a */
    public static final ho0 m52276a(Context context, VersionInfoParcel versionInfoParcel, z43 z43Var, eo0 eo0Var) {
        zzceo zzceoVar = z43Var.f60703A;
        if (zzceoVar == null) {
            return null;
        }
        e53 e53Var = z43Var.f60777s;
        return new do0(context, versionInfoParcel, zzceoVar, e53Var != null ? e53Var.f46768b : null, eo0Var);
    }
}
