package com.umeng.analytics.pro;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.umeng.analytics.pro.da */
/* JADX INFO: loaded from: classes3.dex */
public class C11844da extends AbstractC11850dg {

    /* JADX INFO: renamed from: d */
    private static final C11855dl f67289d = new C11855dl("");

    /* JADX INFO: renamed from: e */
    private static final C11845db f67290e = new C11845db("", (byte) 0, 0);

    /* JADX INFO: renamed from: f */
    private static final byte[] f67291f = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};

    /* JADX INFO: renamed from: h */
    private static final byte f67292h = -126;

    /* JADX INFO: renamed from: i */
    private static final byte f67293i = 1;

    /* JADX INFO: renamed from: j */
    private static final byte f67294j = 31;

    /* JADX INFO: renamed from: k */
    private static final byte f67295k = -32;

    /* JADX INFO: renamed from: l */
    private static final int f67296l = 5;

    /* JADX INFO: renamed from: a */
    byte[] f67297a;

    /* JADX INFO: renamed from: b */
    byte[] f67298b;

    /* JADX INFO: renamed from: c */
    byte[] f67299c;

    /* JADX INFO: renamed from: m */
    private C11821cf f67300m;

    /* JADX INFO: renamed from: n */
    private short f67301n;

    /* JADX INFO: renamed from: o */
    private C11845db f67302o;

    /* JADX INFO: renamed from: p */
    private Boolean f67303p;

    /* JADX INFO: renamed from: q */
    private final long f67304q;

    /* JADX INFO: renamed from: r */
    private byte[] f67305r;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.da$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final byte f67307a = 1;

        /* JADX INFO: renamed from: b */
        public static final byte f67308b = 2;

        /* JADX INFO: renamed from: c */
        public static final byte f67309c = 3;

        /* JADX INFO: renamed from: d */
        public static final byte f67310d = 4;

        /* JADX INFO: renamed from: e */
        public static final byte f67311e = 5;

        /* JADX INFO: renamed from: f */
        public static final byte f67312f = 6;

        /* JADX INFO: renamed from: g */
        public static final byte f67313g = 7;

        /* JADX INFO: renamed from: h */
        public static final byte f67314h = 8;

        /* JADX INFO: renamed from: i */
        public static final byte f67315i = 9;

        /* JADX INFO: renamed from: j */
        public static final byte f67316j = 10;

        /* JADX INFO: renamed from: k */
        public static final byte f67317k = 11;

        /* JADX INFO: renamed from: l */
        public static final byte f67318l = 12;

        private b() {
        }
    }

    public C11844da(AbstractC11864du abstractC11864du, long j10) {
        super(abstractC11864du);
        this.f67300m = new C11821cf(15);
        this.f67301n = (short) 0;
        this.f67302o = null;
        this.f67303p = null;
        this.f67297a = new byte[5];
        this.f67298b = new byte[10];
        this.f67305r = new byte[1];
        this.f67299c = new byte[1];
        this.f67304q = j10;
    }

    /* JADX INFO: renamed from: E */
    private int m64995E() throws C11829cn {
        int i10 = 0;
        if (this.f67334g.mo65041h() >= 5) {
            byte[] bArrMo65039f = this.f67334g.mo65039f();
            int iMo65040g = this.f67334g.mo65040g();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                byte b10 = bArrMo65039f[iMo65040g + i10];
                i11 |= (b10 & 127) << i12;
                if ((b10 & 128) != 128) {
                    this.f67334g.mo65035a(i10 + 1);
                    return i11;
                }
                i12 += 7;
                i10++;
            }
        } else {
            int i13 = 0;
            while (true) {
                byte bMo64980u = mo64980u();
                i10 |= (bMo64980u & 127) << i13;
                if ((bMo64980u & 128) != 128) {
                    return i10;
                }
                i13 += 7;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private long m64996F() throws C11829cn {
        int i10 = 0;
        long j10 = 0;
        if (this.f67334g.mo65041h() >= 10) {
            byte[] bArrMo65039f = this.f67334g.mo65039f();
            int iMo65040g = this.f67334g.mo65040g();
            long j11 = 0;
            int i11 = 0;
            while (true) {
                byte b10 = bArrMo65039f[iMo65040g + i10];
                j11 |= ((long) (b10 & 127)) << i11;
                if ((b10 & 128) != 128) {
                    this.f67334g.mo65035a(i10 + 1);
                    return j11;
                }
                i11 += 7;
                i10++;
            }
        } else {
            while (true) {
                byte bMo64980u = mo64980u();
                j10 |= ((long) (bMo64980u & 127)) << i10;
                if ((bMo64980u & 128) != 128) {
                    return j10;
                }
                i10 += 7;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m64998a(long j10, byte[] bArr, int i10) {
        bArr[i10] = (byte) (j10 & 255);
        bArr[i10 + 1] = (byte) ((j10 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >> 24) & 255);
        bArr[i10 + 4] = (byte) ((j10 >> 32) & 255);
        bArr[i10 + 5] = (byte) ((j10 >> 40) & 255);
        bArr[i10 + 6] = (byte) ((j10 >> 48) & 255);
        bArr[i10 + 7] = (byte) ((j10 >> 56) & 255);
    }

    /* JADX INFO: renamed from: b */
    private void m65003b(long j10) throws C11829cn {
        int i10 = 0;
        while (true) {
            long j11 = (-128) & j10;
            byte[] bArr = this.f67298b;
            if (j11 == 0) {
                bArr[i10] = (byte) j10;
                this.f67334g.mo65032b(bArr, 0, i10 + 1);
                return;
            } else {
                bArr[i10] = (byte) ((127 & j10) | 128);
                j10 >>>= 7;
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m65006c(byte b10) {
        int i10 = b10 & 15;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    private byte m65007d(byte b10) throws C11851dh {
        byte b11 = (byte) (b10 & 15);
        switch (b11) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                C11868e0.m65047a("don't know what type: ", b11);
                return (byte) 0;
        }
    }

    /* JADX INFO: renamed from: e */
    private byte[] m65011e(int i10) throws C11829cn {
        if (i10 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i10];
        this.f67334g.m65043d(bArr, 0, i10);
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    private void m65012f(int i10) throws C11851dh {
        if (i10 < 0) {
            C11868e0.m65047a("Negative length: ", i10);
            return;
        }
        long j10 = this.f67304q;
        if (j10 == -1 || i10 <= j10) {
            return;
        }
        C11868e0.m65047a("Length exceeded max allowed: ", i10);
    }

    /* JADX INFO: renamed from: g */
    private int m65013g(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: A */
    public ByteBuffer mo64942A() throws C11829cn {
        int iM64995E = m64995E();
        m65012f(iM64995E);
        if (iM64995E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iM64995E];
        this.f67334g.m65043d(bArr, 0, iM64995E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: B */
    public void mo65014B() {
        this.f67300m.m64861c();
        this.f67301n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: h */
    public C11848de mo64967h() throws C11829cn {
        byte bMo64980u = mo64980u();
        if (bMo64980u != -126) {
            throw new C11851dh("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bMo64980u));
        }
        byte bMo64980u2 = mo64980u();
        byte b10 = (byte) (bMo64980u2 & 31);
        if (b10 != 1) {
            C11868e0.m65047a("Expected version 1 but got ", b10);
            return null;
        }
        return new C11848de(mo64985z(), (byte) ((bMo64980u2 >> 5) & 3), m64995E());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: i */
    public void mo64968i() throws C11829cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: j */
    public C11855dl mo64969j() throws C11829cn {
        this.f67300m.m64859a(this.f67301n);
        this.f67301n = (short) 0;
        return f67289d;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: k */
    public void mo64970k() throws C11829cn {
        this.f67301n = this.f67300m.m64858a();
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: l */
    public C11845db mo64971l() throws C11829cn {
        byte bMo64980u = mo64980u();
        if (bMo64980u == 0) {
            return f67290e;
        }
        short s10 = (short) ((bMo64980u & 240) >> 4);
        byte b10 = (byte) (bMo64980u & 15);
        C11845db c11845db = new C11845db("", m65007d(b10), s10 == 0 ? mo64981v() : (short) (this.f67301n + s10));
        if (m65006c(bMo64980u)) {
            this.f67303p = b10 == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f67301n = c11845db.f67321c;
        return c11845db;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: m */
    public void mo64972m() throws C11829cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: n */
    public C11847dd mo64973n() throws C11829cn {
        int iM64995E = m64995E();
        byte bMo64980u = iM64995E == 0 ? (byte) 0 : mo64980u();
        return new C11847dd(m65007d((byte) (bMo64980u >> 4)), m65007d((byte) (bMo64980u & 15)), iM64995E);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: o */
    public void mo64974o() throws C11829cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: p */
    public C11846dc mo64975p() throws C11829cn {
        byte bMo64980u = mo64980u();
        int iM64995E = (bMo64980u >> 4) & 15;
        if (iM64995E == 15) {
            iM64995E = m64995E();
        }
        return new C11846dc(m65007d(bMo64980u), iM64995E);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: q */
    public void mo64976q() throws C11829cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: r */
    public C11854dk mo64977r() throws C11829cn {
        return new C11854dk(mo64975p());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: s */
    public void mo64978s() throws C11829cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: t */
    public boolean mo64979t() throws C11829cn {
        Boolean bool = this.f67303p;
        if (bool == null) {
            return mo64980u() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.f67303p = null;
        return zBooleanValue;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: u */
    public byte mo64980u() throws C11829cn {
        int iMo65041h = this.f67334g.mo65041h();
        AbstractC11864du abstractC11864du = this.f67334g;
        if (iMo65041h <= 0) {
            abstractC11864du.m65043d(this.f67299c, 0, 1);
            return this.f67299c[0];
        }
        byte b10 = abstractC11864du.mo65039f()[this.f67334g.mo65040g()];
        this.f67334g.mo65035a(1);
        return b10;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: v */
    public short mo64981v() throws C11829cn {
        return (short) m65013g(m64995E());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: w */
    public int mo64982w() throws C11829cn {
        return m65013g(m64995E());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: x */
    public long mo64983x() throws C11829cn {
        return m65008d(m64996F());
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: y */
    public double mo64984y() throws C11829cn {
        byte[] bArr = new byte[8];
        this.f67334g.m65043d(bArr, 0, 8);
        return Double.longBitsToDouble(m64997a(bArr));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: z */
    public String mo64985z() throws C11829cn {
        int iM64995E = m64995E();
        m65012f(iM64995E);
        if (iM64995E == 0) {
            return "";
        }
        try {
            if (this.f67334g.mo65041h() < iM64995E) {
                return new String(m65011e(iM64995E), "UTF-8");
            }
            String str = new String(this.f67334g.mo65039f(), this.f67334g.mo65040g(), iM64995E, "UTF-8");
            this.f67334g.mo65035a(iM64995E);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C11829cn("UTF-8 not supported!");
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.da$a */
    public static class a implements InterfaceC11852di {

        /* JADX INFO: renamed from: a */
        private final long f67306a;

        public a() {
            this.f67306a = -1L;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11852di
        /* JADX INFO: renamed from: a */
        public AbstractC11850dg mo64986a(AbstractC11864du abstractC11864du) {
            return new C11844da(abstractC11864du, this.f67306a);
        }

        public a(int i10) {
            this.f67306a = i10;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: g */
    public void mo64966g() throws C11829cn {
    }

    /* JADX INFO: renamed from: c */
    private long m65005c(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: c */
    public void mo64960c() throws C11829cn {
    }

    /* JADX INFO: renamed from: c */
    private int m65004c(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: e */
    public void mo64964e() throws C11829cn {
    }

    /* JADX INFO: renamed from: e */
    private byte m65010e(byte b10) {
        return f67291f[b10];
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: f */
    public void mo64965f() throws C11829cn {
    }

    /* JADX INFO: renamed from: b */
    private void m65002b(int i10) throws C11829cn {
        int i11 = 0;
        while (true) {
            int i12 = i10 & ErrorCode.ERR_OUTPUT_EXCEPTION;
            byte[] bArr = this.f67297a;
            if (i12 == 0) {
                bArr[i11] = (byte) i10;
                this.f67334g.mo65032b(bArr, 0, i11 + 1);
                return;
            } else {
                bArr[i11] = (byte) ((i10 & 127) | 128);
                i10 >>>= 7;
                i11++;
            }
        }
    }

    public C11844da(AbstractC11864du abstractC11864du) {
        this(abstractC11864du, -1L);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: d */
    public void mo64962d() throws C11829cn {
        m65001b((byte) 0);
    }

    /* JADX INFO: renamed from: d */
    private void m65009d(int i10) throws C11829cn {
        m65001b((byte) i10);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: b */
    public void mo64959b() throws C11829cn {
        this.f67301n = this.f67300m.m64858a();
    }

    /* JADX INFO: renamed from: b */
    private void m65001b(byte b10) throws C11829cn {
        byte[] bArr = this.f67305r;
        bArr[0] = b10;
        this.f67334g.m65042b(bArr);
    }

    /* JADX INFO: renamed from: d */
    private long m65008d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64951a(C11848de c11848de) throws C11829cn {
        m65001b((byte) -126);
        m65009d(((c11848de.f67328b << 5) & (-32)) | 1);
        m65002b(c11848de.f67329c);
        mo64954a(c11848de.f67327a);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64953a(C11855dl c11855dl) throws C11829cn {
        this.f67300m.m64859a(this.f67301n);
        this.f67301n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64948a(C11845db c11845db) throws C11829cn {
        if (c11845db.f67320b == 2) {
            this.f67302o = c11845db;
        } else {
            m64999a(c11845db, (byte) -1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m64999a(C11845db c11845db, byte b10) throws C11829cn {
        if (b10 == -1) {
            b10 = m65010e(c11845db.f67320b);
        }
        short s10 = c11845db.f67321c;
        short s11 = this.f67301n;
        if (s10 > s11 && s10 - s11 <= 15) {
            m65009d(b10 | ((s10 - s11) << 4));
        } else {
            m65001b(b10);
            mo64956a(c11845db.f67321c);
        }
        this.f67301n = c11845db.f67321c;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64950a(C11847dd c11847dd) throws C11829cn {
        int i10 = c11847dd.f67326c;
        if (i10 == 0) {
            m65009d(0);
            return;
        }
        m65002b(i10);
        m65009d(m65010e(c11847dd.f67325b) | (m65010e(c11847dd.f67324a) << 4));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64949a(C11846dc c11846dc) throws C11829cn {
        m65015a(c11846dc.f67322a, c11846dc.f67323b);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64952a(C11854dk c11854dk) throws C11829cn {
        m65015a(c11854dk.f67344a, c11854dk.f67345b);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64957a(boolean z10) throws C11829cn {
        C11845db c11845db = this.f67302o;
        if (c11845db != null) {
            m64999a(c11845db, z10 ? (byte) 1 : (byte) 2);
            this.f67302o = null;
        } else {
            m65001b(z10 ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64944a(byte b10) throws C11829cn {
        m65001b(b10);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64956a(short s10) throws C11829cn {
        m65002b(m65004c((int) s10));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64946a(int i10) throws C11829cn {
        m65002b(m65004c(i10));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64947a(long j10) throws C11829cn {
        m65003b(m65005c(j10));
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64945a(double d10) throws C11829cn {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m64998a(Double.doubleToLongBits(d10), bArr, 0);
        this.f67334g.m65042b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64954a(String str) throws C11829cn {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m65000a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C11829cn("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64955a(ByteBuffer byteBuffer) throws C11829cn {
        m65000a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    /* JADX INFO: renamed from: a */
    private void m65000a(byte[] bArr, int i10, int i11) throws C11829cn {
        m65002b(i11);
        this.f67334g.mo65032b(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m65015a(byte b10, int i10) throws C11829cn {
        if (i10 <= 14) {
            m65009d(m65010e(b10) | (i10 << 4));
        } else {
            m65009d(m65010e(b10) | 240);
            m65002b(i10);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: a */
    public void mo64943a() throws C11829cn {
    }

    /* JADX INFO: renamed from: a */
    private long m64997a(byte[] bArr) {
        return ((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (255 & ((long) bArr[0]));
    }
}
