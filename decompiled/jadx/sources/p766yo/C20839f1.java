package p766yo;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: yo.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20839f1 implements InterfaceC20844g1 {

    /* JADX INFO: renamed from: a */
    public final Future<?> f102045a;

    public C20839f1(Future<?> future) {
        this.f102045a = future;
    }

    @Override // p766yo.InterfaceC20844g1
    /* JADX INFO: renamed from: c */
    public void mo8674c() {
        this.f102045a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f102045a + ']';
    }
}
