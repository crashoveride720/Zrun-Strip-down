package p368hc;

import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C14236v implements InterfaceC14207b0 {

    /* JADX INFO: renamed from: a */
    public C18822o1 f78679a;

    /* JADX INFO: renamed from: b */
    public C15697j0 f78680b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20606y f78681c;

    public C14236v(String str) {
        this.f78679a = new C18822o1.b().m91474e0(str).m91448E();
    }

    /* JADX INFO: renamed from: a */
    public final void m74861a() {
        C15678a.m80396h(this.f78680b);
        C15703m0.m80634j(this.f78681c);
    }

    @Override // p368hc.InterfaceC14207b0
    /* JADX INFO: renamed from: b */
    public void mo74705b(C15697j0 c15697j0, InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        this.f78680b = c15697j0;
        dVar.m74783a();
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 5);
        this.f78681c = interfaceC20606yMo9215l;
        interfaceC20606yMo9215l.mo88149e(this.f78679a);
    }

    @Override // p368hc.InterfaceC14207b0
    /* JADX INFO: renamed from: c */
    public void mo74706c(C15681b0 c15681b0) {
        m74861a();
        long jM80556d = this.f78680b.m80556d();
        long jM80557e = this.f78680b.m80557e();
        if (jM80556d == -9223372036854775807L || jM80557e == -9223372036854775807L) {
            return;
        }
        C18822o1 c18822o1 = this.f78679a;
        if (jM80557e != c18822o1.f95618p) {
            C18822o1 c18822o1M91448E = c18822o1.m91414b().m91478i0(jM80557e).m91448E();
            this.f78679a = c18822o1M91448E;
            this.f78681c.mo88149e(c18822o1M91448E);
        }
        int iM80436a = c15681b0.m80436a();
        this.f78681c.m97150a(c15681b0, iM80436a);
        this.f78681c.mo88146b(jM80556d, 1, iM80436a, 0, null);
    }
}
