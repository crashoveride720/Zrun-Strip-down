package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import com.android.mltcode.paycertification.utils.Constant;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class uw5 extends yi5 {

    /* JADX INFO: renamed from: G0 */
    public static final byte[] f58150G0 = {0, 0, 1, 103, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REQ_UPDATE, 11, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_CON_NEW_AI_RECORD, 0, 0, 1, 104, -50, 15, 19, CommandCode.COMMAND_SET_REAL_SYNCH, 0, 0, 1, 101, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_CON_UPGRADE, 13, -50, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SET_TEST_MODE, 0, 47, -65, CommandCode.COMMAND_SET_PUSH_DIAL, 49, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, 93, 120};

    /* JADX INFO: renamed from: A */
    public final MediaCodec.BufferInfo f58151A;

    /* JADX INFO: renamed from: A0 */
    public boolean f58152A0;

    /* JADX INFO: renamed from: B */
    public final ArrayDeque f58153B;

    /* JADX INFO: renamed from: B0 */
    public boolean f58154B0;

    /* JADX INFO: renamed from: C */
    public final ru5 f58155C;

    /* JADX INFO: renamed from: C0 */
    public long f58156C0;

    /* JADX INFO: renamed from: D */
    public final AtomicInteger f58157D;

    /* JADX INFO: renamed from: D0 */
    public aj5 f58158D0;

    /* JADX INFO: renamed from: E */
    public lv5 f58159E;

    /* JADX INFO: renamed from: E0 */
    public aj5 f58160E0;

    /* JADX INFO: renamed from: F */
    public lv5 f58161F;

    /* JADX INFO: renamed from: F0 */
    public w94 f58162F0;

    /* JADX INFO: renamed from: G */
    public bv5 f58163G;

    /* JADX INFO: renamed from: H */
    public bv5 f58164H;

    /* JADX INFO: renamed from: I */
    public hn5 f58165I;

    /* JADX INFO: renamed from: J */
    public MediaCrypto f58166J;

    /* JADX INFO: renamed from: K */
    public long f58167K;

    /* JADX INFO: renamed from: L */
    public float f58168L;

    /* JADX INFO: renamed from: M */
    public float f58169M;

    /* JADX INFO: renamed from: N */
    public hw5 f58170N;

    /* JADX INFO: renamed from: O */
    public lv5 f58171O;

    /* JADX INFO: renamed from: P */
    public MediaFormat f58172P;

    /* JADX INFO: renamed from: Q */
    public boolean f58173Q;

    /* JADX INFO: renamed from: R */
    public float f58174R;

    /* JADX INFO: renamed from: S */
    public ArrayDeque f58175S;

    /* JADX INFO: renamed from: T */
    public pw5 f58176T;

    /* JADX INFO: renamed from: U */
    public lw5 f58177U;

    /* JADX INFO: renamed from: V */
    public int f58178V;

    /* JADX INFO: renamed from: W */
    public boolean f58179W;

    /* JADX INFO: renamed from: X */
    public boolean f58180X;

    /* JADX INFO: renamed from: Y */
    public boolean f58181Y;

    /* JADX INFO: renamed from: Z */
    public boolean f58182Z;

    /* JADX INFO: renamed from: a0 */
    public long f58183a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f58184b0;

    /* JADX INFO: renamed from: c0 */
    public long f58185c0;

    /* JADX INFO: renamed from: d0 */
    public int f58186d0;

    /* JADX INFO: renamed from: e0 */
    public int f58187e0;

    /* JADX INFO: renamed from: f0 */
    public ByteBuffer f58188f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f58189g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f58190h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f58191i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f58192j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f58193k0;

    /* JADX INFO: renamed from: l0 */
    public int f58194l0;

    /* JADX INFO: renamed from: m0 */
    public int f58195m0;

    /* JADX INFO: renamed from: n0 */
    public int f58196n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f58197o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f58198p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f58199q0;

    /* JADX INFO: renamed from: r0 */
    public long f58200r0;

    /* JADX INFO: renamed from: s0 */
    public long f58201s0;

    /* JADX INFO: renamed from: t */
    public final Context f58202t;

    /* JADX INFO: renamed from: t0 */
    public boolean f58203t0;

    /* JADX INFO: renamed from: u */
    public final fw5 f58204u;

    /* JADX INFO: renamed from: u0 */
    public boolean f58205u0;

    /* JADX INFO: renamed from: v */
    public final ww5 f58206v;

    /* JADX INFO: renamed from: v0 */
    public boolean f58207v0;

    /* JADX INFO: renamed from: w */
    public final wi5 f58208w;

    /* JADX INFO: renamed from: w0 */
    public cj5 f58209w0;

    /* JADX INFO: renamed from: x */
    public final wi5 f58210x;

    /* JADX INFO: renamed from: x0 */
    public sw5 f58211x0;

    /* JADX INFO: renamed from: y */
    public final wi5 f58212y;

    /* JADX INFO: renamed from: y0 */
    public long f58213y0;

    /* JADX INFO: renamed from: z */
    public final yv5 f58214z;

    /* JADX INFO: renamed from: z0 */
    public boolean f58215z0;

    public uw5(Context context, int i10, fw5 fw5Var, ww5 ww5Var, boolean z10, float f10) {
        super(i10);
        this.f58202t = context.getApplicationContext();
        this.f58204u = fw5Var;
        ww5Var.getClass();
        this.f58206v = ww5Var;
        this.f58157D = new AtomicInteger();
        this.f58208w = new wi5(0, 0);
        this.f58210x = new wi5(0, 0);
        this.f58212y = new wi5(2, 0);
        yv5 yv5Var = new yv5();
        this.f58214z = yv5Var;
        this.f58151A = new MediaCodec.BufferInfo();
        this.f58168L = 1.0f;
        this.f58169M = 1.0f;
        this.f58167K = -9223372036854775807L;
        this.f58153B = new ArrayDeque();
        this.f58211x0 = sw5.f56670i;
        yv5Var.m57432k(0);
        yv5Var.f59110d.order(ByteOrder.nativeOrder());
        this.f58155C = new ru5();
        this.f58174R = -1.0f;
        this.f58178V = 0;
        this.f58194l0 = 0;
        this.f58186d0 = -1;
        this.f58187e0 = -1;
        this.f58185c0 = -9223372036854775807L;
        this.f58200r0 = -9223372036854775807L;
        this.f58201s0 = -9223372036854775807L;
        this.f58213y0 = -9223372036854775807L;
        this.f58183a0 = -9223372036854775807L;
        this.f58195m0 = 0;
        this.f58196n0 = 0;
        this.f58209w0 = new cj5();
        this.f58154B0 = false;
        this.f58156C0 = 0L;
        this.f58162F0 = w94.m57299q();
        aj5 aj5Var = aj5.f42804b;
        this.f58158D0 = aj5Var;
        this.f58160E0 = aj5Var;
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m56750Y0() {
        this.f58190h0 = false;
        m56764f1();
    }

    /* JADX INFO: renamed from: g1 */
    private final boolean m56751g1() {
        if (this.f58170N == null) {
            return false;
        }
        if (mo45988u0()) {
            m56785s0();
            return true;
        }
        if (mo45989v0()) {
            m56761d0();
            return false;
        }
        if (!this.f58197o0) {
            return false;
        }
        this.f58154B0 = true;
        return false;
    }

    /* JADX INFO: renamed from: s1 */
    public static boolean m56752s1(lv5 lv5Var) {
        return lv5Var.f52264Q == 0;
    }

    /* JADX INFO: renamed from: w1 */
    private final void m56753w1() {
        this.f58187e0 = -1;
        this.f58188f0 = null;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean mo45934A0(lv5 lv5Var) throws lj5 {
        return true;
    }

    /* JADX INFO: renamed from: A1 */
    public final void m56754A1() throws lj5 {
        if (this.f58197o0) {
            this.f58195m0 = 1;
            this.f58196n0 = 3;
        } else {
            m56785s0();
            m56770k0();
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void mo45935B0(wi5 wi5Var) throws lj5 {
    }

    /* JADX INFO: renamed from: B1 */
    public final void m56755B1() throws lj5 {
        int i10 = this.f58196n0;
        if (i10 == 1) {
            m56761d0();
            return;
        }
        if (i10 == 2) {
            m56761d0();
            m56758E1();
        } else if (i10 != 3) {
            this.f58205u0 = true;
            mo45978c1();
        } else {
            m56785s0();
            m56770k0();
        }
    }

    /* JADX INFO: renamed from: C0 */
    public int mo45937C0(wi5 wi5Var) {
        return 0;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m56756C1(sw5 sw5Var) {
        this.f58211x0 = sw5Var;
        if (sw5Var.m55899e() != -9223372036854775807L) {
            this.f58215z0 = true;
            mo54858d1(sw5Var.m55899e());
        }
    }

    /* JADX INFO: renamed from: D0 */
    public boolean mo45938D0(wi5 wi5Var) {
        return false;
    }

    /* JADX INFO: renamed from: D1 */
    public final sw5 m56757D1() {
        ArrayDeque arrayDeque = this.f58153B;
        return !arrayDeque.isEmpty() ? (sw5) arrayDeque.getLast() : this.f58211x0;
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: E */
    public void mo45939E(long j10, boolean z10, boolean z11) throws lj5 {
        ArrayDeque arrayDeque = this.f58153B;
        if (!arrayDeque.isEmpty()) {
            this.f58211x0 = (sw5) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z11) {
            this.f58203t0 = false;
            this.f58205u0 = false;
            if (this.f58190h0) {
                m56764f1();
            } else {
                m56786t0();
            }
            if (this.f58211x0.m55900f().m51109c() > 0) {
                this.f58207v0 = true;
            }
            this.f58211x0.m55900f().m51108b();
            this.f58211x0.m55905k(false);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public abstract int mo45940E0(ww5 ww5Var, lv5 lv5Var) throws yw5;

    /* JADX INFO: renamed from: E1 */
    public final void m56758E1() throws lj5 {
        bv5 bv5Var = this.f58164H;
        bv5Var.getClass();
        this.f58163G = bv5Var;
        this.f58195m0 = 0;
        this.f58196n0 = 0;
    }

    /* JADX INFO: renamed from: F0 */
    public abstract List mo45942F0(ww5 ww5Var, lv5 lv5Var, boolean z10) throws yw5;

    /* JADX INFO: renamed from: F1 */
    public final boolean m56759F1(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        lv5 lv5Var = this.f58161F;
        return (lv5Var != null && Objects.equals(lv5Var.f52281p, "audio/opus") && nc4.m53390f(j10, j11)) ? false : true;
    }

    /* JADX INFO: renamed from: G0 */
    public boolean mo54851G0(lv5 lv5Var) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: H */
    public void mo45945H() {
        this.f58159E = null;
        m56756C1(sw5.f56670i);
        this.f58153B.clear();
        if (this.f58190h0) {
            m56750Y0();
        } else {
            m56751g1();
        }
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: I */
    public void mo45947I() {
        try {
            m56750Y0();
            m56785s0();
        } finally {
            this.f58164H = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: K */
    public final void mo56760K(AbstractC9653xv abstractC9653xv) {
        m56757D1().m55902h(m58250T());
    }

    /* JADX INFO: renamed from: L0 */
    public abstract ew5 mo45952L0(lw5 lw5Var, lv5 lv5Var, MediaCrypto mediaCrypto, float f10);

    /* JADX INFO: renamed from: P0 */
    public abstract dj5 mo45956P0(lw5 lw5Var, lv5 lv5Var, lv5 lv5Var2, boolean z10);

    /* JADX INFO: renamed from: R0 */
    public long mo54856R0(long j10, long j11, boolean z10) {
        return super.mo50794v(j10, j11);
    }

    /* JADX INFO: renamed from: S0 */
    public abstract float mo45960S0(float f10, lv5 lv5Var, lv5[] lv5VarArr);

    /* JADX INFO: renamed from: T0 */
    public abstract void mo45961T0(String str, ew5 ew5Var, long j10, long j11);

    /* JADX INFO: renamed from: U0 */
    public abstract void mo45962U0(String str);

    /* JADX INFO: renamed from: V0 */
    public abstract void mo45964V0(Exception exc);

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf  */
    /* JADX INFO: renamed from: W0 */
    public dj5 mo45966W0(dm5 dm5Var) throws lj5 {
        int i10;
        Pair pairM47254e;
        String str;
        boolean z10 = true;
        this.f58207v0 = true;
        lv5 lv5VarM50013q = dm5Var.f46060b;
        lv5VarM50013q.getClass();
        String str2 = lv5VarM50013q.f52281p;
        if (str2 == null) {
            throw m58251U(new IllegalArgumentException("Sample MIME type is null."), lv5VarM50013q, false, Constant.RESULT_CODE_4005);
        }
        if (str2.equals("video/av01") || str2.equals("video/x-vnd.on2.vp9") || str2.equals("audio/eac3") || str2.equals("audio/eac3-joc")) {
            if (!lv5VarM50013q.f52284s.isEmpty()) {
                gt5 gt5VarM52485a = lv5VarM50013q.m52485a();
                gt5VarM52485a.m50028x0(null);
                lv5VarM50013q = gt5VarM52485a.m50013q();
            }
        } else if (str2.equals("video/dolby-vision")) {
            byte[] bArr = bs1.f44668a;
            if (str2.equals("video/dolby-vision") && (pairM47254e = bs1.m47254e(lv5VarM50013q)) != null) {
                int iIntValue = ((Integer) pairM47254e.first).intValue();
                if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
                    str = "video/hevc";
                } else if (iIntValue == 512) {
                    str = "video/avc";
                } else if (iIntValue != 1024) {
                    str = null;
                } else {
                    str = "video/av01";
                }
            } else {
                str = null;
            }
            if (Objects.equals(str, "video/av01")) {
                if (!lv5VarM50013q.f52284s.isEmpty()) {
                    gt5 gt5VarM52485a2 = lv5VarM50013q.m52485a();
                    gt5VarM52485a2.m50028x0(null);
                    lv5VarM50013q = gt5VarM52485a2.m50013q();
                }
            }
        }
        lv5 lv5Var = lv5VarM50013q;
        this.f58164H = dm5Var.f46059a;
        this.f58159E = lv5Var;
        if (this.f58190h0) {
            this.f58192j0 = true;
            return null;
        }
        hw5 hw5Var = this.f58170N;
        if (hw5Var == null) {
            this.f58175S = null;
            m56770k0();
            return null;
        }
        lw5 lw5Var = this.f58177U;
        lw5Var.getClass();
        lv5 lv5Var2 = this.f58171O;
        lv5Var2.getClass();
        bv5 bv5Var = this.f58163G;
        bv5 bv5Var2 = this.f58164H;
        if (bv5Var != bv5Var2) {
            m56754A1();
            return new dj5(lw5Var.f52309a, lv5Var2, lv5Var, 0, 128);
        }
        dj5 dj5VarMo45956P0 = mo45956P0(lw5Var, lv5Var2, lv5Var, m56757D1().m55904j());
        int i11 = dj5VarMo45956P0.f45999d;
        if (i11 != 0) {
            if (i11 == 1) {
                m56793y1(lv5Var);
                this.f58171O = lv5Var;
                if (bv5Var2 != bv5Var) {
                    if (!m56794z1()) {
                        i10 = 2;
                    }
                } else if (this.f58197o0) {
                    this.f58195m0 = 1;
                    if (mo45988u0()) {
                        this.f58196n0 = 3;
                        i10 = 2;
                    } else {
                        this.f58196n0 = 1;
                    }
                }
            } else if (i11 != 2) {
                m56793y1(lv5Var);
                this.f58171O = lv5Var;
                if (bv5Var2 != bv5Var && !m56794z1()) {
                    i10 = 2;
                }
            } else {
                m56793y1(lv5Var);
                this.f58193k0 = true;
                this.f58194l0 = 1;
                int i12 = this.f58178V;
                if (i12 != 2 && (i12 != 1 || lv5Var.f52288w != lv5Var2.f52288w || lv5Var.f52289x != lv5Var2.f52289x)) {
                    z10 = false;
                }
                this.f58180X = z10;
                this.f58171O = lv5Var;
                if (bv5Var2 != bv5Var && !m56794z1()) {
                    i10 = 2;
                }
            }
            return (i11 != 0 || (this.f58170N == hw5Var && this.f58196n0 != 3)) ? dj5VarMo45956P0 : new dj5(lw5Var.f52309a, lv5Var2, lv5Var, 0, i10);
        }
        m56754A1();
        i10 = 0;
        if (i11 != 0) {
        }
    }

    /* JADX INFO: renamed from: X0 */
    public abstract void mo45968X0(lv5 lv5Var, MediaFormat mediaFormat) throws lj5;

    /* JADX INFO: renamed from: Z0 */
    public abstract void mo45969Z0();

    /* JADX INFO: renamed from: a1 */
    public abstract boolean mo45971a1(long j10, long j11, hw5 hw5Var, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, lv5 lv5Var) throws lj5;

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: b0 */
    public void mo45973b0(boolean z10, boolean z11) throws lj5 {
        this.f58209w0 = new cj5();
    }

    /* JADX INFO: renamed from: b1 */
    public abstract void mo45974b1(aj5 aj5Var);

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo45977c0(lv5[] lv5VarArr, long j10, long j11, iy5 iy5Var) throws lj5 {
        long jM58250T = m58250T();
        d06 d06VarMo50776D = mo50776D();
        d06VarMo50776D.getClass();
        int iMo47422e = d06VarMo50776D.mo47422e();
        if (this.f58211x0.m55899e() == -9223372036854775807L) {
            m56756C1(new sw5(-9223372036854775807L, j10, j11, jM58250T, iMo47422e, null));
            if (this.f58152A0) {
                mo45969Z0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.f58153B;
        if (arrayDeque.isEmpty()) {
            long j12 = this.f58200r0;
            if (j12 != -9223372036854775807L) {
                long j13 = this.f58213y0;
                if (j13 != -9223372036854775807L) {
                }
            }
            m56756C1(new sw5(-9223372036854775807L, j10, j11, jM58250T, iMo47422e, null));
            if (this.f58211x0.m55899e() != -9223372036854775807L) {
                mo45969Z0();
                return;
            }
            return;
        }
        arrayDeque.add(new sw5(this.f58200r0, j10, j11, jM58250T, iMo47422e, null));
    }

    /* JADX INFO: renamed from: c1 */
    public abstract void mo45978c1() throws lj5;

    /* JADX INFO: renamed from: d0 */
    public final void m56761d0() {
        try {
            hw5 hw5Var = this.f58170N;
            if (hw5Var == null) {
                throw null;
            }
            hw5Var.mo49481J0();
            mo45990x0();
        } catch (Throwable th2) {
            mo45990x0();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public void mo54858d1(long j10) {
    }

    /* JADX INFO: renamed from: e0 */
    public final void m56762e0() {
        this.f58200r0 = -9223372036854775807L;
        this.f58201s0 = -9223372036854775807L;
        m56757D1().m55907m(-9223372036854775807L);
        this.f58213y0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e1 */
    public abstract void mo45981e1(wi5 wi5Var) throws lj5;

    /* JADX INFO: renamed from: f0 */
    public final boolean m56763f0(int i10) throws lj5 {
        dm5 dm5VarM58243M = m58243M();
        wi5 wi5Var = this.f58208w;
        wi5Var.mo54705a();
        int iM58252V = m58252V(dm5VarM58243M, wi5Var, i10 | 4);
        if (iM58252V == -5) {
            mo45966W0(dm5VarM58243M);
            return true;
        }
        if (iM58252V != -4 || !wi5Var.m54706b()) {
            return false;
        }
        this.f58203t0 = true;
        m56755B1();
        return false;
    }

    /* JADX INFO: renamed from: f1 */
    public final void m56764f1() {
        m56762e0();
        this.f58192j0 = false;
        this.f58214z.mo54705a();
        this.f58212y.mo54705a();
        this.f58191i0 = false;
        this.f58155C.m55303b();
    }

    @Override // com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: g */
    public final int mo47995g(lv5 lv5Var) throws lj5 {
        try {
            return mo45940E0(this.f58206v, lv5Var);
        } catch (yw5 e10) {
            throw m58251U(e10, lv5Var, false, 4002);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0194 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a4 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01ca A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x036c A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x038d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0392 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:232:0x03af A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:240:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:243:0x03f1 A[Catch: CryptoException -> 0x0010, IllegalStateException -> 0x0076, TryCatch #1 {CryptoException -> 0x0010, blocks: (B:3:0x0003, B:5:0x0007, B:12:0x0014, B:14:0x0019, B:17:0x0021, B:23:0x003d, B:25:0x005c, B:27:0x006a, B:38:0x0087, B:33:0x0080, B:257:0x041e, B:261:0x042d, B:263:0x0437, B:265:0x0442, B:267:0x0447, B:270:0x044f, B:272:0x0453, B:274:0x045b, B:275:0x0466, B:278:0x046b, B:280:0x046f, B:283:0x0489, B:284:0x048e, B:241:0x03eb, B:243:0x03f1, B:248:0x0401, B:251:0x0407, B:252:0x0411, B:254:0x0416), top: B:419:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:246:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:248:0x0401 A[Catch: CryptoException -> 0x0010, IllegalStateException -> 0x0076, TryCatch #1 {CryptoException -> 0x0010, blocks: (B:3:0x0003, B:5:0x0007, B:12:0x0014, B:14:0x0019, B:17:0x0021, B:23:0x003d, B:25:0x005c, B:27:0x006a, B:38:0x0087, B:33:0x0080, B:257:0x041e, B:261:0x042d, B:263:0x0437, B:265:0x0442, B:267:0x0447, B:270:0x044f, B:272:0x0453, B:274:0x045b, B:275:0x0466, B:278:0x046b, B:280:0x046f, B:283:0x0489, B:284:0x048e, B:241:0x03eb, B:243:0x03f1, B:248:0x0401, B:251:0x0407, B:252:0x0411, B:254:0x0416), top: B:419:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x041c  */
    /* JADX WARN: Code duplicated, block: B:260:0x0425 A[LOOP:0: B:127:0x0200->B:260:0x0425, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:398:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:400:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:404:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:407:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:409:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:412:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:413:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:429:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x067d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:? A[LOOP:5: B:64:0x00d6->B:490:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, EDGE_INSN: B:70:0x00e9->B:110:0x01c4 BREAK  A[LOOP:5: B:64:0x00d6->B:490:?], TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0107 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x011f A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x012e A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TRY_ENTER, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0132 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0181 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaFormat, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: h */
    public void mo45983h(long j10, long j11) throws Throwable {
        boolean z10;
        ?? r10;
        boolean z11;
        ?? r11;
        jw5 jw5VarMo45993z0;
        int i10;
        StackTraceElement[] stackTrace;
        ?? r12;
        boolean z12;
        dm5 dm5VarM58243M;
        wi5 wi5Var;
        int iM58252V;
        byte b10;
        lv5 lv5Var;
        long jM58242L;
        lv5 lv5Var2;
        boolean z13;
        boolean z14;
        boolean z15;
        ByteBuffer byteBuffer;
        int i11;
        MediaCodec.BufferInfo bufferInfo;
        long j12;
        int i12;
        long j13;
        boolean z16;
        lv5 lv5Var3;
        Throwable th2;
        boolean z17;
        boolean z18 = true;
        try {
            try {
                if (this.f58205u0) {
                    mo45978c1();
                    return;
                }
                byte b11 = 2;
                int i13 = 2;
                r10 = 2;
                if (this.f58159E == null && !m56763f0(2)) {
                    return;
                }
                m56770k0();
                byte b12 = -5;
                ?? r13 = 0;
                try {
                    try {
                        try {
                            if (this.f58190h0) {
                                try {
                                    try {
                                        Trace.beginSection("bypassRender");
                                        while (true) {
                                            g64.m49637h(this.f58205u0 ^ z18);
                                            yv5 yv5Var = this.f58214z;
                                            try {
                                                if (yv5Var.m58387r()) {
                                                    ByteBuffer byteBuffer2 = yv5Var.f59110d;
                                                    int i14 = this.f58187e0;
                                                    int iM58386q = yv5Var.m58386q();
                                                    long j14 = yv5Var.f59111e;
                                                    boolean zM56759F1 = m56759F1(m58242L(), yv5Var.m58385p());
                                                    boolean zM54706b = yv5Var.m54706b();
                                                    lv5 lv5Var4 = this.f58161F;
                                                    if (lv5Var4 == null) {
                                                        throw r13;
                                                    }
                                                    if (mo45971a1(j10, j11, null, byteBuffer2, i14, 0, iM58386q, j14, zM56759F1, zM54706b, lv5Var4)) {
                                                        mo45984i1(yv5Var.m58385p());
                                                        yv5Var.mo54705a();
                                                        r12 = 0;
                                                    } else {
                                                        z18 = true;
                                                    }
                                                    z12 = false;
                                                    break;
                                                }
                                                r12 = r13;
                                                if (this.f58203t0) {
                                                    z18 = true;
                                                    this.f58205u0 = true;
                                                    z12 = false;
                                                    break;
                                                }
                                                z18 = true;
                                                if (this.f58191i0) {
                                                    g64.m49637h(yv5Var.m58388s(this.f58212y));
                                                    z12 = false;
                                                    this.f58191i0 = false;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (this.f58192j0) {
                                                    if (!yv5Var.m58387r()) {
                                                        m56750Y0();
                                                        this.f58192j0 = z12;
                                                        m56770k0();
                                                        if (!this.f58190h0) {
                                                            break;
                                                        }
                                                        g64.m49637h(!this.f58203t0);
                                                        dm5VarM58243M = m58243M();
                                                        wi5Var = this.f58212y;
                                                        wi5Var.mo54705a();
                                                        while (true) {
                                                            wi5Var.mo54705a();
                                                            iM58252V = m58252V(dm5VarM58243M, wi5Var, z12 ? 1 : 0);
                                                            b10 = -5;
                                                            if (iM58252V != -5) {
                                                                mo45966W0(dm5VarM58243M);
                                                                break;
                                                            }
                                                            if (iM58252V != -4) {
                                                                if (mo50774A()) {
                                                                    break;
                                                                }
                                                                m56757D1().m55907m(this.f58200r0);
                                                                break;
                                                            }
                                                            if (wi5Var.m54706b()) {
                                                                this.f58203t0 = true;
                                                                m56757D1().m55907m(this.f58200r0);
                                                                break;
                                                            }
                                                            this.f58200r0 = Math.max(this.f58200r0, wi5Var.f59111e);
                                                            if (mo50774A()) {
                                                                m56757D1().m55907m(this.f58200r0);
                                                            } else {
                                                                m56757D1().m55907m(this.f58200r0);
                                                            }
                                                            if (this.f58207v0) {
                                                                lv5Var2 = this.f58159E;
                                                                if (lv5Var2 != null) {
                                                                    throw r12;
                                                                }
                                                                this.f58161F = lv5Var2;
                                                                if (Objects.equals(lv5Var2.f52281p, "audio/opus")) {
                                                                    int iM53389e = nc4.m53389e((byte[]) this.f58161F.f52284s.get(z12 ? 1 : 0));
                                                                    gt5 gt5VarM52485a = this.f58161F.m52485a();
                                                                    gt5VarM52485a.m50003l(iM53389e);
                                                                    this.f58161F = gt5VarM52485a.m50013q();
                                                                }
                                                                mo45968X0(this.f58161F, r12);
                                                                this.f58207v0 = z12;
                                                            }
                                                            wi5Var.m57434m();
                                                            lv5Var = this.f58161F;
                                                            if (lv5Var != null) {
                                                                if (wi5Var.m54709e()) {
                                                                    wi5Var.f59108b = this.f58161F;
                                                                    mo45981e1(wi5Var);
                                                                }
                                                                if (nc4.m53390f(m58242L(), wi5Var.f59111e)) {
                                                                    this.f58155C.m55302a(wi5Var, this.f58161F.f52284s);
                                                                }
                                                            }
                                                            if (!yv5Var.m58387r()) {
                                                                jM58242L = m58242L();
                                                                if (m56759F1(jM58242L, yv5Var.m58385p()) == m56759F1(jM58242L, wi5Var.f59111e)) {
                                                                }
                                                                this.f58191i0 = true;
                                                                break;
                                                            }
                                                            if (!yv5Var.m58388s(wi5Var)) {
                                                                this.f58191i0 = true;
                                                                break;
                                                            }
                                                        }
                                                        if (yv5Var.m58387r()) {
                                                            yv5Var.m57434m();
                                                        }
                                                        if (!yv5Var.m58387r()) {
                                                            break;
                                                            break;
                                                        }
                                                        continue;
                                                    } else {
                                                        b10 = -5;
                                                    }
                                                    r13 = r12;
                                                } else {
                                                    g64.m49637h(!this.f58203t0);
                                                    dm5VarM58243M = m58243M();
                                                    wi5Var = this.f58212y;
                                                    wi5Var.mo54705a();
                                                    while (true) {
                                                        wi5Var.mo54705a();
                                                        iM58252V = m58252V(dm5VarM58243M, wi5Var, z12 ? 1 : 0);
                                                        b10 = -5;
                                                        if (iM58252V != -5) {
                                                            mo45966W0(dm5VarM58243M);
                                                            break;
                                                        }
                                                        if (iM58252V != -4) {
                                                            if (mo50774A()) {
                                                                break;
                                                            }
                                                            m56757D1().m55907m(this.f58200r0);
                                                            break;
                                                        }
                                                        if (wi5Var.m54706b()) {
                                                            this.f58203t0 = true;
                                                            m56757D1().m55907m(this.f58200r0);
                                                            break;
                                                        }
                                                        this.f58200r0 = Math.max(this.f58200r0, wi5Var.f59111e);
                                                        if (mo50774A() || this.f58210x.m54708d()) {
                                                            m56757D1().m55907m(this.f58200r0);
                                                        }
                                                        if (this.f58207v0) {
                                                            lv5Var2 = this.f58159E;
                                                            if (lv5Var2 != null) {
                                                                throw r12;
                                                            }
                                                            this.f58161F = lv5Var2;
                                                            if (Objects.equals(lv5Var2.f52281p, "audio/opus") && !this.f58161F.f52284s.isEmpty()) {
                                                                int iM53389e2 = nc4.m53389e((byte[]) this.f58161F.f52284s.get(z12 ? 1 : 0));
                                                                gt5 gt5VarM52485a2 = this.f58161F.m52485a();
                                                                gt5VarM52485a2.m50003l(iM53389e2);
                                                                this.f58161F = gt5VarM52485a2.m50013q();
                                                            }
                                                            mo45968X0(this.f58161F, r12);
                                                            this.f58207v0 = z12;
                                                        }
                                                        wi5Var.m57434m();
                                                        lv5Var = this.f58161F;
                                                        if (lv5Var != null && Objects.equals(lv5Var.f52281p, "audio/opus")) {
                                                            if (wi5Var.m54709e()) {
                                                                wi5Var.f59108b = this.f58161F;
                                                                mo45981e1(wi5Var);
                                                            }
                                                            if (nc4.m53390f(m58242L(), wi5Var.f59111e)) {
                                                                this.f58155C.m55302a(wi5Var, this.f58161F.f52284s);
                                                            }
                                                        }
                                                        if (!yv5Var.m58387r()) {
                                                            jM58242L = m58242L();
                                                            if (m56759F1(jM58242L, yv5Var.m58385p()) == m56759F1(jM58242L, wi5Var.f59111e)) {
                                                            }
                                                            this.f58191i0 = true;
                                                            break;
                                                        }
                                                        if (!yv5Var.m58388s(wi5Var)) {
                                                            this.f58191i0 = true;
                                                            break;
                                                        }
                                                    }
                                                    if (yv5Var.m58387r()) {
                                                        yv5Var.m57434m();
                                                    }
                                                    if (!yv5Var.m58387r() && !this.f58203t0 && !this.f58192j0) {
                                                        break;
                                                    }
                                                    r13 = r12;
                                                }
                                            } catch (IllegalStateException e10) {
                                                e = e10;
                                                z18 = true;
                                                b12 = 0;
                                                z10 = z18;
                                                b11 = b12;
                                                z11 = e instanceof MediaCodec.CodecException;
                                                if (!z11) {
                                                    stackTrace = e.getStackTrace();
                                                    if (stackTrace.length > 0) {
                                                    }
                                                    throw e;
                                                }
                                                mo45964V0(e);
                                                if (z11) {
                                                    r11 = b11;
                                                } else {
                                                    r11 = b11;
                                                }
                                                if (r11 != 0) {
                                                    m56785s0();
                                                }
                                                jw5VarMo45993z0 = mo45993z0(e, this.f58177U);
                                                if (jw5VarMo45993z0.f51011a == 1101) {
                                                    i10 = Constant.RESULT_CODE_4006;
                                                } else {
                                                    i10 = 4003;
                                                }
                                                throw m58251U(jw5VarMo45993z0, this.f58159E, r11, i10);
                                            }
                                        }
                                        Trace.endSection();
                                    } catch (IllegalStateException e11) {
                                        e = e11;
                                    }
                                } catch (MediaCodec.CryptoException e12) {
                                    e = e12;
                                    b12 = 0;
                                    r10 = b12;
                                    throw m58251U(e, this.f58159E, r10, m93.m52715j(e.getErrorCode()));
                                }
                            } else {
                                byte b13 = -5;
                                Throwable th3 = null;
                                boolean z19 = false;
                                if (this.f58170N != null) {
                                    long jMo49557p = m58247Q().mo49557p();
                                    Trace.beginSection("drainAndFeed");
                                    long j15 = jMo49557p;
                                    while (true) {
                                        hw5 hw5Var = this.f58170N;
                                        if (hw5Var == null) {
                                            throw th3;
                                        }
                                        if (m56767i0()) {
                                            if (this.f58211x0.m55896a() || this.f58211x0.m55901g() == -9223372036854775807L || this.f58151A.presentationTimeUs - this.f58211x0.m55899e() < this.f58211x0.m55901g()) {
                                                z13 = z19;
                                            } else {
                                                z13 = z18;
                                            }
                                            if (!this.f58154B0 || this.f58151A.presentationTimeUs < m58242L() || z13) {
                                                z14 = z18;
                                            } else {
                                                z14 = z19;
                                            }
                                            this.f58189g0 = z14;
                                            if (this.f58211x0.m55906l() != -9223372036854775807L || this.f58211x0.m55906l() > this.f58151A.presentationTimeUs || z13) {
                                                z15 = z19;
                                            } else {
                                                z15 = z18;
                                            }
                                            byteBuffer = this.f58188f0;
                                            i11 = this.f58187e0;
                                            bufferInfo = this.f58151A;
                                            j12 = j15;
                                            i12 = bufferInfo.flags;
                                            j13 = bufferInfo.presentationTimeUs;
                                            z16 = this.f58189g0;
                                            lv5Var3 = this.f58161F;
                                            if (lv5Var3 == null) {
                                                throw th3;
                                            }
                                            th2 = th3;
                                            if (mo45971a1(j10, j11, hw5Var, byteBuffer, i11, i12, 1, j13, z16, z15, lv5Var3)) {
                                                mo45984i1(bufferInfo.presentationTimeUs);
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                if (!z17 && this.f58198p0 && z15) {
                                                    this.f58183a0 = m58247Q().mo49556k();
                                                }
                                                m56753w1();
                                                if (z17) {
                                                    m56755B1();
                                                } else {
                                                    j15 = j12;
                                                    if (!m56765h0(j15)) {
                                                        break;
                                                    }
                                                    th3 = th2;
                                                    z18 = true;
                                                    i13 = 2;
                                                    z19 = false;
                                                    b13 = -5;
                                                }
                                            }
                                            j15 = j12;
                                            break;
                                        }
                                        MediaCodec.BufferInfo bufferInfo2 = this.f58151A;
                                        int iMo49487c = hw5Var.mo49487c(bufferInfo2);
                                        if (iMo49487c >= 0) {
                                            bufferInfo2.presentationTimeUs -= this.f58156C0;
                                            if (!this.f58181Y) {
                                                if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                                                    m56755B1();
                                                    th2 = th3;
                                                    break;
                                                }
                                                this.f58187e0 = iMo49487c;
                                                ByteBuffer byteBufferMo49483N = hw5Var.mo49483N(iMo49487c);
                                                this.f58188f0 = byteBufferMo49483N;
                                                if (byteBufferMo49483N != null) {
                                                    byteBufferMo49483N.position(bufferInfo2.offset);
                                                    this.f58188f0.limit(bufferInfo2.offset + bufferInfo2.size);
                                                }
                                                lv5 lv5Var5 = (lv5) this.f58211x0.m55900f().m51111e(bufferInfo2.presentationTimeUs);
                                                if (lv5Var5 == null && this.f58215z0 && this.f58172P != null) {
                                                    lv5Var5 = (lv5) this.f58211x0.m55900f().m51110d();
                                                }
                                                if (lv5Var5 == null) {
                                                    if (this.f58173Q && this.f58161F != null) {
                                                    }
                                                    if (this.f58211x0.m55896a()) {
                                                        z13 = z19;
                                                    } else {
                                                        z13 = z19;
                                                    }
                                                    if (this.f58154B0) {
                                                        z14 = z18;
                                                    } else {
                                                        z14 = z18;
                                                    }
                                                    this.f58189g0 = z14;
                                                    if (this.f58211x0.m55906l() != -9223372036854775807L) {
                                                        z15 = z19;
                                                    } else {
                                                        z15 = z19;
                                                    }
                                                    byteBuffer = this.f58188f0;
                                                    i11 = this.f58187e0;
                                                    bufferInfo = this.f58151A;
                                                    j12 = j15;
                                                    i12 = bufferInfo.flags;
                                                    j13 = bufferInfo.presentationTimeUs;
                                                    z16 = this.f58189g0;
                                                    lv5Var3 = this.f58161F;
                                                    if (lv5Var3 == null) {
                                                        throw th3;
                                                    }
                                                    th2 = th3;
                                                    if (mo45971a1(j10, j11, hw5Var, byteBuffer, i11, i12, 1, j13, z16, z15, lv5Var3)) {
                                                        mo45984i1(bufferInfo.presentationTimeUs);
                                                        if ((bufferInfo.flags & 4) != 0) {
                                                            z17 = true;
                                                        } else {
                                                            z17 = false;
                                                        }
                                                        if (!z17) {
                                                            this.f58183a0 = m58247Q().mo49556k();
                                                        }
                                                        m56753w1();
                                                        if (z17) {
                                                            m56755B1();
                                                        } else {
                                                            j15 = j12;
                                                            if (!m56765h0(j15)) {
                                                                break;
                                                                break;
                                                            }
                                                            th3 = th2;
                                                            z18 = true;
                                                            i13 = 2;
                                                            z19 = false;
                                                            b13 = -5;
                                                        }
                                                    }
                                                    j15 = j12;
                                                    break;
                                                }
                                                this.f58161F = lv5Var5;
                                                lv5 lv5Var6 = this.f58161F;
                                                if (lv5Var6 == null) {
                                                    throw th3;
                                                }
                                                mo45968X0(lv5Var6, this.f58172P);
                                                this.f58173Q = z19;
                                                this.f58215z0 = z19;
                                                if (this.f58211x0.m55896a()) {
                                                    z13 = z19;
                                                } else {
                                                    z13 = z19;
                                                }
                                                if (this.f58154B0) {
                                                    z14 = z18;
                                                } else {
                                                    z14 = z18;
                                                }
                                                this.f58189g0 = z14;
                                                if (this.f58211x0.m55906l() != -9223372036854775807L) {
                                                    z15 = z19;
                                                } else {
                                                    z15 = z19;
                                                }
                                                byteBuffer = this.f58188f0;
                                                i11 = this.f58187e0;
                                                bufferInfo = this.f58151A;
                                                j12 = j15;
                                                i12 = bufferInfo.flags;
                                                j13 = bufferInfo.presentationTimeUs;
                                                z16 = this.f58189g0;
                                                lv5Var3 = this.f58161F;
                                                if (lv5Var3 == null) {
                                                    throw th3;
                                                }
                                                th2 = th3;
                                                if (mo45971a1(j10, j11, hw5Var, byteBuffer, i11, i12, 1, j13, z16, z15, lv5Var3)) {
                                                    mo45984i1(bufferInfo.presentationTimeUs);
                                                    if ((bufferInfo.flags & 4) != 0) {
                                                        z17 = true;
                                                    } else {
                                                        z17 = false;
                                                    }
                                                    if (!z17) {
                                                        this.f58183a0 = m58247Q().mo49556k();
                                                    }
                                                    m56753w1();
                                                    if (z17) {
                                                        m56755B1();
                                                    } else {
                                                        j15 = j12;
                                                        if (!m56765h0(j15)) {
                                                            break;
                                                            break;
                                                        }
                                                        th3 = th2;
                                                        z18 = true;
                                                        i13 = 2;
                                                        z19 = false;
                                                        b13 = -5;
                                                    }
                                                }
                                                j15 = j12;
                                                break;
                                            }
                                            this.f58181Y = z19;
                                            hw5Var.mo49491g(iMo49487c, z19);
                                            th2 = th3;
                                            if (!m56765h0(j15)) {
                                                break;
                                                break;
                                            }
                                            th3 = th2;
                                            z18 = true;
                                            i13 = 2;
                                            z19 = false;
                                            b13 = -5;
                                        } else {
                                            if (iMo49487c != -2) {
                                                if (this.f58182Z && (this.f58203t0 || this.f58195m0 == i13)) {
                                                    m56755B1();
                                                }
                                                long j16 = this.f58183a0;
                                                if (j16 != -9223372036854775807L && j16 + 100 < m58247Q().mo49556k()) {
                                                    m56755B1();
                                                }
                                                th2 = th3;
                                                break;
                                            }
                                            this.f58199q0 = z18;
                                            hw5 hw5Var2 = this.f58170N;
                                            if (hw5Var2 == null) {
                                                throw th3;
                                            }
                                            MediaFormat mediaFormatMo49489e = hw5Var2.mo49489e();
                                            if (this.f58178V != 0 && mediaFormatMo49489e.getInteger("width") == 32 && mediaFormatMo49489e.getInteger("height") == 32) {
                                                this.f58181Y = z18;
                                            } else {
                                                if (Build.VERSION.SDK_INT >= 29 && !this.f58162F0.isEmpty()) {
                                                    w94<String> w94Var = this.f58162F0;
                                                    aj5 aj5Var = aj5.f42804b;
                                                    zi5 zi5Var = new zi5();
                                                    for (String str : w94Var) {
                                                        if (mediaFormatMo49489e.containsKey(str)) {
                                                            int valueTypeForKey = mediaFormatMo49489e.getValueTypeForKey(str);
                                                            if (valueTypeForKey == z18) {
                                                                zi5Var.m58710a(str, mediaFormatMo49489e.getInteger(str));
                                                            } else if (valueTypeForKey == i13) {
                                                                zi5Var.m58711b(str, mediaFormatMo49489e.getLong(str));
                                                            } else if (valueTypeForKey == 3) {
                                                                zi5Var.m58712c(str, mediaFormatMo49489e.getFloat(str));
                                                            } else if (valueTypeForKey == 4) {
                                                                zi5Var.m58713d(str, mediaFormatMo49489e.getString(str));
                                                            } else if (valueTypeForKey == 5) {
                                                                zi5Var.m58714e(str, mediaFormatMo49489e.getByteBuffer(str));
                                                            }
                                                        }
                                                    }
                                                    aj5 aj5VarM58716g = zi5Var.m58716g();
                                                    if (!aj5VarM58716g.equals(this.f58160E0)) {
                                                        this.f58160E0 = aj5VarM58716g;
                                                        mo45974b1(aj5VarM58716g);
                                                    }
                                                }
                                                this.f58172P = mediaFormatMo49489e;
                                                this.f58173Q = z18;
                                            }
                                            th2 = th3;
                                            if (!m56765h0(j15)) {
                                                break;
                                                break;
                                            }
                                            th3 = th2;
                                            z18 = true;
                                            i13 = 2;
                                            z19 = false;
                                            b13 = -5;
                                        }
                                        z11 = e instanceof MediaCodec.CodecException;
                                        if (!z11) {
                                            stackTrace = e.getStackTrace();
                                            if (stackTrace.length > 0 || !stackTrace[b11].getClassName().equals("android.media.MediaCodec")) {
                                                throw e;
                                            }
                                        }
                                        mo45964V0(e);
                                        if (z11 || !((MediaCodec.CodecException) e).isRecoverable()) {
                                            r11 = b11;
                                        } else {
                                            r11 = z10;
                                        }
                                        if (r11 != 0) {
                                            m56785s0();
                                        }
                                        jw5VarMo45993z0 = mo45993z0(e, this.f58177U);
                                        if (jw5VarMo45993z0.f51011a == 1101) {
                                            i10 = Constant.RESULT_CODE_4006;
                                        } else {
                                            i10 = 4003;
                                        }
                                        throw m58251U(jw5VarMo45993z0, this.f58159E, r11, i10);
                                    }
                                    do {
                                        sw5 sw5VarM56757D1 = m56757D1();
                                        d06 d06VarMo50776D = mo50776D();
                                        if (d06VarMo50776D == null) {
                                            throw th2;
                                        }
                                        sw5VarM56757D1.m55903i(d06VarMo50776D.mo47422e());
                                        hw5 hw5Var3 = this.f58170N;
                                        if (hw5Var3 != null && this.f58195m0 != 2 && !this.f58203t0) {
                                            if (this.f58186d0 < 0) {
                                                int iMo49493i = hw5Var3.mo49493i();
                                                this.f58186d0 = iMo49493i;
                                                if (iMo49493i >= 0) {
                                                    wi5 wi5Var2 = this.f58210x;
                                                    wi5Var2.f59110d = hw5Var3.mo49488d(iMo49493i);
                                                    wi5Var2.mo54705a();
                                                }
                                            }
                                            z10 = true;
                                            if (this.f58195m0 == 1) {
                                                if (!this.f58182Z) {
                                                    this.f58198p0 = true;
                                                    hw5Var3.mo49494k(this.f58186d0, 0, 0, 0L, 4);
                                                    m56789v1();
                                                }
                                                this.f58195m0 = 2;
                                                break;
                                            }
                                            try {
                                                if (this.f58180X) {
                                                    this.f58180X = false;
                                                    ByteBuffer byteBuffer3 = this.f58210x.f59110d;
                                                    if (byteBuffer3 == null) {
                                                        throw th2;
                                                    }
                                                    byteBuffer3.put(f58150G0);
                                                    hw5Var3.mo49494k(this.f58186d0, 0, 38, 0L, 0);
                                                    m56789v1();
                                                    this.f58197o0 = true;
                                                } else {
                                                    if (this.f58194l0 == 1) {
                                                        int i15 = 0;
                                                        while (true) {
                                                            lv5 lv5Var7 = this.f58171O;
                                                            if (lv5Var7 == null) {
                                                                throw th2;
                                                            }
                                                            if (i15 >= lv5Var7.f52284s.size()) {
                                                                this.f58194l0 = 2;
                                                                break;
                                                            }
                                                            byte[] bArr = (byte[]) this.f58171O.f52284s.get(i15);
                                                            ByteBuffer byteBuffer4 = this.f58210x.f59110d;
                                                            if (byteBuffer4 == null) {
                                                                throw th2;
                                                            }
                                                            byteBuffer4.put(bArr);
                                                            i15++;
                                                        }
                                                    }
                                                    ByteBuffer byteBuffer5 = this.f58210x.f59110d;
                                                    if (byteBuffer5 == null) {
                                                        throw th2;
                                                    }
                                                    int iPosition = byteBuffer5.position();
                                                    final dm5 dm5VarM58243M2 = m58243M();
                                                    try {
                                                        hw5Var3.mo50469l(new Runnable() { // from class: com.google.android.gms.internal.ads.qw5
                                                            @Override // java.lang.Runnable
                                                            public final /* synthetic */ void run() {
                                                                this.f55222a.m56787t1(dm5VarM58243M2);
                                                            }
                                                        });
                                                        int i16 = this.f58157D.get();
                                                        if (i16 == -3) {
                                                            if (!mo50774A()) {
                                                                break;
                                                            }
                                                            m56757D1().m55907m(m56791x1());
                                                            break;
                                                        }
                                                        if (i16 == -5) {
                                                            if (this.f58194l0 == 2) {
                                                                this.f58210x.mo54705a();
                                                                this.f58194l0 = 1;
                                                            }
                                                            mo45966W0(dm5VarM58243M2);
                                                        } else {
                                                            wi5 wi5Var3 = this.f58210x;
                                                            if (wi5Var3.m54706b()) {
                                                                m56757D1().m55907m(m56791x1());
                                                                if (this.f58194l0 == 2) {
                                                                    wi5Var3.mo54705a();
                                                                    this.f58194l0 = 1;
                                                                }
                                                                this.f58203t0 = true;
                                                                if (this.f58197o0) {
                                                                    if (!this.f58182Z) {
                                                                        this.f58198p0 = true;
                                                                        hw5Var3.mo49494k(this.f58186d0, 0, 0, 0L, 4);
                                                                        m56789v1();
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
                                                                m56755B1();
                                                                break;
                                                            }
                                                            if (this.f58197o0 || wi5Var3.m54707c()) {
                                                                long j17 = wi5Var3.f59111e;
                                                                if (!mo45938D0(wi5Var3)) {
                                                                    boolean zM57433l = wi5Var3.m57433l();
                                                                    if (zM57433l) {
                                                                        wi5Var3.f59109c.m55725c(iPosition);
                                                                    }
                                                                    if (this.f58207v0) {
                                                                        sw5 sw5VarM56757D2 = m56757D1();
                                                                        j53 j53VarM55900f = sw5VarM56757D2.m55900f();
                                                                        lv5 lv5Var8 = this.f58159E;
                                                                        if (lv5Var8 == null) {
                                                                            throw th2;
                                                                        }
                                                                        j53VarM55900f.m51107a(j17, lv5Var8);
                                                                        sw5VarM56757D2.m55905k(true);
                                                                        this.f58207v0 = false;
                                                                    }
                                                                    this.f58200r0 = Math.max(this.f58200r0, j17);
                                                                    long jM58250T = m58250T();
                                                                    if (jM58250T == -9223372036854775807L || j17 - m56757D1().m55899e() < jM58250T) {
                                                                        this.f58201s0 = Math.max(this.f58201s0, j17);
                                                                    }
                                                                    if (mo50774A() || wi5Var3.m54708d()) {
                                                                        m56757D1().m55907m(m56791x1());
                                                                    }
                                                                    wi5Var3.m57434m();
                                                                    if (wi5Var3.m54709e()) {
                                                                        mo45981e1(wi5Var3);
                                                                    }
                                                                    if (this.f58154B0) {
                                                                        long j18 = this.f58200r0;
                                                                        if (j17 <= j18) {
                                                                            this.f58156C0 += (j18 - j17) + 1;
                                                                        }
                                                                        this.f58200r0 = j17;
                                                                        this.f58201s0 = j17;
                                                                        this.f58154B0 = false;
                                                                    }
                                                                    mo45935B0(wi5Var3);
                                                                    int iMo45937C0 = mo45937C0(wi5Var3);
                                                                    long j19 = j17 + this.f58156C0;
                                                                    if (zM57433l) {
                                                                        hw5Var3.mo49490f(this.f58186d0, 0, wi5Var3.f59109c, j19, iMo45937C0);
                                                                    } else {
                                                                        int i17 = this.f58186d0;
                                                                        ByteBuffer byteBuffer6 = wi5Var3.f59110d;
                                                                        if (byteBuffer6 == null) {
                                                                            throw th2;
                                                                        }
                                                                        hw5Var3.mo49494k(i17, 0, byteBuffer6.limit(), j19, iMo45937C0);
                                                                    }
                                                                    m56789v1();
                                                                    this.f58197o0 = true;
                                                                    this.f58194l0 = 0;
                                                                    this.f58209w0.f45374c++;
                                                                }
                                                            } else {
                                                                wi5Var3.mo54705a();
                                                                this.f58209w0.f45375d++;
                                                                if (this.f58194l0 == 2) {
                                                                    this.f58194l0 = 1;
                                                                }
                                                            }
                                                        }
                                                    } catch (vi5 e13) {
                                                        mo45964V0(e13);
                                                        m56763f0(0);
                                                        m56761d0();
                                                    }
                                                }
                                            } catch (IllegalStateException e14) {
                                                e = e14;
                                                b11 = 0;
                                                z11 = e instanceof MediaCodec.CodecException;
                                                if (!z11) {
                                                    stackTrace = e.getStackTrace();
                                                    if (stackTrace.length > 0) {
                                                    }
                                                    throw e;
                                                }
                                                mo45964V0(e);
                                                if (z11) {
                                                    r11 = b11;
                                                } else {
                                                    r11 = b11;
                                                }
                                                if (r11 != 0) {
                                                    m56785s0();
                                                }
                                                jw5VarMo45993z0 = mo45993z0(e, this.f58177U);
                                                if (jw5VarMo45993z0.f51011a == 1101) {
                                                    i10 = Constant.RESULT_CODE_4006;
                                                } else {
                                                    i10 = 4003;
                                                }
                                                throw m58251U(jw5VarMo45993z0, this.f58159E, r11, i10);
                                            }
                                        }
                                        break;
                                    } while (m56765h0(j15));
                                    Trace.endSection();
                                } else {
                                    this.f58209w0.f45375d += m58253W(j10);
                                    m56763f0(1);
                                }
                            }
                            this.f58209w0.m47814a();
                        } catch (IllegalStateException e15) {
                            e = e15;
                            b11 = 0;
                            z10 = true;
                        }
                    } catch (MediaCodec.CryptoException e16) {
                        e = e16;
                    } catch (IllegalStateException e17) {
                        e = e17;
                    }
                } catch (MediaCodec.CryptoException e18) {
                    e = e18;
                    throw m58251U(e, this.f58159E, r10, m93.m52715j(e.getErrorCode()));
                } catch (IllegalStateException e19) {
                    e = e19;
                }
            } catch (MediaCodec.CryptoException e20) {
                e = e20;
                r10 = 0;
            }
        } catch (IllegalStateException e21) {
            e = e21;
            z10 = true;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m56765h0(long j10) {
        return this.f58167K == -9223372036854775807L || m58247Q().mo49557p() - j10 < this.f58167K;
    }

    /* JADX INFO: renamed from: h1 */
    public final long m56766h1() {
        return this.f58213y0;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m56767i0() {
        return this.f58187e0 >= 0;
    }

    /* JADX INFO: renamed from: i1 */
    public void mo45984i1(long j10) {
        this.f58213y0 = Math.max(j10, this.f58213y0);
        while (true) {
            ArrayDeque arrayDeque = this.f58153B;
            if (arrayDeque.isEmpty() || j10 < ((sw5) arrayDeque.peek()).m55897c()) {
                return;
            }
            sw5 sw5Var = (sw5) arrayDeque.poll();
            sw5Var.getClass();
            m56756C1(sw5Var);
            mo45969Z0();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m56768j0() {
        this.f58152A0 = true;
    }

    /* JADX INFO: renamed from: j1 */
    public final boolean m56769j1() {
        if (this.f58159E == null) {
            return false;
        }
        if (m58254X() || m56767i0()) {
            return true;
        }
        return this.f58185c0 != -9223372036854775807L && m58247Q().mo49557p() < this.f58185c0;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0253 A[Catch: pw5 -> 0x0084, TryCatch #5 {pw5 -> 0x0084, blocks: (B:25:0x0057, B:27:0x005e, B:29:0x0062, B:31:0x0078, B:36:0x0089, B:40:0x0095, B:42:0x009d, B:44:0x00a1, B:46:0x00a5, B:48:0x00ae, B:129:0x023a, B:131:0x0253, B:133:0x025c, B:136:0x0263, B:137:0x0265, B:132:0x0256, B:139:0x0267, B:140:0x0268, B:142:0x026d, B:143:0x026e, B:144:0x0278, B:38:0x008c, B:39:0x0094, B:146:0x027b), top: B:159:0x0057, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0256 A[Catch: pw5 -> 0x0084, TryCatch #5 {pw5 -> 0x0084, blocks: (B:25:0x0057, B:27:0x005e, B:29:0x0062, B:31:0x0078, B:36:0x0089, B:40:0x0095, B:42:0x009d, B:44:0x00a1, B:46:0x00a5, B:48:0x00ae, B:129:0x023a, B:131:0x0253, B:133:0x025c, B:136:0x0263, B:137:0x0265, B:132:0x0256, B:139:0x0267, B:140:0x0268, B:142:0x026d, B:143:0x026e, B:144:0x0278, B:38:0x008c, B:39:0x0094, B:146:0x027b), top: B:159:0x0057, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0262  */
    /* JADX WARN: Code duplicated, block: B:160:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.google.android.gms.internal.ads.fw5] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.gms.internal.ads.lw5] */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.google.android.gms.internal.ads.ew5] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k0 */
    public final void m56770k0() throws lj5 {
        lv5 lv5Var;
        boolean z10;
        ?? r10;
        pw5 pw5Var;
        pw5 pw5Var2;
        long j10;
        boolean z11;
        if (this.f58170N != null || this.f58190h0 || (lv5Var = this.f58159E) == null) {
            return;
        }
        boolean z12 = true;
        if (m56772l0(lv5Var)) {
            m56750Y0();
            String str = lv5Var.f52281p;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.f58214z.m58384o(32);
            } else {
                this.f58214z.m58384o(1);
            }
            this.f58190h0 = true;
            return;
        }
        bv5 bv5Var = this.f58164H;
        this.f58163G = bv5Var;
        if (bv5Var != null) {
            g64.m49637h(true);
            bv5 bv5Var2 = this.f58163G;
            HashSet hashSet = C9371qa.f54885a;
            bv5Var2.mo47376k();
        }
        try {
            lv5 lv5Var2 = this.f58159E;
            MediaCrypto mediaCrypto = null;
            if (lv5Var2 == null) {
                throw null;
            }
            if (this.f58175S == null) {
                try {
                    List listMo45942F0 = mo45942F0(this.f58206v, lv5Var2, false);
                    listMo45942F0.isEmpty();
                    this.f58175S = new ArrayDeque();
                    if (!listMo45942F0.isEmpty()) {
                        this.f58175S.add((lw5) listMo45942F0.get(0));
                    }
                    this.f58176T = null;
                } catch (yw5 e10) {
                    throw new pw5(lv5Var2, (Throwable) e10, false, -49998);
                }
            }
            if (this.f58175S.isEmpty()) {
                throw new pw5(lv5Var2, (Throwable) null, false, -49999);
            }
            ArrayDeque arrayDeque = this.f58175S;
            if (arrayDeque == null) {
                throw null;
            }
            while (this.f58170N == null) {
                lw5 lw5Var = (lw5) arrayDeque.peekFirst();
                if (lw5Var == null) {
                    throw mediaCrypto;
                }
                mo45934A0(lv5Var2);
                if (!mo45985m0(lw5Var)) {
                    return;
                }
                try {
                    this.f58177U = lw5Var;
                    lv5 lv5Var3 = this.f58159E;
                    if (lv5Var3 == null) {
                        throw mediaCrypto;
                    }
                    String str2 = lw5Var.f52309a;
                    float fMo45960S0 = mo45960S0(this.f58169M, lv5Var3, m58244N());
                    if (fMo45960S0 <= LlmConfig.TEMPERATURE_MIN) {
                        fMo45960S0 = -1.0f;
                    }
                    long jMo49557p = m58247Q().mo49557p();
                    z10 = z12;
                    try {
                        ?? Mo45952L0 = mo45952L0(lw5Var, lv5Var3, mediaCrypto, fMo45960S0);
                        int i10 = Build.VERSION.SDK_INT;
                        if (i10 >= 31) {
                            LogSessionId logSessionIdM53978a = m58246P().m53978a();
                            j10 = jMo49557p;
                            if (!logSessionIdM53978a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                                Mo45952L0.f47200b.setString("log-session-id", logSessionIdM53978a.getStringId());
                            }
                        } else {
                            j10 = jMo49557p;
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder(str2.length() + 12);
                            sb2.append("createCodec:");
                            sb2.append(str2);
                            Trace.beginSection(sb2.toString());
                            hw5 hw5VarMo49475a = this.f58204u.mo49475a(Mo45952L0);
                            this.f58170N = hw5VarMo49475a;
                            this.f58184b0 = hw5VarMo49475a.mo50468j(new rw5(this, null));
                            Trace.endSection();
                            long jMo49557p2 = m58247Q().mo49557p();
                            if (!lw5Var.m52505c(this.f58202t, lv5Var3)) {
                                Object[] objArr = {lv5.m52484e(lv5Var3), str2};
                                String str3 = m93.f52494a;
                                t82.m56035c("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", objArr));
                            }
                            this.f58174R = fMo45960S0;
                            this.f58171O = lv5Var3;
                            HashSet hashSet2 = C9371qa.f54885a;
                            this.f58178V = 0;
                            this.f58179W = (i10 == 29 && "c2.android.aac.decoder".equals(str2)) ? z10 : false;
                            String str4 = lw5Var.f52309a;
                            if (i10 > 29 || (!"OMX.broadcom.video_decoder.tunnel".equals(str4) && !"OMX.broadcom.video_decoder.tunnel.secure".equals(str4) && !"OMX.bcm.vdec.avc.tunnel".equals(str4) && !"OMX.bcm.vdec.avc.tunnel.secure".equals(str4) && !"OMX.bcm.vdec.hevc.tunnel".equals(str4) && !"OMX.bcm.vdec.hevc.tunnel.secure".equals(str4))) {
                                z11 = ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && lw5Var.f52314f) ? z10 : false;
                            }
                            this.f58182Z = z11;
                            if (this.f58170N == null) {
                                throw null;
                            }
                            if (mo50786i() == 2) {
                                this.f58185c0 = m58247Q().mo49557p() + 1000;
                            }
                            this.f58209w0.f45372a++;
                            long j11 = jMo49557p2 - j10;
                            if (i10 >= 31 && !this.f58162F0.isEmpty()) {
                                hw5 hw5Var = this.f58170N;
                                if (hw5Var == null) {
                                    throw null;
                                }
                                hw5Var.mo49495m(new ArrayList(this.f58162F0));
                            }
                            Mo45952L0 = lw5Var;
                            try {
                                mo45961T0(str2, Mo45952L0, jMo49557p2, j11);
                            } catch (Exception e11) {
                                e = e11;
                                r10 = Mo45952L0;
                                t82.m56036d("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r10.f52309a), e);
                                arrayDeque.removeFirst();
                                pw5Var = new pw5(lv5Var2, (Throwable) e, false, (lw5) r10);
                                mo45964V0(pw5Var);
                                pw5Var2 = this.f58176T;
                                if (pw5Var2 == null) {
                                    this.f58176T = pw5Var;
                                } else {
                                    this.f58176T = pw5Var2.m54458a(pw5Var);
                                }
                                if (!arrayDeque.isEmpty()) {
                                    throw this.f58176T;
                                }
                            }
                            z12 = z10;
                            mediaCrypto = null;
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        r10 = lw5Var;
                    }
                } catch (Exception e13) {
                    e = e13;
                    z10 = z12;
                }
                r10 = lw5Var;
                t82.m56036d("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r10.f52309a), e);
                arrayDeque.removeFirst();
                pw5Var = new pw5(lv5Var2, (Throwable) e, false, (lw5) r10);
                mo45964V0(pw5Var);
                pw5Var2 = this.f58176T;
                if (pw5Var2 == null) {
                    this.f58176T = pw5Var;
                } else {
                    this.f58176T = pw5Var2.m54458a(pw5Var);
                }
                if (!arrayDeque.isEmpty()) {
                    throw this.f58176T;
                }
                z12 = z10;
                mediaCrypto = null;
            }
            this.f58175S = mediaCrypto;
        } catch (pw5 e14) {
            throw m58251U(e14, lv5Var, false, 4001);
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final float m56771k1() {
        return this.f58168L;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m56772l0(lv5 lv5Var) {
        return this.f58164H == null && mo54851G0(lv5Var);
    }

    /* JADX INFO: renamed from: l1 */
    public final hn5 m56773l1() {
        return this.f58165I;
    }

    @Override // com.google.android.gms.internal.ads.yi5, com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: m */
    public final int mo51868m() {
        return 8;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean mo45985m0(lw5 lw5Var) {
        return true;
    }

    /* JADX INFO: renamed from: m1 */
    public final void m56774m1() {
        m56793y1(this.f58171O);
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m56775n0() {
        return this.f58190h0;
    }

    /* JADX INFO: renamed from: n1 */
    public final long m56776n1() {
        return this.f58211x0.m55906l();
    }

    /* JADX INFO: renamed from: o0 */
    public final hw5 m56777o0() {
        return this.f58170N;
    }

    /* JADX INFO: renamed from: o1 */
    public final long m56778o1() {
        return this.f58200r0;
    }

    /* JADX INFO: renamed from: p0 */
    public final lv5 m56779p0() {
        return this.f58171O;
    }

    /* JADX INFO: renamed from: p1 */
    public final long m56780p1() {
        return this.f58211x0.m55899e();
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: q */
    public void mo45987q(float f10, float f11) throws lj5 {
        this.f58168L = f10;
        this.f58169M = f11;
        m56793y1(this.f58171O);
    }

    /* JADX INFO: renamed from: q0 */
    public final MediaFormat m56781q0() {
        return this.f58172P;
    }

    /* JADX INFO: renamed from: q1 */
    public final long m56782q1() {
        return this.f58211x0.m55898d();
    }

    /* JADX INFO: renamed from: r0 */
    public final lw5 m56783r0() {
        return this.f58177U;
    }

    /* JADX INFO: renamed from: r1 */
    public final void m56784r1(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f58158D0.m46293b(mediaFormat);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m56785s0() {
        try {
            hw5 hw5Var = this.f58170N;
            if (hw5Var != null) {
                hw5Var.mo49482K0();
                this.f58209w0.f45373b++;
                lw5 lw5Var = this.f58177U;
                if (lw5Var == null) {
                    throw null;
                }
                mo45962U0(lw5Var.f52309a);
            }
            this.f58170N = null;
            this.f58166J = null;
            this.f58163G = null;
            m56792y0();
        } catch (Throwable th2) {
            this.f58170N = null;
            this.f58166J = null;
            this.f58163G = null;
            m56792y0();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m56786t0() throws lj5 {
        boolean zM56751g1 = m56751g1();
        if (zM56751g1) {
            m56770k0();
        }
        return zM56751g1;
    }

    /* JADX INFO: renamed from: t1 */
    public final /* synthetic */ void m56787t1(dm5 dm5Var) {
        this.f58157D.set(m58252V(dm5Var, this.f58210x, 0));
    }

    /* JADX INFO: renamed from: u0 */
    public boolean mo45988u0() {
        int i10 = this.f58196n0;
        if (i10 == 3 || (this.f58179W && !this.f58199q0)) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        try {
            m56758E1();
            return false;
        } catch (lj5 e10) {
            t82.m56036d("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final /* synthetic */ hn5 m56788u1() {
        return this.f58165I;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: v */
    public final long mo50794v(long j10, long j11) {
        return mo54856R0(j10, j11, this.f58184b0);
    }

    /* JADX INFO: renamed from: v0 */
    public boolean mo45989v0() {
        return this.f58197o0;
    }

    /* JADX INFO: renamed from: v1 */
    public final void m56789v1() {
        this.f58186d0 = -1;
        this.f58210x.f59110d = null;
    }

    /* JADX INFO: renamed from: w0 */
    public final long m56790w0() {
        return this.f58156C0;
    }

    /* JADX INFO: renamed from: x0 */
    public void mo45990x0() {
        m56789v1();
        m56753w1();
        m56762e0();
        this.f58185c0 = -9223372036854775807L;
        this.f58198p0 = false;
        this.f58183a0 = -9223372036854775807L;
        this.f58197o0 = false;
        this.f58180X = false;
        this.f58181Y = false;
        this.f58189g0 = false;
        this.f58195m0 = 0;
        this.f58196n0 = 0;
        this.f58194l0 = this.f58193k0 ? 1 : 0;
        this.f58154B0 = false;
        this.f58156C0 = 0L;
    }

    /* JADX INFO: renamed from: x1 */
    public final long m56791x1() {
        return m56757D1().m55896a() ? this.f58201s0 : this.f58200r0;
    }

    @Override // com.google.android.gms.internal.ads.yi5, com.google.android.gms.internal.ads.dn5
    /* JADX INFO: renamed from: y */
    public void mo45991y(int i10, Object obj) throws lj5 {
        if (i10 != 11) {
            return;
        }
        hn5 hn5Var = (hn5) obj;
        hn5Var.getClass();
        this.f58165I = hn5Var;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m56792y0() {
        mo45990x0();
        this.f58175S = null;
        this.f58177U = null;
        this.f58171O = null;
        this.f58172P = null;
        this.f58173Q = false;
        this.f58199q0 = false;
        this.f58174R = -1.0f;
        this.f58178V = 0;
        this.f58179W = false;
        this.f58182Z = false;
        this.f58184b0 = false;
        this.f58193k0 = false;
        this.f58194l0 = 0;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m56793y1(lv5 lv5Var) {
        if (this.f58170N == null || this.f58196n0 == 3 || mo50786i() == 0) {
            return;
        }
        float f10 = this.f58169M;
        lv5Var.getClass();
        float fMo45960S0 = mo45960S0(f10, lv5Var, m58244N());
        float f11 = this.f58174R;
        if (f11 == fMo45960S0 || fMo45960S0 == -1.0f) {
            return;
        }
        if (f11 != -1.0f || fMo45960S0 > LlmConfig.TEMPERATURE_MIN) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo45960S0);
            hw5 hw5Var = this.f58170N;
            hw5Var.getClass();
            hw5Var.mo49485a(bundle);
            this.f58174R = fMo45960S0;
        }
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: z */
    public boolean mo45992z() {
        return this.f58205u0;
    }

    /* JADX INFO: renamed from: z0 */
    public jw5 mo45993z0(Throwable th2, lw5 lw5Var) {
        return new jw5(th2, lw5Var);
    }

    /* JADX INFO: renamed from: z1 */
    public final boolean m56794z1() throws lj5 {
        if (this.f58197o0) {
            this.f58195m0 = 1;
            if (mo45988u0()) {
                this.f58196n0 = 3;
                return false;
            }
            this.f58196n0 = 2;
        } else {
            m56758E1();
        }
        return true;
    }
}
