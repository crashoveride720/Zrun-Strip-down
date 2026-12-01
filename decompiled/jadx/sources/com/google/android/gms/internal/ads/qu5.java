package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class qu5 extends uw5 implements im5 {

    /* JADX INFO: renamed from: H0 */
    public final Context f55172H0;

    /* JADX INFO: renamed from: I0 */
    public final is5 f55173I0;

    /* JADX INFO: renamed from: J0 */
    public final ss5 f55174J0;

    /* JADX INFO: renamed from: K0 */
    public final dw5 f55175K0;

    /* JADX INFO: renamed from: L0 */
    public int f55176L0;

    /* JADX INFO: renamed from: M0 */
    public boolean f55177M0;

    /* JADX INFO: renamed from: N0 */
    public lv5 f55178N0;

    /* JADX INFO: renamed from: O0 */
    public lv5 f55179O0;

    /* JADX INFO: renamed from: P0 */
    public long f55180P0;

    /* JADX INFO: renamed from: Q0 */
    public boolean f55181Q0;

    /* JADX INFO: renamed from: R0 */
    public boolean f55182R0;

    /* JADX INFO: renamed from: S0 */
    public boolean f55183S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f55184T0;

    /* JADX INFO: renamed from: U0 */
    public int f55185U0;

    /* JADX INFO: renamed from: V0 */
    public boolean f55186V0;

    /* JADX INFO: renamed from: W0 */
    public long f55187W0;

    /* JADX INFO: renamed from: X0 */
    public long f55188X0;

    /* JADX INFO: renamed from: Y0 */
    public boolean f55189Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu5(Context context, fw5 fw5Var, ww5 ww5Var, boolean z10, Handler handler, js5 js5Var, ss5 ss5Var) {
        super(context.getApplicationContext(), 1, fw5Var, ww5Var, false, LlmConfig.TEMPERATURE_MIN);
        dw5 dw5Var = Build.VERSION.SDK_INT >= 35 ? new dw5(cw5.f45572a) : null;
        this.f55172H0 = context.getApplicationContext();
        this.f55174J0 = ss5Var;
        this.f55175K0 = dw5Var;
        this.f55185U0 = -1000;
        this.f55173I0 = new is5(handler, js5Var);
        this.f55187W0 = -9223372036854775807L;
        this.f55188X0 = -9223372036854775807L;
        this.f55189Y0 = false;
    }

    /* JADX INFO: renamed from: M1 */
    public static List m54850M1(ww5 ww5Var, lv5 lv5Var, boolean z10, ss5 ss5Var) throws yw5 {
        lw5 lw5VarM48951a;
        if (lv5Var.f52281p == null) {
            return m94.m52735r();
        }
        return (!ss5Var.mo52018W0(lv5Var) || (lw5VarM48951a = ex5.m48951a("audio/raw", false, false)) == null) ? ex5.m48953c(ww5Var, lv5Var, false, false) : m94.m52736s(lw5VarM48951a);
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: C */
    public final boolean mo45936C() {
        if (this.f55174J0.mo52008O0()) {
            this.f55188X0 = -9223372036854775807L;
            this.f55189Y0 = true;
            return true;
        }
        if (!this.f55189Y0 || !this.f55186V0 || !m58254X() || mo50774A()) {
            return false;
        }
        long jMo49557p = m58247Q().mo49557p();
        long j10 = this.f55188X0;
        if (j10 != -9223372036854775807L) {
            return jMo49557p - j10 < 100;
        }
        this.f55188X0 = jMo49557p;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: E */
    public final void mo45939E(long j10, boolean z10, boolean z11) throws lj5 {
        super.mo45939E(j10, z10, z11);
        this.f55174J0.mo51990A();
        this.f55180P0 = j10;
        this.f55187W0 = -9223372036854775807L;
        this.f55188X0 = -9223372036854775807L;
        this.f55189Y0 = false;
        this.f55183S0 = false;
        this.f55184T0 = false;
        this.f55181Q0 = true;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: E0 */
    public final int mo45940E0(ww5 ww5Var, lv5 lv5Var) throws yw5 {
        int i10;
        boolean z10;
        String str = lv5Var.f52281p;
        if (!C9676yh.m58223a(str)) {
            return 128;
        }
        int i11 = lv5Var.f52264Q;
        boolean zM56752s1 = uw5.m56752s1(lv5Var);
        if (!zM56752s1 || (i11 != 0 && ex5.m48951a("audio/raw", false, false) == null)) {
            i10 = 0;
        } else {
            ss5 ss5Var = this.f55174J0;
            fr5 fr5VarMo52023c = ss5Var.mo52023c(lv5Var);
            if (fr5VarMo52023c.f47714a) {
                i10 = true != fr5VarMo52023c.f47715b ? 512 : 1536;
                if (fr5VarMo52023c.f47716c) {
                    i10 |= 2048;
                }
            } else {
                i10 = 0;
            }
            if (ss5Var.mo52018W0(lv5Var)) {
                return i10 | 172;
            }
        }
        if ("audio/raw".equals(str) && !this.f55174J0.mo52018W0(lv5Var)) {
            return 129;
        }
        ss5 ss5Var2 = this.f55174J0;
        if (!ss5Var2.mo52018W0(m93.m52707b(2, lv5Var.f52256I, lv5Var.f52258K))) {
            return 129;
        }
        List listM54850M1 = m54850M1(ww5Var, lv5Var, false, ss5Var2);
        if (listM54850M1.isEmpty()) {
            return 129;
        }
        if (!zM56752s1) {
            return 130;
        }
        lw5 lw5Var = (lw5) listM54850M1.get(0);
        Context context = this.f55172H0;
        boolean zM52505c = lw5Var.m52505c(context, lv5Var);
        if (!zM52505c) {
            int i12 = 1;
            while (true) {
                if (i12 >= listM54850M1.size()) {
                    z10 = true;
                    break;
                }
                lw5 lw5Var2 = (lw5) listM54850M1.get(i12);
                if (lw5Var2.m52505c(context, lv5Var)) {
                    zM52505c = true;
                    z10 = false;
                    lw5Var = lw5Var2;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            break;
        }
        int i13 = true != zM52505c ? 3 : 4;
        int i14 = 8;
        if (zM52505c && lw5Var.m52507e(lv5Var)) {
            i14 = 16;
        }
        return i13 | i14 | 32 | (true != lw5Var.f52315g ? 0 : 64) | (true != z10 ? 0 : 128) | i10;
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: F */
    public final void mo45941F() {
        this.f55174J0.mo52003L0();
        this.f55186V0 = true;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: F0 */
    public final List mo45942F0(ww5 ww5Var, lv5 lv5Var, boolean z10) throws yw5 {
        return ex5.m48955e(this.f55172H0, m54850M1(ww5Var, lv5Var, false, this.f55174J0), lv5Var);
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: G */
    public final void mo45943G() {
        m54859w1();
        this.f55186V0 = false;
        this.f55174J0.mo51997I();
        this.f55184T0 = false;
        this.f55188X0 = -9223372036854775807L;
        this.f55189Y0 = false;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: G0 */
    public final boolean mo54851G0(lv5 lv5Var) {
        m58245O();
        return this.f55174J0.mo52018W0(lv5Var);
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: H */
    public final void mo45945H() {
        this.f55182R0 = true;
        this.f55178N0 = null;
        this.f55187W0 = -9223372036854775807L;
        this.f55184T0 = false;
        try {
            this.f55174J0.mo51990A();
            super.mo45945H();
        } catch (Throwable th2) {
            super.mo45945H();
            throw th2;
        } finally {
            this.f55173I0.m50879i(this.f58209w0);
        }
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: H0 */
    public final boolean mo50762H0() {
        boolean z10 = this.f55183S0;
        this.f55183S0 = false;
        return z10;
    }

    /* JADX INFO: renamed from: H1 */
    public final /* synthetic */ is5 m54852H1() {
        return this.f55173I0;
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: I */
    public final void mo45947I() {
        this.f55183S0 = false;
        this.f55184T0 = false;
        this.f55187W0 = -9223372036854775807L;
        try {
            super.mo45947I();
            if (this.f55182R0) {
            }
        } finally {
            if (this.f55182R0) {
                this.f55182R0 = false;
                this.f55174J0.mo52043x();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: I0 */
    public final C8972fl mo50763I0() {
        return this.f55174J0.mo52027g();
    }

    /* JADX INFO: renamed from: I1 */
    public final /* synthetic */ dw5 m54853I1() {
        return this.f55175K0;
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: J */
    public final void mo45949J() {
        dw5 dw5Var;
        this.f55174J0.mo52044y();
        if (Build.VERSION.SDK_INT < 35 || (dw5Var = this.f55175K0) == null) {
            return;
        }
        dw5Var.m48417d();
    }

    /* JADX INFO: renamed from: J1 */
    public final /* synthetic */ void m54854J1(boolean z10) {
        this.f55183S0 = true;
    }

    /* JADX INFO: renamed from: K1 */
    public final /* synthetic */ void m54855K1(boolean z10) {
        this.f55184T0 = true;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: L0 */
    public final ew5 mo45952L0(lw5 lw5Var, lv5 lv5Var, MediaCrypto mediaCrypto, float f10) {
        lv5[] lv5VarArrM58244N = m58244N();
        int length = lv5VarArrM58244N.length;
        int iMax = lv5Var.f52282q;
        if (length != 1) {
            for (lv5 lv5Var2 : lv5VarArrM58244N) {
                if (lw5Var.m52508f(lv5Var, lv5Var2).f45999d != 0) {
                    iMax = Math.max(iMax, lv5Var2.f52282q);
                }
            }
        }
        String str = lw5Var.f52309a;
        this.f55176L0 = iMax;
        HashSet hashSet = C9371qa.f54885a;
        this.f55177M0 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = lw5Var.f52311c;
        int i10 = this.f55176L0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i11 = lv5Var.f52256I;
        mediaFormat.setInteger("channel-count", i11);
        int i12 = lv5Var.f52258K;
        mediaFormat.setInteger("sample-rate", i12);
        xb2.m57784a(mediaFormat, lv5Var.f52284s);
        xb2.m57785b(mediaFormat, "max-input-size", i10);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        String str3 = lv5Var.f52281p;
        if ("audio/ac4".equals(str3)) {
            Pair pairM47254e = bs1.m47254e(lv5Var);
            if (pairM47254e != null) {
                xb2.m57785b(mediaFormat, "profile", ((Integer) pairM47254e.first).intValue());
                xb2.m57785b(mediaFormat, MapBundleKey.MapObjKey.OBJ_LEVEL, ((Integer) pairM47254e.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        ss5 ss5Var = this.f55174J0;
        if (ss5Var.mo52021a(m93.m52707b(4, i11, i12)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i13 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f55185U0));
        }
        if (Objects.equals(str3, "audio/iamf")) {
            qq5 qq5VarMo52026f = ss5Var.mo52026f();
            if (qq5VarMo52026f == null) {
                t82.m56035c("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                int iM54019a = ou5.m54019a(qq5VarMo52026f);
                int iBitCount = Integer.bitCount(iM54019a);
                mediaFormat.setInteger("channel-mask", iM54019a);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        m56784r1(mediaFormat);
        this.f55179O0 = (!"audio/raw".equals(lw5Var.f52310b) || "audio/raw".equals(str3)) ? null : lv5Var;
        return ew5.m48947a(lw5Var, mediaFormat, lv5Var, null, this.f55175K0);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: P0 */
    public final dj5 mo45956P0(lw5 lw5Var, lv5 lv5Var, lv5 lv5Var2, boolean z10) {
        int i10;
        int i11;
        dj5 dj5VarM52508f = lw5Var.m52508f(lv5Var, lv5Var2);
        int i12 = dj5VarM52508f.f46000e;
        if (m56772l0(lv5Var2)) {
            i12 |= 32768;
        }
        String str = lw5Var.f52309a;
        if (lv5Var2.f52282q > this.f55176L0) {
            i12 |= 64;
        }
        if (i12 != 0) {
            i11 = 0;
            i10 = i12;
        } else {
            i10 = 0;
            i11 = dj5VarM52508f.f45999d;
        }
        return new dj5(str, lv5Var, lv5Var2, i11, i10);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: R0 */
    public final long mo54856R0(long j10, long j11, boolean z10) {
        ss5 ss5Var = this.f55174J0;
        boolean z11 = false;
        if (ss5Var.mo52008O0() && this.f55187W0 != -9223372036854775807L) {
            z11 = true;
        }
        if (!this.f55186V0) {
            return (z11 || super.mo45992z()) ? 1000000L : 10000L;
        }
        long jMo52039t = ss5Var.mo52039t();
        if (this.f55184T0 && z11 && jMo52039t != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jMo52039t, this.f55187W0 - j10) / (mo50763I0() != null ? mo50763I0().f47644a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: S0 */
    public final float mo45960S0(float f10, lv5 lv5Var, lv5[] lv5VarArr) {
        int integer = -1;
        for (lv5 lv5Var2 : lv5VarArr) {
            int i10 = lv5Var2.f52258K;
            if (i10 != -1) {
                integer = Math.max(integer, i10);
            }
        }
        if (integer == -1) {
            MediaFormat mediaFormatM56781q0 = m56781q0();
            integer = (mediaFormatM56781q0 == null || !mediaFormatM56781q0.containsKey("sample-rate")) ? -1 : mediaFormatM56781q0.getInteger("sample-rate");
        }
        if (integer == -1) {
            return -1.0f;
        }
        return integer * f10;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: T0 */
    public final void mo45961T0(String str, ew5 ew5Var, long j10, long j11) {
        this.f55173I0.m50874d(str, j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: U0 */
    public final void mo45962U0(String str) {
        this.f55173I0.m50878h(str);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: V0 */
    public final void mo45964V0(Exception exc) {
        t82.m56038f("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f55173I0.m50882l(exc);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: W0 */
    public final dj5 mo45966W0(dm5 dm5Var) throws lj5 {
        lv5 lv5Var = dm5Var.f46060b;
        lv5Var.getClass();
        this.f55178N0 = lv5Var;
        dj5 dj5VarMo45966W0 = super.mo45966W0(dm5Var);
        this.f55173I0.m50875e(lv5Var, dj5VarMo45966W0);
        return dj5VarMo45966W0;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: X0 */
    public final void mo45968X0(lv5 lv5Var, MediaFormat mediaFormat) throws lj5 {
        int iM52708c;
        int integer;
        lv5 lv5Var2 = this.f55179O0;
        bd4 bd4VarM54617a = null;
        if (lv5Var2 != null) {
            lv5Var = lv5Var2;
        } else if (m56777o0() != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(lv5Var.f52281p)) {
                iM52708c = lv5Var.f52259L;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iM52708c = mediaFormat.getInteger("pcm-encoding");
            } else {
                iM52708c = mediaFormat.containsKey("v-bits-per-sample") ? m93.m52708c(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i10 = lv5Var.f52257J;
            if (i10 == -1 || lv5Var.f52256I != integer2) {
                i10 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i10 = integer;
            }
            gt5 gt5Var = new gt5();
            gt5Var.m50022u0("audio/raw");
            gt5Var.m50001k(iM52708c);
            gt5Var.m50003l(lv5Var.f52260M);
            gt5Var.m50005m(lv5Var.f52261N);
            gt5Var.m50016r0(lv5Var.f52277l);
            gt5Var.m49949A(lv5Var.f52266a);
            gt5Var.m49998i0(lv5Var.f52267b);
            gt5Var.m50000j0(lv5Var.f52268c);
            gt5Var.m50002k0(lv5Var.f52269d);
            gt5Var.m50004l0(lv5Var.f52270e);
            gt5Var.m50006m0(lv5Var.f52271f);
            gt5Var.m49995h(integer2);
            gt5Var.m49997i(i10);
            gt5Var.m49999j(mediaFormat.getInteger("sample-rate"));
            lv5Var = gt5Var.m50013q();
            if (this.f55177M0) {
                bd4VarM54617a = C9368q7.m54617a(lv5Var.f52256I);
            }
        }
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                if (m56775n0()) {
                    m58245O();
                }
                g64.m49637h(i11 >= 29);
            }
            ss5 ss5Var = this.f55174J0;
            ks5 ks5Var = new ks5(lv5Var);
            ks5Var.m51941a(bd4VarM54617a);
            ks5Var.m51942b(m58248R());
            ks5Var.m51943c(m58249S());
            ss5Var.mo52036p(ks5Var.m51944d());
            m56774m1();
        } catch (ns5 e10) {
            throw m58251U(e10, e10.f53500a, false, 5001);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m54857Y0() {
        this.f55181Q0 = true;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: Z0 */
    public final void mo45969Z0() {
        this.f55174J0.mo51998I0();
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: a1 */
    public final boolean mo45971a1(long j10, long j11, hw5 hw5Var, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, lv5 lv5Var) throws lj5 {
        byteBuffer.getClass();
        this.f55187W0 = -9223372036854775807L;
        if (this.f55179O0 != null && (i11 & 2) != 0) {
            hw5Var.getClass();
            hw5Var.mo49491g(i10, false);
            return true;
        }
        if (z10) {
            if (hw5Var != null) {
                hw5Var.mo49491g(i10, false);
            }
            this.f58209w0.f45377f += i12;
            this.f55174J0.mo51998I0();
            return true;
        }
        try {
            if (!this.f55174J0.mo52022b(byteBuffer, j12, i12)) {
                this.f55187W0 = j12;
                return false;
            }
            if (hw5Var != null) {
                hw5Var.mo49491g(i10, false);
            }
            this.f58209w0.f45376e += i12;
            return true;
        } catch (os5 e10) {
            lv5 lv5Var2 = this.f55178N0;
            if (m56775n0()) {
                m58245O();
            }
            throw m58251U(e10, lv5Var2, false, 5001);
        } catch (rs5 e11) {
            if (m56775n0()) {
                m58245O();
            }
            throw m58251U(e11, lv5Var, e11.f55790b, 5002);
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: b0 */
    public final void mo45973b0(boolean z10, boolean z11) throws lj5 {
        super.mo45973b0(z10, z11);
        this.f55173I0.m50873c(this.f58209w0);
        m58245O();
        ss5 ss5Var = this.f55174J0;
        ss5Var.mo52030j(m58246P());
        ss5Var.mo52038r(m58247Q());
        ss5Var.mo52029i(new pu5(this, null));
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: b1 */
    public final void mo45974b1(aj5 aj5Var) {
        this.f55173I0.m50886p(aj5Var);
    }

    @Override // com.google.android.gms.internal.ads.in5, com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: c */
    public final String mo45976c() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: c1 */
    public final void mo45978c1() throws lj5 {
        try {
            this.f55174J0.mo52001K0();
            if (m56776n1() != -9223372036854775807L) {
                this.f55187W0 = m56776n1();
            }
        } catch (rs5 e10) {
            throw m58251U(e10, e10.f55791c, e10.f55790b, true != m56775n0() ? 5002 : 5003);
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: d1 */
    public final void mo54858d1(long j10) {
        this.f55174J0.mo52032l(j10);
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: e */
    public final long mo50764e() {
        if (mo50786i() == 2) {
            m54859w1();
        }
        return this.f55180P0;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: e1 */
    public final void mo45981e1(wi5 wi5Var) {
        lv5 lv5Var;
        if (Build.VERSION.SDK_INT < 29 || (lv5Var = wi5Var.f59108b) == null || !Objects.equals(lv5Var.f52281p, "audio/opus") || !m56775n0()) {
            return;
        }
        ByteBuffer byteBuffer = wi5Var.f59112f;
        byteBuffer.getClass();
        lv5 lv5Var2 = wi5Var.f59108b;
        lv5Var2.getClass();
        int i10 = lv5Var2.f52260M;
        if (byteBuffer.remaining() == 8) {
            this.f55174J0.mo52034n(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // com.google.android.gms.internal.ads.yi5, com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: j */
    public final im5 mo50787j() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: u */
    public final void mo50765u(C8972fl c8972fl) {
        this.f55174J0.mo52031k(c8972fl);
    }

    /* JADX INFO: renamed from: w1 */
    public final void m54859w1() {
        long jMo52015U0 = this.f55174J0.mo52015U0(mo45992z());
        if (jMo52015U0 != Long.MIN_VALUE) {
            if (!this.f55181Q0) {
                jMo52015U0 = Math.max(this.f55180P0, jMo52015U0);
            }
            this.f55180P0 = jMo52015U0;
            this.f55181Q0 = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5, com.google.android.gms.internal.ads.dn5
    /* JADX INFO: renamed from: y */
    public final void mo45991y(int i10, Object obj) throws lj5 {
        dw5 dw5Var;
        if (i10 == 2) {
            ss5 ss5Var = this.f55174J0;
            obj.getClass();
            ss5Var.mo52028h(((Float) obj).floatValue());
            return;
        }
        if (i10 == 3) {
            ja1 ja1Var = (ja1) obj;
            ss5 ss5Var2 = this.f55174J0;
            ja1Var.getClass();
            ss5Var2.mo52035o(ja1Var);
            return;
        }
        if (i10 == 6) {
            l12 l12Var = (l12) obj;
            ss5 ss5Var3 = this.f55174J0;
            l12Var.getClass();
            ss5Var3.mo52033m(l12Var);
            return;
        }
        if (i10 == 12) {
            this.f55174J0.mo52037q((AudioDeviceInfo) obj);
            return;
        }
        if (i10 == 16) {
            obj.getClass();
            this.f55185U0 = ((Integer) obj).intValue();
            hw5 hw5VarM56777o0 = m56777o0();
            if (hw5VarM56777o0 == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f55185U0));
            hw5VarM56777o0.mo49485a(bundle);
            return;
        }
        if (i10 == 19) {
            ss5 ss5Var4 = this.f55174J0;
            obj.getClass();
            ss5Var4.mo52024d(((Integer) obj).intValue());
            return;
        }
        if (i10 == 9) {
            ss5 ss5Var5 = this.f55174J0;
            obj.getClass();
            ss5Var5.mo52045y0(((Boolean) obj).booleanValue());
        } else {
            if (i10 != 10) {
                super.mo45991y(i10, obj);
                return;
            }
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            this.f55174J0.mo52025e(iIntValue);
            if (Build.VERSION.SDK_INT < 35 || (dw5Var = this.f55175K0) == null) {
                return;
            }
            dw5Var.m48414a(iIntValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: z */
    public final boolean mo45992z() {
        return super.mo45992z() && this.f55174J0.mo52005M0();
    }
}
