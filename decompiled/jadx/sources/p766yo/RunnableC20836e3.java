package p766yo;

import bo.InterfaceC2014e;
import p290dp.C13177a0;

/* JADX INFO: renamed from: yo.e3 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC20836e3<U, T extends U> extends C13177a0<T> implements Runnable {

    /* JADX INFO: renamed from: e */
    public final long f102041e;

    public RunnableC20836e3(long j10, InterfaceC2014e<? super U> interfaceC2014e) {
        super(interfaceC2014e.getContext(), interfaceC2014e);
        this.f102041e = j10;
    }

    @Override // p766yo.AbstractC20812a, p766yo.C20855i2
    /* JADX INFO: renamed from: r0 */
    public String mo97757r0() {
        return super.mo97757r0() + "(timeMillis=" + this.f102041e + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        m97873B(C20841f3.m97831a(this.f102041e, C20917x0.m98064c(getContext()), this));
    }
}
