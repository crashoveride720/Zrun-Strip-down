package p282dc;

import java.io.IOException;
import java.util.ArrayDeque;
import p456ld.C15678a;
import p640tb.C18798j2;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: dc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13053a implements InterfaceC13055c {

    /* JADX INFO: renamed from: a */
    public final byte[] f73546a = new byte[8];

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<b> f73547b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final C13059g f73548c = new C13059g();

    /* JADX INFO: renamed from: d */
    public InterfaceC13054b f73549d;

    /* JADX INFO: renamed from: e */
    public int f73550e;

    /* JADX INFO: renamed from: f */
    public int f73551f;

    /* JADX INFO: renamed from: g */
    public long f73552g;

    /* JADX INFO: renamed from: dc.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f73553a;

        /* JADX INFO: renamed from: b */
        public final long f73554b;

        public b(int i10, long j10) {
            this.f73553a = i10;
            this.f73554b = j10;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m70260f(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        interfaceC20590i.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // p282dc.InterfaceC13055c
    /* JADX INFO: renamed from: a */
    public boolean mo70261a(InterfaceC20590i interfaceC20590i) throws IOException {
        C15678a.m80396h(this.f73549d);
        while (true) {
            b bVarPeek = this.f73547b.peek();
            if (bVarPeek != null && interfaceC20590i.getPosition() >= bVarPeek.f73554b) {
                this.f73549d.mo70268a(this.f73547b.pop().f73553a);
                return true;
            }
            if (this.f73550e == 0) {
                long jM70327d = this.f73548c.m70327d(interfaceC20590i, true, false, 4);
                if (jM70327d == -2) {
                    jM70327d = m70263c(interfaceC20590i);
                }
                if (jM70327d == -1) {
                    return false;
                }
                this.f73551f = (int) jM70327d;
                this.f73550e = 1;
            }
            if (this.f73550e == 1) {
                this.f73552g = this.f73548c.m70327d(interfaceC20590i, false, true, 8);
                this.f73550e = 2;
            }
            int iMo70271d = this.f73549d.mo70271d(this.f73551f);
            if (iMo70271d != 0) {
                if (iMo70271d == 1) {
                    long position = interfaceC20590i.getPosition();
                    this.f73547b.push(new b(this.f73551f, this.f73552g + position));
                    this.f73549d.mo70274g(this.f73551f, position, this.f73552g);
                    this.f73550e = 0;
                    return true;
                }
                if (iMo70271d == 2) {
                    long j10 = this.f73552g;
                    if (j10 <= 8) {
                        this.f73549d.mo70270c(this.f73551f, m70265e(interfaceC20590i, (int) j10));
                        this.f73550e = 0;
                        return true;
                    }
                    StringBuilder sb2 = new StringBuilder(42);
                    sb2.append("Invalid integer size: ");
                    sb2.append(j10);
                    throw C18798j2.m91184a(sb2.toString(), null);
                }
                if (iMo70271d == 3) {
                    long j11 = this.f73552g;
                    if (j11 <= 2147483647L) {
                        this.f73549d.mo70273f(this.f73551f, m70260f(interfaceC20590i, (int) j11));
                        this.f73550e = 0;
                        return true;
                    }
                    StringBuilder sb3 = new StringBuilder(41);
                    sb3.append("String element size: ");
                    sb3.append(j11);
                    throw C18798j2.m91184a(sb3.toString(), null);
                }
                if (iMo70271d == 4) {
                    this.f73549d.mo70275h(this.f73551f, (int) this.f73552g, interfaceC20590i);
                    this.f73550e = 0;
                    return true;
                }
                if (iMo70271d != 5) {
                    StringBuilder sb4 = new StringBuilder(32);
                    sb4.append("Invalid element type ");
                    sb4.append(iMo70271d);
                    throw C18798j2.m91184a(sb4.toString(), null);
                }
                long j12 = this.f73552g;
                if (j12 == 4 || j12 == 8) {
                    this.f73549d.mo70269b(this.f73551f, m70264d(interfaceC20590i, (int) j12));
                    this.f73550e = 0;
                    return true;
                }
                StringBuilder sb5 = new StringBuilder(40);
                sb5.append("Invalid float size: ");
                sb5.append(j12);
                throw C18798j2.m91184a(sb5.toString(), null);
            }
            interfaceC20590i.mo97094i((int) this.f73552g);
            this.f73550e = 0;
        }
    }

    @Override // p282dc.InterfaceC13055c
    /* JADX INFO: renamed from: b */
    public void mo70262b(InterfaceC13054b interfaceC13054b) {
        this.f73549d = interfaceC13054b;
    }

    /* JADX INFO: renamed from: c */
    public final long m70263c(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.mo97090d();
        while (true) {
            interfaceC20590i.mo97096k(this.f73546a, 0, 4);
            int iM70325c = C13059g.m70325c(this.f73546a[0]);
            if (iM70325c != -1 && iM70325c <= 4) {
                int iM70324a = (int) C13059g.m70324a(this.f73546a, iM70325c, false);
                if (this.f73549d.mo70272e(iM70324a)) {
                    interfaceC20590i.mo97094i(iM70325c);
                    return iM70324a;
                }
            }
            interfaceC20590i.mo97094i(1);
        }
    }

    /* JADX INFO: renamed from: d */
    public final double m70264d(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        long jM70265e = m70265e(interfaceC20590i, i10);
        return i10 == 4 ? Float.intBitsToFloat((int) jM70265e) : Double.longBitsToDouble(jM70265e);
    }

    /* JADX INFO: renamed from: e */
    public final long m70265e(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        interfaceC20590i.readFully(this.f73546a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f73546a[i11] & 255));
        }
        return j10;
    }

    @Override // p282dc.InterfaceC13055c
    public void reset() {
        this.f73550e = 0;
        this.f73547b.clear();
        this.f73548c.m70328e();
    }
}
