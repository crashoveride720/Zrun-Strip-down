package gh;

import com.jieli.jl_rcsp.constant.Command;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import p490n6.C16412h0;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C13968d extends AbstractC13983s {

    /* JADX INFO: renamed from: gh.d$a */
    public enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* JADX INFO: renamed from: h */
    public static int m73808h(CharSequence charSequence, int i10, int i11) {
        a aVarM73809i;
        a aVarM73809i2;
        char cCharAt;
        a aVarM73809i3 = m73809i(charSequence, i10);
        a aVar = a.ONE_DIGIT;
        if (aVarM73809i3 == aVar) {
            return i11 == 101 ? 101 : 100;
        }
        a aVar2 = a.UNCODABLE;
        if (aVarM73809i3 == aVar2) {
            return (i10 >= charSequence.length() || ((cCharAt = charSequence.charAt(i10)) >= ' ' && (i11 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
        }
        if (i11 == 101 && aVarM73809i3 == a.FNC_1) {
            return 101;
        }
        if (i11 == 99) {
            return 99;
        }
        if (i11 != 100) {
            if (aVarM73809i3 == a.FNC_1) {
                aVarM73809i3 = m73809i(charSequence, i10 + 1);
            }
            return aVarM73809i3 == a.TWO_DIGITS ? 99 : 100;
        }
        a aVar3 = a.FNC_1;
        if (aVarM73809i3 == aVar3 || (aVarM73809i = m73809i(charSequence, i10 + 2)) == aVar2 || aVarM73809i == aVar) {
            return 100;
        }
        if (aVarM73809i == aVar3) {
            return m73809i(charSequence, i10 + 3) == a.TWO_DIGITS ? 99 : 100;
        }
        int i12 = i10 + 4;
        while (true) {
            aVarM73809i2 = m73809i(charSequence, i12);
            if (aVarM73809i2 != a.TWO_DIGITS) {
                break;
            }
            i12 += 2;
        }
        return aVarM73809i2 == a.ONE_DIGIT ? 100 : 99;
    }

    /* JADX INFO: renamed from: i */
    public static a m73809i(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        if (i10 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i11 = i10 + 1;
        if (i11 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i11);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            C16412h0.m82600a("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
            return null;
        }
        int iM73840b = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                case Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE /* 242 */:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        C16412h0.m82600a("Bad character in input: ".concat(String.valueOf(cCharAt)));
                        return null;
                    }
                    break;
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            int i15 = 103;
            if (i11 >= length) {
                int[][] iArr = C13967c.f77405a;
                arrayList.add(iArr[i12 % 103]);
                arrayList.add(iArr[106]);
                int i16 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i17 : iArr2) {
                        i16 += i17;
                    }
                }
                boolean[] zArr = new boolean[i16];
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    iM73840b += AbstractC13983s.m73840b(zArr, iM73840b, (int[]) it.next(), true);
                }
                return zArr;
            }
            int iM73808h = m73808h(str, i11, i13);
            int iCharAt = 100;
            if (iM73808h == i13) {
                switch (str.charAt(i11)) {
                    case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                        iCharAt = 102;
                        break;
                    case Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE /* 242 */:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i13 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i13 == 100) {
                            iCharAt = str.charAt(i11) - ' ';
                        } else if (i13 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i11, i11 + 2));
                            i11++;
                        } else {
                            char cCharAt2 = str.charAt(i11);
                            iCharAt = cCharAt2 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt2 + '@';
                            }
                        }
                        break;
                }
                i11++;
            } else {
                if (i13 != 0) {
                    i15 = iM73808h;
                } else if (iM73808h == 100) {
                    i15 = 104;
                } else if (iM73808h != 101) {
                    i15 = 105;
                }
                iCharAt = i15;
                i13 = iM73808h;
            }
            arrayList.add(C13967c.f77405a[iCharAt]);
            i12 += iCharAt * i14;
            if (i11 != 0) {
                i14++;
            }
        }
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.CODE_128);
    }
}
