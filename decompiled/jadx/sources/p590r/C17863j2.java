package p590r;

import android.util.Size;
import p022b0.C1351c2;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1420t0;
import p564q.C17527a;
import p668v.C19159o;

/* JADX INFO: renamed from: r.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17863j2 implements C1398n2.e {

    /* JADX INFO: renamed from: a */
    public static final C17863j2 f91839a = new C17863j2();

    @Override // p022b0.C1398n2.e
    /* JADX INFO: renamed from: a */
    public void mo7474a(Size size, InterfaceC1357d3<?> interfaceC1357d3, C1398n2.b bVar) {
        C1398n2 c1398n2M7252H = interfaceC1357d3.m7252H(null);
        InterfaceC1420t0 interfaceC1420t0M7645Z = C1445z1.m7645Z();
        int iM7446p = C1398n2.m7432b().m7446p();
        if (c1398n2M7252H != null) {
            iM7446p = c1398n2M7252H.m7446p();
            bVar.m7449b(c1398n2M7252H.m7434c());
            bVar.m7451d(c1398n2M7252H.m7442l());
            bVar.m7450c(c1398n2M7252H.m7440j());
            interfaceC1420t0M7645Z = c1398n2M7252H.m7436f();
        }
        bVar.m7466t(interfaceC1420t0M7645Z);
        if (interfaceC1357d3 instanceof C1351c2) {
            C19159o.m92649b(size, bVar);
        }
        C17527a c17527a = new C17527a(interfaceC1357d3);
        bVar.m7470x(c17527a.m85548a0(iM7446p));
        bVar.m7453f(c17527a.m85549b0(C17887n2.m87408b()));
        bVar.m7458k(c17527a.m85552e0(C17881m2.m87313b()));
        bVar.m7452e(C17923t2.m87473f(c17527a.m85551d0(C17933v0.m87544c())));
        bVar.m7471y(interfaceC1357d3.m7259w());
        bVar.m7469w(interfaceC1357d3.m7250C());
        C1425u1 c1425u1M7593b0 = C1425u1.m7593b0();
        c1425u1M7593b0.mo7586v(C17527a.f89338P, c17527a.m85550c0(null));
        c1425u1M7593b0.mo7586v(C17527a.f89333K, Long.valueOf(c17527a.m85553f0(-1L)));
        bVar.m7454g(c1425u1M7593b0);
        bVar.m7454g(c17527a.m85547Z());
    }
}
