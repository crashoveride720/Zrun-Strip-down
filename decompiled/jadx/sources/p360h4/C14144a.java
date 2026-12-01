package p360h4;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.math.BigInteger;
import p472m3.C15880k0;
import p472m3.C15895s;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15891q;
import p614rp.C18221f;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: h4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C14144a implements InterfaceC14150g {

    /* JADX INFO: renamed from: a */
    public final C14149f f78123a;

    /* JADX INFO: renamed from: b */
    public final long f78124b;

    /* JADX INFO: renamed from: c */
    public final long f78125c;

    /* JADX INFO: renamed from: d */
    public final AbstractC14152i f78126d;

    /* JADX INFO: renamed from: e */
    public int f78127e;

    /* JADX INFO: renamed from: f */
    public long f78128f;

    /* JADX INFO: renamed from: g */
    public long f78129g;

    /* JADX INFO: renamed from: h */
    public long f78130h;

    /* JADX INFO: renamed from: i */
    public long f78131i;

    /* JADX INFO: renamed from: j */
    public long f78132j;

    /* JADX INFO: renamed from: k */
    public long f78133k;

    /* JADX INFO: renamed from: l */
    public long f78134l;

    /* JADX INFO: renamed from: h4.a$b */
    public final class b implements InterfaceC15878j0 {
        public b() {
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: b */
        public InterfaceC15878j0.a mo72628b(long j10) {
            return new InterfaceC15878j0.a(new C15880k0(j10, C18643w0.m90438o((C14144a.this.f78124b + BigInteger.valueOf(C14144a.this.f78126d.m74528c(j10)).multiply(BigInteger.valueOf(C14144a.this.f78125c - C14144a.this.f78124b)).divide(BigInteger.valueOf(C14144a.this.f78128f)).longValue()) - 30000, C14144a.this.f78124b, C14144a.this.f78125c - 1)));
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: d */
        public boolean mo72629d() {
            return true;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: f */
        public long mo72506f() {
            return C14144a.this.f78126d.m74527b(C14144a.this.f78128f);
        }
    }

    public C14144a(AbstractC14152i abstractC14152i, long j10, long j11, long j12, long j13, boolean z10) {
        C18598a.m90012a(j10 >= 0 && j11 > j10);
        this.f78126d = abstractC14152i;
        this.f78124b = j10;
        this.f78125c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f78128f = j13;
            this.f78127e = 4;
        } else {
            this.f78127e = 0;
        }
        this.f78123a = new C14149f();
    }

    @Override // p360h4.InterfaceC14150g
    /* JADX INFO: renamed from: a */
    public long mo74497a(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10 = this.f78127e;
        if (i10 == 0) {
            long position = interfaceC15891q.getPosition();
            this.f78129g = position;
            this.f78127e = 1;
            long j10 = this.f78125c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jM74501i = m74501i(interfaceC15891q);
                if (jM74501i != -1) {
                    return jM74501i;
                }
                this.f78127e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                C11759a0.m64510a();
                return 0L;
            }
            m74503k(interfaceC15891q);
            this.f78127e = 4;
            return -(this.f78133k + 2);
        }
        this.f78128f = m74502j(interfaceC15891q);
        this.f78127e = 4;
        return this.f78129g;
    }

    @Override // p360h4.InterfaceC14150g
    /* JADX INFO: renamed from: c */
    public void mo74499c(long j10) {
        this.f78130h = C18643w0.m90438o(j10, 0L, this.f78128f - 1);
        this.f78127e = 2;
        this.f78131i = this.f78124b;
        this.f78132j = this.f78125c;
        this.f78133k = 0L;
        this.f78134l = this.f78128f;
    }

    @Override // p360h4.InterfaceC14150g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b mo74498b() {
        if (this.f78128f != 0) {
            return new b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final long m74501i(InterfaceC15891q interfaceC15891q) throws IOException {
        if (this.f78131i == this.f78132j) {
            return -1L;
        }
        long position = interfaceC15891q.getPosition();
        if (!this.f78123a.m74523d(interfaceC15891q, this.f78132j)) {
            long j10 = this.f78131i;
            if (j10 != position) {
                return j10;
            }
            C2923a0.m12816a("No ogg page can be found.");
            return 0L;
        }
        this.f78123a.m74520a(interfaceC15891q, false);
        interfaceC15891q.mo81219d();
        long j11 = this.f78130h;
        C14149f c14149f = this.f78123a;
        long j12 = c14149f.f78153c;
        long j13 = j11 - j12;
        int i10 = c14149f.f78158h + c14149f.f78159i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f78132j = position;
            this.f78134l = j12;
        } else {
            this.f78131i = interfaceC15891q.getPosition() + ((long) i10);
            this.f78133k = this.f78123a.f78153c;
        }
        long j14 = this.f78132j;
        long j15 = this.f78131i;
        if (j14 - j15 < 100000) {
            this.f78132j = j15;
            return j15;
        }
        long position2 = interfaceC15891q.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f78132j;
        long j17 = this.f78131i;
        return C18643w0.m90438o(position2 + ((j13 * (j16 - j17)) / (this.f78134l - this.f78133k)), j17, j16 - 1);
    }

    /* JADX INFO: renamed from: j */
    public long m74502j(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f78123a.m74521b();
        if (!this.f78123a.m74522c(interfaceC15891q)) {
            C18221f.m88573a();
            return 0L;
        }
        this.f78123a.m74520a(interfaceC15891q, false);
        C14149f c14149f = this.f78123a;
        interfaceC15891q.mo81224i(c14149f.f78158h + c14149f.f78159i);
        long j10 = this.f78123a.f78153c;
        while (true) {
            C14149f c14149f2 = this.f78123a;
            if ((c14149f2.f78152b & 4) == 4 || !c14149f2.m74522c(interfaceC15891q) || interfaceC15891q.getPosition() >= this.f78125c || !this.f78123a.m74520a(interfaceC15891q, true)) {
                break;
            }
            C14149f c14149f3 = this.f78123a;
            if (!C15895s.m81299f(interfaceC15891q, c14149f3.f78158h + c14149f3.f78159i)) {
                break;
            }
            j10 = this.f78123a.f78153c;
        }
        return j10;
    }

    /* JADX INFO: renamed from: k */
    public final void m74503k(InterfaceC15891q interfaceC15891q) throws IOException {
        while (true) {
            this.f78123a.m74522c(interfaceC15891q);
            this.f78123a.m74520a(interfaceC15891q, false);
            C14149f c14149f = this.f78123a;
            if (c14149f.f78153c > this.f78130h) {
                interfaceC15891q.mo81219d();
                return;
            } else {
                interfaceC15891q.mo81224i(c14149f.f78158h + c14149f.f78159i);
                this.f78131i = interfaceC15891q.getPosition();
                this.f78133k = this.f78123a.f78153c;
            }
        }
    }
}
