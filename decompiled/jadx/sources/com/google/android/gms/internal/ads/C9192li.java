package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.li */
/* JADX INFO: loaded from: classes4.dex */
public final class C9192li implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public InterfaceC8919e6 f51993a;

    /* JADX INFO: renamed from: b */
    public InterfaceC9293o7 f51994b;

    /* JADX INFO: renamed from: e */
    public InterfaceC9081ii f51997e;

    /* JADX INFO: renamed from: c */
    public int f51995c = 0;

    /* JADX INFO: renamed from: d */
    public long f51996d = -1;

    /* JADX INFO: renamed from: f */
    public int f51998f = -1;

    /* JADX INFO: renamed from: g */
    public long f51999g = -1;

    static {
        int i10 = C9154ki.f51435a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f51995c = j10 == 0 ? 0 : 4;
        InterfaceC9081ii interfaceC9081ii = this.f51997e;
        if (interfaceC9081ii != null) {
            interfaceC9081ii.mo50342a(j11);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        return C9304oi.m53887a(interfaceC8845c6);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        int iM52708c;
        int i10;
        this.f51994b.getClass();
        String str = m93.f52494a;
        int i11 = this.f51995c;
        if (i11 == 0) {
            g64.m49637h(interfaceC8845c6.mo47644O0() == 0);
            int i12 = this.f51998f;
            if (i12 != -1) {
                interfaceC8845c6.mo47654c(i12);
                this.f51995c = 4;
            } else {
                if (!C9304oi.m53887a(interfaceC8845c6)) {
                    throw C8896dj.m48237b("Unsupported or unrecognized wav file type.", null);
                }
                interfaceC8845c6.mo47654c((int) (interfaceC8845c6.mo47643M0() - interfaceC8845c6.mo47644O0()));
                this.f51995c = 1;
            }
            return 0;
        }
        long jM55261e = -1;
        if (i11 == 1) {
            byte[] bArr = C9304oi.f53902a;
            rq2 rq2Var = new rq2(8);
            C9267ni c9267niM53484a = C9267ni.m53484a(interfaceC8845c6, rq2Var);
            if (c9267niM53484a.f53347a != 1685272116) {
                interfaceC8845c6.mo47642K0();
            } else {
                interfaceC8845c6.mo47646S0(8);
                rq2Var.m55238G(0);
                interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 8);
                jM55261e = rq2Var.m55261e();
                interfaceC8845c6.mo47654c(((int) c9267niM53484a.f53348b) + 8);
            }
            this.f51996d = jM55261e;
            this.f51995c = 2;
            return 0;
        }
        if (i11 == 2) {
            C9229mi c9229miM53888b = C9304oi.m53888b(interfaceC8845c6);
            int i13 = c9229miM53888b.f52622a;
            if (i13 == 17) {
                this.f51997e = new C9044hi(this.f51993a, this.f51994b, c9229miM53888b);
            } else if (i13 == 6) {
                this.f51997e = new C9117ji(this.f51993a, this.f51994b, c9229miM53888b, "audio/g711-alaw", -1);
            } else if (i13 == 7) {
                this.f51997e = new C9117ji(this.f51993a, this.f51994b, c9229miM53888b, "audio/g711-mlaw", -1);
            } else {
                int i14 = c9229miM53888b.f52626e;
                if (i13 == 1) {
                    iM52708c = m93.m52708c(i14, ByteOrder.LITTLE_ENDIAN);
                    i10 = iM52708c;
                } else if (i13 == 3) {
                    iM52708c = m93.m52709d(i14, ByteOrder.LITTLE_ENDIAN);
                    i10 = iM52708c;
                } else if (i13 != 65534) {
                    i10 = 0;
                } else {
                    iM52708c = m93.m52708c(i14, ByteOrder.LITTLE_ENDIAN);
                    i10 = iM52708c;
                }
                if (i10 == 0) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 29);
                    sb2.append("Unsupported WAV format type: ");
                    sb2.append(i13);
                    throw C8896dj.m48238c(sb2.toString());
                }
                this.f51997e = new C9117ji(this.f51993a, this.f51994b, c9229miM53888b, "audio/raw", i10);
            }
            this.f51995c = 3;
            return 0;
        }
        if (i11 != 3) {
            g64.m49637h(this.f51999g != -1);
            long jMo47644O0 = this.f51999g - interfaceC8845c6.mo47644O0();
            InterfaceC9081ii interfaceC9081ii = this.f51997e;
            interfaceC9081ii.getClass();
            return interfaceC9081ii.mo50344c(interfaceC8845c6, jMo47644O0) ? -1 : 0;
        }
        Pair pairM53889c = C9304oi.m53889c(interfaceC8845c6);
        this.f51998f = ((Long) pairM53889c.first).intValue();
        long jLongValue = ((Long) pairM53889c.second).longValue();
        long j10 = this.f51996d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        long j11 = ((long) this.f51998f) + jLongValue;
        this.f51999g = j11;
        long jMo47645P0 = interfaceC8845c6.mo47645P0();
        if (jMo47645P0 != -1 && j11 > jMo47645P0) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(j11).length() + 29 + String.valueOf(jMo47645P0).length());
            sb3.append("Data exceeds input length: ");
            sb3.append(j11);
            sb3.append(", ");
            sb3.append(jMo47645P0);
            t82.m56035c("WavExtractor", sb3.toString());
            this.f51999g = jMo47645P0;
            j11 = jMo47645P0;
        }
        InterfaceC9081ii interfaceC9081ii2 = this.f51997e;
        interfaceC9081ii2.getClass();
        interfaceC9081ii2.mo50343b(this.f51998f, j11);
        this.f51995c = 4;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f51993a = interfaceC8919e6;
        this.f51994b = interfaceC8919e6.mo46052y(0, 1);
        interfaceC8919e6.mo46051w();
    }
}
