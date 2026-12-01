package p368hc;

import java.util.Collections;
import java.util.List;
import p456ld.C15681b0;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C14226l implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC14221i0.a> f78505a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20606y[] f78506b;

    /* JADX INFO: renamed from: c */
    public boolean f78507c;

    /* JADX INFO: renamed from: d */
    public int f78508d;

    /* JADX INFO: renamed from: e */
    public int f78509e;

    /* JADX INFO: renamed from: f */
    public long f78510f = -9223372036854775807L;

    public C14226l(List<InterfaceC14221i0.a> list) {
        this.f78505a = list;
        this.f78506b = new InterfaceC20606y[list.size()];
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78507c = false;
        this.f78510f = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m74800b(C15681b0 c15681b0, int i10) {
        if (c15681b0.m80436a() == 0) {
            return false;
        }
        if (c15681b0.m80422D() != i10) {
            this.f78507c = false;
        }
        this.f78508d--;
        return this.f78507c;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        if (this.f78507c) {
            if (this.f78508d != 2 || m74800b(c15681b0, 32)) {
                if (this.f78508d != 1 || m74800b(c15681b0, 0)) {
                    int iM80440e = c15681b0.m80440e();
                    int iM80436a = c15681b0.m80436a();
                    for (InterfaceC20606y interfaceC20606y : this.f78506b) {
                        c15681b0.m80434P(iM80440e);
                        interfaceC20606y.m97150a(c15681b0, iM80436a);
                    }
                    this.f78509e += iM80436a;
                }
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f78507c = true;
        if (j10 != -9223372036854775807L) {
            this.f78510f = j10;
        }
        this.f78509e = 0;
        this.f78508d = 2;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
        if (this.f78507c) {
            if (this.f78510f != -9223372036854775807L) {
                for (InterfaceC20606y interfaceC20606y : this.f78506b) {
                    interfaceC20606y.mo88146b(this.f78510f, 1, this.f78509e, 0, null);
                }
            }
            this.f78507c = false;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        for (int i10 = 0; i10 < this.f78506b.length; i10++) {
            InterfaceC14221i0.a aVar = this.f78505a.get(i10);
            dVar.m74783a();
            InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 3);
            interfaceC20606yMo9215l.mo88149e(new C18822o1.b().m91462S(dVar.m74784b()).m91474e0("application/dvbsubs").m91463T(Collections.singletonList(aVar.f78480c)).m91465V(aVar.f78478a).m91448E());
            this.f78506b[i10] = interfaceC20606yMo9215l;
        }
    }
}
