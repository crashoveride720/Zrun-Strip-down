package p368hc;

import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15710s;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C14232r implements InterfaceC14227m {

    /* JADX INFO: renamed from: b */
    public InterfaceC20606y f78636b;

    /* JADX INFO: renamed from: c */
    public boolean f78637c;

    /* JADX INFO: renamed from: e */
    public int f78639e;

    /* JADX INFO: renamed from: f */
    public int f78640f;

    /* JADX INFO: renamed from: a */
    public final C15681b0 f78635a = new C15681b0(10);

    /* JADX INFO: renamed from: d */
    public long f78638d = -9223372036854775807L;

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78637c = false;
        this.f78638d = -9223372036854775807L;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        C15678a.m80396h(this.f78636b);
        if (this.f78637c) {
            int iM80436a = c15681b0.m80436a();
            int i10 = this.f78640f;
            if (i10 < 10) {
                int iMin = Math.min(iM80436a, 10 - i10);
                System.arraycopy(c15681b0.m80439d(), c15681b0.m80440e(), this.f78635a.m80439d(), this.f78640f, iMin);
                if (this.f78640f + iMin == 10) {
                    this.f78635a.m80434P(0);
                    if (73 != this.f78635a.m80422D() || 68 != this.f78635a.m80422D() || 51 != this.f78635a.m80422D()) {
                        C15710s.m80717i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f78637c = false;
                        return;
                    } else {
                        this.f78635a.m80435Q(3);
                        this.f78639e = this.f78635a.m80421C() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM80436a, this.f78639e - this.f78640f);
            this.f78636b.m97150a(c15681b0, iMin2);
            this.f78640f += iMin2;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f78637c = true;
        if (j10 != -9223372036854775807L) {
            this.f78638d = j10;
        }
        this.f78639e = 0;
        this.f78640f = 0;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
        int i10;
        C15678a.m80396h(this.f78636b);
        if (this.f78637c && (i10 = this.f78639e) != 0 && this.f78640f == i10) {
            long j10 = this.f78638d;
            if (j10 != -9223372036854775807L) {
                this.f78636b.mo88146b(j10, 1, i10, 0, null);
            }
            this.f78637c = false;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 5);
        this.f78636b = interfaceC20606yMo9215l;
        interfaceC20606yMo9215l.mo88149e(new C18822o1.b().m91462S(dVar.m74784b()).m91474e0("application/id3").m91448E());
    }
}
