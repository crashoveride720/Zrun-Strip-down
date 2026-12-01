package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.http2.C16892b;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4008v {

    /* JADX INFO: renamed from: a */
    public final InputStream f20046a;

    /* JADX INFO: renamed from: b */
    public final int f20047b;

    /* JADX INFO: renamed from: c */
    public final byte[][] f20048c = new byte[11][];

    public C4008v(int i10, AbstractC4004t1 abstractC4004t1) {
        this.f20046a = abstractC4004t1;
        this.f20047b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC3953d m17359a() throws IOException {
        int i10 = this.f20046a.read();
        if (i10 == -1) {
            return null;
        }
        InputStream inputStream = this.f20046a;
        if (inputStream instanceof C3995q1) {
            C3995q1 c3995q1 = (C3995q1) inputStream;
            c3995q1.f20031f = false;
            c3995q1.m17348c();
        }
        int iM17324b = C3968i.m17324b(i10, this.f20046a);
        boolean z10 = (i10 & 32) != 0;
        int iM17321a = C3968i.m17321a(this.f20047b, this.f20046a);
        if (iM17321a < 0) {
            if (!z10) {
                C2923a0.m12816a("indefinite-length primitive encoding encountered");
                return null;
            }
            C4008v c4008v = new C4008v(this.f20047b, new C3995q1(this.f20047b, this.f20046a));
            if ((i10 & 64) != 0) {
                return new C4018z(iM17324b, c4008v);
            }
            if ((i10 & 128) != 0) {
                return new C3969i0(true, iM17324b, c4008v);
            }
            if (iM17324b == 4) {
                return new C3951c0(c4008v);
            }
            if (iM17324b == 8) {
                return new C3987o0(c4008v);
            }
            if (iM17324b == 16) {
                return new C3957e0(c4008v);
            }
            if (iM17324b == 17) {
                return new C3963g0(c4008v);
            }
            StringBuilder sbM17285a = C3930a.m17285a("unknown BER object encountered: 0x");
            sbM17285a.append(Integer.toHexString(iM17324b));
            throw new C3962g(sbM17285a.toString());
        }
        C3988o1 c3988o1 = new C3988o1(iM17321a, this.f20046a);
        if ((i10 & 64) != 0) {
            return new C3975k0(z10, iM17324b, c3988o1.m17340c());
        }
        if ((i10 & 128) != 0) {
            return new C3969i0(z10, iM17324b, new C4008v(C4007u1.m17357a(c3988o1), c3988o1));
        }
        if (!z10) {
            if (iM17324b == 4) {
                return new C4011w0(c3988o1);
            }
            try {
                return C3968i.m17323a(iM17324b, c3988o1, this.f20048c);
            } catch (IllegalArgumentException e10) {
                throw new C3962g("corrupted stream detected", e10);
            }
        }
        if (iM17324b == 4) {
            return new C3951c0(new C4008v(C4007u1.m17357a(c3988o1), c3988o1));
        }
        if (iM17324b == 8) {
            return new C3987o0(new C4008v(C4007u1.m17357a(c3988o1), c3988o1));
        }
        if (iM17324b == 16) {
            return new C3946a1(new C4008v(C4007u1.m17357a(c3988o1), c3988o1));
        }
        if (iM17324b == 17) {
            return new C3952c1(new C4008v(C4007u1.m17357a(c3988o1), c3988o1));
        }
        C16892b.m84294a("unknown tag ", iM17324b, " encountered");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C3956e m17361b() throws IOException {
        C3956e c3956e = new C3956e();
        while (true) {
            InterfaceC3953d interfaceC3953dM17359a = m17359a();
            if (interfaceC3953dM17359a == null) {
                return c3956e;
            }
            c3956e.f19980a.addElement(interfaceC3953dM17359a instanceof InterfaceC3991p1 ? ((InterfaceC3991p1) interfaceC3953dM17359a).mo17311a() : interfaceC3953dM17359a.mo17312c());
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC4010w m17360a(boolean z10, int i10) throws IOException {
        if (!z10) {
            return new C3958e1(false, i10, new C4009v0(((C3988o1) this.f20046a).m17340c()));
        }
        C3956e c3956eM17361b = m17361b();
        if (this.f20046a instanceof C3995q1) {
            if (c3956eM17361b.f19980a.size() == 1) {
                return new C3966h0(true, i10, c3956eM17361b.m17320a(0));
            }
            C3954d0 c3954d0 = C3945a0.f19963a;
            if (c3956eM17361b.f19980a.size() >= 1) {
                c3954d0 = new C3954d0(c3956eM17361b);
            }
            return new C3966h0(false, i10, c3954d0);
        }
        if (c3956eM17361b.f19980a.size() == 1) {
            return new C3958e1(true, i10, c3956eM17361b.m17320a(0));
        }
        InterfaceC3953d c3979l1 = C3990p0.f20022a;
        if (c3956eM17361b.f19980a.size() >= 1) {
            c3979l1 = new C3979l1(c3956eM17361b);
        }
        return new C3958e1(false, i10, c3979l1);
    }
}
