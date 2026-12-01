package p368hc;

import java.util.List;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18822o1;
import p754yb.C20582b;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14211d0 {

    /* JADX INFO: renamed from: a */
    public final List<C18822o1> f78384a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20606y[] f78385b;

    public C14211d0(List<C18822o1> list) {
        this.f78384a = list;
        this.f78385b = new InterfaceC20606y[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m74718a(long j10, C15681b0 c15681b0) {
        C20582b.m97068a(j10, c15681b0, this.f78385b);
    }

    /* JADX INFO: renamed from: b */
    public void m74719b(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        for (int i10 = 0; i10 < this.f78385b.length; i10++) {
            dVar.m74783a();
            InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 3);
            C18822o1 c18822o1 = this.f78384a.get(i10);
            String str = c18822o1.f95614l;
            boolean z10 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            C15678a.m80390b(z10, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            String strM74784b = c18822o1.f95603a;
            if (strM74784b == null) {
                strM74784b = dVar.m74784b();
            }
            interfaceC20606yMo9215l.mo88149e(new C18822o1.b().m91462S(strM74784b).m91474e0(str).m91476g0(c18822o1.f95606d).m91465V(c18822o1.f95605c).m91449F(c18822o1.f95600D).m91463T(c18822o1.f95616n).m91448E());
            this.f78385b[i10] = interfaceC20606yMo9215l;
        }
    }
}
