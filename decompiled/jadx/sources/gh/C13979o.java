package gh;

import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C13979o extends AbstractC13983s {

    /* JADX INFO: renamed from: b */
    public static final int[] f77431b = {1, 1, 1, 1};

    /* JADX INFO: renamed from: c */
    public static final int[] f77432c = {3, 1, 1};

    /* JADX INFO: renamed from: d */
    public static final int[][] f77433d = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            C16412h0.m82600a("The length of the input should be even");
            return null;
        }
        if (length > 80) {
            C16412h0.m82600a("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
            return null;
        }
        AbstractC13983s.m73841c(str);
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iM73840b = AbstractC13983s.m73840b(zArr, 0, f77431b, true);
        for (int i10 = 0; i10 < length; i10 += 2) {
            int iDigit = Character.digit(str.charAt(i10), 10);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 10);
            int[] iArr = new int[10];
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = i11 * 2;
                int[][] iArr2 = f77433d;
                iArr[i12] = iArr2[iDigit][i11];
                iArr[i12 + 1] = iArr2[iDigit2][i11];
            }
            iM73840b += AbstractC13983s.m73840b(zArr, iM73840b, iArr, true);
        }
        AbstractC13983s.m73840b(zArr, iM73840b, f77432c, true);
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.ITF);
    }
}
