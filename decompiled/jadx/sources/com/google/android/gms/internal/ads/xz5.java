package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p614rp.C18221f;

/* JADX INFO: loaded from: classes4.dex */
public final class xz5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9659y0 f59998a;

    /* JADX INFO: renamed from: b */
    public final rq2 f59999b = new rq2(32);

    /* JADX INFO: renamed from: c */
    public wz5 f60000c;

    /* JADX INFO: renamed from: d */
    public wz5 f60001d;

    /* JADX INFO: renamed from: e */
    public wz5 f60002e;

    /* JADX INFO: renamed from: f */
    public long f60003f;

    public xz5(InterfaceC9659y0 interfaceC9659y0) {
        this.f59998a = interfaceC9659y0;
        wz5 wz5Var = new wz5(0L, 65536);
        this.f60000c = wz5Var;
        this.f60001d = wz5Var;
        this.f60002e = wz5Var;
    }

    /* JADX INFO: renamed from: m */
    public static wz5 m58027m(wz5 wz5Var, wi5 wi5Var, yz5 yz5Var, rq2 rq2Var) {
        wz5 wz5VarM58029o;
        if (wi5Var.m57433l()) {
            long j10 = yz5Var.f60631b;
            int iM55250S = 1;
            rq2Var.m55279z(1);
            wz5 wz5VarM58029o2 = m58029o(wz5Var, j10, rq2Var.m55239H(), 1);
            long j11 = j10 + 1;
            byte b10 = rq2Var.m55239H()[0];
            int i10 = b10 & 128;
            int i11 = b10 & 127;
            si5 si5Var = wi5Var.f59109c;
            byte[] bArr = si5Var.f56465a;
            if (bArr == null) {
                si5Var.f56465a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z10 = i10 != 0;
            wz5VarM58029o = m58029o(wz5VarM58029o2, j11, si5Var.f56465a, i11);
            long j12 = j11 + ((long) i11);
            if (z10) {
                rq2Var.m55279z(2);
                wz5VarM58029o = m58029o(wz5VarM58029o, j12, rq2Var.m55239H(), 2);
                j12 += 2;
                iM55250S = rq2Var.m55250S();
            }
            int i12 = iM55250S;
            int[] iArr = si5Var.f56468d;
            if (iArr == null || iArr.length < i12) {
                iArr = new int[i12];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = si5Var.f56469e;
            if (iArr3 == null || iArr3.length < i12) {
                iArr3 = new int[i12];
            }
            int[] iArr4 = iArr3;
            if (z10) {
                int i13 = i12 * 6;
                rq2Var.m55279z(i13);
                wz5VarM58029o = m58029o(wz5VarM58029o, j12, rq2Var.m55239H(), i13);
                j12 += (long) i13;
                rq2Var.m55238G(0);
                for (int i14 = 0; i14 < i12; i14++) {
                    iArr2[i14] = rq2Var.m55250S();
                    iArr4[i14] = rq2Var.m55264h();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = yz5Var.f60630a - ((int) (j12 - yz5Var.f60631b));
            }
            C9218m7 c9218m7 = yz5Var.f60632c;
            String str = m93.f52494a;
            si5Var.m55723a(i12, iArr2, iArr4, c9218m7.f52468b, si5Var.f56465a, c9218m7.f52467a, c9218m7.f52469c, c9218m7.f52470d);
            long j13 = yz5Var.f60631b;
            int i15 = (int) (j12 - j13);
            yz5Var.f60631b = j13 + ((long) i15);
            yz5Var.f60630a -= i15;
        } else {
            wz5VarM58029o = wz5Var;
        }
        if (!wi5Var.m54709e()) {
            wi5Var.m57432k(yz5Var.f60630a);
            return m58028n(wz5VarM58029o, yz5Var.f60631b, wi5Var.f59110d, yz5Var.f60630a);
        }
        rq2Var.m55279z(4);
        wz5 wz5VarM58029o3 = m58029o(wz5VarM58029o, yz5Var.f60631b, rq2Var.m55239H(), 4);
        int iM55264h = rq2Var.m55264h();
        yz5Var.f60631b += 4;
        yz5Var.f60630a -= 4;
        wi5Var.m57432k(iM55264h);
        wz5 wz5VarM58028n = m58028n(wz5VarM58029o3, yz5Var.f60631b, wi5Var.f59110d, iM55264h);
        yz5Var.f60631b += (long) iM55264h;
        int i16 = yz5Var.f60630a - iM55264h;
        yz5Var.f60630a = i16;
        wi5Var.m57431j(i16);
        return m58028n(wz5VarM58028n, yz5Var.f60631b, wi5Var.f59112f, yz5Var.f60630a);
    }

    /* JADX INFO: renamed from: n */
    public static wz5 m58028n(wz5 wz5Var, long j10, ByteBuffer byteBuffer, int i10) {
        wz5 wz5VarM58030p = m58030p(wz5Var, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (wz5VarM58030p.f59443b - j10));
            byteBuffer.put(wz5VarM58030p.f59444c.f58834a, wz5VarM58030p.m57653b(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == wz5VarM58030p.f59443b) {
                wz5VarM58030p = wz5VarM58030p.f59445d;
            }
        }
        return wz5VarM58030p;
    }

    /* JADX INFO: renamed from: o */
    public static wz5 m58029o(wz5 wz5Var, long j10, byte[] bArr, int i10) {
        wz5 wz5VarM58030p = m58030p(wz5Var, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (wz5VarM58030p.f59443b - j10));
            System.arraycopy(wz5VarM58030p.f59444c.f58834a, wz5VarM58030p.m57653b(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == wz5VarM58030p.f59443b) {
                wz5VarM58030p = wz5VarM58030p.f59445d;
            }
        }
        return wz5VarM58030p;
    }

    /* JADX INFO: renamed from: p */
    public static wz5 m58030p(wz5 wz5Var, long j10) {
        while (j10 >= wz5Var.f59443b) {
            wz5Var = wz5Var.f59445d;
        }
        return wz5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m58031a() {
        m58040j(this.f60000c);
        this.f60000c.m57652a(0L, 65536);
        wz5 wz5Var = this.f60000c;
        this.f60001d = wz5Var;
        this.f60002e = wz5Var;
        this.f60003f = 0L;
        this.f59998a.mo49015j();
    }

    /* JADX INFO: renamed from: b */
    public final void m58032b(long j10) {
        wz5 wz5Var;
        g64.m49630a(j10 <= this.f60003f);
        this.f60003f = j10;
        if (j10 != 0) {
            wz5 wz5Var2 = this.f60000c;
            if (j10 != wz5Var2.f59442a) {
                while (true) {
                    long j11 = this.f60003f;
                    long j12 = wz5Var2.f59443b;
                    wz5Var = wz5Var2.f59445d;
                    if (j11 <= j12) {
                        break;
                    } else {
                        wz5Var2 = wz5Var;
                    }
                }
                wz5Var.getClass();
                m58040j(wz5Var);
                wz5 wz5Var3 = new wz5(wz5Var2.f59443b, 65536);
                wz5Var2.f59445d = wz5Var3;
                if (this.f60003f == wz5Var2.f59443b) {
                    wz5Var2 = wz5Var3;
                }
                this.f60002e = wz5Var2;
                if (this.f60001d == wz5Var) {
                    this.f60001d = wz5Var3;
                    return;
                }
                return;
            }
        }
        m58040j(this.f60000c);
        wz5 wz5Var4 = new wz5(this.f60003f, 65536);
        this.f60000c = wz5Var4;
        this.f60001d = wz5Var4;
        this.f60002e = wz5Var4;
    }

    /* JADX INFO: renamed from: c */
    public final void m58033c() {
        this.f60001d = this.f60000c;
    }

    /* JADX INFO: renamed from: d */
    public final void m58034d(wi5 wi5Var, yz5 yz5Var) {
        this.f60001d = m58027m(this.f60001d, wi5Var, yz5Var, this.f59999b);
    }

    /* JADX INFO: renamed from: e */
    public final void m58035e(wi5 wi5Var, yz5 yz5Var) {
        m58027m(this.f60001d, wi5Var, yz5Var, this.f59999b);
    }

    /* JADX INFO: renamed from: f */
    public final void m58036f(long j10) {
        wz5 wz5Var;
        if (j10 != -1) {
            while (true) {
                wz5Var = this.f60000c;
                if (j10 < wz5Var.f59443b) {
                    break;
                }
                this.f59998a.mo49010b(wz5Var.f59444c);
                this.f60000c = this.f60000c.m57654c();
            }
            if (this.f60001d.f59442a < wz5Var.f59442a) {
                this.f60001d = wz5Var;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m58037g() {
        return this.f60003f;
    }

    /* JADX INFO: renamed from: h */
    public final int m58038h(ti5 ti5Var, int i10, boolean z10) throws IOException {
        int iM58041k = m58041k(i10);
        wz5 wz5Var = this.f60002e;
        int iMo46821U0 = ti5Var.mo46821U0(wz5Var.f59444c.f58834a, wz5Var.m57653b(this.f60003f), iM58041k);
        if (iMo46821U0 != -1) {
            m58042l(iMo46821U0);
            return iMo46821U0;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m58039i(rq2 rq2Var, int i10) {
        while (i10 > 0) {
            int iM58041k = m58041k(i10);
            wz5 wz5Var = this.f60002e;
            rq2Var.m55243L(wz5Var.f59444c.f58834a, wz5Var.m57653b(this.f60003f), iM58041k);
            i10 -= iM58041k;
            m58042l(iM58041k);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m58040j(wz5 wz5Var) {
        if (wz5Var.f59444c == null) {
            return;
        }
        this.f59998a.mo49009a(wz5Var);
        wz5Var.m57654c();
    }

    /* JADX INFO: renamed from: k */
    public final int m58041k(int i10) {
        wz5 wz5Var = this.f60002e;
        if (wz5Var.f59444c == null) {
            C9584w0 c9584w0Mo49016k = this.f59998a.mo49016k();
            wz5 wz5Var2 = new wz5(this.f60002e.f59443b, 65536);
            wz5Var.f59444c = c9584w0Mo49016k;
            wz5Var.f59445d = wz5Var2;
        }
        return Math.min(i10, (int) (this.f60002e.f59443b - this.f60003f));
    }

    /* JADX INFO: renamed from: l */
    public final void m58042l(int i10) {
        long j10 = this.f60003f + ((long) i10);
        this.f60003f = j10;
        wz5 wz5Var = this.f60002e;
        if (j10 == wz5Var.f59443b) {
            this.f60002e = wz5Var.f59445d;
        }
    }
}
