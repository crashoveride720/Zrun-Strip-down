package gh;

import p580qg.C17678m;
import p580qg.EnumC17666a;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C13975k extends AbstractC13989y {

    /* JADX INFO: renamed from: i */
    public final int[] f77423i = new int[4];

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: l */
    public int mo73802l(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m {
        int[] iArr2 = this.f77423i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM95405l = c20164a.m95405l();
        int i10 = iArr[1];
        for (int i11 = 0; i11 < 4 && i10 < iM95405l; i11++) {
            sb2.append((char) (AbstractC13989y.m73857j(c20164a, iArr2, i10, AbstractC13989y.f77452g) + 48));
            for (int i12 : iArr2) {
                i10 += i12;
            }
        }
        int i13 = AbstractC13989y.m73858n(c20164a, i10, true, AbstractC13989y.f77450e)[1];
        for (int i14 = 0; i14 < 4 && i13 < iM95405l; i14++) {
            sb2.append((char) (AbstractC13989y.m73857j(c20164a, iArr2, i13, AbstractC13989y.f77452g) + 48));
            for (int i15 : iArr2) {
                i13 += i15;
            }
        }
        return i13;
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: q */
    public EnumC17666a mo73803q() {
        return EnumC17666a.EAN_8;
    }
}
