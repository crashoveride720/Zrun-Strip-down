package p673v4;

import java.io.IOException;
import p472m3.C15876i0;
import p472m3.C15882l0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p631t2.C18615i0;

/* JADX INFO: renamed from: v4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C19206a implements InterfaceC15889p {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f97109a = new C18615i0(4);

    /* JADX INFO: renamed from: b */
    public final C15882l0 f97110b = new C15882l0(-1, -1, "image/webp");

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f97110b.mo71439a(j10, j11);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f97110b.mo71441g(interfaceC15893r);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f97109a.m90107W(4);
        interfaceC15891q.mo81226k(this.f97109a.m90119f(), 0, 4);
        if (this.f97109a.m90098N() != 1380533830) {
            return false;
        }
        interfaceC15891q.mo81222g(4);
        this.f97109a.m90107W(4);
        interfaceC15891q.mo81226k(this.f97109a.m90119f(), 0, 4);
        return this.f97109a.m90098N() == 1464156752;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        return this.f97110b.mo71444l(interfaceC15891q, c15876i0);
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
