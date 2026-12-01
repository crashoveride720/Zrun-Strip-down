package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class si3 {
    /* JADX INFO: renamed from: a */
    public static void m55718a() {
        if (wf3.m57379b()) {
            return;
        }
        C18248r0.m88772a("Method called before OM SDK activation");
    }

    /* JADX INFO: renamed from: b */
    public static void m55719b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C16412h0.m82600a(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m55720c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a(str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55721d(String str, int i10, String str2) {
        if (str.length() <= 256) {
            return;
        }
        C16412h0.m82600a("CustomReferenceData is greater than 256 characters");
    }
}
