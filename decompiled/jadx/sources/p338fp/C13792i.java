package p338fp;

import p766yo.C20893r0;

/* JADX INFO: renamed from: fp.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13792i extends AbstractRunnableC13791h {

    /* JADX INFO: renamed from: c */
    public final Runnable f76735c;

    public C13792i(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f76735c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f76735c.run();
    }

    public String toString() {
        return "Task[" + C20893r0.m98038a(this.f76735c) + '@' + C20893r0.m98039b(this.f76735c) + ", " + this.f76733a + ", " + C13793j.m73225c(this.f76734b) + ']';
    }
}
