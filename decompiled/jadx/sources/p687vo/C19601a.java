package p687vo;

import to.C18910f;

/* JADX INFO: renamed from: vo.a */
/* JADX INFO: loaded from: classes5.dex */
public class C19601a {
    /* JADX INFO: renamed from: a */
    public static int m93794a(int i10) {
        if (2 <= i10 && i10 < 37) {
            return i10;
        }
        throw new IllegalArgumentException("radix " + i10 + " was not in valid range " + new C18910f(2, 36));
    }

    /* JADX INFO: renamed from: b */
    public static final int m93795b(char c10, int i10) {
        return Character.digit((int) c10, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m93796c(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }
}
