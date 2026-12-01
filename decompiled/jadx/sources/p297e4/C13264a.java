package p297e4;

import java.io.IOException;
import java.util.ArrayDeque;
import p472m3.InterfaceC15891q;
import p567q2.C17555d0;
import p631t2.C18598a;

/* JADX INFO: renamed from: e4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13264a implements InterfaceC13266c {

    /* JADX INFO: renamed from: a */
    public final byte[] f74723a = new byte[8];

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<b> f74724b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final C13270g f74725c = new C13270g();

    /* JADX INFO: renamed from: d */
    public InterfaceC13265b f74726d;

    /* JADX INFO: renamed from: e */
    public int f74727e;

    /* JADX INFO: renamed from: f */
    public int f74728f;

    /* JADX INFO: renamed from: g */
    public long f74729g;

    /* JADX INFO: renamed from: e4.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f74730a;

        /* JADX INFO: renamed from: b */
        public final long f74731b;

        public b(int i10, long j10) {
            this.f74730a = i10;
            this.f74731b = j10;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m71402f(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        interfaceC15891q.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // p297e4.InterfaceC13266c
    /* JADX INFO: renamed from: a */
    public boolean mo71403a(InterfaceC15891q interfaceC15891q) throws IOException {
        C18598a.m90020i(this.f74726d);
        while (true) {
            b bVarPeek = this.f74724b.peek();
            if (bVarPeek != null && interfaceC15891q.getPosition() >= bVarPeek.f74731b) {
                this.f74726d.mo71410a(this.f74724b.pop().f74730a);
                return true;
            }
            if (this.f74727e == 0) {
                long jM71476d = this.f74725c.m71476d(interfaceC15891q, true, false, 4);
                if (jM71476d == -2) {
                    jM71476d = m71405c(interfaceC15891q);
                }
                if (jM71476d == -1) {
                    return false;
                }
                this.f74728f = (int) jM71476d;
                this.f74727e = 1;
            }
            if (this.f74727e == 1) {
                this.f74729g = this.f74725c.m71476d(interfaceC15891q, false, true, 8);
                this.f74727e = 2;
            }
            int iMo71413d = this.f74726d.mo71413d(this.f74728f);
            if (iMo71413d != 0) {
                if (iMo71413d == 1) {
                    long position = interfaceC15891q.getPosition();
                    this.f74724b.push(new b(this.f74728f, this.f74729g + position));
                    this.f74726d.mo71416g(this.f74728f, position, this.f74729g);
                    this.f74727e = 0;
                    return true;
                }
                if (iMo71413d == 2) {
                    long j10 = this.f74729g;
                    if (j10 <= 8) {
                        this.f74726d.mo71412c(this.f74728f, m71407e(interfaceC15891q, (int) j10));
                        this.f74727e = 0;
                        return true;
                    }
                    throw C17555d0.m85644a("Invalid integer size: " + this.f74729g, null);
                }
                if (iMo71413d == 3) {
                    long j11 = this.f74729g;
                    if (j11 <= 2147483647L) {
                        this.f74726d.mo71415f(this.f74728f, m71402f(interfaceC15891q, (int) j11));
                        this.f74727e = 0;
                        return true;
                    }
                    throw C17555d0.m85644a("String element size: " + this.f74729g, null);
                }
                if (iMo71413d == 4) {
                    this.f74726d.mo71417h(this.f74728f, (int) this.f74729g, interfaceC15891q);
                    this.f74727e = 0;
                    return true;
                }
                if (iMo71413d != 5) {
                    throw C17555d0.m85644a("Invalid element type " + iMo71413d, null);
                }
                long j12 = this.f74729g;
                if (j12 == 4 || j12 == 8) {
                    this.f74726d.mo71411b(this.f74728f, m71406d(interfaceC15891q, (int) j12));
                    this.f74727e = 0;
                    return true;
                }
                throw C17555d0.m85644a("Invalid float size: " + this.f74729g, null);
            }
            interfaceC15891q.mo81224i((int) this.f74729g);
            this.f74727e = 0;
        }
    }

    @Override // p297e4.InterfaceC13266c
    /* JADX INFO: renamed from: b */
    public void mo71404b(InterfaceC13265b interfaceC13265b) {
        this.f74726d = interfaceC13265b;
    }

    /* JADX INFO: renamed from: c */
    public final long m71405c(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81219d();
        while (true) {
            interfaceC15891q.mo81226k(this.f74723a, 0, 4);
            int iM71474c = C13270g.m71474c(this.f74723a[0]);
            if (iM71474c != -1 && iM71474c <= 4) {
                int iM71473a = (int) C13270g.m71473a(this.f74723a, iM71474c, false);
                if (this.f74726d.mo71414e(iM71473a)) {
                    interfaceC15891q.mo81224i(iM71474c);
                    return iM71473a;
                }
            }
            interfaceC15891q.mo81224i(1);
        }
    }

    /* JADX INFO: renamed from: d */
    public final double m71406d(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        long jM71407e = m71407e(interfaceC15891q, i10);
        return i10 == 4 ? Float.intBitsToFloat((int) jM71407e) : Double.longBitsToDouble(jM71407e);
    }

    /* JADX INFO: renamed from: e */
    public final long m71407e(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        interfaceC15891q.readFully(this.f74723a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f74723a[i11] & 255));
        }
        return j10;
    }

    @Override // p297e4.InterfaceC13266c
    public void reset() {
        this.f74727e = 0;
        this.f74724b.clear();
        this.f74725c.m71477e();
    }
}
