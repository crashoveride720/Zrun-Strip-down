package p528op;

import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: renamed from: op.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C17016g {

    /* JADX INFO: renamed from: a */
    public static final C17016g f87616a;

    /* JADX INFO: renamed from: b */
    public static final char[] f87617b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f87618c;

    static {
        C17016g c17016g = new C17016g();
        f87616a = c17016g;
        f87617b = new char[117];
        f87618c = new byte[WebSocketProtocol.PAYLOAD_SHORT];
        c17016g.m84563f();
        c17016g.m84562e();
    }

    /* JADX INFO: renamed from: a */
    public final void m84558a(char c10, char c11) {
        m84559b(c10, c11);
    }

    /* JADX INFO: renamed from: b */
    public final void m84559b(int i10, char c10) {
        if (c10 != 'u') {
            f87617b[c10] = (char) i10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m84560c(char c10, byte b10) {
        m84561d(c10, b10);
    }

    /* JADX INFO: renamed from: d */
    public final void m84561d(int i10, byte b10) {
        f87618c[i10] = b10;
    }

    /* JADX INFO: renamed from: e */
    public final void m84562e() {
        for (int i10 = 0; i10 < 33; i10++) {
            m84561d(i10, (byte) 127);
        }
        m84561d(9, (byte) 3);
        m84561d(10, (byte) 3);
        m84561d(13, (byte) 3);
        m84561d(32, (byte) 3);
        m84560c(',', (byte) 4);
        m84560c(':', (byte) 5);
        m84560c('{', (byte) 6);
        m84560c('}', (byte) 7);
        m84560c('[', (byte) 8);
        m84560c(']', (byte) 9);
        m84560c('\"', (byte) 1);
        m84560c('\\', (byte) 2);
    }

    /* JADX INFO: renamed from: f */
    public final void m84563f() {
        for (int i10 = 0; i10 < 32; i10++) {
            m84559b(i10, 'u');
        }
        m84559b(8, 'b');
        m84559b(9, 't');
        m84559b(10, 'n');
        m84559b(12, 'f');
        m84559b(13, 'r');
        m84558a('/', '/');
        m84558a('\"', '\"');
        m84558a('\\', '\\');
    }
}
