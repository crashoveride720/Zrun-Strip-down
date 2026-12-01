package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.baidu.p055ar.C3007c0;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class ku5 implements ss5 {

    /* JADX INFO: renamed from: A */
    public long f51633A;

    /* JADX INFO: renamed from: B */
    public int f51634B;

    /* JADX INFO: renamed from: C */
    public int f51635C;

    /* JADX INFO: renamed from: D */
    public long f51636D;

    /* JADX INFO: renamed from: E */
    public boolean f51637E;

    /* JADX INFO: renamed from: F */
    public boolean f51638F;

    /* JADX INFO: renamed from: G */
    public long f51639G;

    /* JADX INFO: renamed from: H */
    public long f51640H;

    /* JADX INFO: renamed from: I */
    public float f51641I;

    /* JADX INFO: renamed from: J */
    public ByteBuffer f51642J;

    /* JADX INFO: renamed from: K */
    public int f51643K;

    /* JADX INFO: renamed from: L */
    public ByteBuffer f51644L;

    /* JADX INFO: renamed from: M */
    public boolean f51645M;

    /* JADX INFO: renamed from: N */
    public boolean f51646N;

    /* JADX INFO: renamed from: O */
    public boolean f51647O;

    /* JADX INFO: renamed from: P */
    public boolean f51648P;

    /* JADX INFO: renamed from: Q */
    public int f51649Q;

    /* JADX INFO: renamed from: R */
    public boolean f51650R;

    /* JADX INFO: renamed from: S */
    public l12 f51651S;

    /* JADX INFO: renamed from: T */
    public AudioDeviceInfo f51652T;

    /* JADX INFO: renamed from: U */
    public int f51653U;

    /* JADX INFO: renamed from: V */
    public long f51654V;

    /* JADX INFO: renamed from: W */
    public boolean f51655W;

    /* JADX INFO: renamed from: X */
    public boolean f51656X;

    /* JADX INFO: renamed from: Y */
    public long f51657Y;

    /* JADX INFO: renamed from: Z */
    public long f51658Z;

    /* JADX INFO: renamed from: a */
    public final Context f51659a;

    /* JADX INFO: renamed from: a0 */
    public Handler f51660a0;

    /* JADX INFO: renamed from: b */
    public final xt5 f51661b;

    /* JADX INFO: renamed from: b0 */
    public final eu5 f51662b0;

    /* JADX INFO: renamed from: c */
    public final zu5 f51663c;

    /* JADX INFO: renamed from: d */
    public final e61 f51664d;

    /* JADX INFO: renamed from: e */
    public final yu5 f51665e;

    /* JADX INFO: renamed from: f */
    public final m94 f51666f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f51667g;

    /* JADX INFO: renamed from: h */
    public au5 f51668h;

    /* JADX INFO: renamed from: i */
    public final ju5 f51669i;

    /* JADX INFO: renamed from: j */
    public final ju5 f51670j;

    /* JADX INFO: renamed from: k */
    public oq5 f51671k;

    /* JADX INFO: renamed from: l */
    public ps5 f51672l;

    /* JADX INFO: renamed from: m */
    public du5 f51673m;

    /* JADX INFO: renamed from: n */
    public du5 f51674n;

    /* JADX INFO: renamed from: o */
    public st0 f51675o;

    /* JADX INFO: renamed from: p */
    public final sr5 f51676p;

    /* JADX INFO: renamed from: q */
    public pr5 f51677q;

    /* JADX INFO: renamed from: r */
    public ir5 f51678r;

    /* JADX INFO: renamed from: s */
    public ja1 f51679s;

    /* JADX INFO: renamed from: t */
    public hu5 f51680t;

    /* JADX INFO: renamed from: u */
    public hu5 f51681u;

    /* JADX INFO: renamed from: v */
    public C8972fl f51682v;

    /* JADX INFO: renamed from: w */
    public boolean f51683w;

    /* JADX INFO: renamed from: x */
    public long f51684x;

    /* JADX INFO: renamed from: y */
    public long f51685y;

    /* JADX INFO: renamed from: z */
    public long f51686z;

    public /* synthetic */ ku5(cu5 cu5Var, byte[] bArr) {
        this.f51659a = cu5Var.m47951b() == null ? null : cu5Var.m47951b().getApplicationContext();
        this.f51679s = ja1.f50690b;
        this.f51662b0 = cu5Var.m47953d();
        this.f51676p = cu5Var.m47952c();
        xt5 xt5Var = new xt5();
        this.f51661b = xt5Var;
        zu5 zu5Var = new zu5();
        this.f51663c = zu5Var;
        this.f51664d = new e61();
        this.f51665e = new yu5();
        this.f51666f = m94.m52737t(zu5Var, xt5Var);
        this.f51641I = 1.0f;
        this.f51649Q = 0;
        this.f51651S = new l12(0, LlmConfig.TEMPERATURE_MIN);
        C8972fl c8972fl = C8972fl.f47643d;
        this.f51681u = new hu5(c8972fl, 0L, 0L, null);
        this.f51682v = c8972fl;
        this.f51683w = false;
        this.f51667g = new ArrayDeque();
        this.f51669i = new ju5(this);
        this.f51670j = new ju5(this);
        int iM51988Z = -1;
        if (Build.VERSION.SDK_INT >= 34 && cu5Var.m47951b() != null) {
            iM51988Z = m51988Z(cu5Var.m47951b().getDeviceId());
        }
        this.f51653U = iM51988Z;
    }

    /* JADX INFO: renamed from: Z */
    public static int m51988Z(int i10) {
        if (i10 == 0 || i10 == -1) {
            return -1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: s */
    public static int m51989s(int i10, ByteBuffer byteBuffer) {
        int i11;
        int i12;
        byte b10;
        int i13;
        int i14;
        if (i10 == 20) {
            return nc4.m53386b(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM58530b = C9702z6.m58530b(m93.m52720o(byteBuffer, byteBuffer.position()));
                    if (iM58530b != -1) {
                        return iM58530b;
                    }
                    C18246q0.m88765a();
                    return 0;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int[] iArr = C8770a5.f42575a;
                            int iPosition = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i15 = iPosition;
                            while (true) {
                                if (i15 > iLimit) {
                                    i14 = -1;
                                } else if ((m93.m52720o(byteBuffer, i15 + 4) & (-2)) == -126718022) {
                                    i14 = i15 - iPosition;
                                } else {
                                    i15++;
                                }
                            }
                            if (i14 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i14) + ((byteBuffer.get((byteBuffer.position() + i14) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            int[] iArr2 = C8882d5.f45718a;
                            byte[] bArr = new byte[16];
                            int iPosition2 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition2);
                            return C8882d5.m48056b(new gl2(bArr, 16)).f45109c;
                        case 18:
                            break;
                        default:
                            qq2.m54794a(String.valueOf(i10).length() + 27, "Unexpected audio encoding: ", i10);
                            return 0;
                    }
                    break;
            }
            return C8770a5.m46024e(byteBuffer);
        }
        int[] iArr3 = C8771a6.f42590a;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition3 = byteBuffer.position();
        byte b11 = byteBuffer.get(iPosition3);
        if (b11 != -2) {
            if (b11 != -1) {
                if (b11 != 31) {
                    i12 = (byteBuffer.get(iPosition3 + 4) & 1) << 6;
                    i13 = byteBuffer.get(iPosition3 + 5) & 252;
                } else {
                    i12 = (byteBuffer.get(iPosition3 + 5) & 7) << 4;
                    b10 = byteBuffer.get(iPosition3 + 6);
                }
                i11 = (i13 >> 2) | i12;
            } else {
                i12 = (byteBuffer.get(iPosition3 + 4) & 7) << 4;
                b10 = byteBuffer.get(iPosition3 + 7);
            }
            i13 = b10 & 60;
            i11 = (i13 >> 2) | i12;
        } else {
            i11 = ((byteBuffer.get(iPosition3 + 5) & 1) << 6) | ((byteBuffer.get(iPosition3 + 4) & 252) >> 2);
        }
        return (i11 + 1) * 32;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: A */
    public final void mo51990A() {
        if (m52016V()) {
            this.f51684x = 0L;
            this.f51685y = 0L;
            this.f51686z = 0L;
            this.f51633A = 0L;
            this.f51656X = false;
            this.f51634B = 0;
            this.f51635C = 0;
            this.f51636D = 0L;
            this.f51681u = new hu5(this.f51682v, 0L, 0L, null);
            this.f51639G = 0L;
            this.f51680t = null;
            this.f51667g.clear();
            this.f51642J = null;
            this.f51643K = 0;
            this.f51644L = null;
            this.f51646N = false;
            this.f51645M = false;
            this.f51647O = false;
            this.f51663c.m58807n();
            m51999J(-9223372036854775807L);
            this.f51668h = null;
            du5 du5Var = this.f51673m;
            if (du5Var != null) {
                this.f51674n = du5Var;
                this.f51673m = null;
            }
            this.f51678r.mo50840i();
            this.f51678r = null;
        }
        this.f51670j.m51490c();
        this.f51669i.m51490c();
        this.f51657Y = 0L;
        this.f51658Z = 0L;
        Handler handler = this.f51660a0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ du5 m51991B() {
        return this.f51674n;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ ir5 m51992C() {
        return this.f51678r;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ boolean m51993D() {
        return this.f51646N;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m51994E(boolean z10) {
        this.f51647O = true;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ boolean m51995F() {
        return this.f51648P;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ long m51996G() {
        return this.f51654V;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: I */
    public final void mo51997I() {
        this.f51648P = false;
        if (m52016V()) {
            this.f51678r.mo50845p();
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: I0 */
    public final void mo51998I0() {
        this.f51637E = true;
    }

    /* JADX INFO: renamed from: J */
    public final void m51999J(long j10) {
        long j11;
        this.f51675o = this.f51674n.m48380k();
        if (j10 == -9223372036854775807L) {
            j11 = 0;
        } else {
            j11 = j10 - this.f51640H;
            if (this.f51674n.m48381l() != AbstractC9653xv.f59903a && this.f51674n.m48382m() != null) {
                this.f51674n.m48381l().mo57868o(this.f51674n.m48382m(), new C9539ut());
            }
        }
        st0 st0Var = this.f51675o;
        uv0 uv0Var = new uv0();
        uv0Var.m56724b(this.f51674n.m48381l());
        uv0Var.m56725c(this.f51674n.m48382m());
        uv0Var.m56723a(j11);
        st0Var.m55827b(uv0Var.m56726d());
    }

    /* JADX INFO: renamed from: K */
    public final ir5 m52000K(rr5 rr5Var) throws os5 {
        try {
            return ((ut5) this.f51676p).m56711e(rr5Var);
        } catch (or5 e10) {
            os5 os5Var = new os5(0, rr5Var.f55771b, rr5Var.f55772c, rr5Var.f55770a, rr5Var.f55774e, this.f51674n.m48375f(), false, e10);
            ps5 ps5Var = this.f51672l;
            if (ps5Var == null) {
                throw os5Var;
            }
            ps5Var.mo54378a(os5Var);
            throw os5Var;
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: K0 */
    public final void mo52001K0() throws rs5 {
        if (!this.f51645M && m52016V() && m52004M()) {
            m52020Y();
            this.f51645M = true;
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m52002L(long j10) throws Exception {
        m52007O(j10);
        if (this.f51644L != null) {
            return;
        }
        if (!this.f51675o.m55828c()) {
            ByteBuffer byteBuffer = this.f51642J;
            if (byteBuffer != null) {
                m52006N(byteBuffer);
                m52007O(j10);
                return;
            }
            return;
        }
        while (!this.f51675o.m55832g()) {
            do {
                ByteBuffer byteBufferM55830e = this.f51675o.m55830e();
                if (byteBufferM55830e.hasRemaining()) {
                    m52006N(byteBufferM55830e);
                    m52007O(j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f51642J;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f51675o.m55829d(this.f51642J);
                    }
                }
            } while (this.f51644L == null);
            return;
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: L0 */
    public final void mo52003L0() {
        this.f51648P = true;
        if (m52016V()) {
            this.f51678r.mo50844k();
        }
    }

    /* JADX INFO: renamed from: M */
    public final boolean m52004M() throws Exception {
        if (!this.f51675o.m55828c()) {
            m52007O(Long.MIN_VALUE);
            return this.f51644L == null;
        }
        this.f51675o.m55831f();
        m52002L(Long.MIN_VALUE);
        if (!this.f51675o.m55832g()) {
            return false;
        }
        ByteBuffer byteBuffer = this.f51644L;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: M0 */
    public final boolean mo52005M0() {
        if (m52016V()) {
            return this.f51645M && !mo52008O0();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0286  */
    /* JADX WARN: Code duplicated, block: B:101:0x028e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0295  */
    /* JADX WARN: Code duplicated, block: B:103:0x029c  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1 A[PHI: r14
      0x00b1: PHI (r14v19 double) = (r14v15 double), (r14v28 double) binds: [B:46:0x00f0, B:34:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7 A[PHI: r14
      0x00b7: PHI (r14v16 double) = (r14v15 double), (r14v28 double) binds: [B:46:0x00f0, B:34:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[PHI: r11
      0x00d9: PHI (r11v16 float) = (r11v11 float), (r11v43 float) binds: [B:56:0x018f, B:41:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df A[PHI: r11
      0x00df: PHI (r11v12 float) = (r11v11 float), (r11v43 float) binds: [B:56:0x018f, B:41:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01df  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0211  */
    /* JADX WARN: Code duplicated, block: B:93:0x021a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0222  */
    /* JADX WARN: Code duplicated, block: B:95:0x023a  */
    /* JADX WARN: Code duplicated, block: B:96:0x024d  */
    /* JADX WARN: Code duplicated, block: B:97:0x025a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0271  */
    /* JADX WARN: Code duplicated, block: B:99:0x0284 A[DONT_INVERT] */
    /* JADX INFO: renamed from: N */
    public final void m52006N(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i10;
        int i11;
        int i12;
        int i13;
        float f10;
        double d10;
        float fMax;
        float f11;
        int i14;
        int i15;
        int i16;
        double dM52692M;
        double d11;
        g64.m49637h(this.f51644L == null);
        if (byteBuffer.hasRemaining()) {
            if (this.f51674n.m48374e()) {
                int iM52701V = (int) m93.m52701V(m93.m52699T(20L), this.f51674n.m48379j().f55771b);
                long jM52017W = m52017W();
                long j10 = iM52701V;
                if (jM52017W < j10) {
                    int i17 = this.f51674n.m48379j().f55770a;
                    int iM48378i = this.f51674n.m48378i();
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    int i18 = (int) jM52017W;
                    while (byteBuffer.hasRemaining() && i18 < iM52701V) {
                        if (i17 != 2) {
                            if (i17 == 3) {
                                i12 = (byteBuffer.get() & 255) << 24;
                            } else if (i17 != 4) {
                                if (i17 == 21) {
                                    i14 = (byteBuffer.get() & 255) << 8;
                                    i15 = (byteBuffer.get() & 255) << 16;
                                    i16 = (byteBuffer.get() & 255) << 24;
                                } else if (i17 == 22) {
                                    i12 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 24);
                                } else if (i17 == 268435456) {
                                    i10 = (byteBuffer.get() & 255) << 24;
                                    i11 = (byteBuffer.get() & 255) << 16;
                                } else if (i17 == 1342177280) {
                                    i14 = (byteBuffer.get() & 255) << 24;
                                    i15 = (byteBuffer.get() & 255) << 16;
                                    i16 = (byteBuffer.get() & 255) << 8;
                                } else if (i17 != 1610612736) {
                                    if (i17 == 1879048192) {
                                        dM52692M = m93.m52692M(byteBuffer.getDouble(), -1.0d, 1.0d);
                                        if (dM52692M < 0.0d) {
                                            d11 = (-dM52692M) * (-2.147483648E9d);
                                        } else {
                                            d11 = dM52692M * 2.147483647E9d;
                                        }
                                    } else if (i17 == 1895825408) {
                                        fMax = Math.max(-1.0f, Math.min(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), 1.0f));
                                        if (fMax < LlmConfig.TEMPERATURE_MIN) {
                                            f11 = (-fMax) * (-2.14748365E9f);
                                        } else {
                                            f11 = fMax * 2.14748365E9f;
                                        }
                                        i12 = (int) f11;
                                    } else {
                                        if (i17 != 1912602624) {
                                            C11759a0.m64510a();
                                            return;
                                        }
                                        dM52692M = m93.m52692M(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), -1.0d, 1.0d);
                                        if (dM52692M < 0.0d) {
                                            d11 = (-dM52692M) * (-2.147483648E9d);
                                        } else {
                                            d11 = dM52692M * 2.147483647E9d;
                                        }
                                    }
                                    i12 = (int) d11;
                                } else {
                                    int i19 = (byteBuffer.get() & 255) << 24;
                                    int i20 = (byteBuffer.get() & 255) << 16;
                                    int i21 = (byteBuffer.get() & 255) << 8;
                                    i11 = byteBuffer.get() & 255;
                                    i10 = i19 | i20 | i21;
                                }
                                i12 = i14 | i15 | i16;
                            } else {
                                fMax = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                if (fMax < LlmConfig.TEMPERATURE_MIN) {
                                    f11 = (-fMax) * (-2.14748365E9f);
                                } else {
                                    f11 = fMax * 2.14748365E9f;
                                }
                                i12 = (int) f11;
                            }
                            long j11 = j10;
                            i13 = (int) ((((long) i12) * ((long) i18)) / j11);
                            if (i17 != 2) {
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i17 != 3) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i17 != 4) {
                                if (i17 != 21) {
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                } else if (i17 != 22) {
                                    byteBufferOrder.put((byte) i13);
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                } else if (i17 != 268435456) {
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                } else if (i17 != 1342177280) {
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                } else if (i17 != 1610612736) {
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                    byteBufferOrder.put((byte) i13);
                                } else if (i17 != 1879048192) {
                                    if (i17 != 1895825408) {
                                        if (i13 < 0) {
                                            f10 = (-i13) / (-2.14748365E9f);
                                        } else {
                                            f10 = i13 / 2.14748365E9f;
                                        }
                                        byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f10)));
                                    } else {
                                        if (i17 == 1912602624) {
                                            C11759a0.m64510a();
                                            return;
                                        }
                                        if (i13 < 0) {
                                            d10 = (-i13) / (-2.147483648E9d);
                                        } else {
                                            d10 = ((double) i13) / 2.147483647E9d;
                                        }
                                        byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d10)));
                                    }
                                } else if (i13 < 0) {
                                    byteBufferOrder.putDouble((-i13) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i13) / 2.147483647E9d);
                                }
                            } else if (i13 < 0) {
                                byteBufferOrder.putFloat((-i13) / (-2.14748365E9f));
                            } else {
                                byteBufferOrder.putFloat(i13 / 2.14748365E9f);
                            }
                            if (byteBuffer.position() == iPosition + iM48378i) {
                                i18++;
                                iPosition = byteBuffer.position();
                            }
                            j10 = j11;
                        } else {
                            i10 = (byteBuffer.get() & 255) << 16;
                            i11 = (byteBuffer.get() & 255) << 24;
                        }
                        i12 = i10 | i11;
                        long j12 = j10;
                        i13 = (int) ((((long) i12) * ((long) i18)) / j12);
                        if (i17 != 2) {
                            byteBufferOrder.put((byte) (i13 >> 16));
                            byteBufferOrder.put((byte) (i13 >> 24));
                        } else if (i17 != 3) {
                            byteBufferOrder.put((byte) (i13 >> 24));
                        } else if (i17 != 4) {
                            if (i17 != 21) {
                                byteBufferOrder.put((byte) (i13 >> 8));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i17 != 22) {
                                byteBufferOrder.put((byte) i13);
                                byteBufferOrder.put((byte) (i13 >> 8));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i17 != 268435456) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                                byteBufferOrder.put((byte) (i13 >> 16));
                            } else if (i17 != 1342177280) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 8));
                            } else if (i17 != 1610612736) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 8));
                                byteBufferOrder.put((byte) i13);
                            } else if (i17 != 1879048192) {
                                if (i17 != 1895825408) {
                                    if (i13 < 0) {
                                        f10 = (-i13) / (-2.14748365E9f);
                                    } else {
                                        f10 = i13 / 2.14748365E9f;
                                    }
                                    byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f10)));
                                } else {
                                    if (i17 == 1912602624) {
                                        C11759a0.m64510a();
                                        return;
                                    }
                                    if (i13 < 0) {
                                        d10 = (-i13) / (-2.147483648E9d);
                                    } else {
                                        d10 = ((double) i13) / 2.147483647E9d;
                                    }
                                    byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d10)));
                                }
                            } else if (i13 < 0) {
                                byteBufferOrder.putDouble((-i13) / (-2.147483648E9d));
                            } else {
                                byteBufferOrder.putDouble(((double) i13) / 2.147483647E9d);
                            }
                        } else if (i13 < 0) {
                            byteBufferOrder.putFloat((-i13) / (-2.14748365E9f));
                        } else {
                            byteBufferOrder.putFloat(i13 / 2.14748365E9f);
                        }
                        if (byteBuffer.position() == iPosition + iM48378i) {
                            i18++;
                            iPosition = byteBuffer.position();
                        }
                        j10 = j12;
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                    byteBuffer2 = byteBufferOrder;
                } else {
                    byteBuffer2 = byteBuffer;
                }
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.f51644L = byteBuffer2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX INFO: renamed from: O */
    public final void m52007O(long j10) throws Exception {
        ps5 ps5Var;
        if (this.f51644L == null || this.f51670j.m51489b()) {
            return;
        }
        int iRemaining = this.f51644L.remaining();
        boolean z10 = true;
        try {
            boolean zMo50841i0 = this.f51678r.mo50841i0(this.f51644L, this.f51643K, j10);
            this.f51654V = SystemClock.elapsedRealtime();
            this.f51670j.m51490c();
            if (this.f51678r.mo50836e()) {
                if (this.f51633A > 0) {
                    this.f51656X = false;
                }
                if (this.f51648P && (ps5Var = this.f51672l) != null && !zMo50841i0) {
                }
            }
            int iRemaining2 = iRemaining - this.f51644L.remaining();
            if (this.f51674n.m48374e()) {
                this.f51686z += (long) iRemaining2;
            }
            du5 du5Var = this.f51674n;
            if (zMo50841i0) {
                if (!du5Var.m48374e()) {
                    g64.m49637h(this.f51644L == this.f51642J);
                    this.f51633A += (((long) this.f51634B) * ((long) this.f51643K)) - this.f51636D;
                    this.f51636D = 0L;
                }
                this.f51644L = null;
                return;
            }
            if (du5Var.m48374e() || iRemaining2 <= 0) {
                return;
            }
            g64.m49637h(this.f51635C > 0);
            long jM52702W = m93.m52702W(this.f51635C - this.f51644L.remaining(), ((long) this.f51634B) * ((long) this.f51643K), this.f51635C, RoundingMode.CEILING);
            this.f51633A += jM52702W - this.f51636D;
            this.f51636D = jM52702W;
        } catch (hr5 e10) {
            boolean z11 = e10.f49443b;
            if (!z11) {
                z10 = false;
            } else if (m52017W() <= 0) {
                if (this.f51678r.mo50836e()) {
                    m52009P();
                } else {
                    z10 = false;
                }
            }
            rs5 rs5Var = new rs5(e10.f49442a, this.f51674n.m48375f(), z10);
            ps5 ps5Var2 = this.f51672l;
            if (ps5Var2 != null) {
                ps5Var2.mo54378a(rs5Var);
            }
            if (z11) {
                throw rs5Var;
            }
            this.f51670j.m51488a(rs5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: O0 */
    public final boolean mo52008O0() {
        if (!m52016V()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.f51678r.mo50836e() && this.f51647O) {
            return false;
        }
        long jM52017W = m52017W();
        long jMo50833J0 = this.f51678r.mo50833J0();
        ir5 ir5Var = this.f51678r;
        ir5Var.getClass();
        return jM52017W > m93.m52701V(jMo50833J0, ir5Var.mo50835L0());
    }

    /* JADX INFO: renamed from: P */
    public final void m52009P() {
        this.f51674n.m48379j();
    }

    /* JADX INFO: renamed from: Q */
    public final void m52010Q() {
        if (m52016V()) {
            this.f51678r.mo50837f0(this.f51641I);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m52011R() {
        if (this.f51674n != null) {
            du5 du5Var = this.f51673m;
            if (du5Var != null) {
                this.f51674n = du5Var;
                this.f51673m = null;
            }
            try {
                this.f51674n = this.f51674n.m48370a(this.f51676p.mo55807b(m52019X(this.f51674n.m48376g(), -1)));
            } catch (jr5 e10) {
                C3007c0.m13286a(new ns5(e10, this.f51674n.m48375f()));
                return;
            }
        }
        mo51990A();
    }

    /* JADX INFO: renamed from: S */
    public final void m52012S(C8972fl c8972fl) {
        hu5 hu5Var = new hu5(c8972fl, -9223372036854775807L, -9223372036854775807L, null);
        if (m52016V()) {
            this.f51680t = hu5Var;
        } else {
            this.f51681u = hu5Var;
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m52013T(long j10) {
        C8972fl c8972fl;
        boolean z10;
        if (m52014U()) {
            eu5 eu5Var = this.f51662b0;
            c8972fl = this.f51682v;
            eu5Var.m48873b(c8972fl);
        } else {
            c8972fl = C8972fl.f47643d;
        }
        C8972fl c8972fl2 = c8972fl;
        this.f51682v = c8972fl2;
        if (m52014U()) {
            eu5 eu5Var2 = this.f51662b0;
            z10 = this.f51683w;
            eu5Var2.m48874c(z10);
        } else {
            z10 = false;
        }
        this.f51683w = z10;
        this.f51667g.add(new hu5(c8972fl2, Math.max(0L, j10), this.f51674n.m48372c(m52017W()), null));
        m51999J(j10);
        ps5 ps5Var = this.f51672l;
        if (ps5Var != null) {
            ((pu5) ps5Var).f54659a.m54852H1().m50880j(this.f51683w);
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m52014U() {
        if (!this.f51674n.m48374e()) {
            return false;
        }
        int i10 = this.f51674n.m48375f().f52259L;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: U0 */
    public final long mo52015U0(boolean z10) {
        ArrayDeque arrayDeque;
        long j10;
        if (!m52016V() || this.f51638F) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.f51678r.mo50833J0(), this.f51674n.m48372c(m52017W()));
        while (true) {
            arrayDeque = this.f51667g;
            if (arrayDeque.isEmpty() || jMin < ((hu5) arrayDeque.getFirst()).f49496c) {
                break;
            }
            this.f51681u = (hu5) arrayDeque.remove();
        }
        hu5 hu5Var = this.f51681u;
        long j11 = jMin - hu5Var.f49496c;
        long jM52704Y = m93.m52704Y(j11, hu5Var.f49494a.f47644a);
        if (arrayDeque.isEmpty()) {
            long jM48875d = this.f51662b0.m48875d(j11);
            hu5 hu5Var2 = this.f51681u;
            j10 = hu5Var2.f49495b + jM48875d;
            hu5Var2.f49497d = jM48875d - jM52704Y;
        } else {
            hu5 hu5Var3 = this.f51681u;
            j10 = hu5Var3.f49495b + jM52704Y + hu5Var3.f49497d;
        }
        long jM48876e = this.f51662b0.m48876e();
        long jM48372c = j10 + this.f51674n.m48372c(jM48876e);
        long j12 = this.f51657Y;
        if (jM48876e > j12) {
            long jM48372c2 = this.f51674n.m48372c(jM48876e - j12);
            this.f51657Y = jM48876e;
            this.f51658Z += jM48372c2;
            if (this.f51660a0 == null) {
                this.f51660a0 = new Handler(Looper.myLooper());
            }
            this.f51660a0.removeCallbacksAndMessages(null);
            this.f51660a0.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.gu5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48820a.m52040u();
                }
            }, 100L);
        }
        return jM48372c;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m52016V() {
        return this.f51678r != null;
    }

    /* JADX INFO: renamed from: W */
    public final long m52017W() {
        if (!this.f51674n.m48374e()) {
            return this.f51633A;
        }
        long j10 = this.f51686z;
        long jM48378i = this.f51674n.m48378i();
        String str = m93.f52494a;
        return ((j10 + jM48378i) - 1) / jM48378i;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: W0 */
    public final boolean mo52018W0(lv5 lv5Var) {
        return mo52021a(lv5Var) != 0;
    }

    /* JADX INFO: renamed from: X */
    public final lr5 m52019X(lv5 lv5Var, int i10) {
        kr5 kr5Var = new kr5(lv5Var);
        kr5Var.m51919a(this.f51679s);
        kr5Var.m51920b(this.f51652T);
        kr5Var.m51921c(this.f51649Q);
        kr5Var.m51923e(-1);
        kr5Var.m51922d(this.f51653U);
        return new lr5(kr5Var, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m52020Y() {
        if (this.f51646N) {
            return;
        }
        this.f51646N = true;
        if (this.f51678r.mo50836e()) {
            this.f51647O = false;
        }
        this.f51678r.mo50842j();
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: a */
    public final int mo52021a(lv5 lv5Var) {
        boolean z10;
        int i10 = lv5Var.f52259L;
        if (!m93.m52710e(i10) || i10 == 2) {
            z10 = false;
        } else {
            gt5 gt5VarM52485a = lv5Var.m52485a();
            gt5VarM52485a.m50001k(2);
            lv5Var = gt5VarM52485a.m50013q();
            z10 = true;
        }
        int i11 = this.f51676p.mo55806a(m52019X(lv5Var, -1)).f53482d;
        if (i11 == 1) {
            return 1;
        }
        if (i11 != 2) {
            return 0;
        }
        return z10 ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: b */
    public final boolean mo52022b(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        int iM49067f;
        ir5 ir5VarM52000K;
        ir5 ir5Var;
        ByteBuffer byteBuffer2 = this.f51642J;
        g64.m49630a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        byte[] bArr = null;
        if (this.f51673m != null) {
            if (!m52004M()) {
                return false;
            }
            if (this.f51678r != null) {
                rr5 rr5VarM48379j = this.f51674n.m48379j();
                m52019X(this.f51673m.m48376g(), -1);
                if (this.f51673m.m48379j().equals(rr5VarM48379j)) {
                    this.f51674n = this.f51673m;
                    this.f51673m = null;
                    ir5Var = this.f51678r;
                    if (ir5Var != null && ir5Var.mo50836e()) {
                        this.f51674n.m48379j();
                    }
                } else {
                    m52020Y();
                    if (mo52008O0()) {
                        return false;
                    }
                    mo51990A();
                }
            } else {
                this.f51674n = this.f51673m;
                this.f51673m = null;
                ir5Var = this.f51678r;
                if (ir5Var != null) {
                    this.f51674n.m48379j();
                }
            }
            m52013T(j10);
        }
        if (!m52016V()) {
            try {
                if (this.f51669i.m51489b()) {
                    return false;
                }
                try {
                    ir5VarM52000K = m52000K(this.f51674n.m48379j());
                } catch (os5 e10) {
                    int i11 = this.f51674n.m48379j().f55774e;
                    boolean zM52710e = m93.m52710e(this.f51674n.m48379j().f55770a);
                    du5 du5Var = this.f51674n;
                    if (zM52710e) {
                        iM49067f = du5Var.m48379j().f55771b * this.f51674n.m48378i();
                    } else {
                        int i12 = du5Var.m48375f().f52275j;
                        du5 du5Var2 = this.f51674n;
                        if (i12 != -1) {
                            iM49067f = du5Var2.m48375f().f52275j / 8;
                        } else {
                            iM49067f = C8957f6.m49067f(du5Var2.m48379j().f55770a);
                            if (iM49067f == -2147483647) {
                                iM49067f = CrashStatKey.STATS_REPORT_FINISHED;
                            }
                        }
                    }
                    int iMax = Math.max(iM49067f, AudioTrack.getMinBufferSize(this.f51674n.m48379j().f55771b, this.f51674n.m48379j().f55772c, this.f51674n.m48379j().f55770a));
                    int iM48378i = this.f51674n.m48378i() != -1 ? this.f51674n.m48378i() : 1;
                    while (true) {
                        if (i11 <= iMax) {
                            m52009P();
                            throw e10;
                        }
                        int iMax2 = Math.max(iMax, i11 / 2);
                        int i13 = iMax2 % iM48378i;
                        if (i13 != 0) {
                            iMax2 += iM48378i - i13;
                        }
                        int i14 = iMax2;
                        qr5 qr5Var = new qr5(this.f51674n.m48379j(), null);
                        qr5Var.m54813e(i14);
                        rr5 rr5Var = new rr5(qr5Var, null);
                        try {
                            ir5 ir5VarM52000K2 = m52000K(rr5Var);
                            this.f51674n = this.f51674n.m48370a(rr5Var);
                            ir5VarM52000K = ir5VarM52000K2;
                            break;
                        } catch (os5 e11) {
                            e10.addSuppressed(e11);
                            i11 = i14;
                        }
                    }
                }
                this.f51678r = ir5VarM52000K;
                au5 au5Var = new au5(this, this.f51674n.m48379j(), bArr);
                this.f51668h = au5Var;
                this.f51678r.mo50839h0(au5Var);
                if (this.f51678r.mo50836e()) {
                    this.f51674n.m48379j();
                }
                oq5 oq5Var = this.f51671k;
                if (oq5Var != null) {
                    this.f51678r.mo50843j0(oq5Var);
                }
                m52010Q();
                int i15 = this.f51651S.f51778a;
                AudioDeviceInfo audioDeviceInfo = this.f51652T;
                if (audioDeviceInfo != null) {
                    this.f51678r.mo50838g0(audioDeviceInfo);
                }
                this.f51638F = true;
                int iMo50831H0 = this.f51678r.mo50831H0();
                int i16 = this.f51649Q;
                this.f51649Q = iMo50831H0;
                ps5 ps5Var = this.f51672l;
                if (ps5Var != null) {
                    ((pu5) ps5Var).f54659a.m54852H1().m50883m(this.f51674n.m48373d());
                    if (iMo50831H0 != i16) {
                        this.f51650R = true;
                        du5 du5Var3 = this.f51674n;
                        qr5 qr5Var2 = new qr5(du5Var3.m48379j(), null);
                        qr5Var2.m54815g(this.f51649Q);
                        this.f51674n = du5Var3.m48370a(new rr5(qr5Var2, null));
                        du5 du5Var4 = this.f51673m;
                        if (du5Var4 != null) {
                            qr5 qr5Var3 = new qr5(du5Var4.m48379j(), null);
                            qr5Var3.m54815g(this.f51649Q);
                            this.f51673m = du5Var4.m48370a(new rr5(qr5Var3, null));
                        }
                        ps5 ps5Var2 = this.f51672l;
                        int i17 = this.f51649Q;
                        if (Build.VERSION.SDK_INT >= 35) {
                            qu5 qu5Var = ((pu5) ps5Var2).f54659a;
                            if (qu5Var.m54853I1() != null) {
                                qu5Var.m54853I1().m48414a(i17);
                            }
                        }
                        ((pu5) ps5Var2).f54659a.m54852H1().m50885o(i17);
                    }
                }
            } catch (os5 e12) {
                this.f51669i.m51488a(e12);
                return false;
            }
        }
        this.f51669i.m51490c();
        if (this.f51638F) {
            this.f51639G = Math.max(0L, j10);
            this.f51637E = false;
            this.f51638F = false;
            m52013T(j10);
            if (this.f51648P) {
                mo52003L0();
            }
        }
        if (this.f51642J == null) {
            g64.m49630a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f51674n.m48374e() && this.f51634B == 0) {
                int iM51989s = m51989s(this.f51674n.m48379j().f55770a, byteBuffer);
                this.f51634B = iM51989s;
                if (iM51989s == 0) {
                    return true;
                }
            }
            if (this.f51680t != null) {
                if (!m52004M()) {
                    return false;
                }
                m52013T(j10);
                this.f51680t = null;
            }
            long j11 = this.f51639G;
            du5 du5Var5 = this.f51674n;
            long jM48371b = j11 + du5Var5.m48371b((du5Var5.m48374e() ? this.f51684x / ((long) this.f51674n.m48377h()) : this.f51685y) - this.f51663c.m58808o());
            if (!this.f51637E && Math.abs(jM48371b - j10) > 200000) {
                ps5 ps5Var3 = this.f51672l;
                if (ps5Var3 != null) {
                    ps5Var3.mo54378a(new qs5(j10, jM48371b));
                }
                this.f51637E = true;
            }
            if (this.f51637E) {
                if (!m52004M()) {
                    return false;
                }
                long j12 = j10 - jM48371b;
                this.f51639G += j12;
                this.f51637E = false;
                m52013T(j10);
                ps5 ps5Var4 = this.f51672l;
                if (ps5Var4 != null && j12 != r10) {
                    ((pu5) ps5Var4).f54659a.m54857Y0();
                }
            }
            if (this.f51674n.m48374e()) {
                this.f51684x += (long) byteBuffer.remaining();
            } else {
                this.f51685y += ((long) this.f51634B) * ((long) i10);
            }
            this.f51642J = byteBuffer;
            this.f51643K = i10;
            this.f51635C = byteBuffer.remaining();
            this.f51636D = 0L;
        }
        m52002L(j10);
        if (!this.f51642J.hasRemaining()) {
            this.f51642J = null;
            this.f51643K = 0;
            return true;
        }
        if (!this.f51678r.mo50834K0()) {
            return false;
        }
        t82.m56035c("DefaultAudioSink", "Resetting stalled audio output");
        mo51990A();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: c */
    public final fr5 mo52023c(lv5 lv5Var) {
        if (this.f51655W) {
            return fr5.f47713d;
        }
        nr5 nr5VarMo55806a = this.f51676p.mo55806a(m52019X(lv5Var, -1));
        dr5 dr5Var = new dr5();
        dr5Var.m48336a(nr5VarMo55806a.f53479a);
        dr5Var.m48337b(nr5VarMo55806a.f53480b);
        dr5Var.m48338c(nr5VarMo55806a.f53481c);
        return dr5Var.m48339d();
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: d */
    public final void mo52024d(int i10) {
        int i11 = this.f51653U;
        int iM51988Z = m51988Z(i10);
        if (i11 == iM51988Z) {
            return;
        }
        this.f51653U = iM51988Z;
        m52011R();
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: e */
    public final void mo52025e(int i10) {
        if (this.f51650R) {
            if (this.f51649Q != i10) {
                return;
            } else {
                this.f51650R = false;
            }
        }
        if (this.f51649Q != i10) {
            this.f51649Q = i10;
            m52011R();
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: f */
    public final qq5 mo52026f() {
        sr5 sr5Var = this.f51676p;
        if (sr5Var instanceof ut5) {
            return ((ut5) sr5Var).m56712f();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: g */
    public final C8972fl mo52027g() {
        return this.f51682v;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: h */
    public final void mo52028h(float f10) {
        if (this.f51641I != f10) {
            this.f51641I = f10;
            m52010Q();
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: i */
    public final void mo52029i(ps5 ps5Var) {
        this.f51672l = ps5Var;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: j */
    public final void mo52030j(oq5 oq5Var) {
        this.f51671k = oq5Var;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: k */
    public final void mo52031k(C8972fl c8972fl) {
        float f10 = c8972fl.f47644a;
        String str = m93.f52494a;
        C8972fl c8972fl2 = new C8972fl(Math.max(0.1f, Math.min(f10, 8.0f)), Math.max(0.1f, Math.min(c8972fl.f47645b, 8.0f)));
        this.f51682v = c8972fl2;
        m52012S(c8972fl2);
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: l */
    public final void mo52032l(long j10) {
        this.f51640H = j10;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: m */
    public final void mo52033m(l12 l12Var) {
        if (this.f51651S.equals(l12Var)) {
            return;
        }
        if (this.f51678r != null) {
            int i10 = this.f51651S.f51778a;
        }
        this.f51651S = l12Var;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: n */
    public final void mo52034n(int i10, int i11) {
        ir5 ir5Var = this.f51678r;
        if (ir5Var != null) {
            ir5Var.mo50836e();
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: o */
    public final void mo52035o(ja1 ja1Var) {
        if (this.f51679s.equals(ja1Var)) {
            return;
        }
        this.f51679s = ja1Var;
        m52011R();
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: p */
    public final void mo52036p(ls5 ls5Var) throws ns5 {
        int i10;
        lv5 lv5Var;
        st0 st0Var;
        int iM52714i;
        if (this.f51677q == null && this.f51659a != null) {
            pr5 pr5Var = new pr5() { // from class: com.google.android.gms.internal.ads.fu5
                @Override // com.google.android.gms.internal.ads.pr5
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ void mo49449k() {
                    this.f47748a.m52041v();
                }
            };
            this.f51677q = pr5Var;
            this.f51676p.mo55808c(pr5Var);
        }
        lv5 lv5Var2 = ls5Var.f52170a;
        if ("audio/raw".equals(lv5Var2.f52281p)) {
            int i11 = lv5Var2.f52259L;
            g64.m49630a(m93.m52710e(i11));
            int i12 = lv5Var2.f52256I;
            int iM52714i2 = m93.m52714i(i11) * i12;
            i94 i94Var = new i94();
            i94Var.m50655i(this.f51666f);
            i94Var.m50653g(this.f51664d);
            i94Var.m50654h(this.f51662b0.m48872a());
            st0 st0Var2 = new st0(i94Var.m50656j());
            if (st0Var2.equals(this.f51675o)) {
                st0Var2 = this.f51675o;
            }
            this.f51663c.m58806m(lv5Var2.f52260M, lv5Var2.f52261N);
            this.f51661b.m57976m(ls5Var.f52172c);
            try {
                tu0 tu0VarM55826a = st0Var2.m55826a(new tu0(lv5Var2.f52258K, i12, i11));
                gt5 gt5VarM52485a = lv5Var2.m52485a();
                int i13 = tu0VarM55826a.f57389c;
                gt5VarM52485a.m50001k(i13);
                gt5VarM52485a.m49999j(tu0VarM55826a.f57387a);
                int i14 = tu0VarM55826a.f57388b;
                gt5VarM52485a.m49995h(i14);
                gt5VarM52485a.m49997i(i14 == lv5Var2.f52256I ? lv5Var2.f52257J : -1);
                lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
                st0Var = st0Var2;
                iM52714i = m93.m52714i(i13) * i14;
                i10 = iM52714i2;
                lv5Var = lv5VarM50013q;
            } catch (wx0 e10) {
                throw new ns5(e10, lv5Var2);
            }
        } else {
            i10 = -1;
            lv5Var = lv5Var2;
            st0Var = new st0(m94.m52735r());
            iM52714i = -1;
        }
        lr5 lr5VarM52019X = m52019X(lv5Var, -1);
        try {
            rr5 rr5VarMo55807b = this.f51676p.mo55807b(lr5VarM52019X);
            if (rr5VarMo55807b.f55770a == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(false).length() + 36);
                sb2.append("Invalid output encoding (isOffload=false)");
                throw new ns5(sb2.toString(), lr5VarM52019X.f52155a);
            }
            if (rr5VarMo55807b.f55772c == 0) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(false).length() + 42);
                sb3.append("Invalid output channel config (isOffload=false)");
                throw new ns5(sb3.toString(), lr5VarM52019X.f52155a);
            }
            this.f51655W = false;
            AbstractC9653xv abstractC9653xv = ls5Var.f52173d;
            iy5 iy5Var = ls5Var.f52174e;
            du5 du5Var = new du5(lv5Var2, lv5Var, i10, iM52714i, rr5VarMo55807b, st0Var, abstractC9653xv, iy5Var != null ? iy5Var.f50140a : null, null);
            if (m52016V()) {
                this.f51673m = du5Var;
            } else {
                this.f51674n = du5Var;
            }
        } catch (jr5 e11) {
            throw new ns5(e11, lv5Var2);
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: q */
    public final void mo52037q(AudioDeviceInfo audioDeviceInfo) {
        this.f51652T = audioDeviceInfo;
        ir5 ir5Var = this.f51678r;
        if (ir5Var != null) {
            ir5Var.mo50838g0(audioDeviceInfo);
        }
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: r */
    public final void mo52038r(zp1 zp1Var) {
        this.f51676p.mo55809d(zp1Var);
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: t */
    public final long mo52039t() {
        if (!m52016V()) {
            return -9223372036854775807L;
        }
        if (this.f51674n.m48374e()) {
            return this.f51674n.m48372c(this.f51678r.mo50832I0());
        }
        long jMo50832I0 = this.f51678r.mo50832I0();
        int iM49067f = C8957f6.m49067f(this.f51674n.m48379j().f55770a);
        g64.m49637h(iM49067f != -2147483647);
        return m93.m52702W(jMo50832I0, 1000000L, iM49067f, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m52040u() {
        if (this.f51658Z >= 300000) {
            ((pu5) this.f51672l).f54659a.m54854J1(true);
            this.f51658Z = 0L;
        }
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m52041v() {
        ps5 ps5Var = this.f51672l;
        if (ps5Var != null) {
            ((pu5) ps5Var).f54659a.m58255Y();
        }
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ au5 m52042w() {
        return this.f51668h;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: x */
    public final void mo52043x() {
        mo51990A();
        m94 m94Var = this.f51666f;
        int size = m94Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((xy0) m94Var.get(i10)).mo48070I0();
        }
        this.f51664d.mo48070I0();
        this.f51665e.mo48070I0();
        st0 st0Var = this.f51675o;
        if (st0Var != null) {
            st0Var.m55833h();
        }
        this.f51648P = false;
        this.f51655W = false;
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: y */
    public final void mo52044y() {
        this.f51676p.mo55810i();
    }

    @Override // com.google.android.gms.internal.ads.ss5
    /* JADX INFO: renamed from: y0 */
    public final void mo52045y0(boolean z10) {
        this.f51683w = z10;
        m52012S(this.f51682v);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ ps5 m52046z() {
        return this.f51672l;
    }
}
