package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class gf4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n f48309a;

    /* JADX INFO: renamed from: b */
    public final ff4 f48310b;

    public gf4(InterfaceFutureC16850n interfaceFutureC16850n, ff4 ff4Var) {
        this.f48309a = interfaceFutureC16850n;
        this.f48310b = ff4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thM54694a;
        InterfaceFutureC16850n interfaceFutureC16850n = this.f48309a;
        if ((interfaceFutureC16850n instanceof pg4) && (thM54694a = qg4.m54694a((pg4) interfaceFutureC16850n)) != null) {
            this.f48310b.mo46076a(thM54694a);
            return;
        }
        try {
            this.f48310b.mo46077b(jf4.m51337t(interfaceFutureC16850n));
        } catch (ExecutionException e10) {
            this.f48310b.mo46076a(e10.getCause());
        } catch (Throwable th2) {
            this.f48310b.mo46076a(th2);
        }
    }

    public final String toString() {
        c64 c64VarM48097b = d64.m48097b(this);
        c64VarM48097b.m47657a(this.f48310b);
        return c64VarM48097b.toString();
    }
}
