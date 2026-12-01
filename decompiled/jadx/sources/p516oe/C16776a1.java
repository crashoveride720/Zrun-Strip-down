package p516oe;

import android.app.Dialog;

/* JADX INFO: renamed from: oe.a1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16776a1 extends AbstractC16793g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Dialog f87084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC16779b1 f87085b;

    public C16776a1(RunnableC16779b1 runnableC16779b1, Dialog dialog) {
        this.f87085b = runnableC16779b1;
        this.f87084a = dialog;
    }

    @Override // p516oe.AbstractC16793g0
    /* JADX INFO: renamed from: a */
    public final void mo84003a() {
        this.f87085b.f87091b.m84026o();
        if (this.f87084a.isShowing()) {
            this.f87084a.dismiss();
        }
    }
}
