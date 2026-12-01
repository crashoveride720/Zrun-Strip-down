package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.internal.C8690k;
import ne.C16463a;
import ne.InterfaceC16464b;
import p306ef.AbstractC13350i;
import p306ef.C13353l;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class z63 {

    /* JADX INFO: renamed from: a */
    public static AbstractC13350i f60840a;

    /* JADX INFO: renamed from: b */
    public static InterfaceC16464b f60841b;

    /* JADX INFO: renamed from: c */
    public static final Object f60842c = new Object();

    /* JADX INFO: renamed from: a */
    public static void m58547a(Context context, boolean z10) {
        synchronized (f60842c) {
            try {
                if (f60841b == null) {
                    f60841b = C16463a.m82764a(context);
                }
                AbstractC13350i abstractC13350i = f60840a;
                if (abstractC13350i == null || ((abstractC13350i.mo71764l() && !f60840a.mo71765m()) || (z10 && f60840a.mo71764l()))) {
                    try {
                        f60840a = ((InterfaceC16464b) C8690k.m45798j(f60841b, "the appSetIdClient shouldn't be null")).mo82765b();
                    } catch (ArrayIndexOutOfBoundsException e10) {
                        String message = e10.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 31);
                        sb2.append("Failed to get app set ID info: ");
                        sb2.append(message);
                        C21183m1.m98902k(sb2.toString());
                        f60840a = C13353l.m71782b(e10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC13350i m58548b(Context context) {
        AbstractC13350i abstractC13350i;
        m58547a(context, false);
        synchronized (f60842c) {
            abstractC13350i = f60840a;
        }
        return abstractC13350i;
    }
}
