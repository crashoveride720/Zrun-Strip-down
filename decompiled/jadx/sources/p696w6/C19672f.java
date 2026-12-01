package p696w6;

import p739xn.C20221e0;

/* JADX INFO: renamed from: w6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C19672f implements InterfaceC19670d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19675i f98297a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19676j f98298b;

    /* JADX INFO: renamed from: c */
    public final Object f98299c = new Object();

    public C19672f(InterfaceC19675i interfaceC19675i, InterfaceC19676j interfaceC19676j) {
        this.f98297a = interfaceC19675i;
        this.f98298b = interfaceC19676j;
    }

    @Override // p696w6.InterfaceC19670d
    /* JADX INFO: renamed from: a */
    public InterfaceC19670d.c mo94104a(InterfaceC19670d.b bVar) {
        InterfaceC19670d.c cVarMo94097a;
        synchronized (this.f98299c) {
            try {
                cVarMo94097a = this.f98297a.mo94097a(bVar);
                if (cVarMo94097a == null) {
                    cVarMo94097a = this.f98298b.mo94101a(bVar);
                }
                if (cVarMo94097a != null && !cVarMo94097a.m94113b().mo82557a()) {
                    m94122b(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVarMo94097a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m94122b(InterfaceC19670d.b bVar) {
        boolean z10;
        synchronized (this.f98299c) {
            z10 = this.f98297a.mo94098b(bVar) || this.f98298b.mo94102b(bVar);
        }
        return z10;
    }

    @Override // p696w6.InterfaceC19670d
    /* JADX INFO: renamed from: c */
    public void mo94105c(long j10) {
        synchronized (this.f98299c) {
            this.f98297a.mo94099c(j10);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    @Override // p696w6.InterfaceC19670d
    public void clear() {
        synchronized (this.f98299c) {
            this.f98297a.clear();
            this.f98298b.clear();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    @Override // p696w6.InterfaceC19670d
    /* JADX INFO: renamed from: d */
    public void mo94106d(InterfaceC19670d.b bVar, InterfaceC19670d.c cVar) {
        synchronized (this.f98299c) {
            long size = cVar.m94113b().getSize();
            if (size < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + size).toString());
            }
            this.f98297a.mo94100d(bVar, cVar.m94113b(), cVar.m94112a(), size);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    @Override // p696w6.InterfaceC19670d
    public long getSize() {
        long size;
        synchronized (this.f98299c) {
            size = this.f98297a.getSize();
        }
        return size;
    }
}
