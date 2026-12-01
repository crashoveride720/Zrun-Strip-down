package p627sp;

/* JADX INFO: renamed from: sp.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C18529c {
    /* JADX INFO: renamed from: b */
    public static final int m89849b(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c10);
    }
}
