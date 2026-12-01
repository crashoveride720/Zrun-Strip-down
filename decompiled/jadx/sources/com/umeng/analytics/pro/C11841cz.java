package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cz */
/* JADX INFO: loaded from: classes3.dex */
public class C11841cz extends AbstractC11850dg {

    /* JADX INFO: renamed from: a */
    protected static final int f67265a = -65536;

    /* JADX INFO: renamed from: b */
    protected static final int f67266b = -2147418112;

    /* JADX INFO: renamed from: h */
    private static final C11855dl f67267h = new C11855dl();

    /* JADX INFO: renamed from: c */
    protected boolean f67268c;

    /* JADX INFO: renamed from: d */
    protected boolean f67269d;

    /* JADX INFO: renamed from: e */
    protected int f67270e;

    /* JADX INFO: renamed from: f */
    protected boolean f67271f;

    /* JADX INFO: renamed from: i */
    private byte[] f67272i;

    /* JADX INFO: renamed from: j */
    private byte[] f67273j;

    /* JADX INFO: renamed from: k */
    private byte[] f67274k;

    /* JADX INFO: renamed from: l */
    private byte[] f67275l;

    /* JADX INFO: renamed from: m */
    private byte[] f67276m;

    /* JADX INFO: renamed from: n */
    private byte[] f67277n;

    /* JADX INFO: renamed from: o */
    private byte[] f67278o;

    /* JADX INFO: renamed from: p */
    private byte[] f67279p;

    public C11841cz(AbstractC11864du abstractC11864du, boolean z10, boolean z11) {
        super(abstractC11864du);
        this.f67271f = false;
        this.f67272i = new byte[1];
        this.f67273j = new byte[2];
        this.f67274k = new byte[4];
        this.f67275l = new byte[8];
        this.f67276m = new byte[1];
        this.f67277n = new byte[2];
        this.f67278o = new byte[4];
        this.f67279p = new byte[8];
        this.f67268c = z10;
        this.f67269d = z11;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: A */
    public ByteBuffer mo64942A() throws C11829cn {
        int iMo64982w = mo64982w();
        m64963d(iMo64982w);
        if (this.f67334g.mo65041h() >= iMo64982w) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f67334g.mo65039f(), this.f67334g.mo65040g(), iMo64982w);
            this.f67334g.mo65035a(iMo64982w);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo64982w];
        this.f67334g.m65043d(bArr, 0, iMo64982w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64947a(long j10) throws C11829cn {
        byte[] bArr = this.f67275l;
        bArr[0] = (byte) ((j10 >> 56) & 255);
        bArr[1] = (byte) ((j10 >> 48) & 255);
        bArr[2] = (byte) ((j10 >> 40) & 255);
        bArr[3] = (byte) ((j10 >> 32) & 255);
        bArr[4] = (byte) ((j10 >> 24) & 255);
        bArr[5] = (byte) ((j10 >> 16) & 255);
        bArr[6] = (byte) ((j10 >> 8) & 255);
        bArr[7] = (byte) (j10 & 255);
        this.f67334g.mo65032b(bArr, 0, 8);
    }

    /* JADX INFO: renamed from: b */
    public String m64958b(int i10) throws C11829cn {
        try {
            m64963d(i10);
            byte[] bArr = new byte[i10];
            this.f67334g.m65043d(bArr, 0, i10);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C11829cn("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m64961c(int i10) {
        this.f67270e = i10;
        this.f67271f = true;
    }

    /* JADX INFO: renamed from: d */
    public void m64963d(int i10) throws C11829cn {
        if (i10 < 0) {
            C11868e0.m65047a("Negative length: ", i10);
            return;
        }
        if (this.f67271f) {
            int i11 = this.f67270e - i10;
            this.f67270e = i11;
            if (i11 >= 0) {
                return;
            }
            C11868e0.m65047a("Message length exceeded: ", i10);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: e */
    public void mo64964e() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: f */
    public void mo64965f() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: g */
    public void mo64966g() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: h */
    public C11848de mo64967h() throws C11829cn {
        int iMo64982w = mo64982w();
        if (iMo64982w < 0) {
            if ((f67265a & iMo64982w) == f67266b) {
                return new C11848de(mo64985z(), (byte) (iMo64982w & 255), mo64982w());
            }
            throw new C11851dh(4, "Bad version in readMessageBegin");
        }
        if (this.f67268c) {
            throw new C11851dh(4, "Missing version in readMessageBegin, old client?");
        }
        return new C11848de(m64958b(iMo64982w), mo64980u(), mo64982w());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: i */
    public void mo64968i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: j */
    public C11855dl mo64969j() {
        return f67267h;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: k */
    public void mo64970k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: l */
    public C11845db mo64971l() throws C11829cn {
        byte bMo64980u = mo64980u();
        return new C11845db("", bMo64980u, bMo64980u == 0 ? (short) 0 : mo64981v());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: m */
    public void mo64972m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: n */
    public C11847dd mo64973n() throws C11829cn {
        return new C11847dd(mo64980u(), mo64980u(), mo64982w());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: o */
    public void mo64974o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: p */
    public C11846dc mo64975p() throws C11829cn {
        return new C11846dc(mo64980u(), mo64982w());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: q */
    public void mo64976q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: r */
    public C11854dk mo64977r() throws C11829cn {
        return new C11854dk(mo64980u(), mo64982w());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: s */
    public void mo64978s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: t */
    public boolean mo64979t() throws C11829cn {
        return mo64980u() == 1;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: u */
    public byte mo64980u() throws C11829cn {
        if (this.f67334g.mo65041h() < 1) {
            m64941a(this.f67276m, 0, 1);
            return this.f67276m[0];
        }
        byte b10 = this.f67334g.mo65039f()[this.f67334g.mo65040g()];
        this.f67334g.mo65035a(1);
        return b10;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: v */
    public short mo64981v() throws C11829cn {
        int iMo65040g;
        byte[] bArrMo65039f = this.f67277n;
        if (this.f67334g.mo65041h() >= 2) {
            bArrMo65039f = this.f67334g.mo65039f();
            iMo65040g = this.f67334g.mo65040g();
            this.f67334g.mo65035a(2);
        } else {
            m64941a(this.f67277n, 0, 2);
            iMo65040g = 0;
        }
        return (short) ((bArrMo65039f[iMo65040g + 1] & 255) | ((bArrMo65039f[iMo65040g] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: w */
    public int mo64982w() throws C11829cn {
        int iMo65040g;
        byte[] bArrMo65039f = this.f67278o;
        if (this.f67334g.mo65041h() >= 4) {
            bArrMo65039f = this.f67334g.mo65039f();
            iMo65040g = this.f67334g.mo65040g();
            this.f67334g.mo65035a(4);
        } else {
            m64941a(this.f67278o, 0, 4);
            iMo65040g = 0;
        }
        return (bArrMo65039f[iMo65040g + 3] & 255) | ((bArrMo65039f[iMo65040g] & 255) << 24) | ((bArrMo65039f[iMo65040g + 1] & 255) << 16) | ((bArrMo65039f[iMo65040g + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: x */
    public long mo64983x() throws C11829cn {
        int iMo65040g;
        byte[] bArrMo65039f = this.f67279p;
        if (this.f67334g.mo65041h() >= 8) {
            bArrMo65039f = this.f67334g.mo65039f();
            iMo65040g = this.f67334g.mo65040g();
            this.f67334g.mo65035a(8);
        } else {
            m64941a(this.f67279p, 0, 8);
            iMo65040g = 0;
        }
        return ((long) (bArrMo65039f[iMo65040g + 7] & 255)) | (((long) (bArrMo65039f[iMo65040g] & 255)) << 56) | (((long) (bArrMo65039f[iMo65040g + 1] & 255)) << 48) | (((long) (bArrMo65039f[iMo65040g + 2] & 255)) << 40) | (((long) (bArrMo65039f[iMo65040g + 3] & 255)) << 32) | (((long) (bArrMo65039f[iMo65040g + 4] & 255)) << 24) | (((long) (bArrMo65039f[iMo65040g + 5] & 255)) << 16) | (((long) (bArrMo65039f[iMo65040g + 6] & 255)) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: y */
    public double mo64984y() throws C11829cn {
        return Double.longBitsToDouble(mo64983x());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: z */
    public String mo64985z() throws C11829cn {
        int iMo64982w = mo64982w();
        if (this.f67334g.mo65041h() < iMo64982w) {
            return m64958b(iMo64982w);
        }
        try {
            String str = new String(this.f67334g.mo65039f(), this.f67334g.mo65040g(), iMo64982w, "UTF-8");
            this.f67334g.mo65035a(iMo64982w);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C11829cn("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: c */
    public void mo64960c() {
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cz$a */
    public static class a implements InterfaceC11852di {

        /* JADX INFO: renamed from: a */
        protected boolean f67280a;

        /* JADX INFO: renamed from: b */
        protected boolean f67281b;

        /* JADX INFO: renamed from: c */
        protected int f67282c;

        public a(boolean z10, boolean z11, int i10) {
            this.f67280a = z10;
            this.f67281b = z11;
            this.f67282c = i10;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11852di
        /* JADX INFO: renamed from: a */
        public AbstractC11850dg mo64986a(AbstractC11864du abstractC11864du) {
            C11841cz c11841cz = new C11841cz(abstractC11864du, this.f67280a, this.f67281b);
            int i10 = this.f67282c;
            if (i10 != 0) {
                c11841cz.m64961c(i10);
            }
            return c11841cz;
        }

        public a(boolean z10, boolean z11) {
            this(z10, z11, 0);
        }

        public a() {
            this(false, true);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: d */
    public void mo64962d() throws C11829cn {
        mo64944a((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: b */
    public void mo64959b() {
    }

    public C11841cz(AbstractC11864du abstractC11864du) {
        this(abstractC11864du, false, true);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64953a(C11855dl c11855dl) {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64951a(C11848de c11848de) throws C11829cn {
        if (this.f67269d) {
            mo64946a(f67266b | c11848de.f67328b);
            mo64954a(c11848de.f67327a);
            mo64946a(c11848de.f67329c);
        } else {
            mo64954a(c11848de.f67327a);
            mo64944a(c11848de.f67328b);
            mo64946a(c11848de.f67329c);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64948a(C11845db c11845db) throws C11829cn {
        mo64944a(c11845db.f67320b);
        mo64956a(c11845db.f67321c);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64950a(C11847dd c11847dd) throws C11829cn {
        mo64944a(c11847dd.f67324a);
        mo64944a(c11847dd.f67325b);
        mo64946a(c11847dd.f67326c);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64949a(C11846dc c11846dc) throws C11829cn {
        mo64944a(c11846dc.f67322a);
        mo64946a(c11846dc.f67323b);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64952a(C11854dk c11854dk) throws C11829cn {
        mo64944a(c11854dk.f67344a);
        mo64946a(c11854dk.f67345b);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64957a(boolean z10) throws C11829cn {
        mo64944a(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64944a(byte b10) throws C11829cn {
        byte[] bArr = this.f67272i;
        bArr[0] = b10;
        this.f67334g.mo65032b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64956a(short s10) throws C11829cn {
        byte[] bArr = this.f67273j;
        bArr[0] = (byte) ((s10 >> 8) & 255);
        bArr[1] = (byte) (s10 & 255);
        this.f67334g.mo65032b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64946a(int i10) throws C11829cn {
        byte[] bArr = this.f67274k;
        bArr[0] = (byte) ((i10 >> 24) & 255);
        bArr[1] = (byte) ((i10 >> 16) & 255);
        bArr[2] = (byte) ((i10 >> 8) & 255);
        bArr[3] = (byte) (i10 & 255);
        this.f67334g.mo65032b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64943a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64945a(double d10) throws C11829cn {
        mo64947a(Double.doubleToLongBits(d10));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64954a(String str) throws C11829cn {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo64946a(bytes.length);
            this.f67334g.mo65032b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C11829cn("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64955a(ByteBuffer byteBuffer) throws C11829cn {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        mo64946a(iLimit);
        this.f67334g.mo65032b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    /* JADX INFO: renamed from: a */
    private int m64941a(byte[] bArr, int i10, int i11) throws C11829cn {
        m64963d(i11);
        return this.f67334g.m65043d(bArr, i10, i11);
    }
}
