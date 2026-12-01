package p273d3;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.common.C1072a;
import com.android.mltcode.paycertification.utils.Constant;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p004a3.C0069a1;
import p025b3.C1475b0;
import p025b3.InterfaceC1496m;
import p321f3.InterfaceC13505c0;
import p472m3.C15874h0;
import p567q2.C17562h;
import p631t2.C18598a;
import p631t2.C18625n0;
import p631t2.C18633r0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p692w2.C19652f;
import p692w2.InterfaceC19648b;
import p745y2.AbstractC20428i;
import p745y2.C20434j;
import p745y2.C20440k;
import p745y2.C20471p0;
import p745y2.C20507v2;
import p745y2.InterfaceC20513w3;
import p771z2.C20942a4;

/* JADX INFO: renamed from: d3.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12952a0 extends AbstractC20428i {

    /* JADX INFO: renamed from: I0 */
    public static final byte[] f73288I0 = {0, 0, 1, 103, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REQ_UPDATE, 11, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_CON_NEW_AI_RECORD, 0, 0, 1, 104, -50, 15, 19, CommandCode.COMMAND_SET_REAL_SYNCH, 0, 0, 1, 101, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_CON_UPGRADE, 13, -50, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SET_TEST_MODE, 0, 47, -65, CommandCode.COMMAND_SET_PUSH_DIAL, 49, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, 93, 120};

    /* JADX INFO: renamed from: A */
    public final MediaCodec.BufferInfo f73289A;

    /* JADX INFO: renamed from: A0 */
    public C20434j f73290A0;

    /* JADX INFO: renamed from: B */
    public final ArrayDeque<e> f73291B;

    /* JADX INFO: renamed from: B0 */
    public e f73292B0;

    /* JADX INFO: renamed from: C */
    public final C0069a1 f73293C;

    /* JADX INFO: renamed from: C0 */
    public long f73294C0;

    /* JADX INFO: renamed from: D */
    public C1072a f73295D;

    /* JADX INFO: renamed from: D0 */
    public boolean f73296D0;

    /* JADX INFO: renamed from: E */
    public C1072a f73297E;

    /* JADX INFO: renamed from: E0 */
    public boolean f73298E0;

    /* JADX INFO: renamed from: F */
    public InterfaceC1496m f73299F;

    /* JADX INFO: renamed from: F0 */
    public boolean f73300F0;

    /* JADX INFO: renamed from: G */
    public InterfaceC1496m f73301G;

    /* JADX INFO: renamed from: G0 */
    public long f73302G0;

    /* JADX INFO: renamed from: H */
    public InterfaceC20513w3.a f73303H;

    /* JADX INFO: renamed from: H0 */
    public long f73304H0;

    /* JADX INFO: renamed from: I */
    public MediaCrypto f73305I;

    /* JADX INFO: renamed from: J */
    public long f73306J;

    /* JADX INFO: renamed from: K */
    public float f73307K;

    /* JADX INFO: renamed from: L */
    public float f73308L;

    /* JADX INFO: renamed from: M */
    public InterfaceC12983q f73309M;

    /* JADX INFO: renamed from: N */
    public C1072a f73310N;

    /* JADX INFO: renamed from: O */
    public MediaFormat f73311O;

    /* JADX INFO: renamed from: P */
    public boolean f73312P;

    /* JADX INFO: renamed from: Q */
    public float f73313Q;

    /* JADX INFO: renamed from: R */
    public ArrayDeque<C12988t> f73314R;

    /* JADX INFO: renamed from: S */
    public c f73315S;

    /* JADX INFO: renamed from: T */
    public C12988t f73316T;

    /* JADX INFO: renamed from: U */
    public int f73317U;

    /* JADX INFO: renamed from: V */
    public boolean f73318V;

    /* JADX INFO: renamed from: W */
    public boolean f73319W;

    /* JADX INFO: renamed from: X */
    public boolean f73320X;

    /* JADX INFO: renamed from: Y */
    public boolean f73321Y;

    /* JADX INFO: renamed from: Z */
    public boolean f73322Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f73323a0;

    /* JADX INFO: renamed from: b0 */
    public long f73324b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f73325c0;

    /* JADX INFO: renamed from: d0 */
    public long f73326d0;

    /* JADX INFO: renamed from: e0 */
    public int f73327e0;

    /* JADX INFO: renamed from: f0 */
    public int f73328f0;

    /* JADX INFO: renamed from: g0 */
    public ByteBuffer f73329g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f73330h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f73331i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f73332j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f73333k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f73334l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f73335m0;

    /* JADX INFO: renamed from: n0 */
    public int f73336n0;

    /* JADX INFO: renamed from: o0 */
    public int f73337o0;

    /* JADX INFO: renamed from: p0 */
    public int f73338p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f73339q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f73340r0;

    /* JADX INFO: renamed from: s */
    public final InterfaceC12983q.b f73341s;

    /* JADX INFO: renamed from: s0 */
    public boolean f73342s0;

    /* JADX INFO: renamed from: t */
    public final InterfaceC12960e0 f73343t;

    /* JADX INFO: renamed from: t0 */
    public long f73344t0;

    /* JADX INFO: renamed from: u */
    public final boolean f73345u;

    /* JADX INFO: renamed from: u0 */
    public long f73346u0;

    /* JADX INFO: renamed from: v */
    public final float f73347v;

    /* JADX INFO: renamed from: v0 */
    public boolean f73348v0;

    /* JADX INFO: renamed from: w */
    public final C19652f f73349w;

    /* JADX INFO: renamed from: w0 */
    public boolean f73350w0;

    /* JADX INFO: renamed from: x */
    public final C19652f f73351x;

    /* JADX INFO: renamed from: x0 */
    public boolean f73352x0;

    /* JADX INFO: renamed from: y */
    public final C19652f f73353y;

    /* JADX INFO: renamed from: y0 */
    public boolean f73354y0;

    /* JADX INFO: renamed from: z */
    public final C12967i f73355z;

    /* JADX INFO: renamed from: z0 */
    public C20471p0 f73356z0;

    /* JADX INFO: renamed from: d3.a0$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m69944a(InterfaceC12983q.a aVar, C20942a4 c20942a4) {
            LogSessionId logSessionIdM98145a = c20942a4.m98145a();
            if (logSessionIdM98145a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f73440b.setString("log-session-id", logSessionIdM98145a.getStringId());
        }
    }

    /* JADX INFO: renamed from: d3.a0$d */
    public final class d implements InterfaceC12983q.c {
        public d() {
        }

        @Override // p273d3.InterfaceC12983q.c
        /* JADX INFO: renamed from: a */
        public void mo69948a() {
            if (AbstractC12952a0.this.f73303H != null) {
                AbstractC12952a0.this.f73303H.mo96783a();
            }
        }

        @Override // p273d3.InterfaceC12983q.c
        /* JADX INFO: renamed from: b */
        public void mo69949b() {
            if (AbstractC12952a0.this.f73303H != null) {
                AbstractC12952a0.this.f73303H.mo96783a();
            }
        }
    }

    /* JADX INFO: renamed from: d3.a0$e */
    public static final class e {

        /* JADX INFO: renamed from: e */
        public static final e f73363e = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a */
        public final long f73364a;

        /* JADX INFO: renamed from: b */
        public final long f73365b;

        /* JADX INFO: renamed from: c */
        public final long f73366c;

        /* JADX INFO: renamed from: d */
        public final C18625n0<C1072a> f73367d = new C18625n0<>();

        public e(long j10, long j11, long j12) {
            this.f73364a = j10;
            this.f73365b = j11;
            this.f73366c = j12;
        }
    }

    public AbstractC12952a0(int i10, InterfaceC12983q.b bVar, InterfaceC12960e0 interfaceC12960e0, boolean z10, float f10) {
        super(i10);
        this.f73341s = bVar;
        this.f73343t = (InterfaceC12960e0) C18598a.m90016e(interfaceC12960e0);
        this.f73345u = z10;
        this.f73347v = f10;
        this.f73349w = C19652f.m94055w();
        this.f73351x = new C19652f(0);
        this.f73353y = new C19652f(2);
        C12967i c12967i = new C12967i();
        this.f73355z = c12967i;
        this.f73289A = new MediaCodec.BufferInfo();
        this.f73307K = 1.0f;
        this.f73308L = 1.0f;
        this.f73306J = -9223372036854775807L;
        this.f73291B = new ArrayDeque<>();
        this.f73292B0 = e.f73363e;
        c12967i.m94057t(0);
        c12967i.f98245d.order(ByteOrder.nativeOrder());
        this.f73293C = new C0069a1();
        this.f73313Q = -1.0f;
        this.f73317U = 0;
        this.f73336n0 = 0;
        this.f73327e0 = -1;
        this.f73328f0 = -1;
        this.f73326d0 = -9223372036854775807L;
        this.f73344t0 = -9223372036854775807L;
        this.f73346u0 = -9223372036854775807L;
        this.f73294C0 = -9223372036854775807L;
        this.f73324b0 = -9223372036854775807L;
        this.f73337o0 = 0;
        this.f73338p0 = 0;
        this.f73290A0 = new C20434j();
        this.f73302G0 = -9223372036854775807L;
        this.f73304H0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b2 */
    public static boolean m69865b2(C1072a c1072a) {
        int i10 = c1072a.f4688P;
        return i10 == 0 || i10 == 2;
    }

    /* JADX INFO: renamed from: m1 */
    public static boolean m69866m1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m69868w0(String str) {
        return false;
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m69869x0(String str) {
        return false;
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m69870y0(C12988t c12988t) {
        String str = c12988t.f73452a;
        if (Build.VERSION.SDK_INT > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && c12988t.f73458g;
        }
        return true;
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m69871z0(String str) {
        return Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: A0 */
    public C12987s mo69872A0(Throwable th2, C12988t c12988t) {
        return new C12987s(th2, c12988t);
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: A1 */
    public final void m69873A1() throws C20471p0 {
        int i10 = this.f73338p0;
        if (i10 == 1) {
            m69888J0();
            return;
        }
        if (i10 == 2) {
            m69888J0();
            m69924e2();
        } else if (i10 == 3) {
            m69880E1();
        } else {
            this.f73350w0 = true;
            mo623G1();
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m69874B0() {
        this.f73332j0 = false;
        m69885H1();
    }

    /* JADX INFO: renamed from: B1 */
    public abstract boolean mo621B1(long j10, long j11, InterfaceC12983q interfaceC12983q, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C1072a c1072a) throws C20471p0;

    /* JADX INFO: renamed from: C0 */
    public final boolean m69875C0() {
        if (this.f73339q0) {
            this.f73337o0 = 1;
            if (this.f73319W) {
                this.f73338p0 = 3;
                return false;
            }
            this.f73338p0 = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m69876C1() {
        this.f73342s0 = true;
        MediaFormat mediaFormatMo69958b = ((InterfaceC12983q) C18598a.m90016e(this.f73309M)).mo69958b();
        if (this.f73317U != 0 && mediaFormatMo69958b.getInteger("width") == 32 && mediaFormatMo69958b.getInteger("height") == 32) {
            this.f73322Z = true;
        } else {
            this.f73311O = mediaFormatMo69958b;
            this.f73312P = true;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m69877D0() throws C20471p0 {
        if (!this.f73339q0) {
            m69880E1();
        } else {
            this.f73337o0 = 1;
            this.f73338p0 = 3;
        }
    }

    /* JADX INFO: renamed from: D1 */
    public final boolean m69878D1(int i10) throws C20471p0 {
        C20507v2 c20507v2M96425V = m96425V();
        this.f73349w.mo9047f();
        int iM96440o0 = m96440o0(c20507v2M96425V, this.f73349w, i10 | 4);
        if (iM96440o0 == -5) {
            mo647t1(c20507v2M96425V);
            return true;
        }
        if (iM96440o0 != -4 || !this.f73349w.m94044l()) {
            return false;
        }
        this.f73348v0 = true;
        m69873A1();
        return false;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: E0 */
    public final boolean m69879E0() throws C20471p0 {
        if (this.f73339q0) {
            this.f73337o0 = 1;
            if (this.f73319W) {
                this.f73338p0 = 3;
                return false;
            }
            this.f73338p0 = 2;
        } else {
            m69924e2();
        }
        return true;
    }

    /* JADX INFO: renamed from: E1 */
    public final void m69880E1() throws C20471p0 {
        m69882F1();
        m69933n1();
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m69881F0(long j10, long j11) throws C20471p0 {
        boolean z10;
        boolean zMo621B1;
        int iMo69968l;
        InterfaceC12983q interfaceC12983q = (InterfaceC12983q) C18598a.m90016e(this.f73309M);
        if (!m69921d1()) {
            if (this.f73320X && this.f73340r0) {
                try {
                    iMo69968l = interfaceC12983q.mo69968l(this.f73289A);
                } catch (IllegalStateException unused) {
                    m69873A1();
                    if (this.f73350w0) {
                        m69882F1();
                    }
                    return false;
                }
            } else {
                iMo69968l = interfaceC12983q.mo69968l(this.f73289A);
            }
            if (iMo69968l < 0) {
                if (iMo69968l == -2) {
                    m69876C1();
                    return true;
                }
                if (this.f73323a0 && (this.f73348v0 || this.f73337o0 == 2)) {
                    m69873A1();
                }
                long j12 = this.f73324b0;
                if (j12 != -9223372036854775807L && j12 + 100 < m96423T().mo90078b()) {
                    m69873A1();
                }
                return false;
            }
            if (this.f73322Z) {
                this.f73322Z = false;
                interfaceC12983q.mo69969m(iMo69968l, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f73289A;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m69873A1();
                return false;
            }
            this.f73328f0 = iMo69968l;
            ByteBuffer byteBufferMo69970n = interfaceC12983q.mo69970n(iMo69968l);
            this.f73329g0 = byteBufferMo69970n;
            if (byteBufferMo69970n != null) {
                byteBufferMo69970n.position(this.f73289A.offset);
                ByteBuffer byteBuffer = this.f73329g0;
                MediaCodec.BufferInfo bufferInfo2 = this.f73289A;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            m69926f2(this.f73289A.presentationTimeUs);
        }
        this.f73330h0 = this.f73289A.presentationTimeUs < m96427X();
        long j13 = this.f73346u0;
        this.f73331i0 = j13 != -9223372036854775807L && j13 <= this.f73289A.presentationTimeUs;
        if (this.f73300F0) {
            long j14 = this.f73302G0;
            if (j14 == -9223372036854775807L || this.f73289A.presentationTimeUs > j14) {
                this.f73302G0 = this.f73289A.presentationTimeUs;
                this.f73330h0 = true;
                this.f73331i0 = false;
            } else {
                this.f73300F0 = false;
                this.f73302G0 = -9223372036854775807L;
            }
        }
        if (this.f73320X && this.f73340r0) {
            try {
                ByteBuffer byteBuffer2 = this.f73329g0;
                int i10 = this.f73328f0;
                MediaCodec.BufferInfo bufferInfo3 = this.f73289A;
                z10 = false;
                try {
                    zMo621B1 = mo621B1(j10, j11, interfaceC12983q, byteBuffer2, i10, bufferInfo3.flags, 1, bufferInfo3.presentationTimeUs, this.f73330h0, this.f73331i0, (C1072a) C18598a.m90016e(this.f73297E));
                } catch (IllegalStateException unused2) {
                    m69873A1();
                    if (this.f73350w0) {
                        m69882F1();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            ByteBuffer byteBuffer3 = this.f73329g0;
            int i11 = this.f73328f0;
            MediaCodec.BufferInfo bufferInfo4 = this.f73289A;
            zMo621B1 = mo621B1(j10, j11, interfaceC12983q, byteBuffer3, i11, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f73330h0, this.f73331i0, (C1072a) C18598a.m90016e(this.f73297E));
        }
        if (zMo621B1) {
            mo69941w1(this.f73289A.presentationTimeUs);
            boolean z11 = (this.f73289A.flags & 4) != 0 ? true : z10;
            if (!z11 && this.f73340r0 && this.f73331i0) {
                this.f73324b0 = m96423T().mo90078b();
            }
            m69895M1();
            if (!z11) {
                return true;
            }
            m69873A1();
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F1 */
    public void m69882F1() {
        try {
            InterfaceC12983q interfaceC12983q = this.f73309M;
            if (interfaceC12983q != null) {
                interfaceC12983q.release();
                this.f73290A0.f100690b++;
                mo646s1(((C12988t) C18598a.m90016e(this.f73316T)).f73452a);
            }
            this.f73309M = null;
            try {
                MediaCrypto mediaCrypto = this.f73305I;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f73305I = null;
                m69897N1(null);
                m69889J1();
            }
        } catch (Throwable th2) {
            this.f73309M = null;
            try {
                MediaCrypto mediaCrypto2 = this.f73305I;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.f73305I = null;
                m69897N1(null);
                m69889J1();
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m69883G0(C12988t c12988t, C1072a c1072a, InterfaceC1496m interfaceC1496m, InterfaceC1496m interfaceC1496m2) throws C20471p0 {
        InterfaceC19648b interfaceC19648bMo7854c;
        InterfaceC19648b interfaceC19648bMo7854c2;
        if (interfaceC1496m == interfaceC1496m2) {
            return false;
        }
        if (interfaceC1496m2 != null && interfaceC1496m != null && (interfaceC19648bMo7854c = interfaceC1496m2.mo7854c()) != null && (interfaceC19648bMo7854c2 = interfaceC1496m.mo7854c()) != null && interfaceC19648bMo7854c.getClass().equals(interfaceC19648bMo7854c2.getClass())) {
            if (!(interfaceC19648bMo7854c instanceof C1475b0)) {
                return false;
            }
            if (!interfaceC1496m2.mo7852a().equals(interfaceC1496m.mo7852a())) {
                return true;
            }
            UUID uuid = C17562h.f89475e;
            if (!uuid.equals(interfaceC1496m.mo7852a()) && !uuid.equals(interfaceC1496m2.mo7852a())) {
                return !c12988t.f73458g && (interfaceC1496m2.getState() == 2 || ((interfaceC1496m2.getState() == 3 || interfaceC1496m2.getState() == 4) && interfaceC1496m2.mo7856e((String) C18598a.m90016e(c1072a.f4704o))));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G1 */
    public abstract void mo623G1() throws C20471p0;

    /* JADX INFO: renamed from: H0 */
    public void m69884H0() {
        this.f73298E0 = true;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m69885H1() {
        m69891K1();
        this.f73334l0 = false;
        this.f73355z.mo9047f();
        this.f73353y.mo9047f();
        this.f73333k0 = false;
        this.f73293C.m292d();
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m69886I0() throws C20471p0 {
        int i10;
        if (this.f73309M == null || (i10 = this.f73337o0) == 2 || this.f73348v0) {
            return false;
        }
        if (i10 == 0 && m69913W1()) {
            m69877D0();
        }
        InterfaceC12983q interfaceC12983q = (InterfaceC12983q) C18598a.m90016e(this.f73309M);
        if (this.f73327e0 < 0) {
            int iMo69967k = interfaceC12983q.mo69967k();
            this.f73327e0 = iMo69967k;
            if (iMo69967k < 0) {
                return false;
            }
            this.f73351x.f98245d = interfaceC12983q.mo69962f(iMo69967k);
            this.f73351x.mo9047f();
        }
        if (this.f73337o0 == 1) {
            if (!this.f73323a0) {
                this.f73340r0 = true;
                interfaceC12983q.mo69959c(this.f73327e0, 0, 0, 0L, 4);
                m69893L1();
            }
            this.f73337o0 = 2;
            return false;
        }
        if (this.f73321Y) {
            this.f73321Y = false;
            ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(this.f73351x.f98245d);
            byte[] bArr = f73288I0;
            byteBuffer.put(bArr);
            interfaceC12983q.mo69959c(this.f73327e0, 0, bArr.length, 0L, 0);
            m69893L1();
            this.f73339q0 = true;
            return true;
        }
        if (this.f73336n0 == 1) {
            for (int i11 = 0; i11 < ((C1072a) C18598a.m90016e(this.f73310N)).f4707r.size(); i11++) {
                ((ByteBuffer) C18598a.m90016e(this.f73351x.f98245d)).put(this.f73310N.f4707r.get(i11));
            }
            this.f73336n0 = 2;
        }
        int iPosition = ((ByteBuffer) C18598a.m90016e(this.f73351x.f98245d)).position();
        C20507v2 c20507v2M96425V = m96425V();
        try {
            int iM96440o0 = m96440o0(c20507v2M96425V, this.f73351x, 0);
            if (iM96440o0 == -3) {
                if (mo96436i()) {
                    this.f73346u0 = this.f73344t0;
                }
                return false;
            }
            if (iM96440o0 == -5) {
                if (this.f73336n0 == 2) {
                    this.f73351x.mo9047f();
                    this.f73336n0 = 1;
                }
                mo647t1(c20507v2M96425V);
                return true;
            }
            if (this.f73351x.m94044l()) {
                this.f73346u0 = this.f73344t0;
                if (this.f73336n0 == 2) {
                    this.f73351x.mo9047f();
                    this.f73336n0 = 1;
                }
                this.f73348v0 = true;
                if (!this.f73339q0) {
                    m69873A1();
                    return false;
                }
                if (!this.f73323a0) {
                    this.f73340r0 = true;
                    interfaceC12983q.mo69959c(this.f73327e0, 0, 0, 0L, 4);
                    m69893L1();
                }
                return false;
            }
            if (!this.f73339q0 && !this.f73351x.m94046n()) {
                this.f73351x.mo9047f();
                if (this.f73336n0 == 2) {
                    this.f73336n0 = 1;
                }
                return true;
            }
            if (mo69909T1(this.f73351x)) {
                return true;
            }
            boolean zM94059v = this.f73351x.m94059v();
            if (zM94059v) {
                this.f73351x.f98244c.m94051b(iPosition);
            }
            long j10 = this.f73351x.f98247f;
            if (this.f73352x0) {
                if (this.f73291B.isEmpty()) {
                    this.f73292B0.f73367d.m90209a(j10, (C1072a) C18598a.m90016e(this.f73295D));
                } else {
                    this.f73291B.peekLast().f73367d.m90209a(j10, (C1072a) C18598a.m90016e(this.f73295D));
                }
                this.f73352x0 = false;
            }
            this.f73344t0 = Math.max(this.f73344t0, j10);
            if (mo96436i() || this.f73351x.m94047o()) {
                this.f73346u0 = this.f73344t0;
            }
            this.f73351x.m94058u();
            if (this.f73351x.m94043h()) {
                mo632c1(this.f73351x);
            }
            mo69942y1(this.f73351x);
            int iMo69899O0 = mo69899O0(this.f73351x);
            if ((Build.VERSION.SDK_INT < 34 || (iMo69899O0 & 32) == 0) && !m96424U().f101126b) {
                this.f73304H0 = Math.max(this.f73304H0, this.f73351x.f98247f);
            }
            if (zM94059v) {
                ((InterfaceC12983q) C18598a.m90016e(interfaceC12983q)).mo69964h(this.f73327e0, 0, this.f73351x.f98244c, j10, iMo69899O0);
            } else {
                ((InterfaceC12983q) C18598a.m90016e(interfaceC12983q)).mo69959c(this.f73327e0, 0, ((ByteBuffer) C18598a.m90016e(this.f73351x.f98245d)).limit(), j10, iMo69899O0);
            }
            m69893L1();
            this.f73339q0 = true;
            this.f73336n0 = 0;
            this.f73290A0.f100691c++;
            return true;
        } catch (C19652f.a e10) {
            mo643q1(e10);
            m69878D1(0);
            m69888J0();
            return true;
        }
    }

    /* JADX INFO: renamed from: I1 */
    public void mo69887I1() {
        m69893L1();
        m69895M1();
        m69891K1();
        this.f73326d0 = -9223372036854775807L;
        this.f73340r0 = false;
        this.f73324b0 = -9223372036854775807L;
        this.f73339q0 = false;
        this.f73321Y = false;
        this.f73322Z = false;
        this.f73330h0 = false;
        this.f73331i0 = false;
        this.f73337o0 = 0;
        this.f73338p0 = 0;
        this.f73336n0 = this.f73335m0 ? 1 : 0;
        this.f73300F0 = false;
        this.f73302G0 = -9223372036854775807L;
        this.f73304H0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m69888J0() {
        try {
            ((InterfaceC12983q) C18598a.m90020i(this.f73309M)).flush();
        } finally {
            mo69887I1();
        }
    }

    /* JADX INFO: renamed from: J1 */
    public void m69889J1() {
        mo69887I1();
        this.f73356z0 = null;
        this.f73314R = null;
        this.f73316T = null;
        this.f73310N = null;
        this.f73311O = null;
        this.f73312P = false;
        this.f73342s0 = false;
        this.f73313Q = -1.0f;
        this.f73317U = 0;
        this.f73318V = false;
        this.f73319W = false;
        this.f73320X = false;
        this.f73323a0 = false;
        this.f73325c0 = false;
        this.f73335m0 = false;
        this.f73336n0 = 0;
    }

    /* JADX INFO: renamed from: K0 */
    public final boolean m69890K0() throws C20471p0 {
        boolean zM69892L0 = m69892L0();
        if (zM69892L0) {
            m69933n1();
        }
        return zM69892L0;
    }

    /* JADX INFO: renamed from: K1 */
    public final void m69891K1() {
        this.f73344t0 = -9223372036854775807L;
        this.f73346u0 = -9223372036854775807L;
        this.f73294C0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m69892L0() {
        if (this.f73309M == null) {
            return false;
        }
        if (mo69914X1()) {
            m69882F1();
            return true;
        }
        if (mo69910U1()) {
            m69888J0();
        } else {
            m69943z1();
        }
        return false;
    }

    /* JADX INFO: renamed from: L1 */
    public final void m69893L1() {
        this.f73327e0 = -1;
        this.f73351x.f98245d = null;
    }

    /* JADX INFO: renamed from: M0 */
    public final List<C12988t> m69894M0(boolean z10) throws C12980o0.c {
        C1072a c1072a = (C1072a) C18598a.m90016e(this.f73295D);
        List<C12988t> listMo625U0 = mo625U0(this.f73343t, c1072a, z10);
        if (!listMo625U0.isEmpty() || !z10) {
            return listMo625U0;
        }
        List<C12988t> listMo625U1 = mo625U0(this.f73343t, c1072a, false);
        if (!listMo625U1.isEmpty()) {
            C18642w.m90344i("MediaCodecRenderer", "Drm session requires secure decoder for " + c1072a.f4704o + ", but no secure decoder available. Trying to proceed with " + listMo625U1 + ".");
        }
        return listMo625U1;
    }

    /* JADX INFO: renamed from: M1 */
    public final void m69895M1() {
        this.f73328f0 = -1;
        this.f73329g0 = null;
    }

    /* JADX INFO: renamed from: N0 */
    public final InterfaceC12983q m69896N0() {
        return this.f73309M;
    }

    /* JADX INFO: renamed from: N1 */
    public final void m69897N1(InterfaceC1496m interfaceC1496m) {
        InterfaceC1496m.m7948f(this.f73299F, interfaceC1496m);
        this.f73299F = interfaceC1496m;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: O */
    public final long mo69898O(long j10, long j11) {
        return mo626V0(j10, j11, this.f73325c0);
    }

    /* JADX INFO: renamed from: O0 */
    public int mo69899O0(C19652f c19652f) {
        return 0;
    }

    /* JADX INFO: renamed from: O1 */
    public final void m69900O1(e eVar) {
        this.f73292B0 = eVar;
        long j10 = eVar.f73366c;
        if (j10 != -9223372036854775807L) {
            this.f73296D0 = true;
            mo653v1(j10);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final C12988t m69901P0() {
        return this.f73316T;
    }

    /* JADX INFO: renamed from: P1 */
    public final void m69902P1() {
        this.f73354y0 = true;
    }

    /* JADX INFO: renamed from: Q0 */
    public final C1072a m69903Q0() {
        return this.f73310N;
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m69904Q1(C20471p0 c20471p0) {
        this.f73356z0 = c20471p0;
    }

    /* JADX INFO: renamed from: R0 */
    public boolean mo69905R0() {
        return false;
    }

    /* JADX INFO: renamed from: R1 */
    public final void m69906R1(InterfaceC1496m interfaceC1496m) {
        InterfaceC1496m.m7948f(this.f73301G, interfaceC1496m);
        this.f73301G = interfaceC1496m;
    }

    /* JADX INFO: renamed from: S0 */
    public abstract float mo624S0(float f10, C1072a c1072a, C1072a[] c1072aArr);

    /* JADX INFO: renamed from: S1 */
    public final boolean m69907S1(long j10) {
        return this.f73306J == -9223372036854775807L || m96423T().mo90077a() - j10 < this.f73306J;
    }

    /* JADX INFO: renamed from: T0 */
    public final MediaFormat m69908T0() {
        return this.f73311O;
    }

    /* JADX INFO: renamed from: T1 */
    public boolean mo69909T1(C19652f c19652f) {
        if (!m69916Y1(c19652f)) {
            return false;
        }
        c19652f.mo9047f();
        this.f73290A0.f100692d++;
        return true;
    }

    /* JADX INFO: renamed from: U0 */
    public abstract List<C12988t> mo625U0(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10) throws C12980o0.c;

    /* JADX INFO: renamed from: U1 */
    public boolean mo69910U1() {
        return true;
    }

    /* JADX INFO: renamed from: V0 */
    public long mo626V0(long j10, long j11, boolean z10) {
        return super.mo69898O(j10, j11);
    }

    /* JADX INFO: renamed from: V1 */
    public boolean mo69911V1(C12988t c12988t) {
        return true;
    }

    /* JADX INFO: renamed from: W0 */
    public long m69912W0() {
        return this.f73346u0;
    }

    /* JADX INFO: renamed from: W1 */
    public boolean m69913W1() {
        return false;
    }

    /* JADX INFO: renamed from: X0 */
    public abstract InterfaceC12983q.a mo627X0(C12988t c12988t, C1072a c1072a, MediaCrypto mediaCrypto, float f10);

    /* JADX INFO: renamed from: X1 */
    public boolean mo69914X1() {
        int i10 = this.f73338p0;
        if (i10 == 3 || ((this.f73318V && !this.f73342s0) || (this.f73319W && this.f73340r0))) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        C18598a.m90018g(true);
        try {
            m69924e2();
            return false;
        } catch (C20471p0 e10) {
            C18642w.m90345j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final long m69915Y0() {
        return this.f73292B0.f73366c;
    }

    /* JADX INFO: renamed from: Y1 */
    public boolean m69916Y1(C19652f c19652f) {
        return false;
    }

    /* JADX INFO: renamed from: Z0 */
    public final long m69917Z0() {
        return this.f73292B0.f73365b;
    }

    /* JADX INFO: renamed from: Z1 */
    public boolean mo628Z1(C1072a c1072a) {
        return false;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return this.f73350w0;
    }

    /* JADX INFO: renamed from: a1 */
    public float m69918a1() {
        return this.f73307K;
    }

    /* JADX INFO: renamed from: a2 */
    public abstract int mo630a2(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a) throws C12980o0.c;

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: b */
    public final int mo9055b(C1072a c1072a) throws C20471p0 {
        try {
            return mo630a2(this.f73343t, c1072a);
        } catch (C12980o0.c e10) {
            throw m96421R(e10, c1072a, 4002);
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final InterfaceC20513w3.a m69919b1() {
        return this.f73303H;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        if (this.f73295D == null) {
            return false;
        }
        if (m96432c0() || m69921d1()) {
            return true;
        }
        return this.f73326d0 != -9223372036854775807L && m96423T().mo90077a() < this.f73326d0;
    }

    /* JADX INFO: renamed from: c1 */
    public abstract void mo632c1(C19652f c19652f) throws C20471p0;

    /* JADX INFO: renamed from: c2 */
    public final boolean m69920c2() throws C20471p0 {
        return m69922d2(this.f73310N);
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        this.f73295D = null;
        m69900O1(e.f73363e);
        this.f73291B.clear();
        if (this.f73332j0) {
            m69874B0();
        } else {
            m69892L0();
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final boolean m69921d1() {
        return this.f73328f0 >= 0;
    }

    /* JADX INFO: renamed from: d2 */
    public final boolean m69922d2(C1072a c1072a) throws C20471p0 {
        if (this.f73309M != null && this.f73338p0 != 3 && getState() != 0) {
            float fMo624S0 = mo624S0(this.f73308L, (C1072a) C18598a.m90016e(c1072a), m96429Z());
            float f10 = this.f73313Q;
            if (f10 == fMo624S0) {
                return true;
            }
            if (fMo624S0 == -1.0f) {
                m69877D0();
                return false;
            }
            if (f10 == -1.0f && fMo624S0 <= this.f73347v) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo624S0);
            ((InterfaceC12983q) C18598a.m90016e(this.f73309M)).mo69960d(bundle);
            this.f73313Q = fMo624S0;
        }
        return true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: e0 */
    public void mo635e0(boolean z10, boolean z11) throws C20471p0 {
        this.f73290A0 = new C20434j();
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m69923e1() {
        return this.f73300F0;
    }

    /* JADX INFO: renamed from: e2 */
    public final void m69924e2() throws C20471p0 {
        InterfaceC19648b interfaceC19648bMo7854c = ((InterfaceC1496m) C18598a.m90016e(this.f73301G)).mo7854c();
        if (interfaceC19648bMo7854c instanceof C1475b0) {
            try {
                ((MediaCrypto) C18598a.m90016e(this.f73305I)).setMediaDrmSession(((C1475b0) interfaceC19648bMo7854c).f6859b);
            } catch (MediaCryptoException e10) {
                throw m96421R(e10, this.f73295D, 6006);
            }
        }
        m69897N1(this.f73301G);
        this.f73337o0 = 0;
        this.f73338p0 = 0;
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m69925f1() {
        if (!this.f73355z.m70023D()) {
            return true;
        }
        long jM96427X = m96427X();
        return m69932l1(jM96427X, this.f73355z.m70021B()) == m69932l1(jM96427X, this.f73353y.f98247f);
    }

    /* JADX INFO: renamed from: f2 */
    public final void m69926f2(long j10) throws C20471p0 {
        C1072a c1072aM90216i = this.f73292B0.f73367d.m90216i(j10);
        if (c1072aM90216i == null && this.f73296D0 && this.f73311O != null) {
            c1072aM90216i = this.f73292B0.f73367d.m90215h();
        }
        if (c1072aM90216i != null) {
            this.f73297E = c1072aM90216i;
        } else if (!this.f73312P || this.f73297E == null) {
            return;
        }
        mo651u1((C1072a) C18598a.m90016e(this.f73297E), this.f73311O);
        this.f73312P = false;
        this.f73296D0 = false;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) throws C20471p0 {
        this.f73348v0 = false;
        this.f73350w0 = false;
        this.f73354y0 = false;
        if (this.f73332j0) {
            m69885H1();
        } else {
            m69890K0();
        }
        if (this.f73292B0.f73367d.m90218k() > 0) {
            this.f73352x0 = true;
        }
        this.f73292B0.f73367d.m90211c();
        this.f73291B.clear();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m69927g1(C1072a c1072a) {
        m69874B0();
        String str = c1072a.f4704o;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f73355z.m70024E(32);
        } else {
            this.f73355z.m70024E(1);
        }
        this.f73332j0 = true;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) throws C20471p0 {
        boolean z10 = false;
        if (this.f73354y0) {
            this.f73354y0 = false;
            m69873A1();
        }
        C20471p0 c20471p0 = this.f73356z0;
        if (c20471p0 != null) {
            this.f73356z0 = null;
            throw c20471p0;
        }
        try {
            if (this.f73350w0) {
                mo623G1();
                return;
            }
            if (this.f73295D != null || m69878D1(2)) {
                m69933n1();
                if (this.f73332j0) {
                    C18633r0.m90317a("bypassRender");
                    while (m69937t0(j10, j11)) {
                    }
                    C18633r0.m90318b();
                } else if (this.f73309M != null) {
                    long jMo90077a = m96423T().mo90077a();
                    C18633r0.m90317a("drainAndFeed");
                    while (m69881F0(j10, j11) && m69907S1(jMo90077a)) {
                    }
                    while (m69886I0() && m69907S1(jMo90077a)) {
                    }
                    C18633r0.m90318b();
                } else {
                    this.f73290A0.f100692d += m96443q0(j10);
                    m69878D1(1);
                }
                this.f73290A0.m96451c();
            }
        } catch (MediaCodec.CryptoException e10) {
            throw m96421R(e10, this.f73295D, C18643w0.m90390U(e10.getErrorCode()));
        } catch (IllegalStateException e11) {
            if (!m69866m1(e11)) {
                throw e11;
            }
            mo643q1(e11);
            if ((e11 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e11).isRecoverable()) {
                z10 = true;
            }
            if (z10) {
                m69882F1();
            }
            C12987s c12987sMo69872A0 = mo69872A0(e11, m69901P0());
            throw m96422S(c12987sMo69872A0, this.f73295D, z10, c12987sMo69872A0.f73451c == 1101 ? Constant.RESULT_CODE_4006 : 4003);
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final void m69928h1(C12988t c12988t, MediaCrypto mediaCrypto) throws Exception {
        this.f73316T = c12988t;
        C1072a c1072a = (C1072a) C18598a.m90016e(this.f73295D);
        String str = c12988t.f73452a;
        float fMo624S0 = mo624S0(this.f73308L, c1072a, m96429Z());
        if (fMo624S0 <= this.f73347v) {
            fMo624S0 = -1.0f;
        }
        long jMo90077a = m96423T().mo90077a();
        InterfaceC12983q.a aVarMo627X0 = mo627X0(c12988t, c1072a, mediaCrypto, fMo624S0);
        if (Build.VERSION.SDK_INT >= 31) {
            b.m69944a(aVarMo627X0, m96428Y());
        }
        try {
            C18633r0.m90317a("createCodec:" + str);
            InterfaceC12983q interfaceC12983qMo69978b = this.f73341s.mo69978b(aVarMo627X0);
            this.f73309M = interfaceC12983qMo69978b;
            this.f73325c0 = interfaceC12983qMo69978b.mo69972p(new d());
            C18633r0.m90318b();
            long jMo90077a2 = m96423T().mo90077a();
            if (!c12988t.m70107p(c1072a)) {
                C18642w.m90344i("MediaCodecRenderer", C18643w0.m90358E("Format exceeds selected codec's capabilities [%s, %s]", C1072a.m5404h(c1072a), str));
            }
            this.f73313Q = fMo624S0;
            this.f73310N = c1072a;
            this.f73317U = m69939v0(str);
            this.f73318V = m69871z0(str);
            this.f73319W = m69868w0(str);
            this.f73320X = m69869x0(str);
            this.f73323a0 = m69870y0(c12988t) || mo69905R0();
            if (((InterfaceC12983q) C18598a.m90016e(this.f73309M)).mo69965i()) {
                this.f73335m0 = true;
                this.f73336n0 = 1;
                this.f73321Y = this.f73317U != 0;
            }
            if (getState() == 2) {
                this.f73326d0 = m96423T().mo90077a() + 1000;
            }
            this.f73290A0.f100689a++;
            mo644r1(str, aVarMo627X0, jMo90077a2, jMo90077a2 - jMo90077a);
        } catch (Throwable th2) {
            C18633r0.m90318b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i1 */
    public final boolean m69929i1() throws C20471p0 {
        C18598a.m90018g(this.f73305I == null);
        InterfaceC1496m interfaceC1496m = this.f73299F;
        InterfaceC19648b interfaceC19648bMo7854c = interfaceC1496m.mo7854c();
        if (C1475b0.f6857d && (interfaceC19648bMo7854c instanceof C1475b0)) {
            int state = interfaceC1496m.getState();
            if (state == 1) {
                InterfaceC1496m.a aVar = (InterfaceC1496m.a) C18598a.m90016e(interfaceC1496m.getError());
                throw m96421R(aVar, this.f73295D, aVar.f6957a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (interfaceC19648bMo7854c == null) {
            return interfaceC1496m.getError() != null;
        }
        if (interfaceC19648bMo7854c instanceof C1475b0) {
            C1475b0 c1475b0 = (C1475b0) interfaceC19648bMo7854c;
            try {
                this.f73305I = new MediaCrypto(c1475b0.f6858a, c1475b0.f6859b);
            } catch (MediaCryptoException e10) {
                throw m96421R(e10, this.f73295D, 6006);
            }
        }
        return true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: j0 */
    public void mo638j0() {
        try {
            m69874B0();
            m69882F1();
        } finally {
            m69906R1(null);
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final boolean m69930j1() {
        return this.f73332j0;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: k0 */
    public void mo639k0() {
    }

    /* JADX INFO: renamed from: k1 */
    public final boolean m69931k1(C1072a c1072a) {
        return this.f73301G == null && mo628Z1(c1072a);
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: l0 */
    public void mo640l0() {
    }

    /* JADX INFO: renamed from: l1 */
    public final boolean m69932l1(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        C1072a c1072a = this.f73297E;
        return (c1072a != null && Objects.equals(c1072a.f4704o, "audio/opus") && C15874h0.m81209g(j10, j11)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) throws C20471p0 {
        if (this.f73292B0.f73366c == -9223372036854775807L) {
            m69900O1(new e(-9223372036854775807L, j10, j11));
            if (this.f73298E0) {
                mo656x1();
                return;
            }
            return;
        }
        if (this.f73291B.isEmpty()) {
            long j12 = this.f73344t0;
            if (j12 != -9223372036854775807L) {
                long j13 = this.f73294C0;
                if (j13 != -9223372036854775807L) {
                }
            }
            m69900O1(new e(-9223372036854775807L, j10, j11));
            if (this.f73292B0.f73366c != -9223372036854775807L) {
                mo656x1();
                return;
            }
            return;
        }
        this.f73291B.add(new e(this.f73344t0, j10, j11));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX INFO: renamed from: n1 */
    public final void m69933n1() throws C20471p0 {
        C1072a c1072a;
        boolean z10;
        if (this.f73309M != null || this.f73332j0 || (c1072a = this.f73295D) == null) {
            return;
        }
        if (m69931k1(c1072a)) {
            m69927g1(c1072a);
            return;
        }
        m69897N1(this.f73301G);
        if (this.f73299F == null || m69929i1()) {
            try {
                InterfaceC1496m interfaceC1496m = this.f73299F;
                if (interfaceC1496m == null || !(interfaceC1496m.getState() == 3 || this.f73299F.getState() == 4)) {
                    z10 = false;
                } else if (this.f73299F.mo7856e((String) C18598a.m90020i(c1072a.f4704o))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                m69934o1(this.f73305I, z10);
            } catch (c e10) {
                throw m96421R(e10, c1072a, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f73305I;
        if (mediaCrypto == null || this.f73309M != null) {
            return;
        }
        mediaCrypto.release();
        this.f73305I = null;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m69934o1(MediaCrypto mediaCrypto, boolean z10) throws C20471p0, c {
        C1072a c1072a = (C1072a) C18598a.m90016e(this.f73295D);
        if (this.f73314R == null) {
            try {
                List<C12988t> listM69894M0 = m69894M0(z10);
                ArrayDeque<C12988t> arrayDeque = new ArrayDeque<>();
                this.f73314R = arrayDeque;
                if (this.f73345u) {
                    arrayDeque.addAll(listM69894M0);
                } else if (!listM69894M0.isEmpty()) {
                    this.f73314R.add(listM69894M0.get(0));
                }
                this.f73315S = null;
            } catch (C12980o0.c e10) {
                throw new c(c1072a, e10, z10, -49998);
            }
        }
        if (this.f73314R.isEmpty()) {
            throw new c(c1072a, (Throwable) null, z10, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) C18598a.m90016e(this.f73314R);
        while (this.f73309M == null) {
            C12988t c12988t = (C12988t) C18598a.m90016e((C12988t) arrayDeque2.peekFirst());
            if (!mo69935p1(c1072a) || !mo69911V1(c12988t)) {
                return;
            }
            try {
                m69928h1(c12988t, mediaCrypto);
            } catch (Exception e11) {
                C18642w.m90345j("MediaCodecRenderer", "Failed to initialize decoder: " + c12988t, e11);
                arrayDeque2.removeFirst();
                c cVar = new c(c1072a, e11, z10, c12988t);
                mo643q1(cVar);
                if (this.f73315S == null) {
                    this.f73315S = cVar;
                } else {
                    this.f73315S = this.f73315S.m69947c(cVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f73315S;
                }
            }
        }
        this.f73314R = null;
    }

    @Override // p745y2.AbstractC20428i, p745y2.C20503u3.b
    /* JADX INFO: renamed from: p */
    public void mo641p(int i10, Object obj) throws C20471p0 {
        if (i10 == 11) {
            this.f73303H = (InterfaceC20513w3.a) C18598a.m90016e((InterfaceC20513w3.a) obj);
        } else {
            super.mo641p(i10, obj);
        }
    }

    /* JADX INFO: renamed from: p1 */
    public boolean mo69935p1(C1072a c1072a) throws C20471p0 {
        return true;
    }

    /* JADX INFO: renamed from: q1 */
    public abstract void mo643q1(Exception exc);

    /* JADX INFO: renamed from: r1 */
    public abstract void mo644r1(String str, InterfaceC12983q.a aVar, long j10, long j11);

    /* JADX INFO: renamed from: s0 */
    public final void m69936s0() throws C20471p0 {
        C18598a.m90018g(!this.f73348v0);
        C20507v2 c20507v2M96425V = m96425V();
        this.f73353y.mo9047f();
        do {
            this.f73353y.mo9047f();
            int iM96440o0 = m96440o0(c20507v2M96425V, this.f73353y, 0);
            if (iM96440o0 == -5) {
                mo647t1(c20507v2M96425V);
                return;
            }
            if (iM96440o0 == -4) {
                if (!this.f73353y.m94044l()) {
                    this.f73344t0 = Math.max(this.f73344t0, this.f73353y.f98247f);
                    if (mo96436i() || this.f73351x.m94047o()) {
                        this.f73346u0 = this.f73344t0;
                    }
                    if (this.f73352x0) {
                        C1072a c1072a = (C1072a) C18598a.m90016e(this.f73295D);
                        this.f73297E = c1072a;
                        if (Objects.equals(c1072a.f4704o, "audio/opus") && !this.f73297E.f4707r.isEmpty()) {
                            this.f73297E = this.f73297E.m5405b().m5468d0(C15874h0.m81208f(this.f73297E.f4707r.get(0))).m5454P();
                        }
                        mo651u1(this.f73297E, null);
                        this.f73352x0 = false;
                    }
                    this.f73353y.m94058u();
                    C1072a c1072a2 = this.f73297E;
                    if (c1072a2 != null && Objects.equals(c1072a2.f4704o, "audio/opus")) {
                        if (this.f73353y.m94043h()) {
                            C19652f c19652f = this.f73353y;
                            c19652f.f98243b = this.f73297E;
                            mo632c1(c19652f);
                        }
                        if (C15874h0.m81209g(m96427X(), this.f73353y.f98247f)) {
                            this.f73293C.m289a(this.f73353y, this.f73297E.f4707r);
                        }
                    }
                    if (!m69925f1()) {
                        break;
                    }
                } else {
                    this.f73348v0 = true;
                    this.f73346u0 = this.f73344t0;
                    return;
                }
            } else if (iM96440o0 != -3) {
                C11759a0.m64510a();
                return;
            } else {
                if (mo96436i()) {
                    this.f73346u0 = this.f73344t0;
                    return;
                }
                return;
            }
        } while (this.f73355z.m70025y(this.f73353y));
        this.f73333k0 = true;
    }

    /* JADX INFO: renamed from: s1 */
    public abstract void mo646s1(String str);

    /* JADX INFO: renamed from: t0 */
    public final boolean m69937t0(long j10, long j11) throws C20471p0 {
        boolean z10;
        C18598a.m90018g(!this.f73350w0);
        if (this.f73355z.m70023D()) {
            C12967i c12967i = this.f73355z;
            z10 = false;
            if (!mo621B1(j10, j11, null, c12967i.f98245d, this.f73328f0, 0, c12967i.m70022C(), this.f73355z.m70020A(), m69932l1(m96427X(), this.f73355z.m70021B()), this.f73355z.m94044l(), (C1072a) C18598a.m90016e(this.f73297E))) {
                return false;
            }
            mo69941w1(this.f73355z.m70021B());
            this.f73355z.mo9047f();
        } else {
            z10 = false;
        }
        if (this.f73348v0) {
            this.f73350w0 = true;
            return z10;
        }
        if (this.f73333k0) {
            C18598a.m90018g(this.f73355z.m70025y(this.f73353y));
            this.f73333k0 = z10;
        }
        if (this.f73334l0) {
            if (this.f73355z.m70023D()) {
                return true;
            }
            m69874B0();
            this.f73334l0 = z10;
            m69933n1();
            if (!this.f73332j0) {
                return z10;
            }
        }
        m69936s0();
        if (this.f73355z.m70023D()) {
            this.f73355z.m94058u();
        }
        if (this.f73355z.m70023D() || this.f73348v0 || this.f73334l0) {
            return true;
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX INFO: renamed from: t1 */
    public C20440k mo647t1(C20507v2 c20507v2) throws C20471p0 {
        int i10;
        boolean z10 = true;
        this.f73352x0 = true;
        C1072a c1072aM5454P = (C1072a) C18598a.m90016e(c20507v2.f101089b);
        String str = c1072aM5454P.f4704o;
        if (str == null) {
            throw m96421R(new IllegalArgumentException("Sample MIME type is null."), c1072aM5454P, Constant.RESULT_CODE_4005);
        }
        if ((Objects.equals(str, "video/av01") || Objects.equals(c1072aM5454P.f4704o, "video/x-vnd.on2.vp9")) && !c1072aM5454P.f4707r.isEmpty()) {
            c1072aM5454P = c1072aM5454P.m5405b().m5475k0(null).m5454P();
        }
        C1072a c1072a = c1072aM5454P;
        m69906R1(c20507v2.f101088a);
        this.f73295D = c1072a;
        if (this.f73332j0) {
            this.f73334l0 = true;
            return null;
        }
        InterfaceC12983q interfaceC12983q = this.f73309M;
        if (interfaceC12983q == null) {
            this.f73314R = null;
            m69933n1();
            return null;
        }
        C12988t c12988t = (C12988t) C18598a.m90016e(this.f73316T);
        C1072a c1072a2 = (C1072a) C18598a.m90016e(this.f73310N);
        if (m69883G0(c12988t, c1072a, this.f73299F, this.f73301G)) {
            m69877D0();
            return new C20440k(c12988t.f73452a, c1072a2, c1072a, 0, 128);
        }
        boolean z11 = this.f73301G != this.f73299F;
        C18598a.m90018g(true);
        C20440k c20440kMo650u0 = mo650u0(c12988t, c1072a2, c1072a);
        int i11 = c20440kMo650u0.f100711d;
        if (i11 != 0) {
            i10 = 16;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        C11759a0.m64510a();
                        return null;
                    }
                    if (m69922d2(c1072a)) {
                        this.f73310N = c1072a;
                        if (z11 && !m69879E0()) {
                            i10 = 2;
                        }
                    }
                } else if (m69922d2(c1072a)) {
                    this.f73335m0 = true;
                    this.f73336n0 = 1;
                    int i12 = this.f73317U;
                    if (i12 != 2 && (i12 != 1 || c1072a.f4711v != c1072a2.f4711v || c1072a.f4712w != c1072a2.f4712w)) {
                        z10 = false;
                    }
                    this.f73321Y = z10;
                    this.f73310N = c1072a;
                    if (z11 && !m69879E0()) {
                        i10 = 2;
                    }
                }
            } else if (m69922d2(c1072a)) {
                this.f73310N = c1072a;
                if (!z11 ? !m69875C0() : !m69879E0()) {
                    i10 = 2;
                }
            }
            return (c20440kMo650u0.f100711d != 0 || (this.f73309M == interfaceC12983q && this.f73338p0 != 3)) ? c20440kMo650u0 : new C20440k(c12988t.f73452a, c1072a2, c1072a, 0, i10);
        }
        m69877D0();
        i10 = 0;
        if (c20440kMo650u0.f100711d != 0) {
        }
    }

    /* JADX INFO: renamed from: u0 */
    public abstract C20440k mo650u0(C12988t c12988t, C1072a c1072a, C1072a c1072a2);

    /* JADX INFO: renamed from: u1 */
    public abstract void mo651u1(C1072a c1072a, MediaFormat mediaFormat) throws C20471p0;

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: v */
    public void mo69938v(float f10, float f11) throws C20471p0 {
        this.f73307K = f10;
        this.f73308L = f11;
        m69922d2(this.f73310N);
    }

    /* JADX INFO: renamed from: v0 */
    public final int m69939v0(String str) {
        return 0;
    }

    /* JADX INFO: renamed from: v1 */
    public void mo653v1(long j10) {
    }

    @Override // p745y2.AbstractC20428i, p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: w */
    public final int mo69940w() {
        return 8;
    }

    /* JADX INFO: renamed from: w1 */
    public void mo69941w1(long j10) {
        this.f73294C0 = j10;
        while (!this.f73291B.isEmpty() && j10 >= this.f73291B.peek().f73364a) {
            m69900O1((e) C18598a.m90016e(this.f73291B.poll()));
            mo656x1();
        }
    }

    /* JADX INFO: renamed from: x1 */
    public void mo656x1() {
    }

    /* JADX INFO: renamed from: y1 */
    public void mo69942y1(C19652f c19652f) throws C20471p0 {
    }

    /* JADX INFO: renamed from: z1 */
    public final void m69943z1() {
        if (this.f73304H0 != -9223372036854775807L) {
            long jM96427X = m96427X();
            long j10 = this.f73304H0;
            if (jM96427X > j10 || this.f73294C0 >= j10) {
                return;
            }
            this.f73300F0 = true;
            this.f73304H0 = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: d3.a0$c */
    public static class c extends Exception {

        /* JADX INFO: renamed from: a */
        public final String f73357a;

        /* JADX INFO: renamed from: b */
        public final boolean f73358b;

        /* JADX INFO: renamed from: c */
        public final C12988t f73359c;

        /* JADX INFO: renamed from: d */
        public final String f73360d;

        /* JADX INFO: renamed from: e */
        public final c f73361e;

        public c(C1072a c1072a, Throwable th2, boolean z10, C12988t c12988t) {
            this("Decoder init failed: " + c12988t.f73452a + ", " + c1072a, th2, c1072a.f4704o, z10, c12988t, th2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th2).getDiagnosticInfo() : null, null);
        }

        /* JADX INFO: renamed from: b */
        public static String m69946b(int i10) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: renamed from: c */
        public final c m69947c(c cVar) {
            return new c(getMessage(), getCause(), this.f73357a, this.f73358b, this.f73359c, this.f73360d, cVar);
        }

        public c(C1072a c1072a, Throwable th2, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + c1072a, th2, c1072a.f4704o, z10, null, m69946b(i10), null);
        }

        public c(String str, Throwable th2, String str2, boolean z10, C12988t c12988t, String str3, c cVar) {
            super(str, th2);
            this.f73357a = str2;
            this.f73358b = z10;
            this.f73359c = c12988t;
            this.f73360d = str3;
            this.f73361e = cVar;
        }
    }
}
