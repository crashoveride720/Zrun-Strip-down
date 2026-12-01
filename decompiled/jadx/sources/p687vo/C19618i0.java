package p687vo;

import java.util.NoSuchElementException;
import p490n6.C16412h0;
import p614rp.C18254u0;
import to.C18912h;

/* JADX INFO: renamed from: vo.i0 */
/* JADX INFO: loaded from: classes5.dex */
public class C19618i0 extends C19616h0 {
    /* JADX INFO: renamed from: p1 */
    public static String m93937p1(String str, int i10) {
        str.getClass();
        if (i10 >= 0) {
            return str.substring(C18912h.m91896h(i10, str.length()));
        }
        C18254u0.m88793a("Requested character count ", i10, " is less than zero.");
        return null;
    }

    /* JADX INFO: renamed from: q1 */
    public static char m93938q1(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: r1 */
    public static Character m93939r1(CharSequence charSequence, int i10) {
        charSequence.getClass();
        if (i10 < 0 || i10 >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i10));
    }

    /* JADX INFO: renamed from: s1 */
    public static char m93940s1(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(C19614g0.m93907g0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: t1 */
    public static char m93941t1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        C16412h0.m82600a("Char sequence has more than one element.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: u1 */
    public static String m93942u1(String str, int i10) {
        str.getClass();
        if (i10 >= 0) {
            return str.substring(0, C18912h.m91896h(i10, str.length()));
        }
        C18254u0.m88793a("Requested character count ", i10, " is less than zero.");
        return null;
    }
}
