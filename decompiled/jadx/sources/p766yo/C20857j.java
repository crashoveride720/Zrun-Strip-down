package p766yo;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: yo.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C20857j implements InterfaceC20862k {

    /* JADX INFO: renamed from: a */
    public final Future<?> f102068a;

    public C20857j(Future<?> future) {
        this.f102068a = future;
    }

    @Override // p766yo.InterfaceC20862k
    /* JADX INFO: renamed from: b */
    public void mo74045b(Throwable th2) {
        this.f102068a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f102068a + ']';
    }
}
