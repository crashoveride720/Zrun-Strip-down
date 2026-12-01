package gh;

import p580qg.C17678m;
import p580qg.EnumC17666a;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C13973i extends AbstractC13989y {

    /* JADX INFO: renamed from: j */
    public static final int[] f77421j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* JADX INFO: renamed from: i */
    public final int[] f77422i = new int[4];

    /* JADX INFO: renamed from: s */
    public static void m73825s(StringBuilder sb2, int i10) throws C17678m {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f77421j[i11]) {
                sb2.insert(0, (char) (i11 + 48));
                return;
            }
        }
        throw C17678m.m86252a();
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: l */
    public int mo73802l(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m {
        int[] iArr2 = this.f77422i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM95405l = c20164a.m95405l();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 6 && i10 < iM95405l; i12++) {
            int iM73857j = AbstractC13989y.m73857j(c20164a, iArr2, i10, AbstractC13989y.f77453h);
            sb2.append((char) ((iM73857j % 10) + 48));
            for (int i13 : iArr2) {
                i10 += i13;
            }
            if (iM73857j >= 10) {
                i11 |= 1 << (5 - i12);
            }
        }
        m73825s(sb2, i11);
        int i14 = AbstractC13989y.m73858n(c20164a, i10, true, AbstractC13989y.f77450e)[1];
        for (int i15 = 0; i15 < 6 && i14 < iM95405l; i15++) {
            sb2.append((char) (AbstractC13989y.m73857j(c20164a, iArr2, i14, AbstractC13989y.f77452g) + 48));
            for (int i16 : iArr2) {
                i14 += i16;
            }
        }
        return i14;
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: q */
    public EnumC17666a mo73803q() {
        return EnumC17666a.EAN_13;
    }
}
