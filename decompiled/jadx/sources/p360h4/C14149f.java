package p360h4;

import java.io.IOException;
import p472m3.C15895s;
import p472m3.InterfaceC15891q;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: h4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14149f {

    /* JADX INFO: renamed from: a */
    public int f78151a;

    /* JADX INFO: renamed from: b */
    public int f78152b;

    /* JADX INFO: renamed from: c */
    public long f78153c;

    /* JADX INFO: renamed from: d */
    public long f78154d;

    /* JADX INFO: renamed from: e */
    public long f78155e;

    /* JADX INFO: renamed from: f */
    public long f78156f;

    /* JADX INFO: renamed from: g */
    public int f78157g;

    /* JADX INFO: renamed from: h */
    public int f78158h;

    /* JADX INFO: renamed from: i */
    public int f78159i;

    /* JADX INFO: renamed from: j */
    public final int[] f78160j = new int[255];

    /* JADX INFO: renamed from: k */
    public final C18615i0 f78161k = new C18615i0(255);

    /* JADX INFO: renamed from: a */
    public boolean m74520a(InterfaceC15891q interfaceC15891q, boolean z10) throws IOException {
        m74521b();
        this.f78161k.m90107W(27);
        if (!C15895s.m81296c(interfaceC15891q, this.f78161k.m90119f(), 0, 27, z10) || this.f78161k.m90098N() != 1332176723) {
            return false;
        }
        int iM90096L = this.f78161k.m90096L();
        this.f78151a = iM90096L;
        if (iM90096L != 0) {
            if (z10) {
                return false;
            }
            throw C17555d0.m85646c("unsupported bit stream revision");
        }
        this.f78152b = this.f78161k.m90096L();
        this.f78153c = this.f78161k.m90137z();
        this.f78154d = this.f78161k.m90086B();
        this.f78155e = this.f78161k.m90086B();
        this.f78156f = this.f78161k.m90086B();
        int iM90096L2 = this.f78161k.m90096L();
        this.f78157g = iM90096L2;
        this.f78158h = iM90096L2 + 27;
        this.f78161k.m90107W(iM90096L2);
        if (!C15895s.m81296c(interfaceC15891q, this.f78161k.m90119f(), 0, this.f78157g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f78157g; i10++) {
            this.f78160j[i10] = this.f78161k.m90096L();
            this.f78159i += this.f78160j[i10];
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m74521b() {
        this.f78151a = 0;
        this.f78152b = 0;
        this.f78153c = 0L;
        this.f78154d = 0L;
        this.f78155e = 0L;
        this.f78156f = 0L;
        this.f78157g = 0;
        this.f78158h = 0;
        this.f78159i = 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m74522c(InterfaceC15891q interfaceC15891q) throws IOException {
        return m74523d(interfaceC15891q, -1L);
    }

    /* JADX INFO: renamed from: d */
    public boolean m74523d(InterfaceC15891q interfaceC15891q, long j10) throws IOException {
        C18598a.m90012a(interfaceC15891q.getPosition() == interfaceC15891q.mo81221f());
        this.f78161k.m90107W(4);
        while (true) {
            if ((j10 != -1 && interfaceC15891q.getPosition() + 4 >= j10) || !C15895s.m81296c(interfaceC15891q, this.f78161k.m90119f(), 0, 4, true)) {
                break;
            }
            this.f78161k.m90112a0(0);
            if (this.f78161k.m90098N() == 1332176723) {
                interfaceC15891q.mo81219d();
                return true;
            }
            interfaceC15891q.mo81224i(1);
        }
        do {
            if (j10 != -1 && interfaceC15891q.getPosition() >= j10) {
                break;
            }
        } while (interfaceC15891q.mo81217a(1) != -1);
        return false;
    }
}
