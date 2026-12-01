package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class su3 implements rv3 {

    /* JADX INFO: renamed from: a */
    public final Map f56607a;

    /* JADX INFO: renamed from: b */
    public final C9497to f56608b;

    /* JADX INFO: renamed from: c */
    public final a34 f56609c;

    /* JADX INFO: renamed from: d */
    public final y24 f56610d;

    /* JADX INFO: renamed from: e */
    public final long f56611e;

    public su3(C9497to c9497to, Map map, np3 np3Var, a34 a34Var) {
        this.f56607a = map;
        this.f56608b = c9497to;
        this.f56609c = a34Var;
        this.f56610d = a34Var.m46005a(112);
        this.f56611e = np3Var.m53551I0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Void m55847a() throws Exception {
        y24 y24Var;
        C9572vp c9572vp;
        try {
            try {
                try {
                    try {
                        this.f56610d.m58087a();
                        InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) this.f56607a.get("gs");
                        if (interfaceFutureC16850n != null && (c9572vp = (C9572vp) interfaceFutureC16850n.get(this.f56611e, TimeUnit.MILLISECONDS)) != null) {
                            C9497to c9497to = this.f56608b;
                            synchronized (c9497to) {
                                try {
                                    c9497to.m56266m0(c9572vp.m57111m1());
                                    c9497to.m56245Q(c9572vp.m57105j1());
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        y24Var = this.f56610d;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        y24Var = this.f56610d;
                    }
                } catch (ClassCastException e10) {
                    y24 y24Var2 = this.f56610d;
                    y24Var2.m58088b(e10);
                    y24Var2.m58089c();
                    return null;
                }
            } catch (ExecutionException e11) {
                e = e11;
                Throwable cause = e.getCause();
                y24 y24Var3 = this.f56610d;
                if (cause != null) {
                    e = cause;
                }
                y24Var3.m58088b(e);
                y24Var3.m58089c();
                return null;
            } catch (TimeoutException unused2) {
                this.f56609c.m46006b(127);
                y24Var = this.f56610d;
            }
            y24Var.m58089c();
            return null;
        } catch (Throwable th3) {
            this.f56610d.m58089c();
            throw th3;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        m55847a();
        return null;
    }
}
