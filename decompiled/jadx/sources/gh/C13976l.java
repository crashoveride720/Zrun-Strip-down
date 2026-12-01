package gh;

import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.C17673h;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C13976l extends AbstractC13990z {
    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC13989y.m73861r(str);
            } catch (C17673h e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 8) {
                C16412h0.m82600a("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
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
        boolean[] zArr = new boolean[67];
        int iM73840b = AbstractC13983s.m73840b(zArr, 0, AbstractC13989y.f77449d, true);
        for (int i10 = 0; i10 <= 3; i10++) {
            iM73840b += AbstractC13983s.m73840b(zArr, iM73840b, AbstractC13989y.f77452g[Character.digit(str.charAt(i10), 10)], false);
        }
        int iM73840b2 = iM73840b + AbstractC13983s.m73840b(zArr, iM73840b, AbstractC13989y.f77450e, false);
        for (int i11 = 4; i11 <= 7; i11++) {
            iM73840b2 += AbstractC13983s.m73840b(zArr, iM73840b2, AbstractC13989y.f77452g[Character.digit(str.charAt(i11), 10)], true);
        }
        AbstractC13983s.m73840b(zArr, iM73840b2, AbstractC13989y.f77449d, true);
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.EAN_8);
    }
}
