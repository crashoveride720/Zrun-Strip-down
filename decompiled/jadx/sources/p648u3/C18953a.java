package p648u3;

import java.io.IOException;
import p472m3.C15876i0;
import p472m3.C15882l0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;

/* JADX INFO: renamed from: u3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18953a implements InterfaceC15889p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15889p f96339a;

    public C18953a(int i10) {
        if ((i10 & 1) != 0) {
            this.f96339a = new C15882l0(65496, 2, "image/jpeg");
        } else {
            this.f96339a = new C18954b();
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f96339a.mo71439a(j10, j11);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f96339a.mo71441g(interfaceC15893r);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        return this.f96339a.mo71443i(interfaceC15891q);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        return this.f96339a.mo71444l(interfaceC15891q, c15876i0);
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
        this.f96339a.release();
    }
}
