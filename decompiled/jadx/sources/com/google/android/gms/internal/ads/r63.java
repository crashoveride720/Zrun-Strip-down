package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import p657ud.C19070s;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class r63 {
    /* JADX INFO: renamed from: a */
    public static void m54972a(int i10, Throwable th2, String str) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
        sb2.append("Ad failed to load : ");
        sb2.append(i10);
        String string = sb2.toString();
        int i11 = C21183m1.f102850b;
        C0195o.m906e(string);
        C21183m1.m98903l(str, th2);
        if (i10 == 3) {
            return;
        }
        C19070s.m92446l().m57512m(th2, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m54973b(Context context, boolean z10) {
        if (z10) {
            int i10 = C21183m1.f102850b;
            C0195o.m906e("This request is sent from a test device.");
            return;
        }
        C19466x.m93622a();
        String strM855f = C0186f.m855f(context);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM855f).length() + 102);
        sb2.append("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"");
        sb2.append(strM855f);
        sb2.append("\")) to get test ads on this device.");
        String string = sb2.toString();
        int i11 = C21183m1.f102850b;
        C0195o.m906e(string);
    }
}
