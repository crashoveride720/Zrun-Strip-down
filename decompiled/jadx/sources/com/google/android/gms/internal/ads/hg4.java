package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class hg4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public jg4 f49268a;

    public hg4(jg4 jg4Var) {
        this.f49268a = jg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC16850n interfaceFutureC16850nM51348E;
        jg4 jg4Var = this.f49268a;
        if (jg4Var == null || (interfaceFutureC16850nM51348E = jg4Var.m51348E()) == null) {
            return;
        }
        this.f49268a = null;
        if (interfaceFutureC16850nM51348E.isDone()) {
            jg4Var.m56107u(interfaceFutureC16850nM51348E);
            return;
        }
        try {
            ScheduledFuture scheduledFutureM51349F = jg4Var.m51349F();
            jg4Var.m51350G(null);
            String string = "Timed out";
            if (scheduledFutureM51349F != null) {
                try {
                    long jAbs = Math.abs(scheduledFutureM51349F.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(jAbs).length() + 55);
                        sb2.append("Timed out (timeout delayed by ");
                        sb2.append(jAbs);
                        sb2.append(" ms after scheduled time)");
                        string = sb2.toString();
                    }
                } catch (Throwable th2) {
                    jg4Var.mo49720l(new ig4(string, null));
                    throw th2;
                }
            }
            String string2 = interfaceFutureC16850nM51348E.toString();
            StringBuilder sb3 = new StringBuilder(string.length() + 2 + string2.length());
            sb3.append(string);
            sb3.append(": ");
            sb3.append(string2);
            jg4Var.mo49720l(new ig4(sb3.toString(), null));
            interfaceFutureC16850nM51348E.cancel(true);
        } catch (Throwable th3) {
            interfaceFutureC16850nM51348E.cancel(true);
            throw th3;
        }
    }
}
