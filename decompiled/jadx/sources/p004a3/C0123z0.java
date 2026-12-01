package p004a3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.C1072a;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import p273d3.AbstractC12952a0;
import p273d3.C12979o;
import p273d3.C12980o0;
import p273d3.C12988t;
import p273d3.InterfaceC12960e0;
import p273d3.InterfaceC12983q;
import p472m3.C15894r0;
import p567q2.C17549a0;
import p567q2.C17550b;
import p567q2.C17558f;
import p567q2.C17559f0;
import p631t2.C18598a;
import p631t2.C18616j;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18647z;
import p692w2.C19652f;
import p745y2.C20440k;
import p745y2.C20471p0;
import p745y2.C20507v2;
import p745y2.InterfaceC20513w3;
import p745y2.InterfaceC20518x3;
import p745y2.InterfaceC20527z2;

/* JADX INFO: renamed from: a3.z0 */
/* JADX INFO: loaded from: classes.dex */
public class C0123z0 extends AbstractC12952a0 implements InterfaceC20527z2 {

    /* JADX INFO: renamed from: J0 */
    public final Context f492J0;

    /* JADX INFO: renamed from: K0 */
    public final InterfaceC0120y.a f493K0;

    /* JADX INFO: renamed from: L0 */
    public final InterfaceC0122z f494L0;

    /* JADX INFO: renamed from: M0 */
    public final C12979o f495M0;

    /* JADX INFO: renamed from: N0 */
    public int f496N0;

    /* JADX INFO: renamed from: O0 */
    public boolean f497O0;

    /* JADX INFO: renamed from: P0 */
    public boolean f498P0;

    /* JADX INFO: renamed from: Q0 */
    public C1072a f499Q0;

    /* JADX INFO: renamed from: R0 */
    public C1072a f500R0;

    /* JADX INFO: renamed from: S0 */
    public long f501S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f502T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f503U0;

    /* JADX INFO: renamed from: V0 */
    public boolean f504V0;

    /* JADX INFO: renamed from: W0 */
    public int f505W0;

    /* JADX INFO: renamed from: X0 */
    public boolean f506X0;

    /* JADX INFO: renamed from: Y0 */
    public long f507Y0;

    /* JADX INFO: renamed from: a3.z0$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m659a(InterfaceC0122z interfaceC0122z, Object obj) {
            interfaceC0122z.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    /* JADX INFO: renamed from: a3.z0$c */
    public final class c implements InterfaceC0122z.d {
        public c() {
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: a */
        public void mo599a(Exception exc) {
            C18642w.m90340e("MediaCodecAudioRenderer", "Audio sink error", exc);
            C0123z0.this.f493K0.m582p(exc);
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: b */
        public void mo600b(long j10) {
            C0123z0.this.f493K0.m590x(j10);
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: c */
        public void mo601c(int i10, long j10, long j11) {
            C0123z0.this.f493K0.m592z(i10, j10, j11);
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: d */
        public void mo602d() {
            C0123z0.this.m652u2();
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: e */
        public void mo603e() {
            InterfaceC20513w3.a aVarM69919b1 = C0123z0.this.m69919b1();
            if (aVarM69919b1 != null) {
                aVarM69919b1.mo96783a();
            }
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: f */
        public void mo604f() {
            C0123z0.this.f504V0 = true;
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: g */
        public void mo605g() {
            InterfaceC20513w3.a aVarM69919b1 = C0123z0.this.m69919b1();
            if (aVarM69919b1 != null) {
                aVarM69919b1.mo96784b();
            }
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: h */
        public void mo606h() {
            C0123z0.this.m96437i0();
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: n */
        public void mo607n(InterfaceC0122z.a aVar) {
            C0123z0.this.f493K0.m584r(aVar);
        }

        @Override // p004a3.InterfaceC0122z.d
        /* JADX INFO: renamed from: o */
        public void mo608o(InterfaceC0122z.a aVar) {
            C0123z0.this.f493K0.m583q(aVar);
        }

        @Override // p004a3.InterfaceC0122z.d
        public void onAudioSessionIdChanged(int i10) {
            if (Build.VERSION.SDK_INT >= 35 && C0123z0.this.f495M0 != null) {
                C0123z0.this.f495M0.m70038e(i10);
            }
            C0123z0.this.f493K0.m581o(i10);
        }

        @Override // p004a3.InterfaceC0122z.d
        public void onSkipSilenceEnabledChanged(boolean z10) {
            C0123z0.this.f493K0.m591y(z10);
        }
    }

    public C0123z0(Context context, InterfaceC12983q.b bVar, InterfaceC12960e0 interfaceC12960e0, boolean z10, Handler handler, InterfaceC0120y interfaceC0120y, InterfaceC0122z interfaceC0122z, C12979o c12979o) {
        super(1, bVar, interfaceC12960e0, z10, 44100.0f);
        this.f492J0 = context.getApplicationContext();
        this.f494L0 = interfaceC0122z;
        this.f495M0 = c12979o;
        this.f505W0 = -1000;
        this.f493K0 = new InterfaceC0120y.a(handler, interfaceC0120y);
        this.f507Y0 = -9223372036854775807L;
        interfaceC0122z.mo454K(new c());
    }

    /* JADX INFO: renamed from: m2 */
    public static boolean m615m2(String str) {
        return false;
    }

    /* JADX INFO: renamed from: n2 */
    public static boolean m616n2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    /* JADX INFO: renamed from: o2 */
    public static boolean m617o2() {
        return false;
    }

    /* JADX INFO: renamed from: q2 */
    private int m618q2(C12988t c12988t, C1072a c1072a) {
        "OMX.google.raw.decoder".equals(c12988t.f73452a);
        return c1072a.f4705p;
    }

    /* JADX INFO: renamed from: s2 */
    public static List<C12988t> m619s2(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10, InterfaceC0122z interfaceC0122z) throws C12980o0.c {
        C12988t c12988tM70061r;
        if (c1072a.f4704o == null) {
            return AbstractC15407z.m79719C();
        }
        return (!interfaceC0122z.mo466b(c1072a) || (c12988tM70061r = C12980o0.m70061r()) == null) ? C12980o0.m70057n(interfaceC12960e0, c1072a, z10, false) : AbstractC15407z.m79720D(c12988tM70061r);
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: B */
    public void mo620B(C17559f0 c17559f0) {
        this.f494L0.mo445B(c17559f0);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: B1 */
    public boolean mo621B1(long j10, long j11, InterfaceC12983q interfaceC12983q, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C1072a c1072a) throws C20471p0 {
        C18598a.m90016e(byteBuffer);
        this.f507Y0 = -9223372036854775807L;
        if (this.f500R0 != null && (i11 & 2) != 0) {
            ((InterfaceC12983q) C18598a.m90016e(interfaceC12983q)).mo69969m(i10, false);
            return true;
        }
        if (z10) {
            if (interfaceC12983q != null) {
                interfaceC12983q.mo69969m(i10, false);
            }
            this.f73290A0.f100694f += i12;
            this.f494L0.mo484n();
            return true;
        }
        try {
            if (!this.f494L0.mo478k(byteBuffer, j12, i12)) {
                this.f507Y0 = j12;
                return false;
            }
            if (interfaceC12983q != null) {
                interfaceC12983q.mo69969m(i10, false);
            }
            this.f73290A0.f100693e += i12;
            return true;
        } catch (InterfaceC0122z.c e10) {
            throw m96422S(e10, this.f499Q0, e10.f485b, (!m69930j1() || m96424U().f101125a == 0) ? 5001 : 5004);
        } catch (InterfaceC0122z.f e11) {
            throw m96422S(e11, c1072a, e11.f490b, (!m69930j1() || m96424U().f101125a == 0) ? 5002 : 5003);
        }
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: G */
    public boolean mo622G() {
        boolean z10 = this.f504V0;
        this.f504V0 = false;
        return z10;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: G1 */
    public void mo623G1() throws C20471p0 {
        try {
            this.f494L0.mo480l();
            if (m69912W0() != -9223372036854775807L) {
                this.f507Y0 = m69912W0();
            }
        } catch (InterfaceC0122z.f e10) {
            throw m96422S(e10, e10.f491c, e10.f490b, m69930j1() ? 5003 : 5002);
        }
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: S0 */
    public float mo624S0(float f10, C1072a c1072a, C1072a[] c1072aArr) {
        int iMax = -1;
        for (C1072a c1072a2 : c1072aArr) {
            int i10 = c1072a2.f4680H;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: U0 */
    public List<C12988t> mo625U0(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10) throws C12980o0.c {
        return C12980o0.m70058o(m619s2(interfaceC12960e0, c1072a, z10, this.f494L0), c1072a);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: V0 */
    public long mo626V0(long j10, long j11, boolean z10) {
        boolean z11 = this.f507Y0 != -9223372036854775807L;
        if (!this.f506X0) {
            return (z11 || super.mo629a()) ? 1000000L : 10000L;
        }
        long jMo447D = this.f494L0.mo447D();
        if (!z11 || jMo447D == -9223372036854775807L) {
            return 10000L;
        }
        return Math.max(10000L, ((long) ((Math.min(jMo447D, this.f507Y0 - j10) / (mo634e() != null ? mo634e().f89444a : 1.0f)) / 2.0f)) - (C18643w0.m90371K0(m96423T().mo90077a()) - j11));
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: X0 */
    public InterfaceC12983q.a mo627X0(C12988t c12988t, C1072a c1072a, MediaCrypto mediaCrypto, float f10) {
        this.f496N0 = m645r2(c12988t, c1072a, m96429Z());
        this.f497O0 = m615m2(c12988t.f73452a);
        this.f498P0 = m616n2(c12988t.f73452a);
        MediaFormat mediaFormatM648t2 = m648t2(c1072a, c12988t.f73454c, this.f496N0, f10);
        this.f500R0 = (!"audio/raw".equals(c12988t.f73453b) || "audio/raw".equals(c1072a.f4704o)) ? null : c1072a;
        return InterfaceC12983q.a.m70076a(c12988t, mediaFormatM648t2, c1072a, mediaCrypto, this.f495M0);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: Z1 */
    public boolean mo628Z1(C1072a c1072a) {
        if (m96424U().f101125a != 0) {
            int iM642p2 = m642p2(c1072a);
            if ((iM642p2 & 512) != 0) {
                if (m96424U().f101125a == 2 || (iM642p2 & 1024) != 0) {
                    return true;
                }
                if (c1072a.f4682J == 0 && c1072a.f4683K == 0) {
                    return true;
                }
            }
        }
        return this.f494L0.mo466b(c1072a);
    }

    @Override // p273d3.AbstractC12952a0, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return super.mo629a() && this.f494L0.mo464a();
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: a2 */
    public int mo630a2(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a) throws C12980o0.c {
        int iM642p2;
        boolean z10;
        if (!C17549a0.m85623l(c1072a.f4704o)) {
            return InterfaceC20518x3.m96837o(0);
        }
        boolean z11 = true;
        boolean z12 = c1072a.f4688P != 0;
        boolean zM69865b2 = AbstractC12952a0.m69865b2(c1072a);
        int i10 = 8;
        if (!zM69865b2 || (z12 && C12980o0.m70061r() == null)) {
            iM642p2 = 0;
        } else {
            iM642p2 = m642p2(c1072a);
            if (this.f494L0.mo466b(c1072a)) {
                return InterfaceC20518x3.m96830F(4, 8, 32, iM642p2);
            }
        }
        if ((!"audio/raw".equals(c1072a.f4704o) || this.f494L0.mo466b(c1072a)) && this.f494L0.mo466b(C18643w0.m90415e0(2, c1072a.f4679G, c1072a.f4680H))) {
            List<C12988t> listM619s2 = m619s2(interfaceC12960e0, c1072a, false, this.f494L0);
            if (listM619s2.isEmpty()) {
                return InterfaceC20518x3.m96837o(1);
            }
            if (!zM69865b2) {
                return InterfaceC20518x3.m96837o(2);
            }
            C12988t c12988t = listM619s2.get(0);
            boolean zM70107p = c12988t.m70107p(c1072a);
            if (!zM70107p) {
                int i11 = 1;
                while (true) {
                    if (i11 >= listM619s2.size()) {
                        z10 = true;
                        z11 = zM70107p;
                        break;
                    }
                    C12988t c12988t2 = listM619s2.get(i11);
                    if (c12988t2.m70107p(c1072a)) {
                        z10 = false;
                        c12988t = c12988t2;
                        break;
                    }
                    i11++;
                }
            } else {
                z10 = true;
                z11 = zM70107p;
                break;
            }
            int i12 = z11 ? 4 : 3;
            if (z11 && c12988t.m70110s(c1072a)) {
                i10 = 16;
            }
            return InterfaceC20518x3.m96832M(i12, i10, 32, c12988t.f73459h ? 64 : 0, z10 ? 128 : 0, iM642p2);
        }
        return InterfaceC20518x3.m96837o(1);
    }

    @Override // p273d3.AbstractC12952a0, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        return this.f494L0.mo472h() || super.mo631c();
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: c1 */
    public void mo632c1(C19652f c19652f) {
        C1072a c1072a;
        if (Build.VERSION.SDK_INT < 29 || (c1072a = c19652f.f98243b) == null || !Objects.equals(c1072a.f4704o, "audio/opus") || !m69930j1()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c19652f.f98248g);
        int i10 = ((C1072a) C18598a.m90016e(c19652f.f98243b)).f4682J;
        if (byteBuffer.remaining() == 8) {
            this.f494L0.mo453J(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        this.f503U0 = true;
        this.f499Q0 = null;
        this.f507Y0 = -9223372036854775807L;
        try {
            this.f494L0.flush();
            try {
                super.mo633d0();
            } finally {
                this.f493K0.m587u(this.f73290A0);
            }
        } catch (Throwable th2) {
            try {
                super.mo633d0();
                throw th2;
            } finally {
                this.f493K0.m587u(this.f73290A0);
            }
        }
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: e */
    public C17559f0 mo634e() {
        return this.f494L0.mo469e();
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: e0 */
    public void mo635e0(boolean z10, boolean z11) throws C20471p0 {
        super.mo635e0(z10, z11);
        this.f493K0.m588v(this.f73290A0);
        boolean z12 = m96424U().f101126b;
        InterfaceC0122z interfaceC0122z = this.f494L0;
        if (z12) {
            interfaceC0122z.mo486o();
        } else {
            interfaceC0122z.mo476j();
        }
        this.f494L0.mo450G(m96428Y());
        this.f494L0.mo452I(m96423T());
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) throws C20471p0 {
        super.mo636g0(j10, z10);
        this.f494L0.flush();
        this.f501S0 = j10;
        this.f507Y0 = -9223372036854775807L;
        this.f504V0 = false;
        this.f502T0 = true;
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: h0 */
    public void mo637h0() {
        C12979o c12979o;
        this.f494L0.release();
        if (Build.VERSION.SDK_INT < 35 || (c12979o = this.f495M0) == null) {
            return;
        }
        c12979o.m70036c();
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: j0 */
    public void mo638j0() {
        this.f504V0 = false;
        this.f507Y0 = -9223372036854775807L;
        try {
            super.mo638j0();
        } finally {
            if (this.f503U0) {
                this.f503U0 = false;
                this.f494L0.reset();
            }
        }
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: k0 */
    public void mo639k0() {
        super.mo639k0();
        this.f494L0.play();
        this.f506X0 = true;
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: l0 */
    public void mo640l0() {
        m657x2();
        this.f506X0 = false;
        this.f494L0.pause();
        super.mo640l0();
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i, p745y2.C20503u3.b
    /* JADX INFO: renamed from: p */
    public void mo641p(int i10, Object obj) throws C20471p0 {
        if (i10 == 2) {
            this.f494L0.mo470f(((Float) C18598a.m90016e(obj)).floatValue());
            return;
        }
        if (i10 == 3) {
            this.f494L0.mo455M((C17550b) C18598a.m90016e((C17550b) obj));
            return;
        }
        if (i10 == 6) {
            this.f494L0.mo448E((C17558f) C18598a.m90016e((C17558f) obj));
            return;
        }
        if (i10 == 12) {
            b.m659a(this.f494L0, obj);
            return;
        }
        if (i10 == 16) {
            this.f505W0 = ((Integer) C18598a.m90016e(obj)).intValue();
            m655w2();
        } else if (i10 == 9) {
            this.f494L0.mo488p(((Boolean) C18598a.m90016e(obj)).booleanValue());
        } else if (i10 != 10) {
            super.mo641p(i10, obj);
        } else {
            m654v2(((Integer) C18598a.m90016e(obj)).intValue());
        }
    }

    /* JADX INFO: renamed from: p2 */
    public final int m642p2(C1072a c1072a) {
        C0092k c0092kMo446C = this.f494L0.mo446C(c1072a);
        if (!c0092kMo446C.f298a) {
            return 0;
        }
        int i10 = c0092kMo446C.f299b ? 1536 : 512;
        return c0092kMo446C.f300c ? i10 | 2048 : i10;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: q1 */
    public void mo643q1(Exception exc) {
        C18642w.m90340e("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f493K0.m580n(exc);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: r1 */
    public void mo644r1(String str, InterfaceC12983q.a aVar, long j10, long j11) {
        this.f493K0.m585s(str, j10, j11);
    }

    /* JADX INFO: renamed from: r2 */
    public int m645r2(C12988t c12988t, C1072a c1072a, C1072a[] c1072aArr) {
        int iM618q2 = m618q2(c12988t, c1072a);
        if (c1072aArr.length == 1) {
            return iM618q2;
        }
        for (C1072a c1072a2 : c1072aArr) {
            if (c12988t.m70098e(c1072a, c1072a2).f100711d != 0) {
                iM618q2 = Math.max(iM618q2, m618q2(c12988t, c1072a2));
            }
        }
        return iM618q2;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: s1 */
    public void mo646s1(String str) {
        this.f493K0.m586t(str);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: t1 */
    public C20440k mo647t1(C20507v2 c20507v2) throws C20471p0 {
        C1072a c1072a = (C1072a) C18598a.m90016e(c20507v2.f101089b);
        this.f499Q0 = c1072a;
        C20440k c20440kMo647t1 = super.mo647t1(c20507v2);
        this.f493K0.m589w(c1072a, c20440kMo647t1);
        return c20440kMo647t1;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: t2 */
    public MediaFormat m648t2(C1072a c1072a, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c1072a.f4679G);
        mediaFormat.setInteger("sample-rate", c1072a.f4680H);
        C18647z.m90497u(mediaFormat, c1072a.f4707r);
        C18647z.m90492p(mediaFormat, "max-input-size", i10);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f && !m617o2()) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if ("audio/ac4".equals(c1072a.f4704o)) {
            Pair<Integer, Integer> pairM90166v = C18616j.m90166v(c1072a);
            if (pairM90166v != null) {
                C18647z.m90492p(mediaFormat, "profile", ((Integer) pairM90166v.first).intValue());
                C18647z.m90492p(mediaFormat, MapBundleKey.MapObjKey.OBJ_LEVEL, ((Integer) pairM90166v.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        if (this.f494L0.mo456N(C18643w0.m90415e0(4, c1072a.f4679G, c1072a.f4680H)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f505W0));
        }
        return mediaFormat;
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: u */
    public long mo649u() {
        if (getState() == 2) {
            m657x2();
        }
        return this.f501S0;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: u0 */
    public C20440k mo650u0(C12988t c12988t, C1072a c1072a, C1072a c1072a2) {
        C20440k c20440kM70098e = c12988t.m70098e(c1072a, c1072a2);
        int i10 = c20440kM70098e.f100712e;
        if (m69931k1(c1072a2)) {
            i10 |= 32768;
        }
        if (m618q2(c12988t, c1072a2) > this.f496N0) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C20440k(c12988t.f73452a, c1072a, c1072a2, i11 != 0 ? 0 : c20440kM70098e.f100711d, i11);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: u1 */
    public void mo651u1(C1072a c1072a, MediaFormat mediaFormat) throws C20471p0 {
        int iM90409c0;
        int i10;
        C1072a c1072a2 = this.f500R0;
        int[] iArrM81279a = null;
        if (c1072a2 != null) {
            c1072a = c1072a2;
        } else if (m69896N0() != null) {
            C18598a.m90016e(mediaFormat);
            if ("audio/raw".equals(c1072a.f4704o)) {
                iM90409c0 = c1072a.f4681I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iM90409c0 = mediaFormat.getInteger("pcm-encoding");
            } else {
                iM90409c0 = mediaFormat.containsKey("v-bits-per-sample") ? C18643w0.m90409c0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            C1072a c1072aM5454P = new C1072a.b().m5489y0("audio/raw").m5483s0(iM90409c0).m5468d0(c1072a.f4682J).m5469e0(c1072a.f4683K).m5482r0(c1072a.f4701l).m5464Z(c1072a.f4702m).m5474j0(c1072a.f4690a).m5476l0(c1072a.f4691b).m5477m0(c1072a.f4692c).m5478n0(c1072a.f4693d).m5450A0(c1072a.f4694e).m5487w0(c1072a.f4695f).m5458T(mediaFormat.getInteger("channel-count")).m5490z0(mediaFormat.getInteger("sample-rate")).m5454P();
            if (this.f497O0 && c1072aM5454P.f4679G == 6 && (i10 = c1072a.f4679G) < 6) {
                iArrM81279a = new int[i10];
                for (int i11 = 0; i11 < c1072a.f4679G; i11++) {
                    iArrM81279a[i11] = i11;
                }
            } else if (this.f498P0) {
                iArrM81279a = C15894r0.m81279a(c1072aM5454P.f4679G);
            }
            c1072a = c1072aM5454P;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (!m69930j1() || m96424U().f101125a == 0) {
                    this.f494L0.mo449F(0);
                } else {
                    this.f494L0.mo449F(m96424U().f101125a);
                }
            }
            this.f494L0.mo451H(c1072a, 0, iArrM81279a);
        } catch (InterfaceC0122z.b e10) {
            throw m96421R(e10, e10.f483a, 5001);
        }
    }

    /* JADX INFO: renamed from: u2 */
    public void m652u2() {
        this.f502T0 = true;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: v1 */
    public void mo653v1(long j10) {
        this.f494L0.m598L(j10);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m654v2(int i10) {
        C12979o c12979o;
        this.f494L0.mo474i(i10);
        if (Build.VERSION.SDK_INT < 35 || (c12979o = this.f495M0) == null) {
            return;
        }
        c12979o.m70038e(i10);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m655w2() {
        InterfaceC12983q interfaceC12983qM69896N0 = m69896N0();
        if (interfaceC12983qM69896N0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f505W0));
            interfaceC12983qM69896N0.mo69960d(bundle);
        }
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: x1 */
    public void mo656x1() {
        super.mo656x1();
        this.f494L0.mo484n();
    }

    /* JADX INFO: renamed from: x2 */
    public final void m657x2() {
        long jMo482m = this.f494L0.mo482m(mo629a());
        if (jMo482m != Long.MIN_VALUE) {
            if (!this.f502T0) {
                jMo482m = Math.max(this.f501S0, jMo482m);
            }
            this.f501S0 = jMo482m;
            this.f502T0 = false;
        }
    }

    @Override // p745y2.AbstractC20428i, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: z */
    public InterfaceC20527z2 mo658z() {
        return this;
    }

    public C0123z0(Context context, InterfaceC12983q.b bVar, InterfaceC12960e0 interfaceC12960e0, boolean z10, Handler handler, InterfaceC0120y interfaceC0120y, InterfaceC0122z interfaceC0122z) {
        this(context, bVar, interfaceC12960e0, z10, handler, interfaceC0120y, interfaceC0122z, Build.VERSION.SDK_INT >= 35 ? new C12979o() : null);
    }
}
