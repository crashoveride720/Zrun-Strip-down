package p318f0;

import p022b0.C1434w2;
import p022b0.InterfaceC1431w;
import p038c0.C2074h;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: f0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13457c implements InterfaceC20358y0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1431w f75391a;

    public C13457c(InterfaceC1431w interfaceC1431w) {
        this.f75391a = interfaceC1431w;
    }

    @Override // p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: a */
    public void mo166a(C2074h.b bVar) {
        this.f75391a.mo3165a(bVar);
    }

    @Override // p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: b */
    public C1434w2 mo167b() {
        return this.f75391a.mo3166b();
    }

    @Override // p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: c */
    public int mo168c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1431w m72014d() {
        return this.f75391a;
    }

    @Override // p742y.InterfaceC20358y0
    public long getTimestamp() {
        return this.f75391a.getTimestamp();
    }
}
