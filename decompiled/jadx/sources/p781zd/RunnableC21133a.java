package p781zd;

import java.util.Objects;

/* JADX INFO: renamed from: zd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC21133a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC21138b0 f102762a;

    public RunnableC21133a(AbstractC21138b0 abstractC21138b0) {
        Objects.requireNonNull(abstractC21138b0);
        this.f102762a = abstractC21138b0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC21138b0 abstractC21138b0 = this.f102762a;
        abstractC21138b0.m98788c(Thread.currentThread());
        abstractC21138b0.mo54001a();
    }
}
