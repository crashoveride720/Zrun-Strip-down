package p444kq;

import java.io.EOFException;
import p614rp.C18231j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: kq.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C15580n {

    /* JADX INFO: renamed from: a */
    public static final char[] f83443a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static final String m80068a(String str, boolean z10) throws EOFException {
        str.getClass();
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || C19614g0.m93893Z(" \"<>^`{}|\\?#", (char) iCodePointAt, false, 2, null) || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C18231j c18231j = new C18231j();
                c18231j.mo88624T(str, 0, iCharCount);
                m80069b(c18231j, str, iCharCount, length, z10);
                return c18231j.m88654p0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static final void m80069b(C18231j c18231j, String str, int i10, int i11, boolean z10) throws EOFException {
        C18231j c18231j2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || C19614g0.m93893Z(" \"<>^`{}|\\?#", (char) iCodePointAt, false, 2, null) || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (c18231j2 == null) {
                        c18231j2 = new C18231j();
                    }
                    c18231j2.m88615H1(iCodePointAt);
                    while (!c18231j2.mo88618M0()) {
                        byte b10 = c18231j2.readByte();
                        c18231j.writeByte(37);
                        char[] cArr = f83443a;
                        c18231j.writeByte(cArr[((b10 & 255) >> 4) & 15]);
                        c18231j.writeByte(cArr[b10 & 15]);
                    }
                } else {
                    c18231j.m88615H1(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }
}
