package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class xg3 {
    /* JADX INFO: renamed from: a */
    public static void m57845a(Context context, String str, sg3 sg3Var) {
        try {
            if (context == null) {
                vf3.f58454a.getClass();
                return;
            }
            if (str != null && !str.trim().isEmpty()) {
                if (!vg3.m56966a(context).m56968c(str)) {
                    vf3.f58454a.getClass();
                    return;
                }
                ug3 ug3VarM57401a = wg3.m57401a(str, context);
                if (ug3VarM57401a != null) {
                    ug3VarM57401a.mo46990a(sg3Var);
                    return;
                } else {
                    vf3.f58454a.getClass();
                    return;
                }
            }
            vf3.f58454a.getClass();
        } catch (Exception e10) {
            pi3.m54286a("Error during attestation with mechanism: ".concat(String.valueOf(str)), e10);
        }
    }
}
