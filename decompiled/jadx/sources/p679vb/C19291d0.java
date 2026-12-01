package p679vb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.List;
import kg.AbstractC15407z;
import p413jc.AbstractC14829o;
import p413jc.C14828n;
import p413jc.C14836v;
import p413jc.InterfaceC14826l;
import p413jc.InterfaceC14831q;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15713v;
import p456ld.C15714w;
import p456ld.InterfaceC15712u;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p640tb.C18833q2;
import p640tb.C18835r;
import p640tb.InterfaceC18754a3;
import p640tb.InterfaceC18872z2;
import p701wb.C19692g;
import p701wb.C19694i;

/* JADX INFO: renamed from: vb.d0 */
/* JADX INFO: loaded from: classes3.dex */
public class C19291d0 extends AbstractC14829o implements InterfaceC15712u {

    /* JADX INFO: renamed from: G0 */
    public final Context f97451G0;

    /* JADX INFO: renamed from: H0 */
    public final InterfaceC19313r.a f97452H0;

    /* JADX INFO: renamed from: I0 */
    public final InterfaceC19314s f97453I0;

    /* JADX INFO: renamed from: J0 */
    public int f97454J0;

    /* JADX INFO: renamed from: K0 */
    public boolean f97455K0;

    /* JADX INFO: renamed from: L0 */
    public C18822o1 f97456L0;

    /* JADX INFO: renamed from: M0 */
    public long f97457M0;

    /* JADX INFO: renamed from: N0 */
    public boolean f97458N0;

    /* JADX INFO: renamed from: O0 */
    public boolean f97459O0;

    /* JADX INFO: renamed from: P0 */
    public boolean f97460P0;

    /* JADX INFO: renamed from: Q0 */
    public boolean f97461Q0;

    /* JADX INFO: renamed from: R0 */
    public InterfaceC18872z2.a f97462R0;

    /* JADX INFO: renamed from: vb.d0$b */
    public final class b implements InterfaceC19314s.c {
        public b() {
        }

        @Override // p679vb.InterfaceC19314s.c
        /* JADX INFO: renamed from: a */
        public void mo93193a(Exception exc) {
            C15710s.m80712d("MediaCodecAudioRenderer", "Audio sink error", exc);
            C19291d0.this.f97452H0.m93296l(exc);
        }

        @Override // p679vb.InterfaceC19314s.c
        /* JADX INFO: renamed from: b */
        public void mo93194b(long j10) {
            C19291d0.this.f97452H0.m93302r(j10);
        }

        @Override // p679vb.InterfaceC19314s.c
        /* JADX INFO: renamed from: c */
        public void mo93195c(int i10, long j10, long j11) {
            C19291d0.this.f97452H0.m93304t(i10, j10, j11);
        }

        @Override // p679vb.InterfaceC19314s.c
        /* JADX INFO: renamed from: d */
        public void mo93196d() {
            C19291d0.this.m93190D1();
        }

        @Override // p679vb.InterfaceC19314s.c
        /* JADX INFO: renamed from: e */
        public void mo93197e() {
            if (C19291d0.this.f97462R0 != null) {
                C19291d0.this.f97462R0.mo91313a();
            }
        }

        @Override // p679vb.InterfaceC19314s.c
        /* JADX INFO: renamed from: f */
        public void mo93198f(long j10) {
            if (C19291d0.this.f97462R0 != null) {
                C19291d0.this.f97462R0.mo91314b(j10);
            }
        }

        @Override // p679vb.InterfaceC19314s.c
        public void onSkipSilenceEnabledChanged(boolean z10) {
            C19291d0.this.f97452H0.m93303s(z10);
        }
    }

    public C19291d0(Context context, InterfaceC14826l.b bVar, InterfaceC14831q interfaceC14831q, boolean z10, Handler handler, InterfaceC19313r interfaceC19313r, InterfaceC19314s interfaceC19314s) {
        super(1, bVar, interfaceC14831q, z10, 44100.0f);
        this.f97451G0 = context.getApplicationContext();
        this.f97453I0 = interfaceC19314s;
        this.f97452H0 = new InterfaceC19313r.a(handler, interfaceC19313r);
        interfaceC19314s.mo93321q(new b());
    }

    /* JADX INFO: renamed from: B1 */
    public static List<C14828n> m93183B1(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1, boolean z10, InterfaceC19314s interfaceC19314s) throws C14836v.c {
        C14828n c14828nM77080v;
        String str = c18822o1.f95614l;
        if (str == null) {
            return AbstractC15407z.m79719C();
        }
        if (interfaceC19314s.mo93306b(c18822o1) && (c14828nM77080v = C14836v.m77080v()) != null) {
            return AbstractC15407z.m79720D(c14828nM77080v);
        }
        List<C14828n> listMo77043a = interfaceC14831q.mo77043a(str, z10, false);
        String strM77071m = C14836v.m77071m(c18822o1);
        return strM77071m == null ? AbstractC15407z.m79735w(listMo77043a) : AbstractC15407z.m79731s().m79745k(listMo77043a).m79745k(interfaceC14831q.mo77043a(strM77071m, z10, false)).m79747m();
    }

    /* JADX INFO: renamed from: x1 */
    public static boolean m93186x1(String str) {
        if (C15703m0.f83822a >= 24 || !"OMX.SEC.aac.dec".equals(str) || !"samsung".equals(C15703m0.f83824c)) {
            return false;
        }
        String str2 = C15703m0.f83823b;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    /* JADX INFO: renamed from: y1 */
    public static boolean m93187y1() {
        if (C15703m0.f83822a != 23) {
            return false;
        }
        String str = C15703m0.f83825d;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: A0 */
    public List<C14828n> mo76968A0(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1, boolean z10) throws C14836v.c {
        return C14836v.m77079u(m93183B1(interfaceC14831q, c18822o1, z10, this.f97453I0), c18822o1);
    }

    /* JADX INFO: renamed from: A1 */
    public int m93188A1(C14828n c14828n, C18822o1 c18822o1, C18822o1[] c18822o1Arr) {
        int iM93192z1 = m93192z1(c14828n, c18822o1);
        if (c18822o1Arr.length == 1) {
            return iM93192z1;
        }
        for (C18822o1 c18822o2 : c18822o1Arr) {
            if (c14828n.m76944e(c18822o1, c18822o2).f98384d != 0) {
                iM93192z1 = Math.max(iM93192z1, m93192z1(c14828n, c18822o2));
            }
        }
        return iM93192z1;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: C0 */
    public InterfaceC14826l.a mo76970C0(C14828n c14828n, C18822o1 c18822o1, MediaCrypto mediaCrypto, float f10) {
        this.f97454J0 = m93188A1(c14828n, c18822o1, m91085L());
        this.f97455K0 = m93186x1(c14828n.f80788a);
        MediaFormat mediaFormatM93189C1 = m93189C1(c18822o1, c14828n.f80790c, this.f97454J0, f10);
        this.f97456L0 = (!"audio/raw".equals(c14828n.f80789b) || "audio/raw".equals(c18822o1.f95614l)) ? null : c18822o1;
        return InterfaceC14826l.a.m76924a(c14828n, mediaFormatM93189C1, c18822o1, mediaCrypto);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: C1 */
    public MediaFormat m93189C1(C18822o1 c18822o1, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c18822o1.f95627y);
        mediaFormat.setInteger("sample-rate", c18822o1.f95628z);
        C15713v.m80727e(mediaFormat, c18822o1.f95616n);
        C15713v.m80726d(mediaFormat, "max-input-size", i10);
        int i11 = C15703m0.f83822a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f && !m93187y1()) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (i11 <= 28 && "audio/ac4".equals(c18822o1.f95614l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.f97453I0.mo93308d(C15703m0.m80613X(4, c18822o1.f95627y, c18822o1.f95628z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: D1 */
    public void m93190D1() {
        this.f97459O0 = true;
    }

    /* JADX INFO: renamed from: E1 */
    public final void m93191E1() {
        long jMo93317m = this.f97453I0.mo93317m(mo45233a());
        if (jMo93317m != Long.MIN_VALUE) {
            if (!this.f97459O0) {
                jMo93317m = Math.max(this.f97457M0, jMo93317m);
            }
            this.f97457M0 = jMo93317m;
            this.f97459O0 = false;
        }
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: N */
    public void mo45227N() {
        this.f97460P0 = true;
        try {
            this.f97453I0.flush();
            try {
                super.mo45227N();
            } finally {
                this.f97452H0.m93299o(this.f80803B0);
            }
        } catch (Throwable th2) {
            try {
                super.mo45227N();
                throw th2;
            } finally {
                this.f97452H0.m93299o(this.f80803B0);
            }
        }
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: O */
    public void mo76979O(boolean z10, boolean z11) throws C18835r {
        super.mo76979O(z10, z11);
        this.f97452H0.m93300p(this.f80803B0);
        boolean z12 = m91081H().f95280a;
        InterfaceC19314s interfaceC19314s = this.f97453I0;
        if (z12) {
            interfaceC19314s.mo93319o();
        } else {
            interfaceC19314s.mo93314j();
        }
        this.f97453I0.mo93307c(m91084K());
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: P */
    public void mo45228P(long j10, boolean z10) throws C18835r {
        super.mo45228P(j10, z10);
        boolean z11 = this.f97461Q0;
        InterfaceC19314s interfaceC19314s = this.f97453I0;
        if (z11) {
            interfaceC19314s.mo93322r();
        } else {
            interfaceC19314s.flush();
        }
        this.f97457M0 = j10;
        this.f97458N0 = true;
        this.f97459O0 = true;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: P0 */
    public void mo76981P0(Exception exc) {
        C15710s.m80712d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f97452H0.m93295k(exc);
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: Q */
    public void mo76982Q() {
        try {
            super.mo76982Q();
        } finally {
            if (this.f97460P0) {
                this.f97460P0 = false;
                this.f97453I0.reset();
            }
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: Q0 */
    public void mo76983Q0(String str, InterfaceC14826l.a aVar, long j10, long j11) {
        this.f97452H0.m93297m(str, j10, j11);
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: R */
    public void mo76984R() {
        super.mo76984R();
        this.f97453I0.play();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: R0 */
    public void mo76985R0(String str) {
        this.f97452H0.m93298n(str);
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: S */
    public void mo76986S() {
        m93191E1();
        this.f97453I0.pause();
        super.mo76986S();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: S0 */
    public C19694i mo76987S0(C18827p1 c18827p1) throws C18835r {
        C19694i c19694iMo76987S0 = super.mo76987S0(c18827p1);
        this.f97452H0.m93301q(c18827p1.f95686b, c19694iMo76987S0);
        return c19694iMo76987S0;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: T0 */
    public void mo76988T0(C18822o1 c18822o1, MediaFormat mediaFormat) throws C18835r {
        int iM80612W;
        int i10;
        C18822o1 c18822o2 = this.f97456L0;
        int[] iArr = null;
        if (c18822o2 != null) {
            c18822o1 = c18822o2;
        } else if (m77032v0() != null) {
            if ("audio/raw".equals(c18822o1.f95614l)) {
                iM80612W = c18822o1.f95597A;
            } else if (C15703m0.f83822a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iM80612W = mediaFormat.containsKey("v-bits-per-sample") ? C15703m0.m80612W(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iM80612W = mediaFormat.getInteger("pcm-encoding");
            }
            C18822o1 c18822o1M91448E = new C18822o1.b().m91474e0("audio/raw").m91468Y(iM80612W).m91457N(c18822o1.f95598B).m91458O(c18822o1.f95599C).m91451H(mediaFormat.getInteger("channel-count")).m91475f0(mediaFormat.getInteger("sample-rate")).m91448E();
            if (this.f97455K0 && c18822o1M91448E.f95627y == 6 && (i10 = c18822o1.f95627y) < 6) {
                iArr = new int[i10];
                for (int i11 = 0; i11 < c18822o1.f95627y; i11++) {
                    iArr[i11] = i11;
                }
            }
            c18822o1 = c18822o1M91448E;
        }
        try {
            this.f97453I0.mo93323s(c18822o1, 0, iArr);
        } catch (InterfaceC19314s.a e10) {
            throw m91079F(e10, e10.f97585a, 5001);
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: V0 */
    public void mo76990V0() {
        super.mo76990V0();
        this.f97453I0.mo93318n();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: W0 */
    public void mo76991W0(C19692g c19692g) {
        if (!this.f97458N0 || c19692g.m94173m()) {
            return;
        }
        if (Math.abs(c19692g.f98373e - this.f97457M0) > 500000) {
            this.f97457M0 = c19692g.f98373e;
        }
        this.f97458N0 = false;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: Y0 */
    public boolean mo76995Y0(long j10, long j11, InterfaceC14826l interfaceC14826l, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C18822o1 c18822o1) throws C18835r {
        C15678a.m80393e(byteBuffer);
        if (this.f97456L0 != null && (i11 & 2) != 0) {
            ((InterfaceC14826l) C15678a.m80393e(interfaceC14826l)).mo76865m(i10, false);
            return true;
        }
        if (z10) {
            if (interfaceC14826l != null) {
                interfaceC14826l.mo76865m(i10, false);
            }
            this.f80803B0.f98363f += i12;
            this.f97453I0.mo93318n();
            return true;
        }
        try {
            if (!this.f97453I0.mo93315k(byteBuffer, j12, i12)) {
                return false;
            }
            if (interfaceC14826l != null) {
                interfaceC14826l.mo76865m(i10, false);
            }
            this.f80803B0.f98362e += i12;
            return true;
        } catch (InterfaceC19314s.b e10) {
            throw m91080G(e10, e10.f97588c, e10.f97587b, 5001);
        } catch (InterfaceC19314s.e e11) {
            throw m91080G(e11, c18822o1, e11.f97592b, 5002);
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: Z */
    public C19694i mo76996Z(C14828n c14828n, C18822o1 c18822o1, C18822o1 c18822o2) {
        C19694i c19694iM76944e = c14828n.m76944e(c18822o1, c18822o2);
        int i10 = c19694iM76944e.f98385e;
        if (m93192z1(c14828n, c18822o2) > this.f97454J0) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C19694i(c14828n.f80788a, c18822o1, c18822o2, i11 != 0 ? 0 : c19694iM76944e.f98384d, i11);
    }

    @Override // p413jc.AbstractC14829o, p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: a */
    public boolean mo45233a() {
        return super.mo45233a() && this.f97453I0.mo93305a();
    }

    @Override // p413jc.AbstractC14829o, p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: c */
    public boolean mo45237c() {
        return this.f97453I0.mo93312h() || super.mo45237c();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: d1 */
    public void mo77002d1() throws C18835r {
        try {
            this.f97453I0.mo93316l();
        } catch (InterfaceC19314s.e e10) {
            throw m91080G(e10, e10.f97593c, e10.f97592b, 5002);
        }
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: e */
    public C18833q2 mo80500e() {
        return this.f97453I0.mo93309e();
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: g */
    public void mo80501g(C18833q2 c18833q2) {
        this.f97453I0.mo93311g(c18833q2);
    }

    @Override // p640tb.InterfaceC18872z2, p640tb.InterfaceC18754a3
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p640tb.AbstractC18775f, p640tb.C18852u2.b
    /* JADX INFO: renamed from: p */
    public void mo81523p(int i10, Object obj) throws C18835r {
        if (i10 == 2) {
            this.f97453I0.mo93310f(((Float) obj).floatValue());
            return;
        }
        if (i10 == 3) {
            this.f97453I0.mo93324t((C19292e) obj);
            return;
        }
        if (i10 == 6) {
            this.f97453I0.mo93325u((C19317v) obj);
            return;
        }
        switch (i10) {
            case 9:
                this.f97453I0.mo93320p(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f97453I0.mo93313i(((Integer) obj).intValue());
                break;
            case 11:
                this.f97462R0 = (InterfaceC18872z2.a) obj;
                break;
            default:
                super.mo81523p(i10, obj);
                break;
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: p1 */
    public boolean mo77021p1(C18822o1 c18822o1) {
        return this.f97453I0.mo93306b(c18822o1);
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: q1 */
    public int mo77023q1(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1) throws C14836v.c {
        boolean z10;
        if (!C15714w.m80739l(c18822o1.f95614l)) {
            return InterfaceC18754a3.m90928o(0);
        }
        int i10 = C15703m0.f83822a >= 21 ? 32 : 0;
        boolean z11 = true;
        boolean z12 = c18822o1.f95601E != 0;
        boolean zM76967r1 = AbstractC14829o.m76967r1(c18822o1);
        int i11 = 8;
        if (zM76967r1 && this.f97453I0.mo93306b(c18822o1) && (!z12 || C14836v.m77080v() != null)) {
            return InterfaceC18754a3.m90923E(4, 8, i10);
        }
        if ((!"audio/raw".equals(c18822o1.f95614l) || this.f97453I0.mo93306b(c18822o1)) && this.f97453I0.mo93306b(C15703m0.m80613X(2, c18822o1.f95627y, c18822o1.f95628z))) {
            List<C14828n> listM93183B1 = m93183B1(interfaceC14831q, c18822o1, false, this.f97453I0);
            if (listM93183B1.isEmpty()) {
                return InterfaceC18754a3.m90928o(1);
            }
            if (!zM76967r1) {
                return InterfaceC18754a3.m90928o(2);
            }
            C14828n c14828n = listM93183B1.get(0);
            boolean zM76949m = c14828n.m76949m(c18822o1);
            if (!zM76949m) {
                int i12 = 1;
                while (true) {
                    if (i12 >= listM93183B1.size()) {
                        z10 = true;
                        z11 = zM76949m;
                        break;
                    }
                    C14828n c14828n2 = listM93183B1.get(i12);
                    if (c14828n2.m76949m(c18822o1)) {
                        z10 = false;
                        c14828n = c14828n2;
                        break;
                    }
                    i12++;
                }
            } else {
                z10 = true;
                z11 = zM76949m;
                break;
            }
            int i13 = z11 ? 4 : 3;
            if (z11 && c14828n.m76952p(c18822o1)) {
                i11 = 16;
            }
            return InterfaceC18754a3.m90925l(i13, i11, i10, c14828n.f80795h ? 64 : 0, z10 ? 128 : 0);
        }
        return InterfaceC18754a3.m90928o(1);
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: u */
    public long mo80502u() {
        if (getState() == 2) {
            m93191E1();
        }
        return this.f97457M0;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: y0 */
    public float mo77036y0(float f10, C18822o1 c18822o1, C18822o1[] c18822o1Arr) {
        int iMax = -1;
        for (C18822o1 c18822o2 : c18822o1Arr) {
            int i10 = c18822o2.f95628z;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // p640tb.AbstractC18775f, p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: z */
    public InterfaceC15712u mo91098z() {
        return this;
    }

    /* JADX INFO: renamed from: z1 */
    public final int m93192z1(C14828n c14828n, C18822o1 c18822o1) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(c14828n.f80788a) || (i10 = C15703m0.f83822a) >= 24 || (i10 == 23 && C15703m0.m80651r0(this.f97451G0))) {
            return c18822o1.f95615m;
        }
        return -1;
    }
}
