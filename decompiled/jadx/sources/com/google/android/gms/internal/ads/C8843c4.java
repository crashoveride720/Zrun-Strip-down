package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Surface;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8843c4 {

    /* JADX INFO: renamed from: a */
    public final Context f45062a;

    /* JADX INFO: renamed from: b */
    public boolean f45063b;

    /* JADX INFO: renamed from: c */
    public AbstractC9476t3 f45064c;

    /* JADX INFO: renamed from: d */
    public boolean f45065d;

    /* JADX INFO: renamed from: e */
    public Surface f45066e;

    /* JADX INFO: renamed from: f */
    public float f45067f;

    /* JADX INFO: renamed from: g */
    public float f45068g;

    /* JADX INFO: renamed from: h */
    public float f45069h = 1.0f;

    /* JADX INFO: renamed from: i */
    public int f45070i = 0;

    /* JADX INFO: renamed from: j */
    public long f45071j;

    /* JADX INFO: renamed from: k */
    public long f45072k;

    /* JADX INFO: renamed from: l */
    public long f45073l;

    /* JADX INFO: renamed from: m */
    public long f45074m;

    /* JADX INFO: renamed from: n */
    public long f45075n;

    /* JADX INFO: renamed from: o */
    public long f45076o;

    /* JADX INFO: renamed from: p */
    public long f45077p;

    /* JADX INFO: renamed from: q */
    public long f45078q;

    public C8843c4(Context context) {
        this.f45062a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m47577a(int i10) {
        if (this.f45070i == i10) {
            return;
        }
        this.f45070i = i10;
        m47587k(true);
    }

    /* JADX INFO: renamed from: b */
    public final void m47578b() {
        this.f45065d = true;
        m47586j();
        if (!this.f45063b) {
            DisplayManager displayManager = (DisplayManager) this.f45062a.getSystemService("display");
            AbstractC9476t3 choreographerVsyncCallbackC8807b4 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    choreographerVsyncCallbackC8807b4 = Build.VERSION.SDK_INT >= 33 ? new ChoreographerVsyncCallbackC8807b4(choreographer, displayManager, null) : new ChoreographerFrameCallbackC9513u3(choreographer, displayManager, null);
                } catch (RuntimeException e10) {
                    t82.m56036d("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
                }
            }
            this.f45064c = choreographerVsyncCallbackC8807b4;
            this.f45063b = true;
        }
        AbstractC9476t3 abstractC9476t3 = this.f45064c;
        if (abstractC9476t3 != null) {
            abstractC9476t3.mo46814a();
        }
        m47587k(false);
    }

    /* JADX INFO: renamed from: c */
    public final void m47579c(Surface surface) {
        if (this.f45066e == surface) {
            return;
        }
        m47588l();
        this.f45066e = surface;
        m47587k(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m47580d() {
        m47586j();
    }

    /* JADX INFO: renamed from: e */
    public final void m47581e(float f10) {
        this.f45069h = f10;
        m47587k(false);
    }

    /* JADX INFO: renamed from: f */
    public final void m47582f(float f10) {
        if (this.f45067f == f10) {
            return;
        }
        this.f45067f = f10;
        m47587k(false);
    }

    /* JADX INFO: renamed from: g */
    public final void m47583g() {
        this.f45065d = false;
        AbstractC9476t3 abstractC9476t3 = this.f45064c;
        if (abstractC9476t3 != null) {
            abstractC9476t3.mo46815b();
        }
        m47588l();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX INFO: renamed from: h */
    public final long m47584h(long j10, long j11, long j12, long j13) {
        long j14;
        long j15;
        long j16;
        float f10;
        long j17;
        long j18 = this.f45075n;
        if (j11 != j18) {
            this.f45076o = this.f45073l;
            this.f45077p = this.f45074m;
            this.f45078q = j18;
            this.f45071j = this.f45072k;
        }
        long j19 = this.f45076o;
        if (j19 == -1) {
            j14 = j10;
        } else {
            if (j12 != -9223372036854775807L) {
                f10 = this.f45069h;
                j17 = (j13 - j19) * j12;
            } else {
                long j20 = j11 - this.f45078q;
                f10 = this.f45069h;
                j17 = j20 * 1000;
            }
            j14 = this.f45077p + ((long) (j17 / f10));
            if (Math.abs(j10 - j14) > 20000000) {
                m47586j();
                j14 = j10;
            }
        }
        this.f45073l = j13;
        this.f45074m = j14;
        this.f45075n = j11;
        AbstractC9476t3 abstractC9476t3 = this.f45064c;
        if (abstractC9476t3 != null) {
            long j21 = abstractC9476t3.f56769c;
            long j22 = this.f45064c.f56770d;
            if (j21 != -9223372036854775807L && j22 != -9223372036854775807L) {
                long j23 = j21 + (((j14 - j21) / j22) * j22);
                if (j14 <= j23) {
                    j15 = j23 - j22;
                } else {
                    j15 = j23;
                    j23 += j22;
                }
                long j24 = j22 / 2;
                long j25 = j23 - j14;
                long j26 = j14 - j15;
                long jAbs = Math.abs(j25 - j26);
                if (jAbs < j24) {
                    long j27 = j22 / 4;
                    if (jAbs < j27) {
                        j16 = this.f45071j;
                        if (j16 == 0) {
                            if (j25 < j26) {
                                j27 = -j27;
                            }
                        }
                        if (j25 + j16 >= j26) {
                            j23 = j15;
                        }
                        return j23 - ((j22 * 80) / 100);
                    }
                    j27 = 0;
                    this.f45072k = j27;
                    j16 = j27;
                    if (j25 + j16 >= j26) {
                        j23 = j15;
                    }
                    return j23 - ((j22 * 80) / 100);
                }
                j16 = this.f45071j;
                this.f45072k = j16;
                if (j25 + j16 >= j26) {
                    j23 = j15;
                }
                return j23 - ((j22 * 80) / 100);
            }
        }
        return j14;
    }

    /* JADX INFO: renamed from: i */
    public final long m47585i() {
        AbstractC9476t3 abstractC9476t3 = this.f45064c;
        if (abstractC9476t3 != null) {
            return abstractC9476t3.f56770d;
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: j */
    public final void m47586j() {
        this.f45076o = -1L;
        this.f45073l = -1L;
        this.f45075n = -9223372036854775807L;
        this.f45071j = 0L;
        this.f45072k = 0L;
    }

    /* JADX INFO: renamed from: k */
    public final void m47587k(boolean z10) {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f45066e) == null || this.f45070i == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        boolean z11 = this.f45065d;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (z11) {
            float f11 = this.f45067f;
            if (f11 != -1.0f) {
                f10 = this.f45069h * f11;
            }
        }
        if (z10 || this.f45068g != f10) {
            this.f45068g = f10;
            C9438s3.m55425a(this.f45066e, f10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m47588l() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f45066e) == null || this.f45070i == Integer.MIN_VALUE || this.f45068g == LlmConfig.TEMPERATURE_MIN || !surface.isValid()) {
            return;
        }
        this.f45068g = LlmConfig.TEMPERATURE_MIN;
        C9438s3.m55425a(this.f45066e, LlmConfig.TEMPERATURE_MIN);
    }
}
