package p417jh;

import p732xg.C20164a;

/* JADX INFO: renamed from: jh.h */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14907h extends AbstractC14909j {
    public AbstractC14907h(C20164a c20164a) {
        super(c20164a);
    }

    /* JADX INFO: renamed from: e */
    public static void m77328e(StringBuilder sb2, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 13; i12++) {
            int iCharAt = sb2.charAt(i12 + i10) - '0';
            if ((i12 & 1) == 0) {
                iCharAt *= 3;
            }
            i11 += iCharAt;
        }
        int i13 = 10 - (i11 % 10);
        sb2.append(i13 != 10 ? i13 : 0);
    }

    /* JADX INFO: renamed from: f */
    public final void m77329f(StringBuilder sb2, int i10) {
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append('9');
        m77330g(sb2, i10, length);
    }

    /* JADX INFO: renamed from: g */
    public final void m77330g(StringBuilder sb2, int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            int iM77364f = m77333b().m77364f((i12 * 10) + i10, 10);
            if (iM77364f / 100 == 0) {
                sb2.append('0');
            }
            if (iM77364f / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(iM77364f);
        }
        m77328e(sb2, i11);
    }
}
