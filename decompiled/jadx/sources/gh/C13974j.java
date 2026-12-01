package gh;

import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.C17673h;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C13974j extends AbstractC13990z {
    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + AbstractC13989y.m73861r(str);
            } catch (C17673h e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 13) {
                C16412h0.m82600a("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                return null;
            }
            try {
                if (!AbstractC13989y.m73856i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C17673h unused) {
                C16412h0.m82600a("Illegal contents");
                return null;
            }
        }
        AbstractC13983s.m73841c(str);
        int i10 = C13973i.f77421j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iM73840b = AbstractC13983s.m73840b(zArr, 0, AbstractC13989y.f77449d, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit += 10;
            }
            iM73840b += AbstractC13983s.m73840b(zArr, iM73840b, AbstractC13989y.f77453h[iDigit], false);
        }
        int iM73840b2 = iM73840b + AbstractC13983s.m73840b(zArr, iM73840b, AbstractC13989y.f77450e, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            iM73840b2 += AbstractC13983s.m73840b(zArr, iM73840b2, AbstractC13989y.f77452g[Character.digit(str.charAt(i12), 10)], true);
        }
        AbstractC13983s.m73840b(zArr, iM73840b2, AbstractC13989y.f77449d, true);
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.EAN_13);
    }
}
