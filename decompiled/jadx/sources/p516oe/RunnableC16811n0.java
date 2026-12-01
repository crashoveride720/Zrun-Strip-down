package p516oe;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: renamed from: oe.n0 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC16811n0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC16817q0 f87170a;

    public RunnableC16811n0(BinderC16817q0 binderC16817q0) {
        this.f87170a = binderC16817q0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f87170a.f87184g.mo84065c(new ConnectionResult(4));
    }
}
