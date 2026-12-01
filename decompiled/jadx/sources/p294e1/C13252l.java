package p294e1;

import p023b1.C1450d;

/* JADX INFO: renamed from: e1.l */
/* JADX INFO: loaded from: classes.dex */
public class C13252l extends C13253m {
    @Override // p294e1.C13253m
    /* JADX INFO: renamed from: H1 */
    public void mo71248H1(int i10, int i11, int i12, int i13) {
        int iM71299E1 = m71299E1() + m71300F1();
        int iM71301G1 = m71301G1() + m71298D1();
        if (this.f74638W0 > 0) {
            iM71299E1 += this.f74637V0[0].m71116Y();
            iM71301G1 += this.f74637V0[0].m71184z();
        }
        int iMax = Math.max(m71088K(), iM71299E1);
        int iMax2 = Math.max(m71086J(), iM71301G1);
        if (i10 != 1073741824) {
            if (i10 == Integer.MIN_VALUE) {
                i11 = Math.min(iMax, i11);
            } else {
                i11 = i10 == 0 ? iMax : 0;
            }
        }
        if (i12 != 1073741824) {
            if (i12 == Integer.MIN_VALUE) {
                i13 = Math.min(iMax2, i13);
            } else {
                i13 = i12 == 0 ? iMax2 : 0;
            }
        }
        m71306M1(i11, i13);
        m71160p1(i11);
        m71101Q0(i13);
        m71305L1(this.f74638W0 > 0);
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: g */
    public void mo71034g(C1450d c1450d, boolean z10) {
        super.mo71034g(c1450d, z10);
        if (this.f74638W0 > 0) {
            C13245e c13245e = this.f74637V0[0];
            c13245e.m71179w0();
            C13244d.a aVar = C13244d.a.LEFT;
            c13245e.m71142j(aVar, this, aVar);
            C13244d.a aVar2 = C13244d.a.RIGHT;
            c13245e.m71142j(aVar2, this, aVar2);
            C13244d.a aVar3 = C13244d.a.TOP;
            c13245e.m71142j(aVar3, this, aVar3);
            C13244d.a aVar4 = C13244d.a.BOTTOM;
            c13245e.m71142j(aVar4, this, aVar4);
        }
    }
}
