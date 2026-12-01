package p583qj;

import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: qj.e */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC17706e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f90424a;

    /* JADX INFO: renamed from: b */
    public final String f90425b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16556a<C20221e0> f90426c;

    public RunnableC17706e(Runnable runnable, String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        runnable.getClass();
        str.getClass();
        interfaceC16556a.getClass();
        this.f90424a = runnable;
        this.f90425b = str;
        this.f90426c = interfaceC16556a;
    }

    /* JADX INFO: renamed from: a */
    public final Runnable m86332a() {
        return this.f90424a;
    }

    /* JADX INFO: renamed from: b */
    public final String m86333b() {
        return this.f90425b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f90424a.run();
        } finally {
            this.f90426c.invoke();
        }
    }
}
