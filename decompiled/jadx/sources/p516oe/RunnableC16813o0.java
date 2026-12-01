package p516oe;

import com.google.android.gms.signin.internal.zak;

/* JADX INFO: renamed from: oe.o0 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC16813o0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zak f87171a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC16817q0 f87172b;

    public RunnableC16813o0(BinderC16817q0 binderC16817q0, zak zakVar) {
        this.f87172b = binderC16817q0;
        this.f87171a = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC16817q0.m84120b2(this.f87172b, this.f87171a);
    }
}
