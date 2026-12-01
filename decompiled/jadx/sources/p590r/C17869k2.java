package p590r;

import android.content.Context;
import p022b0.C1398n2;
import p022b0.C1412r0;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1420t0;

/* JADX INFO: renamed from: r.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17869k2 implements InterfaceC1362e3 {

    /* JADX INFO: renamed from: b */
    public final C17850h3 f91856b;

    public C17869k2(Context context) {
        this.f91856b = C17850h3.m87211c(context);
    }

    @Override // p022b0.InterfaceC1362e3
    /* JADX INFO: renamed from: a */
    public InterfaceC1420t0 mo7273a(InterfaceC1362e3.b bVar, int i10) {
        C1425u1 c1425u1M7593b0 = C1425u1.m7593b0();
        C1398n2.b bVar2 = new C1398n2.b();
        bVar2.m7470x(C17931u4.m87489b(bVar, i10));
        c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6279t, bVar2.m7462o());
        c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6281v, C17863j2.f91839a);
        C1412r0.a aVar = new C1412r0.a();
        aVar.m7548u(C17931u4.m87488a(bVar, i10));
        c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6280u, aVar.m7537h());
        c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6282w, bVar == InterfaceC1362e3.b.IMAGE_CAPTURE ? C17924t3.f92072c : C17939w0.f92131a);
        if (bVar == InterfaceC1362e3.b.PREVIEW) {
            c1425u1M7593b0.mo7586v(InterfaceC1385k1.f6391p, this.f91856b.m87216f());
        }
        c1425u1M7593b0.mo7586v(InterfaceC1385k1.f6386k, Integer.valueOf(this.f91856b.m87214d(true).getRotation()));
        if (bVar == InterfaceC1362e3.b.VIDEO_CAPTURE || bVar == InterfaceC1362e3.b.STREAM_SHARING) {
            c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6285z, Boolean.TRUE);
        }
        return C1445z1.m7646a0(c1425u1M7593b0);
    }
}
