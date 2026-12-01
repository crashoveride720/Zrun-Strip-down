package p413jc;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.google.android.exoplayer2.drm.InterfaceC8538d;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p456ld.C15678a;
import p456ld.C15695i0;
import p456ld.C15699k0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15715x;
import p640tb.AbstractC18775f;
import p640tb.C18795j;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p640tb.C18835r;
import p655ub.C19027o1;
import p701wb.C19690e;
import p701wb.C19692g;
import p701wb.C19694i;
import p701wb.InterfaceC19687b;
import p727xb.C20125r;

/* JADX INFO: renamed from: jc.o */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14829o extends AbstractC18775f {

    /* JADX INFO: renamed from: F0 */
    public static final byte[] f80799F0 = {0, 0, 1, 103, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REQ_UPDATE, 11, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_CON_NEW_AI_RECORD, 0, 0, 1, 104, -50, 15, 19, CommandCode.COMMAND_SET_REAL_SYNCH, 0, 0, 1, 101, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_CON_UPGRADE, 13, -50, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SET_TEST_MODE, 0, 47, -65, CommandCode.COMMAND_SET_PUSH_DIAL, 49, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, 93, 120};

    /* JADX INFO: renamed from: A */
    public final long[] f80800A;

    /* JADX INFO: renamed from: A0 */
    public C18835r f80801A0;

    /* JADX INFO: renamed from: B */
    public C18822o1 f80802B;

    /* JADX INFO: renamed from: B0 */
    public C19690e f80803B0;

    /* JADX INFO: renamed from: C */
    public C18822o1 f80804C;

    /* JADX INFO: renamed from: C0 */
    public long f80805C0;

    /* JADX INFO: renamed from: D */
    public InterfaceC8538d f80806D;

    /* JADX INFO: renamed from: D0 */
    public long f80807D0;

    /* JADX INFO: renamed from: E */
    public InterfaceC8538d f80808E;

    /* JADX INFO: renamed from: E0 */
    public int f80809E0;

    /* JADX INFO: renamed from: F */
    public MediaCrypto f80810F;

    /* JADX INFO: renamed from: G */
    public boolean f80811G;

    /* JADX INFO: renamed from: H */
    public long f80812H;

    /* JADX INFO: renamed from: I */
    public float f80813I;

    /* JADX INFO: renamed from: J */
    public float f80814J;

    /* JADX INFO: renamed from: K */
    public InterfaceC14826l f80815K;

    /* JADX INFO: renamed from: L */
    public C18822o1 f80816L;

    /* JADX INFO: renamed from: M */
    public MediaFormat f80817M;

    /* JADX INFO: renamed from: N */
    public boolean f80818N;

    /* JADX INFO: renamed from: O */
    public float f80819O;

    /* JADX INFO: renamed from: P */
    public ArrayDeque<C14828n> f80820P;

    /* JADX INFO: renamed from: Q */
    public b f80821Q;

    /* JADX INFO: renamed from: R */
    public C14828n f80822R;

    /* JADX INFO: renamed from: S */
    public int f80823S;

    /* JADX INFO: renamed from: T */
    public boolean f80824T;

    /* JADX INFO: renamed from: U */
    public boolean f80825U;

    /* JADX INFO: renamed from: V */
    public boolean f80826V;

    /* JADX INFO: renamed from: W */
    public boolean f80827W;

    /* JADX INFO: renamed from: X */
    public boolean f80828X;

    /* JADX INFO: renamed from: Y */
    public boolean f80829Y;

    /* JADX INFO: renamed from: Z */
    public boolean f80830Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f80831a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f80832b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f80833c0;

    /* JADX INFO: renamed from: d0 */
    public C14823i f80834d0;

    /* JADX INFO: renamed from: e0 */
    public long f80835e0;

    /* JADX INFO: renamed from: f0 */
    public int f80836f0;

    /* JADX INFO: renamed from: g0 */
    public int f80837g0;

    /* JADX INFO: renamed from: h0 */
    public ByteBuffer f80838h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f80839i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f80840j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f80841k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f80842l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f80843m0;

    /* JADX INFO: renamed from: n */
    public final InterfaceC14826l.b f80844n;

    /* JADX INFO: renamed from: n0 */
    public boolean f80845n0;

    /* JADX INFO: renamed from: o */
    public final InterfaceC14831q f80846o;

    /* JADX INFO: renamed from: o0 */
    public int f80847o0;

    /* JADX INFO: renamed from: p */
    public final boolean f80848p;

    /* JADX INFO: renamed from: p0 */
    public int f80849p0;

    /* JADX INFO: renamed from: q */
    public final float f80850q;

    /* JADX INFO: renamed from: q0 */
    public int f80851q0;

    /* JADX INFO: renamed from: r */
    public final C19692g f80852r;

    /* JADX INFO: renamed from: r0 */
    public boolean f80853r0;

    /* JADX INFO: renamed from: s */
    public final C19692g f80854s;

    /* JADX INFO: renamed from: s0 */
    public boolean f80855s0;

    /* JADX INFO: renamed from: t */
    public final C19692g f80856t;

    /* JADX INFO: renamed from: t0 */
    public boolean f80857t0;

    /* JADX INFO: renamed from: u */
    public final C14822h f80858u;

    /* JADX INFO: renamed from: u0 */
    public long f80859u0;

    /* JADX INFO: renamed from: v */
    public final C15695i0<C18822o1> f80860v;

    /* JADX INFO: renamed from: v0 */
    public long f80861v0;

    /* JADX INFO: renamed from: w */
    public final ArrayList<Long> f80862w;

    /* JADX INFO: renamed from: w0 */
    public boolean f80863w0;

    /* JADX INFO: renamed from: x */
    public final MediaCodec.BufferInfo f80864x;

    /* JADX INFO: renamed from: x0 */
    public boolean f80865x0;

    /* JADX INFO: renamed from: y */
    public final long[] f80866y;

    /* JADX INFO: renamed from: y0 */
    public boolean f80867y0;

    /* JADX INFO: renamed from: z */
    public final long[] f80868z;

    /* JADX INFO: renamed from: z0 */
    public boolean f80869z0;

    /* JADX INFO: renamed from: jc.o$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m77038a(InterfaceC14826l.a aVar, C19027o1 c19027o1) {
            LogSessionId logSessionIdM92395a = c19027o1.m92395a();
            if (logSessionIdM92395a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f80781b.setString("log-session-id", logSessionIdM92395a.getStringId());
        }
    }

    public AbstractC14829o(int i10, InterfaceC14826l.b bVar, InterfaceC14831q interfaceC14831q, boolean z10, float f10) {
        super(i10);
        this.f80844n = bVar;
        this.f80846o = (InterfaceC14831q) C15678a.m80393e(interfaceC14831q);
        this.f80848p = z10;
        this.f80850q = f10;
        this.f80852r = C19692g.m94188v();
        this.f80854s = new C19692g(0);
        this.f80856t = new C19692g(2);
        C14822h c14822h = new C14822h();
        this.f80858u = c14822h;
        this.f80860v = new C15695i0<>();
        this.f80862w = new ArrayList<>();
        this.f80864x = new MediaCodec.BufferInfo();
        this.f80813I = 1.0f;
        this.f80814J = 1.0f;
        this.f80812H = -9223372036854775807L;
        this.f80866y = new long[10];
        this.f80868z = new long[10];
        this.f80800A = new long[10];
        this.f80805C0 = -9223372036854775807L;
        this.f80807D0 = -9223372036854775807L;
        c14822h.m94190s(0);
        c14822h.f98371c.order(ByteOrder.nativeOrder());
        this.f80819O = -1.0f;
        this.f80823S = 0;
        this.f80847o0 = 0;
        this.f80836f0 = -1;
        this.f80837g0 = -1;
        this.f80835e0 = -9223372036854775807L;
        this.f80859u0 = -9223372036854775807L;
        this.f80861v0 = -9223372036854775807L;
        this.f80849p0 = 0;
        this.f80851q0 = 0;
    }

    /* JADX INFO: renamed from: K0 */
    public static boolean m76956K0(IllegalStateException illegalStateException) {
        if (C15703m0.f83822a >= 21 && m76957L0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: L0 */
    public static boolean m76957L0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* JADX INFO: renamed from: M0 */
    public static boolean m76958M0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m76959b0(String str, C18822o1 c18822o1) {
        return C15703m0.f83822a < 21 && c18822o1.f95616n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m76960c0(String str) {
        if (C15703m0.f83822a >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(C15703m0.f83824c)) {
            return false;
        }
        String str2 = C15703m0.f83823b;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m76961d0(String str) {
        int i10 = C15703m0.f83822a;
        if (i10 <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i10 > 19) {
            return false;
        }
        String str2 = C15703m0.f83823b;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m76962e0(String str) {
        return C15703m0.f83822a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m76963f0(C14828n c14828n) {
        String str = c14828n.f80788a;
        int i10 = C15703m0.f83822a;
        if (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i10 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) {
            return true;
        }
        if (i10 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) {
            return "Amazon".equals(C15703m0.f83824c) && "AFTS".equals(C15703m0.f83825d) && c14828n.f80794g;
        }
        return true;
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m76964g0(String str) {
        int i10 = C15703m0.f83822a;
        if (i10 < 18) {
            return true;
        }
        if (i10 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) {
            return true;
        }
        if (i10 == 19 && C15703m0.f83825d.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m76965h0(String str, C18822o1 c18822o1) {
        return C15703m0.f83822a <= 18 && c18822o1.f95627y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m76966i0(String str) {
        return C15703m0.f83822a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: r1 */
    public static boolean m76967r1(C18822o1 c18822o1) {
        int i10 = c18822o1.f95601E;
        return i10 == 0 || i10 == 2;
    }

    /* JADX INFO: renamed from: A0 */
    public abstract List<C14828n> mo76968A0(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1, boolean z10) throws C14836v.c;

    /* JADX INFO: renamed from: B0 */
    public final C20125r m76969B0(InterfaceC8538d interfaceC8538d) throws C18835r {
        InterfaceC19687b interfaceC19687bMo45085c = interfaceC8538d.mo45085c();
        if (interfaceC19687bMo45085c == null || (interfaceC19687bMo45085c instanceof C20125r)) {
            return (C20125r) interfaceC19687bMo45085c;
        }
        String strValueOf = String.valueOf(interfaceC19687bMo45085c);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 43);
        sb2.append("Expecting FrameworkCryptoConfig but found: ");
        sb2.append(strValueOf);
        throw m91079F(new IllegalArgumentException(sb2.toString()), this.f80802B, ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS);
    }

    /* JADX INFO: renamed from: C0 */
    public abstract InterfaceC14826l.a mo76970C0(C14828n c14828n, C18822o1 c18822o1, MediaCrypto mediaCrypto, float f10);

    /* JADX INFO: renamed from: D0 */
    public final long m76971D0() {
        return this.f80807D0;
    }

    /* JADX INFO: renamed from: E0 */
    public float m76972E0() {
        return this.f80813I;
    }

    /* JADX INFO: renamed from: F0 */
    public void mo76973F0(C19692g c19692g) throws C18835r {
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m76974G0() {
        return this.f80837g0 >= 0;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m76975H0(C18822o1 c18822o1) {
        m77010k0();
        String str = c18822o1.f95614l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f80858u.m76910D(32);
        } else {
            this.f80858u.m76910D(1);
        }
        this.f80841k0 = true;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m76976I0(C14828n c14828n, MediaCrypto mediaCrypto) throws Exception {
        String str = c14828n.f80788a;
        int i10 = C15703m0.f83822a;
        float fMo77036y0 = i10 < 23 ? -1.0f : mo77036y0(this.f80814J, this.f80802B, m91085L());
        float f10 = fMo77036y0 > this.f80850q ? fMo77036y0 : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC14826l.a aVarMo76970C0 = mo76970C0(c14828n, this.f80802B, mediaCrypto, f10);
        if (i10 >= 31) {
            a.m77038a(aVarMo76970C0, m91084K());
        }
        try {
            String strValueOf = String.valueOf(str);
            C15699k0.m80559a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            this.f80815K = this.f80844n.mo76871a(aVarMo76970C0);
            C15699k0.m80561c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f80822R = c14828n;
            this.f80819O = f10;
            this.f80816L = this.f80802B;
            this.f80823S = m76998a0(str);
            this.f80824T = m76959b0(str, this.f80816L);
            this.f80825U = m76964g0(str);
            this.f80826V = m76966i0(str);
            this.f80827W = m76961d0(str);
            this.f80828X = m76962e0(str);
            this.f80829Y = m76960c0(str);
            this.f80830Z = m76965h0(str, this.f80816L);
            this.f80833c0 = m76963f0(c14828n) || mo77035x0();
            if (this.f80815K.mo76861i()) {
                this.f80845n0 = true;
                this.f80847o0 = 1;
                this.f80831a0 = this.f80823S != 0;
            }
            if ("c2.android.mp3.decoder".equals(c14828n.f80788a)) {
                this.f80834d0 = new C14823i();
            }
            if (getState() == 2) {
                this.f80835e0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f80803B0.f98358a++;
            mo76983Q0(str, aVarMo76970C0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th2) {
            C15699k0.m80561c();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m76977J0(long j10) {
        int size = this.f80862w.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f80862w.get(i10).longValue() == j10) {
                this.f80862w.remove(i10);
                return true;
            }
        }
        return false;
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: N */
    public void mo45227N() {
        this.f80802B = null;
        this.f80805C0 = -9223372036854775807L;
        this.f80807D0 = -9223372036854775807L;
        this.f80809E0 = 0;
        m77027t0();
    }

    /* JADX INFO: renamed from: N0 */
    public final void m76978N0() throws C18835r {
        C18822o1 c18822o1;
        if (this.f80815K != null || this.f80841k0 || (c18822o1 = this.f80802B) == null) {
            return;
        }
        if (this.f80808E == null && mo77021p1(c18822o1)) {
            m76975H0(this.f80802B);
            return;
        }
        m77007i1(this.f80808E);
        String str = this.f80802B.f95614l;
        InterfaceC8538d interfaceC8538d = this.f80806D;
        if (interfaceC8538d != null) {
            if (this.f80810F == null) {
                C20125r c20125rM76969B0 = m76969B0(interfaceC8538d);
                if (c20125rM76969B0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(c20125rM76969B0.f99741a, c20125rM76969B0.f99742b);
                        this.f80810F = mediaCrypto;
                        this.f80811G = !c20125rM76969B0.f99743c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e10) {
                        throw m91079F(e10, this.f80802B, 6006);
                    }
                } else if (this.f80806D.getError() == null) {
                    return;
                }
            }
            if (C20125r.f99740d) {
                int state = this.f80806D.getState();
                if (state == 1) {
                    InterfaceC8538d.a aVar = (InterfaceC8538d.a) C15678a.m80393e(this.f80806D.getError());
                    throw m91079F(aVar, this.f80802B, aVar.f41842a);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m76980O0(this.f80810F, this.f80811G);
        } catch (b e11) {
            throw m91079F(e11, this.f80802B, 4001);
        }
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: O */
    public void mo76979O(boolean z10, boolean z11) throws C18835r {
        this.f80803B0 = new C19690e();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x004a A[SYNTHETIC] */
    /* JADX INFO: renamed from: O0 */
    public final void m76980O0(MediaCrypto mediaCrypto, boolean z10) throws b {
        b bVar;
        b bVar2;
        if (this.f80820P == null) {
            try {
                List<C14828n> listM77029u0 = m77029u0(z10);
                ArrayDeque<C14828n> arrayDeque = new ArrayDeque<>();
                this.f80820P = arrayDeque;
                if (this.f80848p) {
                    arrayDeque.addAll(listM77029u0);
                } else if (!listM77029u0.isEmpty()) {
                    this.f80820P.add(listM77029u0.get(0));
                }
                this.f80821Q = null;
            } catch (C14836v.c e10) {
                throw new b(this.f80802B, e10, z10, -49998);
            }
        }
        if (this.f80820P.isEmpty()) {
            throw new b(this.f80802B, (Throwable) null, z10, -49999);
        }
        C14828n c14828nPeekFirst = this.f80820P.peekFirst();
        while (this.f80815K == null) {
            C14828n c14828nPeekFirst2 = this.f80820P.peekFirst();
            if (!mo77017n1(c14828nPeekFirst2)) {
                return;
            }
            try {
                m76976I0(c14828nPeekFirst2, mediaCrypto);
            } catch (Exception e11) {
                if (c14828nPeekFirst2 != c14828nPeekFirst) {
                    throw e11;
                }
                try {
                    C15710s.m80717i("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    m76976I0(c14828nPeekFirst2, mediaCrypto);
                } catch (Exception e12) {
                    String strValueOf = String.valueOf(c14828nPeekFirst2);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                    sb2.append("Failed to initialize decoder: ");
                    sb2.append(strValueOf);
                    C15710s.m80718j("MediaCodecRenderer", sb2.toString(), e12);
                    this.f80820P.removeFirst();
                    bVar = new b(this.f80802B, e12, z10, c14828nPeekFirst2);
                    mo76981P0(bVar);
                    bVar2 = this.f80821Q;
                    if (bVar2 == null) {
                        this.f80821Q = bVar;
                    } else {
                        this.f80821Q = bVar2.m77042c(bVar);
                    }
                    if (!this.f80820P.isEmpty()) {
                        throw this.f80821Q;
                    }
                }
                String strValueOf2 = String.valueOf(c14828nPeekFirst2);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 30);
                sb3.append("Failed to initialize decoder: ");
                sb3.append(strValueOf2);
                C15710s.m80718j("MediaCodecRenderer", sb3.toString(), e12);
                this.f80820P.removeFirst();
                bVar = new b(this.f80802B, e12, z10, c14828nPeekFirst2);
                mo76981P0(bVar);
                bVar2 = this.f80821Q;
                if (bVar2 == null) {
                    this.f80821Q = bVar;
                } else {
                    this.f80821Q = bVar2.m77042c(bVar);
                }
                if (!this.f80820P.isEmpty()) {
                    throw this.f80821Q;
                }
            }
        }
        this.f80820P = null;
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: P */
    public void mo45228P(long j10, boolean z10) throws C18835r {
        this.f80863w0 = false;
        this.f80865x0 = false;
        this.f80869z0 = false;
        if (this.f80841k0) {
            this.f80858u.mo76911f();
            this.f80856t.mo76911f();
            this.f80842l0 = false;
        } else {
            m77025s0();
        }
        if (this.f80860v.m80541l() > 0) {
            this.f80867y0 = true;
        }
        this.f80860v.m80533c();
        int i10 = this.f80809E0;
        if (i10 != 0) {
            this.f80807D0 = this.f80868z[i10 - 1];
            this.f80805C0 = this.f80866y[i10 - 1];
            this.f80809E0 = 0;
        }
    }

    /* JADX INFO: renamed from: P0 */
    public abstract void mo76981P0(Exception exc);

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: Q */
    public void mo76982Q() {
        try {
            m77010k0();
            m77001c1();
        } finally {
            m77013l1(null);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract void mo76983Q0(String str, InterfaceC14826l.a aVar, long j10, long j11);

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: R */
    public void mo76984R() {
    }

    /* JADX INFO: renamed from: R0 */
    public abstract void mo76985R0(String str);

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: S */
    public void mo76986S() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX INFO: renamed from: S0 */
    public C19694i mo76987S0(C18827p1 c18827p1) throws C18835r {
        int i10;
        boolean z10 = true;
        this.f80867y0 = true;
        C18822o1 c18822o1 = (C18822o1) C15678a.m80393e(c18827p1.f95686b);
        if (c18822o1.f95614l == null) {
            throw m91079F(new IllegalArgumentException(), c18822o1, Constant.RESULT_CODE_4005);
        }
        m77013l1(c18827p1.f95685a);
        this.f80802B = c18822o1;
        if (this.f80841k0) {
            this.f80843m0 = true;
            return null;
        }
        InterfaceC14826l interfaceC14826l = this.f80815K;
        if (interfaceC14826l == null) {
            this.f80820P = null;
            m76978N0();
            return null;
        }
        C14828n c14828n = this.f80822R;
        C18822o1 c18822o2 = this.f80816L;
        if (m77020p0(c14828n, c18822o1, this.f80806D, this.f80808E)) {
            m77014m0();
            return new C19694i(c14828n.f80788a, c18822o2, c18822o1, 0, 128);
        }
        boolean z11 = this.f80808E != this.f80806D;
        C15678a.m80394f(!z11 || C15703m0.f83822a >= 23);
        C19694i c19694iMo76996Z = mo76996Z(c14828n, c18822o2, c18822o1);
        int i11 = c19694iMo76996Z.f98384d;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        C11759a0.m64510a();
                        return null;
                    }
                    if (m77026s1(c18822o1)) {
                        this.f80816L = c18822o1;
                        if (z11 && !m77016n0()) {
                            i10 = 2;
                        }
                    } else {
                        i10 = 16;
                    }
                } else if (m77026s1(c18822o1)) {
                    this.f80845n0 = true;
                    this.f80847o0 = 1;
                    int i12 = this.f80823S;
                    if (i12 != 2 && (i12 != 1 || c18822o1.f95619q != c18822o2.f95619q || c18822o1.f95620r != c18822o2.f95620r)) {
                        z10 = false;
                    }
                    this.f80831a0 = z10;
                    this.f80816L = c18822o1;
                    if (z11 && !m77016n0()) {
                        i10 = 2;
                    }
                } else {
                    i10 = 16;
                }
            } else if (m77026s1(c18822o1)) {
                this.f80816L = c18822o1;
                if (!z11 ? !m77012l0() : !m77016n0()) {
                    i10 = 2;
                }
            } else {
                i10 = 16;
            }
            return (c19694iMo76996Z.f98384d != 0 || (this.f80815K == interfaceC14826l && this.f80851q0 != 3)) ? c19694iMo76996Z : new C19694i(c14828n.f80788a, c18822o2, c18822o1, 0, i10);
        }
        m77014m0();
        i10 = 0;
        if (c19694iMo76996Z.f98384d != 0) {
        }
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: T */
    public void mo45229T(C18822o1[] c18822o1Arr, long j10, long j11) throws C18835r {
        if (this.f80807D0 == -9223372036854775807L) {
            C15678a.m80394f(this.f80805C0 == -9223372036854775807L);
            this.f80805C0 = j10;
            this.f80807D0 = j11;
            return;
        }
        int i10 = this.f80809E0;
        long[] jArr = this.f80868z;
        if (i10 == jArr.length) {
            long j12 = jArr[i10 - 1];
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Too many stream changes, so dropping offset: ");
            sb2.append(j12);
            C15710s.m80717i("MediaCodecRenderer", sb2.toString());
        } else {
            this.f80809E0 = i10 + 1;
        }
        long[] jArr2 = this.f80866y;
        int i11 = this.f80809E0;
        jArr2[i11 - 1] = j10;
        this.f80868z[i11 - 1] = j11;
        this.f80800A[i11 - 1] = this.f80859u0;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract void mo76988T0(C18822o1 c18822o1, MediaFormat mediaFormat) throws C18835r;

    /* JADX INFO: renamed from: U0 */
    public void mo76989U0(long j10) {
        while (true) {
            int i10 = this.f80809E0;
            if (i10 == 0 || j10 < this.f80800A[0]) {
                return;
            }
            long[] jArr = this.f80866y;
            this.f80805C0 = jArr[0];
            this.f80807D0 = this.f80868z[0];
            int i11 = i10 - 1;
            this.f80809E0 = i11;
            System.arraycopy(jArr, 1, jArr, 0, i11);
            long[] jArr2 = this.f80868z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f80809E0);
            long[] jArr3 = this.f80800A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f80809E0);
            mo76990V0();
        }
    }

    /* JADX INFO: renamed from: V0 */
    public void mo76990V0() {
    }

    /* JADX INFO: renamed from: W0 */
    public abstract void mo76991W0(C19692g c19692g) throws C18835r;

    /* JADX INFO: renamed from: X */
    public final void m76992X() throws C18835r {
        C15678a.m80394f(!this.f80863w0);
        C18827p1 c18827p1M91082I = m91082I();
        this.f80856t.mo76911f();
        do {
            this.f80856t.mo76911f();
            int iM91087U = m91087U(c18827p1M91082I, this.f80856t, 0);
            if (iM91087U == -5) {
                mo76987S0(c18827p1M91082I);
                return;
            }
            if (iM91087U != -4) {
                if (iM91087U == -3) {
                    return;
                }
                C11759a0.m64510a();
                return;
            } else {
                if (this.f80856t.m94174n()) {
                    this.f80863w0 = true;
                    return;
                }
                if (this.f80867y0) {
                    C18822o1 c18822o1 = (C18822o1) C15678a.m80393e(this.f80802B);
                    this.f80804C = c18822o1;
                    mo76988T0(c18822o1, null);
                    this.f80867y0 = false;
                }
                this.f80856t.m94191t();
            }
        } while (this.f80858u.m76912x(this.f80856t));
        this.f80842l0 = true;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: X0 */
    public final void m76993X0() throws C18835r {
        int i10 = this.f80851q0;
        if (i10 == 1) {
            m77024r0();
            return;
        }
        if (i10 == 2) {
            m77024r0();
            m77028t1();
        } else if (i10 == 3) {
            m77000b1();
        } else {
            this.f80865x0 = true;
            mo77002d1();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m76994Y(long j10, long j11) throws C18835r {
        boolean z10;
        C15678a.m80394f(!this.f80865x0);
        if (this.f80858u.m76909C()) {
            C14822h c14822h = this.f80858u;
            z10 = false;
            if (!mo76995Y0(j10, j11, null, c14822h.f98371c, this.f80837g0, 0, c14822h.m76908B(), this.f80858u.m76914z(), this.f80858u.m94173m(), this.f80858u.m94174n(), this.f80804C)) {
                return false;
            }
            mo76989U0(this.f80858u.m76907A());
            this.f80858u.mo76911f();
        } else {
            z10 = false;
        }
        if (this.f80863w0) {
            this.f80865x0 = true;
            return z10;
        }
        if (this.f80842l0) {
            C15678a.m80394f(this.f80858u.m76912x(this.f80856t));
            this.f80842l0 = z10;
        }
        if (this.f80843m0) {
            if (this.f80858u.m76909C()) {
                return true;
            }
            m77010k0();
            this.f80843m0 = z10;
            m76978N0();
            if (!this.f80841k0) {
                return z10;
            }
        }
        m76992X();
        if (this.f80858u.m76909C()) {
            this.f80858u.m94191t();
        }
        if (this.f80858u.m76909C() || this.f80863w0 || this.f80843m0) {
            return true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: Y0 */
    public abstract boolean mo76995Y0(long j10, long j11, InterfaceC14826l interfaceC14826l, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C18822o1 c18822o1) throws C18835r;

    /* JADX INFO: renamed from: Z */
    public abstract C19694i mo76996Z(C14828n c14828n, C18822o1 c18822o1, C18822o1 c18822o2);

    /* JADX INFO: renamed from: Z0 */
    public final void m76997Z0() {
        this.f80857t0 = true;
        MediaFormat mediaFormatMo76854b = this.f80815K.mo76854b();
        if (this.f80823S != 0 && mediaFormatMo76854b.getInteger("width") == 32 && mediaFormatMo76854b.getInteger("height") == 32) {
            this.f80832b0 = true;
            return;
        }
        if (this.f80830Z) {
            mediaFormatMo76854b.setInteger("channel-count", 1);
        }
        this.f80817M = mediaFormatMo76854b;
        this.f80818N = true;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: a */
    public boolean mo45233a() {
        return this.f80865x0;
    }

    /* JADX INFO: renamed from: a0 */
    public final int m76998a0(String str) {
        int i10 = C15703m0.f83822a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = C15703m0.f83825d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i10 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = C15703m0.f83823b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m76999a1(int i10) throws C18835r {
        C18827p1 c18827p1M91082I = m91082I();
        this.f80852r.mo76911f();
        int iM91087U = m91087U(c18827p1M91082I, this.f80852r, i10 | 4);
        if (iM91087U == -5) {
            mo76987S0(c18827p1M91082I);
            return true;
        }
        if (iM91087U != -4 || !this.f80852r.m94174n()) {
            return false;
        }
        this.f80863w0 = true;
        m76993X0();
        return false;
    }

    @Override // p640tb.InterfaceC18754a3
    /* JADX INFO: renamed from: b */
    public final int mo45235b(C18822o1 c18822o1) throws C18835r {
        try {
            return mo77023q1(this.f80846o, c18822o1);
        } catch (C14836v.c e10) {
            throw m91079F(e10, c18822o1, 4002);
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final void m77000b1() throws C18835r {
        m77001c1();
        m76978N0();
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: c */
    public boolean mo45237c() {
        if (this.f80802B == null) {
            return false;
        }
        if (m91086M() || m76974G0()) {
            return true;
        }
        return this.f80835e0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f80835e0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c1 */
    public void m77001c1() {
        try {
            InterfaceC14826l interfaceC14826l = this.f80815K;
            if (interfaceC14826l != null) {
                interfaceC14826l.release();
                this.f80803B0.f98359b++;
                mo76985R0(this.f80822R.f80788a);
            }
            this.f80815K = null;
            try {
                MediaCrypto mediaCrypto = this.f80810F;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f80810F = null;
                m77007i1(null);
                m77004f1();
            }
        } catch (Throwable th2) {
            this.f80815K = null;
            try {
                MediaCrypto mediaCrypto2 = this.f80810F;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.f80810F = null;
                m77007i1(null);
                m77004f1();
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public void mo77002d1() throws C18835r {
    }

    /* JADX INFO: renamed from: e1 */
    public void mo77003e1() {
        m77005g1();
        m77006h1();
        this.f80835e0 = -9223372036854775807L;
        this.f80855s0 = false;
        this.f80853r0 = false;
        this.f80831a0 = false;
        this.f80832b0 = false;
        this.f80839i0 = false;
        this.f80840j0 = false;
        this.f80862w.clear();
        this.f80859u0 = -9223372036854775807L;
        this.f80861v0 = -9223372036854775807L;
        C14823i c14823i = this.f80834d0;
        if (c14823i != null) {
            c14823i.m76917c();
        }
        this.f80849p0 = 0;
        this.f80851q0 = 0;
        this.f80847o0 = this.f80845n0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: f1 */
    public void m77004f1() {
        mo77003e1();
        this.f80801A0 = null;
        this.f80834d0 = null;
        this.f80820P = null;
        this.f80822R = null;
        this.f80816L = null;
        this.f80817M = null;
        this.f80818N = false;
        this.f80857t0 = false;
        this.f80819O = -1.0f;
        this.f80823S = 0;
        this.f80824T = false;
        this.f80825U = false;
        this.f80826V = false;
        this.f80827W = false;
        this.f80828X = false;
        this.f80829Y = false;
        this.f80830Z = false;
        this.f80833c0 = false;
        this.f80845n0 = false;
        this.f80847o0 = 0;
        this.f80811G = false;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m77005g1() {
        this.f80836f0 = -1;
        this.f80854s.f98371c = null;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: h */
    public void mo45238h(long j10, long j11) throws C18835r {
        boolean z10 = false;
        if (this.f80869z0) {
            this.f80869z0 = false;
            m76993X0();
        }
        C18835r c18835r = this.f80801A0;
        if (c18835r != null) {
            this.f80801A0 = null;
            throw c18835r;
        }
        try {
            if (this.f80865x0) {
                mo77002d1();
                return;
            }
            if (this.f80802B != null || m76999a1(2)) {
                m76978N0();
                if (this.f80841k0) {
                    C15699k0.m80559a("bypassRender");
                    while (m76994Y(j10, j11)) {
                    }
                    C15699k0.m80561c();
                } else if (this.f80815K != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C15699k0.m80559a("drainAndFeed");
                    while (m77018o0(j10, j11) && m77015m1(jElapsedRealtime)) {
                    }
                    while (m77022q0() && m77015m1(jElapsedRealtime)) {
                    }
                    C15699k0.m80561c();
                } else {
                    this.f80803B0.f98361d += m91089W(j10);
                    m76999a1(1);
                }
                this.f80803B0.m94187c();
            }
        } catch (IllegalStateException e10) {
            if (!m76956K0(e10)) {
                throw e10;
            }
            mo76981P0(e10);
            if (C15703m0.f83822a >= 21 && m76958M0(e10)) {
                z10 = true;
            }
            if (z10) {
                m77001c1();
            }
            throw m91080G(mo77008j0(e10, m77034w0()), this.f80802B, z10, 4003);
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final void m77006h1() {
        this.f80837g0 = -1;
        this.f80838h0 = null;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m77007i1(InterfaceC8538d interfaceC8538d) {
        InterfaceC8538d.m45157h(this.f80806D, interfaceC8538d);
        this.f80806D = interfaceC8538d;
    }

    /* JADX INFO: renamed from: j0 */
    public C14827m mo77008j0(Throwable th2, C14828n c14828n) {
        return new C14827m(th2, c14828n);
    }

    /* JADX INFO: renamed from: j1 */
    public final void m77009j1() {
        this.f80869z0 = true;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m77010k0() {
        this.f80843m0 = false;
        this.f80858u.mo76911f();
        this.f80856t.mo76911f();
        this.f80842l0 = false;
        this.f80841k0 = false;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m77011k1(C18835r c18835r) {
        this.f80801A0 = c18835r;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m77012l0() {
        if (this.f80853r0) {
            this.f80849p0 = 1;
            if (this.f80825U || this.f80827W) {
                this.f80851q0 = 3;
                return false;
            }
            this.f80851q0 = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m77013l1(InterfaceC8538d interfaceC8538d) {
        InterfaceC8538d.m45157h(this.f80808E, interfaceC8538d);
        this.f80808E = interfaceC8538d;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m77014m0() throws C18835r {
        if (!this.f80853r0) {
            m77000b1();
        } else {
            this.f80849p0 = 1;
            this.f80851q0 = 3;
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final boolean m77015m1(long j10) {
        return this.f80812H == -9223372036854775807L || SystemClock.elapsedRealtime() - j10 < this.f80812H;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: n0 */
    public final boolean m77016n0() throws C18835r {
        if (this.f80853r0) {
            this.f80849p0 = 1;
            if (this.f80825U || this.f80827W) {
                this.f80851q0 = 3;
                return false;
            }
            this.f80851q0 = 2;
        } else {
            m77028t1();
        }
        return true;
    }

    /* JADX INFO: renamed from: n1 */
    public boolean mo77017n1(C14828n c14828n) {
        return true;
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m77018o0(long j10, long j11) throws C18835r {
        boolean z10;
        boolean zMo76995Y0;
        int iMo76864l;
        if (!m76974G0()) {
            if (this.f80828X && this.f80855s0) {
                try {
                    iMo76864l = this.f80815K.mo76864l(this.f80864x);
                } catch (IllegalStateException unused) {
                    m76993X0();
                    if (this.f80865x0) {
                        m77001c1();
                    }
                    return false;
                }
            } else {
                iMo76864l = this.f80815K.mo76864l(this.f80864x);
            }
            if (iMo76864l < 0) {
                if (iMo76864l == -2) {
                    m76997Z0();
                    return true;
                }
                if (this.f80833c0 && (this.f80863w0 || this.f80849p0 == 2)) {
                    m76993X0();
                }
                return false;
            }
            if (this.f80832b0) {
                this.f80832b0 = false;
                this.f80815K.mo76865m(iMo76864l, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f80864x;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m76993X0();
                return false;
            }
            this.f80837g0 = iMo76864l;
            ByteBuffer byteBufferMo76866n = this.f80815K.mo76866n(iMo76864l);
            this.f80838h0 = byteBufferMo76866n;
            if (byteBufferMo76866n != null) {
                byteBufferMo76866n.position(this.f80864x.offset);
                ByteBuffer byteBuffer = this.f80838h0;
                MediaCodec.BufferInfo bufferInfo2 = this.f80864x;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f80829Y) {
                MediaCodec.BufferInfo bufferInfo3 = this.f80864x;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j12 = this.f80859u0;
                    if (j12 != -9223372036854775807L) {
                        bufferInfo3.presentationTimeUs = j12;
                    }
                }
            }
            this.f80839i0 = m76977J0(this.f80864x.presentationTimeUs);
            long j13 = this.f80861v0;
            long j14 = this.f80864x.presentationTimeUs;
            this.f80840j0 = j13 == j14;
            m77030u1(j14);
        }
        if (this.f80828X && this.f80855s0) {
            try {
                InterfaceC14826l interfaceC14826l = this.f80815K;
                ByteBuffer byteBuffer2 = this.f80838h0;
                int i10 = this.f80837g0;
                MediaCodec.BufferInfo bufferInfo4 = this.f80864x;
                z10 = false;
                try {
                    zMo76995Y0 = mo76995Y0(j10, j11, interfaceC14826l, byteBuffer2, i10, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f80839i0, this.f80840j0, this.f80804C);
                } catch (IllegalStateException unused2) {
                    m76993X0();
                    if (this.f80865x0) {
                        m77001c1();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            InterfaceC14826l interfaceC14826l2 = this.f80815K;
            ByteBuffer byteBuffer3 = this.f80838h0;
            int i11 = this.f80837g0;
            MediaCodec.BufferInfo bufferInfo5 = this.f80864x;
            zMo76995Y0 = mo76995Y0(j10, j11, interfaceC14826l2, byteBuffer3, i11, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f80839i0, this.f80840j0, this.f80804C);
        }
        if (zMo76995Y0) {
            mo76989U0(this.f80864x.presentationTimeUs);
            boolean z11 = (this.f80864x.flags & 4) != 0 ? true : z10;
            m77006h1();
            if (!z11) {
                return true;
            }
            m76993X0();
        }
        return z10;
    }

    /* JADX INFO: renamed from: o1 */
    public boolean m77019o1() {
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m77020p0(C14828n c14828n, C18822o1 c18822o1, InterfaceC8538d interfaceC8538d, InterfaceC8538d interfaceC8538d2) throws C18835r {
        C20125r c20125rM76969B0;
        if (interfaceC8538d == interfaceC8538d2) {
            return false;
        }
        if (interfaceC8538d2 == null || interfaceC8538d == null || C15703m0.f83822a < 23) {
            return true;
        }
        UUID uuid = C18795j.f95413e;
        if (uuid.equals(interfaceC8538d.mo45083a()) || uuid.equals(interfaceC8538d2.mo45083a()) || (c20125rM76969B0 = m76969B0(interfaceC8538d2)) == null) {
            return true;
        }
        return !c14828n.f80794g && (c20125rM76969B0.f99743c ? false : interfaceC8538d2.mo45087e(c18822o1.f95614l));
    }

    /* JADX INFO: renamed from: p1 */
    public boolean mo77021p1(C18822o1 c18822o1) {
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m77022q0() throws C18835r {
        int i10;
        if (this.f80815K == null || (i10 = this.f80849p0) == 2 || this.f80863w0) {
            return false;
        }
        if (i10 == 0 && m77019o1()) {
            m77014m0();
        }
        if (this.f80836f0 < 0) {
            int iMo76863k = this.f80815K.mo76863k();
            this.f80836f0 = iMo76863k;
            if (iMo76863k < 0) {
                return false;
            }
            this.f80854s.f98371c = this.f80815K.mo76858f(iMo76863k);
            this.f80854s.mo76911f();
        }
        if (this.f80849p0 == 1) {
            if (!this.f80833c0) {
                this.f80855s0 = true;
                this.f80815K.mo76855c(this.f80836f0, 0, 0, 0L, 4);
                m77005g1();
            }
            this.f80849p0 = 2;
            return false;
        }
        if (this.f80831a0) {
            this.f80831a0 = false;
            ByteBuffer byteBuffer = this.f80854s.f98371c;
            byte[] bArr = f80799F0;
            byteBuffer.put(bArr);
            this.f80815K.mo76855c(this.f80836f0, 0, bArr.length, 0L, 0);
            m77005g1();
            this.f80853r0 = true;
            return true;
        }
        if (this.f80847o0 == 1) {
            for (int i11 = 0; i11 < this.f80816L.f95616n.size(); i11++) {
                this.f80854s.f98371c.put(this.f80816L.f95616n.get(i11));
            }
            this.f80847o0 = 2;
        }
        int iPosition = this.f80854s.f98371c.position();
        C18827p1 c18827p1M91082I = m91082I();
        try {
            int iM91087U = m91087U(c18827p1M91082I, this.f80854s, 0);
            if (mo91091i()) {
                this.f80861v0 = this.f80859u0;
            }
            if (iM91087U == -3) {
                return false;
            }
            if (iM91087U == -5) {
                if (this.f80847o0 == 2) {
                    this.f80854s.mo76911f();
                    this.f80847o0 = 1;
                }
                mo76987S0(c18827p1M91082I);
                return true;
            }
            if (this.f80854s.m94174n()) {
                if (this.f80847o0 == 2) {
                    this.f80854s.mo76911f();
                    this.f80847o0 = 1;
                }
                this.f80863w0 = true;
                if (!this.f80853r0) {
                    m76993X0();
                    return false;
                }
                try {
                    if (!this.f80833c0) {
                        this.f80855s0 = true;
                        this.f80815K.mo76855c(this.f80836f0, 0, 0, 0L, 4);
                        m77005g1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw m91079F(e10, this.f80802B, C15703m0.m80605P(e10.getErrorCode()));
                }
            }
            if (!this.f80853r0 && !this.f80854s.m94175o()) {
                this.f80854s.mo76911f();
                if (this.f80847o0 == 2) {
                    this.f80847o0 = 1;
                }
                return true;
            }
            boolean zM94192u = this.f80854s.m94192u();
            if (zM94192u) {
                this.f80854s.f98370b.m94178b(iPosition);
            }
            if (this.f80824T && !zM94192u) {
                C15715x.m80746b(this.f80854s.f98371c);
                if (this.f80854s.f98371c.position() == 0) {
                    return true;
                }
                this.f80824T = false;
            }
            C19692g c19692g = this.f80854s;
            long jM76918d = c19692g.f98373e;
            C14823i c14823i = this.f80834d0;
            if (c14823i != null) {
                jM76918d = c14823i.m76918d(this.f80802B, c19692g);
                this.f80859u0 = Math.max(this.f80859u0, this.f80834d0.m76916b(this.f80802B));
            }
            long j10 = jM76918d;
            if (this.f80854s.m94173m()) {
                this.f80862w.add(Long.valueOf(j10));
            }
            if (this.f80867y0) {
                this.f80860v.m80531a(j10, this.f80802B);
                this.f80867y0 = false;
            }
            this.f80859u0 = Math.max(this.f80859u0, j10);
            this.f80854s.m94191t();
            if (this.f80854s.m94172l()) {
                mo76973F0(this.f80854s);
            }
            mo76991W0(this.f80854s);
            InterfaceC14826l interfaceC14826l = this.f80815K;
            try {
                if (zM94192u) {
                    interfaceC14826l.mo76860h(this.f80836f0, 0, this.f80854s.f98370b, j10, 0);
                } else {
                    interfaceC14826l.mo76855c(this.f80836f0, 0, this.f80854s.f98371c.limit(), j10, 0);
                }
                m77005g1();
                this.f80853r0 = true;
                this.f80847o0 = 0;
                this.f80803B0.f98360c++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw m91079F(e11, this.f80802B, C15703m0.m80605P(e11.getErrorCode()));
            }
        } catch (C19692g.a e12) {
            mo76981P0(e12);
            m76999a1(0);
            m77024r0();
            return true;
        }
    }

    /* JADX INFO: renamed from: q1 */
    public abstract int mo77023q1(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1) throws C14836v.c;

    /* JADX INFO: renamed from: r0 */
    public final void m77024r0() {
        try {
            this.f80815K.flush();
        } finally {
            mo77003e1();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m77025s0() throws C18835r {
        boolean zM77027t0 = m77027t0();
        if (zM77027t0) {
            m76978N0();
        }
        return zM77027t0;
    }

    /* JADX INFO: renamed from: s1 */
    public final boolean m77026s1(C18822o1 c18822o1) throws C18835r {
        if (C15703m0.f83822a >= 23 && this.f80815K != null && this.f80851q0 != 3 && getState() != 0) {
            float fMo77036y0 = mo77036y0(this.f80814J, c18822o1, m91085L());
            float f10 = this.f80819O;
            if (f10 == fMo77036y0) {
                return true;
            }
            if (fMo77036y0 == -1.0f) {
                m77014m0();
                return false;
            }
            if (f10 == -1.0f && fMo77036y0 <= this.f80850q) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo77036y0);
            this.f80815K.mo76856d(bundle);
            this.f80819O = fMo77036y0;
        }
        return true;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m77027t0() {
        if (this.f80815K == null) {
            return false;
        }
        if (this.f80851q0 == 3 || this.f80825U || ((this.f80826V && !this.f80857t0) || (this.f80827W && this.f80855s0))) {
            m77001c1();
            return true;
        }
        m77024r0();
        return false;
    }

    /* JADX INFO: renamed from: t1 */
    public final void m77028t1() throws C18835r {
        try {
            this.f80810F.setMediaDrmSession(m76969B0(this.f80808E).f99742b);
            m77007i1(this.f80808E);
            this.f80849p0 = 0;
            this.f80851q0 = 0;
        } catch (MediaCryptoException e10) {
            throw m91079F(e10, this.f80802B, 6006);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final List<C14828n> m77029u0(boolean z10) throws C14836v.c {
        List<C14828n> listMo76968A0 = mo76968A0(this.f80846o, this.f80802B, z10);
        if (!listMo76968A0.isEmpty() || !z10) {
            return listMo76968A0;
        }
        List<C14828n> listMo76968A1 = mo76968A0(this.f80846o, this.f80802B, false);
        if (!listMo76968A1.isEmpty()) {
            String str = this.f80802B.f95614l;
            String strValueOf = String.valueOf(listMo76968A1);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 99 + strValueOf.length());
            sb2.append("Drm session requires secure decoder for ");
            sb2.append(str);
            sb2.append(", but no secure decoder available. Trying to proceed with ");
            sb2.append(strValueOf);
            sb2.append(".");
            C15710s.m80717i("MediaCodecRenderer", sb2.toString());
        }
        return listMo76968A1;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m77030u1(long j10) throws C18835r {
        C18822o1 c18822o1M80539j = this.f80860v.m80539j(j10);
        if (c18822o1M80539j == null && this.f80818N) {
            c18822o1M80539j = this.f80860v.m80538i();
        }
        if (c18822o1M80539j != null) {
            this.f80804C = c18822o1M80539j;
        } else if (!this.f80818N || this.f80804C == null) {
            return;
        }
        mo76988T0(this.f80804C, this.f80817M);
        this.f80818N = false;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: v */
    public void mo77031v(float f10, float f11) throws C18835r {
        this.f80813I = f10;
        this.f80814J = f11;
        m77026s1(this.f80816L);
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC14826l m77032v0() {
        return this.f80815K;
    }

    @Override // p640tb.AbstractC18775f, p640tb.InterfaceC18754a3
    /* JADX INFO: renamed from: w */
    public final int mo77033w() {
        return 8;
    }

    /* JADX INFO: renamed from: w0 */
    public final C14828n m77034w0() {
        return this.f80822R;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean mo77035x0() {
        return false;
    }

    /* JADX INFO: renamed from: y0 */
    public abstract float mo77036y0(float f10, C18822o1 c18822o1, C18822o1[] c18822o1Arr);

    /* JADX INFO: renamed from: z0 */
    public final MediaFormat m77037z0() {
        return this.f80817M;
    }

    /* JADX INFO: renamed from: jc.o$b */
    public static class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final String f80870a;

        /* JADX INFO: renamed from: b */
        public final boolean f80871b;

        /* JADX INFO: renamed from: c */
        public final C14828n f80872c;

        /* JADX INFO: renamed from: d */
        public final String f80873d;

        /* JADX INFO: renamed from: e */
        public final b f80874e;

        public b(C18822o1 c18822o1, Throwable th2, boolean z10, C14828n c14828n) {
            String str = c14828n.f80788a;
            String strValueOf = String.valueOf(c18822o1);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + strValueOf.length());
            sb2.append("Decoder init failed: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(strValueOf);
            this(sb2.toString(), th2, c18822o1.f95614l, z10, c14828n, C15703m0.f83822a >= 21 ? m77041d(th2) : null, null);
        }

        /* JADX INFO: renamed from: b */
        public static String m77040b(int i10) {
            String str = i10 < 0 ? "neg_" : "";
            int iAbs = Math.abs(i10);
            StringBuilder sb2 = new StringBuilder(str.length() + 71);
            sb2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb2.append(str);
            sb2.append(iAbs);
            return sb2.toString();
        }

        /* JADX INFO: renamed from: d */
        public static String m77041d(Throwable th2) {
            if (th2 instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th2).getDiagnosticInfo();
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final b m77042c(b bVar) {
            return new b(getMessage(), getCause(), this.f80870a, this.f80871b, this.f80872c, this.f80873d, bVar);
        }

        public b(C18822o1 c18822o1, Throwable th2, boolean z10, int i10) {
            String strValueOf = String.valueOf(c18822o1);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
            sb2.append("Decoder init failed: [");
            sb2.append(i10);
            sb2.append("], ");
            sb2.append(strValueOf);
            this(sb2.toString(), th2, c18822o1.f95614l, z10, null, m77040b(i10), null);
        }

        public b(String str, Throwable th2, String str2, boolean z10, C14828n c14828n, String str3, b bVar) {
            super(str, th2);
            this.f80870a = str2;
            this.f80871b = z10;
            this.f80872c = c14828n;
            this.f80873d = str3;
            this.f80874e = bVar;
        }
    }
}
