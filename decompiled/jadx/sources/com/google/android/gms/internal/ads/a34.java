package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class a34 {

    /* JADX INFO: renamed from: a */
    public final vr3 f42562a;

    /* JADX INFO: renamed from: b */
    public final vo3 f42563b;

    public a34(vo3 vo3Var, vr3 vr3Var) {
        this.f42562a = vr3Var;
        this.f42563b = vo3Var;
    }

    /* JADX INFO: renamed from: a */
    public final y24 m46005a(int i10) {
        return new y24(i10, this.f42563b, this.f42562a);
    }

    /* JADX INFO: renamed from: b */
    public final void m46006b(int i10) {
        this.f42562a.mo46560c(i10 - 1, -1L, null, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m46007c(int i10, String str) {
        this.f42562a.mo46560c(i10 - 1, -1L, null, str);
    }

    /* JADX INFO: renamed from: d */
    public final void m46008d(int i10, Throwable th2) {
        this.f42562a.mo46560c(i10 - 1, -1L, th2, null);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n m46009e(int i10, InterfaceFutureC16850n interfaceFutureC16850n) {
        y24 y24VarM46005a = m46005a(i10);
        y24VarM46005a.m58087a();
        jf4.m51336s(interfaceFutureC16850n, new z24(this, y24VarM46005a), ag4.m46226a());
        return interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: f */
    public final void m46010f(int i10, Runnable runnable) {
        y24 y24VarM46005a = m46005a(i10);
        try {
            y24VarM46005a.m58087a();
            runnable.run();
            y24VarM46005a.m58089c();
        } catch (Throwable th2) {
            try {
                y24VarM46005a.m58088b(th2);
                throw th2;
            } catch (Throwable th3) {
                y24VarM46005a.m58089c();
                throw th3;
            }
        }
    }
}
