package p516oe;

/* JADX INFO: renamed from: oe.y */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC16832y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16834z f87202a;

    public RunnableC16832y(C16834z c16834z) {
        this.f87202a = c16834z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16775a0 c16775a0 = this.f87202a.f87208a;
        c16775a0.f87072b.disconnect(c16775a0.f87072b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
