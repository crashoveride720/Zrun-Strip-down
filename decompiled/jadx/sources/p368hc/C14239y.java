package p368hc;

import com.qix.library.command.CommandCode;
import java.io.IOException;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p754yb.C20603v;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: hc.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C14239y {

    /* JADX INFO: renamed from: c */
    public boolean f78698c;

    /* JADX INFO: renamed from: d */
    public boolean f78699d;

    /* JADX INFO: renamed from: e */
    public boolean f78700e;

    /* JADX INFO: renamed from: a */
    public final C15697j0 f78696a = new C15697j0(0);

    /* JADX INFO: renamed from: f */
    public long f78701f = -9223372036854775807L;

    /* JADX INFO: renamed from: g */
    public long f78702g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f78703h = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78697b = new C15681b0();

    /* JADX INFO: renamed from: a */
    public static boolean m74870a(byte[] bArr) {
        return (bArr[0] & CommandCode.COMMAND_REQ_UPDATE_CON) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: l */
    public static long m74871l(C15681b0 c15681b0) {
        int iM80440e = c15681b0.m80440e();
        if (c15681b0.m80436a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c15681b0.m80445j(bArr, 0, 9);
        c15681b0.m80434P(iM80440e);
        if (m74870a(bArr)) {
            return m74872m(bArr);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: m */
    public static long m74872m(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: b */
    public final int m74873b(InterfaceC20590i interfaceC20590i) {
        this.f78697b.m80431M(C15703m0.f83827f);
        this.f78698c = true;
        interfaceC20590i.mo97090d();
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public long m74874c() {
        return this.f78703h;
    }

    /* JADX INFO: renamed from: d */
    public C15697j0 m74875d() {
        return this.f78696a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m74876e() {
        return this.f78698c;
    }

    /* JADX INFO: renamed from: f */
    public final int m74877f(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public int m74878g(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        if (!this.f78700e) {
            return m74881j(interfaceC20590i, c20603v);
        }
        if (this.f78702g == -9223372036854775807L) {
            return m74873b(interfaceC20590i);
        }
        if (!this.f78699d) {
            return m74879h(interfaceC20590i, c20603v);
        }
        long j10 = this.f78701f;
        if (j10 == -9223372036854775807L) {
            return m74873b(interfaceC20590i);
        }
        long jM80554b = this.f78696a.m80554b(this.f78702g) - this.f78696a.m80554b(j10);
        this.f78703h = jM80554b;
        if (jM80554b < 0) {
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Invalid duration: ");
            sb2.append(jM80554b);
            sb2.append(". Using TIME_UNSET instead.");
            C15710s.m80717i("PsDurationReader", sb2.toString());
            this.f78703h = -9223372036854775807L;
        }
        return m74873b(interfaceC20590i);
    }

    /* JADX INFO: renamed from: h */
    public final int m74879h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int iMin = (int) Math.min(20000L, interfaceC20590i.getLength());
        long j10 = 0;
        if (interfaceC20590i.getPosition() != j10) {
            c20603v.f101369a = j10;
            return 1;
        }
        this.f78697b.m80430L(iMin);
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97096k(this.f78697b.m80439d(), 0, iMin);
        this.f78701f = m74880i(this.f78697b);
        this.f78699d = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final long m74880i(C15681b0 c15681b0) {
        int iM80441f = c15681b0.m80441f();
        for (int iM80440e = c15681b0.m80440e(); iM80440e < iM80441f - 3; iM80440e++) {
            if (m74877f(c15681b0.m80439d(), iM80440e) == 442) {
                c15681b0.m80434P(iM80440e + 4);
                long jM74871l = m74871l(c15681b0);
                if (jM74871l != -9223372036854775807L) {
                    return jM74871l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: j */
    public final int m74881j(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        long length = interfaceC20590i.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (interfaceC20590i.getPosition() != j10) {
            c20603v.f101369a = j10;
            return 1;
        }
        this.f78697b.m80430L(iMin);
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97096k(this.f78697b.m80439d(), 0, iMin);
        this.f78702g = m74882k(this.f78697b);
        this.f78700e = true;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final long m74882k(C15681b0 c15681b0) {
        int iM80440e = c15681b0.m80440e();
        for (int iM80441f = c15681b0.m80441f() - 4; iM80441f >= iM80440e; iM80441f--) {
            if (m74877f(c15681b0.m80439d(), iM80441f) == 442) {
                c15681b0.m80434P(iM80441f + 4);
                long jM74871l = m74871l(c15681b0);
                if (jM74871l != -9223372036854775807L) {
                    return jM74871l;
                }
            }
        }
        return -9223372036854775807L;
    }
}
