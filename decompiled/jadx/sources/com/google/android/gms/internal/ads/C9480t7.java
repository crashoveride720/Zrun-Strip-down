package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.t7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9480t7 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: p */
    public static final int[] f56857p;

    /* JADX INFO: renamed from: q */
    public static final int[] f56858q;

    /* JADX INFO: renamed from: r */
    public static final byte[] f56859r;

    /* JADX INFO: renamed from: s */
    public static final byte[] f56860s;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9293o7 f56862b;

    /* JADX INFO: renamed from: c */
    public boolean f56863c;

    /* JADX INFO: renamed from: d */
    public long f56864d;

    /* JADX INFO: renamed from: e */
    public int f56865e;

    /* JADX INFO: renamed from: f */
    public int f56866f;

    /* JADX INFO: renamed from: h */
    public int f56868h;

    /* JADX INFO: renamed from: i */
    public long f56869i;

    /* JADX INFO: renamed from: j */
    public InterfaceC8919e6 f56870j;

    /* JADX INFO: renamed from: k */
    public InterfaceC9293o7 f56871k;

    /* JADX INFO: renamed from: l */
    public InterfaceC9293o7 f56872l;

    /* JADX INFO: renamed from: m */
    public InterfaceC8920e7 f56873m;

    /* JADX INFO: renamed from: n */
    public long f56874n;

    /* JADX INFO: renamed from: o */
    public boolean f56875o;

    /* JADX INFO: renamed from: a */
    public final byte[] f56861a = new byte[1];

    /* JADX INFO: renamed from: g */
    public int f56867g = -1;

    static {
        int i10 = C9442s7.f56266a;
        f56857p = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        f56858q = new int[]{18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        String str = m93.f52494a;
        Charset charset = StandardCharsets.UTF_8;
        f56859r = "#!AMR\n".getBytes(charset);
        f56860s = "#!AMR-WB\n".getBytes(charset);
    }

    public C9480t7(int i10) {
        C9664y5 c9664y5 = new C9664y5();
        this.f56862b = c9664y5;
        this.f56872l = c9664y5;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m56026g(InterfaceC8845c6 interfaceC8845c6, byte[] bArr) throws IOException {
        interfaceC8845c6.mo47642K0();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        interfaceC8845c6.mo47651Y0(bArr2, 0, length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f56864d = 0L;
        this.f56865e = 0;
        this.f56866f = 0;
        this.f56874n = j11;
        this.f56869i = 0L;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56027b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        byte[] bArr = f56859r;
        if (m56026g(interfaceC8845c6, bArr)) {
            this.f56863c = false;
            interfaceC8845c6.mo47654c(bArr.length);
            return true;
        }
        byte[] bArr2 = f56860s;
        if (!m56026g(interfaceC8845c6, bArr2)) {
            return false;
        }
        this.f56863c = true;
        interfaceC8845c6.mo47654c(bArr2.length);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        return m56027b(interfaceC8845c6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        this.f56871k.getClass();
        String str = m93.f52494a;
        if (interfaceC8845c6.mo47644O0() == 0 && !m56027b(interfaceC8845c6)) {
            throw C8896dj.m48237b("Could not find AMR header.", null);
        }
        if (!this.f56875o) {
            this.f56875o = true;
            boolean z10 = this.f56863c;
            String str2 = true != z10 ? "audio/amr" : "audio/amr-wb";
            String str3 = true != z10 ? "audio/3gpp" : "audio/amr-wb";
            int i10 = true != z10 ? 8000 : 16000;
            int i11 = z10 ? f56858q[8] : f56857p[7];
            InterfaceC9293o7 interfaceC9293o7 = this.f56871k;
            gt5 gt5Var = new gt5();
            gt5Var.m50020t0(str2);
            gt5Var.m50022u0(str3);
            gt5Var.m50024v0(i11);
            gt5Var.m49995h(1);
            gt5Var.m49999j(i10);
            interfaceC9293o7.mo47478b(gt5Var.m50013q());
        }
        int iM56028h = m56028h(interfaceC8845c6);
        if (this.f56873m == null) {
            C8884d7 c8884d7 = new C8884d7(-9223372036854775807L, 0L);
            this.f56873m = c8884d7;
            this.f56870j.mo46053z(c8884d7);
        }
        return iM56028h == -1 ? -1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f56870j = interfaceC8919e6;
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(0, 1);
        this.f56871k = interfaceC9293o7Mo46052y;
        this.f56872l = interfaceC9293o7Mo46052y;
        interfaceC8919e6.mo46051w();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX INFO: renamed from: h */
    public final int m56028h(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i10 = this.f56866f;
        if (i10 == 0) {
            try {
                interfaceC8845c6.mo47642K0();
                byte[] bArr = this.f56861a;
                interfaceC8845c6.mo47651Y0(bArr, 0, 1);
                byte b10 = bArr[0];
                if ((b10 & CommandCode.COMMAND_CON_CALL) > 0) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf((int) b10).length() + 38);
                    sb2.append("Invalid padding bits for frame header ");
                    sb2.append((int) b10);
                    throw C8896dj.m48237b(sb2.toString(), null);
                }
                boolean z10 = this.f56863c;
                int i11 = (b10 >> 3) & 15;
                if (!z10) {
                    if (!z10) {
                        if (i11 >= 12 && i11 <= 14) {
                        }
                    }
                    String str = true != z10 ? "NB" : "WB";
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 26);
                    sb3.append("Illegal AMR ");
                    sb3.append(str);
                    sb3.append(" frame type ");
                    sb3.append(i11);
                    throw C8896dj.m48237b(sb3.toString(), null);
                }
                if (i11 >= 10 && i11 <= 13) {
                    if (!z10) {
                        if (i11 >= 12) {
                        }
                    }
                    if (true != z10) {
                    }
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 26);
                    sb4.append("Illegal AMR ");
                    sb4.append(str);
                    sb4.append(" frame type ");
                    sb4.append(i11);
                    throw C8896dj.m48237b(sb4.toString(), null);
                }
                i10 = z10 ? f56858q[i11] : f56857p[i11];
                this.f56865e = i10;
                this.f56866f = i10;
                int i12 = this.f56867g;
                if (i12 == -1) {
                    this.f56867g = i10;
                    i12 = i10;
                }
                if (i12 == i10) {
                    this.f56868h++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iMo49522d = this.f56872l.mo49522d(interfaceC8845c6, i10, true);
        if (iMo49522d == -1) {
            return -1;
        }
        int i13 = this.f56866f - iMo49522d;
        this.f56866f = i13;
        if (i13 > 0) {
            return 0;
        }
        this.f56872l.mo47479e(this.f56864d, 1, this.f56865e, 0, null);
        this.f56864d += 20000;
        return 0;
    }
}
