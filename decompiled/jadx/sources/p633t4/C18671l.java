package p633t4;

import androidx.media3.common.C1072a;
import java.util.Collections;
import java.util.List;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.l */
/* JADX INFO: loaded from: classes.dex */
public final class C18671l implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC18672l0.a> f94747a;

    /* JADX INFO: renamed from: b */
    public final String f94748b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15888o0[] f94749c;

    /* JADX INFO: renamed from: d */
    public boolean f94750d;

    /* JADX INFO: renamed from: e */
    public int f94751e;

    /* JADX INFO: renamed from: f */
    public int f94752f;

    /* JADX INFO: renamed from: g */
    public long f94753g = -9223372036854775807L;

    public C18671l(List<InterfaceC18672l0.a> list, String str) {
        this.f94747a = list;
        this.f94748b = str;
        this.f94749c = new InterfaceC15888o0[list.size()];
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94750d = false;
        this.f94753g = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m90610b(C18615i0 c18615i0, int i10) {
        if (c18615i0.m90111a() == 0) {
            return false;
        }
        if (c18615i0.m90096L() != i10) {
            this.f94750d = false;
        }
        this.f94751e--;
        return this.f94750d;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        if (this.f94750d) {
            if (this.f94751e != 2 || m90610b(c18615i0, 32)) {
                if (this.f94751e != 1 || m90610b(c18615i0, 0)) {
                    int iM90120g = c18615i0.m90120g();
                    int iM90111a = c18615i0.m90111a();
                    for (InterfaceC15888o0 interfaceC15888o0 : this.f94749c) {
                        c18615i0.m90112a0(iM90120g);
                        interfaceC15888o0.m81268f(c18615i0, iM90111a);
                    }
                    this.f94752f += iM90111a;
                }
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f94750d = true;
        this.f94753g = j10;
        this.f94752f = 0;
        this.f94751e = 2;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
        if (this.f94750d) {
            C18598a.m90018g(this.f94753g != -9223372036854775807L);
            for (InterfaceC15888o0 interfaceC15888o0 : this.f94749c) {
                interfaceC15888o0.mo72593b(this.f94753g, 1, this.f94752f, 0, null);
            }
            this.f94750d = false;
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        for (int i10 = 0; i10 < this.f94749c.length; i10++) {
            InterfaceC18672l0.a aVar = this.f94747a.get(i10);
            dVar.m90612a();
            InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 3);
            interfaceC15888o0Mo72503l.mo72592a(new C1072a.b().m5474j0(dVar.m90613b()).m5461W(this.f94748b).m5489y0("application/dvbsubs").m5475k0(Collections.singletonList(aVar.f94756c)).m5478n0(aVar.f94754a).m5454P());
            this.f94749c[i10] = interfaceC15888o0Mo72503l;
        }
    }
}
