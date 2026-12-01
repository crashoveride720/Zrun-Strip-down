package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class md4 extends ye4 implements Runnable {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f52568k = 0;

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n f52569h;

    /* JADX INFO: renamed from: i */
    public Class f52570i;

    /* JADX INFO: renamed from: j */
    public Object f52571j;

    public md4(InterfaceFutureC16850n interfaceFutureC16850n, Class cls, Object obj) {
        interfaceFutureC16850n.getClass();
        this.f52569h = interfaceFutureC16850n;
        this.f52570i = cls;
        this.f52571j = obj;
    }

    /* JADX INFO: renamed from: D */
    public abstract void mo51780D(Object obj);

    /* JADX INFO: renamed from: E */
    public abstract Object mo51781E(Object obj, Throwable th2) throws Exception;

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: m */
    public final void mo49701m() {
        m56108v(this.f52569h);
        this.f52569h = null;
        this.f52570i = null;
        this.f52571j = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        String string;
        InterfaceFutureC16850n interfaceFutureC16850n = this.f52569h;
        Class cls = this.f52570i;
        Object obj = this.f52571j;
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
        if (cls == null || obj == null) {
            if (strMo49702n != null) {
                return string.concat(strMo49702n);
            }
            return null;
        }
        int length = string.length();
        String string3 = cls.toString();
        int length2 = string3.length();
        String string4 = obj.toString();
        StringBuilder sb3 = new StringBuilder(length + 15 + length2 + 13 + string4.length() + 1);
        sb3.append(string);
        sb3.append("exceptionType=[");
        sb3.append(string3);
        sb3.append("], fallback=[");
        sb3.append(string4);
        sb3.append("]");
        return sb3.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM51337t;
        InterfaceFutureC16850n interfaceFutureC16850n = this.f52569h;
        Class cls = this.f52570i;
        Object obj = this.f52571j;
        if (((obj == null) || ((interfaceFutureC16850n == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f52569h = null;
        try {
            th = interfaceFutureC16850n instanceof pg4 ? ((pg4) interfaceFutureC16850n).mo54263a() : null;
            objM51337t = th == null ? jf4.m51337t(interfaceFutureC16850n) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(interfaceFutureC16850n.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 19 + strValueOf2.length() + 16);
                sb2.append("Future type ");
                sb2.append(strValueOf);
                sb2.append(" threw ");
                sb2.append(strValueOf2);
                sb2.append(" without a cause");
                cause = new NullPointerException(sb2.toString());
            }
            th = cause;
        } catch (Throwable th2) {
            th = th2;
        }
        if (th == null) {
            mo49719k(objM51337t);
            return;
        }
        if (!cls.isInstance(th)) {
            m56107u(interfaceFutureC16850n);
            return;
        }
        try {
            Object objMo51781E = mo51781E(obj, th);
            this.f52570i = null;
            this.f52571j = null;
            mo51780D(objMo51781E);
        } catch (Throwable th3) {
            try {
                bg4.m46970a(th3);
                mo49720l(th3);
            } finally {
                this.f52570i = null;
                this.f52571j = null;
            }
        }
    }
}
