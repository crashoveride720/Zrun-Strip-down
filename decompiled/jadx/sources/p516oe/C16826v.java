package p516oe;

/* JADX INFO: renamed from: oe.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C16826v implements ComponentCallbacks2C16780c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16786e f87193a;

    public C16826v(C16786e c16786e) {
        this.f87193a = c16786e;
    }

    @Override // p516oe.ComponentCallbacks2C16780c.a
    /* JADX INFO: renamed from: a */
    public final void mo84012a(boolean z10) {
        C16786e c16786e = this.f87193a;
        c16786e.f87124p.sendMessage(c16786e.f87124p.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
