package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class e04 {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f46540a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public hi4 f46541b = null;

    /* JADX INFO: renamed from: c */
    public hi4 f46542c = null;

    /* JADX INFO: renamed from: a */
    public final boolean m48468a(C9167kv c9167kv) {
        byte[] bArrM47695e = c9167kv.m52049f0().m57169g0().m58374g0().m47695e();
        byte[] bArrM47695e2 = c9167kv.m52049f0().m57171i0().m47695e();
        try {
            try {
                if (!this.f46540a.getAndSet(true)) {
                    try {
                        b25.m46803a();
                        this.f46541b = (hi4) ni4.m53486a(new String(mq3.m53071b("eyJwcmltYXJ5S2V5SWQiOjMzMTUxOTk4MTksImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQVNoRGZwOUM5QjcrMU1nMmJQbHJ5WExPOHVScDd6YWZJMldSYURmR1ZqVmlJaEFJNFZzTmVrcCs0bVY0d2toZlhVb3pQZWs5TjgxcUdIK2plNnhjOFpoQkhQIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMzE1MTk5ODE5LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false)), li4.m52300a()).m55693h(li4.m52300a(), hi4.class);
                        this.f46542c = (hi4) ni4.m53486a(new String(mq3.m53071b("eyJwcmltYXJ5S2V5SWQiOjMwODI3ODA4ODgsImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQkEyWW5HaWFpc3pEcGtJcWpjalorUTJ2alFUUldQZjhFcTlkZVlhNFpKa3lJaEFCQWFESTd6QWJkQXVpQmlnOWdHSkJ1VTUzSGg5Z0RCa0t2amswS2tabDhjIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMDgyNzgwODg4LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false)), li4.m52300a()).m55693h(li4.m52300a(), hi4.class);
                    } catch (Exception e10) {
                        throw new GeneralSecurityException("Failed to verify program", e10);
                    }
                }
                hi4 hi4Var = this.f46541b;
                if (hi4Var == null) {
                    throw new GeneralSecurityException();
                }
                hi4Var.mo46813a(bArrM47695e, bArrM47695e2);
                return true;
            } catch (GeneralSecurityException unused) {
                hi4 hi4Var2 = this.f46542c;
                if (hi4Var2 != null) {
                    hi4Var2.mo46813a(bArrM47695e, bArrM47695e2);
                }
                return false;
            }
        } catch (GeneralSecurityException unused2) {
            return false;
        }
    }
}
