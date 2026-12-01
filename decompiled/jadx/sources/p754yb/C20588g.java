package p754yb;

import java.io.IOException;
import p438kd.InterfaceC15314l;
import p456ld.C15681b0;
import p614rp.C18221f;
import p640tb.C18822o1;

/* JADX INFO: renamed from: yb.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C20588g implements InterfaceC20606y {

    /* JADX INFO: renamed from: a */
    public final byte[] f101339a = new byte[4096];

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: b */
    public void mo88146b(long j10, int i10, int i11, int i12, InterfaceC20606y.a aVar) {
    }

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: c */
    public int mo88147c(InterfaceC15314l interfaceC15314l, int i10, boolean z10, int i11) throws IOException {
        int i12 = interfaceC15314l.read(this.f101339a, 0, Math.min(this.f101339a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: d */
    public void mo88148d(C15681b0 c15681b0, int i10, int i11) {
        c15681b0.m80435Q(i10);
    }

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: e */
    public void mo88149e(C18822o1 c18822o1) {
    }
}
