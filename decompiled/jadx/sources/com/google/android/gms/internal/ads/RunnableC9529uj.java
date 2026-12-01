package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uj */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9529uj implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AbstractC8971fk f57962a;

    /* JADX INFO: renamed from: b */
    public final C9194lk f57963b;

    /* JADX INFO: renamed from: c */
    public final Runnable f57964c;

    public RunnableC9529uj(AbstractC8971fk abstractC8971fk, C9194lk c9194lk, Runnable runnable) {
        this.f57962a = abstractC8971fk;
        this.f57963b = c9194lk;
        this.f57964c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC8971fk abstractC8971fk = this.f57962a;
        abstractC8971fk.m49313n();
        C9194lk c9194lk = this.f57963b;
        if (c9194lk.m52327c()) {
            abstractC8971fk.mo49320v(c9194lk.f52046a);
        } else {
            abstractC8971fk.m49321w(c9194lk.f52048c);
        }
        if (c9194lk.f52049d) {
            abstractC8971fk.m49303b("intermediate-response");
        } else {
            abstractC8971fk.m49304c("done");
        }
        Runnable runnable = this.f57964c;
        if (runnable != null) {
            runnable.run();
        }
    }
}
