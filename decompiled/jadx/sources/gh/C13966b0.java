package gh;

import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.C17673h;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.b0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C13966b0 extends AbstractC13990z {
    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC13989y.m73861r(C13964a0.m73798s(str));
            } catch (C17673h e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 8) {
                C16412h0.m82600a("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
                return null;
            }
            try {
                if (!AbstractC13989y.m73856i(C13964a0.m73798s(str))) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C17673h unused) {
                C16412h0.m82600a("Illegal contents");
                return null;
            }
        }
        AbstractC13983s.m73841c(str);
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            C16412h0.m82600a("Number system must be 0 or 1");
            return null;
        }
        int i10 = C13964a0.f77399k[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM73840b = AbstractC13983s.m73840b(zArr, 0, AbstractC13989y.f77449d, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit2 = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM73840b += AbstractC13983s.m73840b(zArr, iM73840b, AbstractC13989y.f77453h[iDigit2], false);
        }
        AbstractC13983s.m73840b(zArr, iM73840b, AbstractC13989y.f77451f, false);
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.UPC_E);
    }
}
