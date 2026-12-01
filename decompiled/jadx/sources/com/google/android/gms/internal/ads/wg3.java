package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class wg3 {
    /* JADX INFO: renamed from: a */
    public static final ug3 m57401a(String str, Context context) {
        try {
            if (str == null) {
                vf3.f58454a.getClass();
                return null;
            }
            if (context == null) {
                vf3.f58454a.getClass();
                return null;
            }
            if ("FireTVFOSDAT".equals(str)) {
                return new bh3(context);
            }
            return null;
        } catch (Exception e10) {
            pi3.m54286a("Error creating attestation mechanism: ".concat(String.valueOf(str)), e10);
            return null;
        }
    }
}
