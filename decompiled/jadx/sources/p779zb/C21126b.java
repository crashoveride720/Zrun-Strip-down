package p779zb;

import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p754yb.C20585d;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: zb.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C21126b implements InterfaceC20589h {

    /* JADX INFO: renamed from: r */
    public static final int[] f102645r;

    /* JADX INFO: renamed from: u */
    public static final int f102648u;

    /* JADX INFO: renamed from: a */
    public final byte[] f102649a;

    /* JADX INFO: renamed from: b */
    public final int f102650b;

    /* JADX INFO: renamed from: c */
    public boolean f102651c;

    /* JADX INFO: renamed from: d */
    public long f102652d;

    /* JADX INFO: renamed from: e */
    public int f102653e;

    /* JADX INFO: renamed from: f */
    public int f102654f;

    /* JADX INFO: renamed from: g */
    public boolean f102655g;

    /* JADX INFO: renamed from: h */
    public long f102656h;

    /* JADX INFO: renamed from: i */
    public int f102657i;

    /* JADX INFO: renamed from: j */
    public int f102658j;

    /* JADX INFO: renamed from: k */
    public long f102659k;

    /* JADX INFO: renamed from: l */
    public InterfaceC20591j f102660l;

    /* JADX INFO: renamed from: m */
    public InterfaceC20606y f102661m;

    /* JADX INFO: renamed from: n */
    public InterfaceC20604w f102662n;

    /* JADX INFO: renamed from: o */
    public boolean f102663o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC20594m f102643p = new InterfaceC20594m() { // from class: zb.a
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C21126b.m98668b();
        }
    };

    /* JADX INFO: renamed from: q */
    public static final int[] f102644q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s */
    public static final byte[] f102646s = C15703m0.m80631h0("#!AMR\n");

    /* JADX INFO: renamed from: t */
    public static final byte[] f102647t = C15703m0.m80631h0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f102645r = iArr;
        f102648u = iArr[8];
    }

    public C21126b(int i10) {
        this.f102650b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f102649a = new byte[1];
        this.f102657i = -1;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m98668b() {
        return new InterfaceC20589h[]{new C21126b()};
    }

    /* JADX INFO: renamed from: d */
    public static int m98669d(int i10, long j10) {
        return (int) ((((long) (i10 * 8)) * 1000000) / j10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m98670o(InterfaceC20590i interfaceC20590i, byte[] bArr) throws IOException {
        interfaceC20590i.mo97090d();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC20590i.mo97096k(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f102652d = 0L;
        this.f102653e = 0;
        this.f102654f = 0;
        if (j10 != 0) {
            InterfaceC20604w interfaceC20604w = this.f102662n;
            if (interfaceC20604w instanceof C20585d) {
                this.f102659k = ((C20585d) interfaceC20604w).m97087g(j10);
                return;
            }
        }
        this.f102659k = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final void m98671c() {
        C15678a.m80396h(this.f102661m);
        C15703m0.m80634j(this.f102660l);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC20604w m98672e(long j10, boolean z10) {
        return new C20585d(j10, this.f102656h, m98669d(this.f102657i, 20000L), this.f102657i, z10);
    }

    /* JADX INFO: renamed from: f */
    public final int m98673f(int i10) throws C18798j2 {
        boolean zM98675k = m98675k(i10);
        boolean z10 = this.f102651c;
        if (zM98675k) {
            return z10 ? f102645r[i10] : f102644q[i10];
        }
        String str = z10 ? "WB" : "NB";
        StringBuilder sb2 = new StringBuilder(str.length() + 35);
        sb2.append("Illegal AMR ");
        sb2.append(str);
        sb2.append(" frame type ");
        sb2.append(i10);
        throw C18798j2.m91184a(sb2.toString(), null);
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f102660l = interfaceC20591j;
        this.f102661m = interfaceC20591j.mo9215l(0, 1);
        interfaceC20591j.mo9214j();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        m98671c();
        if (interfaceC20590i.getPosition() == 0 && !m98680q(interfaceC20590i)) {
            throw C18798j2.m91184a("Could not find AMR header.", null);
        }
        m98677m();
        int iM98681r = m98681r(interfaceC20590i);
        m98678n(interfaceC20590i.getLength(), iM98681r);
        return iM98681r;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        return m98680q(interfaceC20590i);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m98674j(int i10) {
        if (this.f102651c) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m98675k(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return m98676l(i10) || m98674j(i10);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m98676l(int i10) {
        if (this.f102651c) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m98677m() {
        if (this.f102663o) {
            return;
        }
        this.f102663o = true;
        boolean z10 = this.f102651c;
        this.f102661m.mo88149e(new C18822o1.b().m91474e0(z10 ? "audio/amr-wb" : "audio/3gpp").m91466W(f102648u).m91451H(1).m91475f0(z10 ? 16000 : 8000).m91448E());
    }

    /* JADX INFO: renamed from: n */
    public final void m98678n(long j10, int i10) {
        int i11;
        if (this.f102655g) {
            return;
        }
        int i12 = this.f102650b;
        if ((i12 & 1) == 0 || j10 == -1 || !((i11 = this.f102657i) == -1 || i11 == this.f102653e)) {
            InterfaceC20604w.b bVar = new InterfaceC20604w.b(-9223372036854775807L);
            this.f102662n = bVar;
            this.f102660l.mo9216u(bVar);
            this.f102655g = true;
            return;
        }
        if (this.f102658j >= 20 || i10 == -1) {
            InterfaceC20604w interfaceC20604wM98672e = m98672e(j10, (i12 & 2) != 0);
            this.f102662n = interfaceC20604wM98672e;
            this.f102660l.mo9216u(interfaceC20604wM98672e);
            this.f102655g = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public final int m98679p(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97096k(this.f102649a, 0, 1);
        byte b10 = this.f102649a[0];
        if ((b10 & CommandCode.COMMAND_CON_CALL) <= 0) {
            return m98673f((b10 >> 3) & 15);
        }
        StringBuilder sb2 = new StringBuilder(42);
        sb2.append("Invalid padding bits for frame header ");
        sb2.append((int) b10);
        throw C18798j2.m91184a(sb2.toString(), null);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m98680q(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArr = f102646s;
        if (m98670o(interfaceC20590i, bArr)) {
            this.f102651c = false;
            interfaceC20590i.mo97094i(bArr.length);
            return true;
        }
        byte[] bArr2 = f102647t;
        if (!m98670o(interfaceC20590i, bArr2)) {
            return false;
        }
        this.f102651c = true;
        interfaceC20590i.mo97094i(bArr2.length);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final int m98681r(InterfaceC20590i interfaceC20590i) throws IOException {
        if (this.f102654f == 0) {
            try {
                int iM98679p = m98679p(interfaceC20590i);
                this.f102653e = iM98679p;
                this.f102654f = iM98679p;
                if (this.f102657i == -1) {
                    this.f102656h = interfaceC20590i.getPosition();
                    this.f102657i = this.f102653e;
                }
                if (this.f102657i == this.f102653e) {
                    this.f102658j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iM97151f = this.f102661m.m97151f(interfaceC20590i, this.f102654f, true);
        if (iM97151f == -1) {
            return -1;
        }
        int i10 = this.f102654f - iM97151f;
        this.f102654f = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f102661m.mo88146b(this.f102659k + this.f102652d, 1, this.f102653e, 0, null);
        this.f102652d += 20000;
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    public C21126b() {
        this(0);
    }
}
