package p528op;

/* JADX INFO: renamed from: op.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C17006b {
    /* JADX INFO: renamed from: a */
    public static final byte m84510a(char c10) {
        if (c10 < '~') {
            return C17016g.f87618c[c10];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: b */
    public static final char m84511b(int i10) {
        if (i10 < 117) {
            return C17016g.f87617b[i10];
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: c */
    public static final String m84512c(byte b10) {
        if (b10 == 1) {
            return "quotation mark '\"'";
        }
        if (b10 == 2) {
            return "string escape sequence '\\'";
        }
        if (b10 == 4) {
            return "comma ','";
        }
        if (b10 == 5) {
            return "colon ':'";
        }
        if (b10 == 6) {
            return "start of the object '{'";
        }
        if (b10 == 7) {
            return "end of the object '}'";
        }
        if (b10 == 8) {
            return "start of the array '['";
        }
        if (b10 == 9) {
            return "end of the array ']'";
        }
        if (b10 == 10) {
            return "end of the input";
        }
        return b10 == 127 ? "invalid token" : "valid token";
    }
}
