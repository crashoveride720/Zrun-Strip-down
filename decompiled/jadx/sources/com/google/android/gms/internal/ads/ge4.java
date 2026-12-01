package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ge4 extends ye4 implements Runnable {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f48297j = 0;

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n f48298h;

    /* JADX INFO: renamed from: i */
    public Object f48299i;

    public ge4(InterfaceFutureC16850n interfaceFutureC16850n, Object obj) {
        interfaceFutureC16850n.getClass();
        this.f48298h = interfaceFutureC16850n;
        this.f48299i = obj;
    }

    /* JADX INFO: renamed from: D */
    public abstract void mo48716D(Object obj);

    /* JADX INFO: renamed from: E */
    public abstract Object mo48717E(Object obj, Object obj2) throws Exception;

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: m */
    public final void mo49701m() {
        m56108v(this.f48298h);
        this.f48298h = null;
        this.f48299i = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        String string;
        InterfaceFutureC16850n interfaceFutureC16850n = this.f48298h;
        Object obj = this.f48299i;
        String strMo49702n = super.mo49702n();
        if (interfaceFutureC16850n != null) {
            String string2 = interfaceFutureC16850n.toString();
            StringBuilder sb2 = new StringBuilder(string2.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(string2);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strMo49702n != null) {
                return string.concat(strMo49702n);
            }
            return null;
        }
        int length = string.length();
        String string3 = obj.toString();
        StringBuilder sb3 = new StringBuilder(length + 10 + string3.length() + 1);
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(string3);
        sb3.append("]");
        return sb3.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f48298h;
        Object obj = this.f48299i;
        if ((isCancelled() | (interfaceFutureC16850n == null)) || (obj == null)) {
            return;
        }
        this.f48298h = null;
        if (interfaceFutureC16850n.isCancelled()) {
            m56107u(interfaceFutureC16850n);
            return;
        }
        try {
            try {
                Object objMo48717E = mo48717E(obj, jf4.m51337t(interfaceFutureC16850n));
                this.f48299i = null;
                mo48716D(objMo48717E);
            } catch (Throwable th2) {
                try {
                    bg4.m46970a(th2);
                    mo49720l(th2);
                } finally {
                    this.f48299i = null;
                }
            }
        } catch (Error e10) {
            mo49720l(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            mo49720l(e11.getCause());
        } catch (Exception e12) {
            mo49720l(e12);
        }
    }
}
