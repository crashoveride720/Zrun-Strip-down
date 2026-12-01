package gh;

import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C13965b extends AbstractC13983s {

    /* JADX INFO: renamed from: b */
    public static final char[] f77401b;

    /* JADX INFO: renamed from: c */
    public static final char[] f77402c = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: d */
    public static final char[] f77403d = {'/', ':', '+', '.'};

    /* JADX INFO: renamed from: e */
    public static final char f77404e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f77401b = cArr;
        f77404e = cArr[0];
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int i10;
        if (str.length() < 2) {
            StringBuilder sb2 = new StringBuilder();
            char c10 = f77404e;
            sb2.append(c10);
            sb2.append(str);
            sb2.append(c10);
            str = sb2.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f77401b;
            boolean zM73791h = C13963a.m73791h(cArr, upperCase);
            boolean zM73791h2 = C13963a.m73791h(cArr, upperCase2);
            char[] cArr2 = f77402c;
            boolean zM73791h3 = C13963a.m73791h(cArr2, upperCase);
            boolean zM73791h4 = C13963a.m73791h(cArr2, upperCase2);
            if (zM73791h) {
                if (!zM73791h2) {
                    C16412h0.m82600a("Invalid start/end guards: ".concat(str));
                    return null;
                }
            } else if (!zM73791h3) {
                if (zM73791h2 || zM73791h4) {
                    C16412h0.m82600a("Invalid start/end guards: ".concat(str));
                    return null;
                }
                StringBuilder sb3 = new StringBuilder();
                char c11 = f77404e;
                sb3.append(c11);
                sb3.append(str);
                sb3.append(c11);
                str = sb3.toString();
            } else if (!zM73791h4) {
                C16412h0.m82600a("Invalid start/end guards: ".concat(str));
                return null;
            }
        }
        int i11 = 20;
        for (int i12 = 1; i12 < str.length() - 1; i12++) {
            if (Character.isDigit(str.charAt(i12)) || str.charAt(i12) == '-' || str.charAt(i12) == '$') {
                i11 += 9;
            } else {
                if (!C13963a.m73791h(f77403d, str.charAt(i12))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i12) + '\'');
                }
                i11 += 10;
            }
        }
        boolean[] zArr = new boolean[i11 + (str.length() - 1)];
        int i13 = 0;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i14));
            if (i14 == 0 || i14 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i15 = 0;
            while (true) {
                char[] cArr3 = C13963a.f77392d;
                if (i15 >= cArr3.length) {
                    i10 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i15]) {
                    i10 = C13963a.f77393e[i15];
                    break;
                }
                i15++;
            }
            int i16 = 0;
            int i17 = 0;
            boolean z10 = true;
            while (i16 < 7) {
                zArr[i13] = z10;
                i13++;
                if (((i10 >> (6 - i16)) & 1) == 0 || i17 == 1) {
                    z10 = !z10;
                    i16++;
                    i17 = 0;
                } else {
                    i17++;
                }
            }
            if (i14 < str.length() - 1) {
                zArr[i13] = false;
                i13++;
            }
        }
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.CODABAR);
    }
}
