package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ot5 implements ir5 {

    /* JADX INFO: renamed from: p */
    public static final Object f54051p = new Object();

    /* JADX INFO: renamed from: q */
    public static ScheduledExecutorService f54052q;

    /* JADX INFO: renamed from: r */
    public static int f54053r;

    /* JADX INFO: renamed from: a */
    public final AudioTrack f54054a;

    /* JADX INFO: renamed from: b */
    public final rr5 f54055b;

    /* JADX INFO: renamed from: c */
    public final float f54056c;

    /* JADX INFO: renamed from: d */
    public final at5 f54057d;

    /* JADX INFO: renamed from: e */
    public et5 f54058e;

    /* JADX INFO: renamed from: f */
    public final wt5 f54059f;

    /* JADX INFO: renamed from: g */
    public final boolean f54060g;

    /* JADX INFO: renamed from: h */
    public final int f54061h;

    /* JADX INFO: renamed from: i */
    public final nt5 f54062i;

    /* JADX INFO: renamed from: j */
    public final s72 f54063j = new s72(Thread.currentThread());

    /* JADX INFO: renamed from: k */
    public boolean f54064k;

    /* JADX INFO: renamed from: l */
    public long f54065l;

    /* JADX INFO: renamed from: m */
    public long f54066m;

    /* JADX INFO: renamed from: n */
    public int f54067n;

    /* JADX INFO: renamed from: o */
    public int f54068o;

    /* JADX WARN: Multi-variable type inference failed */
    public ot5(AudioTrack audioTrack, rr5 rr5Var, at5 at5Var, float f10, zp1 zp1Var) {
        this.f54054a = audioTrack;
        this.f54055b = rr5Var;
        this.f54056c = f10;
        this.f54057d = at5Var;
        boolean zM52710e = m93.m52710e(rr5Var.f55770a);
        this.f54060g = zM52710e;
        if (zM52710e) {
            this.f54061h = m93.m52714i(rr5Var.f55770a) * Integer.bitCount(rr5Var.f55772c);
        } else {
            this.f54061h = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.f54059f = new wt5(new ht5(this, null), zp1Var, audioTrack, rr5Var.f55770a, this.f54061h, rr5Var.f55774e);
        if (at5Var != null) {
            this.f54058e = new et5(audioTrack, at5Var, objArr2 == true ? 1 : 0);
        }
        this.f54062i = mo50836e() ? new nt5(this, objArr == true ? 1 : 0) : null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54008a() {
        boolean z10;
        synchronized (f54051p) {
            z10 = f54053r > 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m54009b(AudioTrack audioTrack, Handler handler, final s72 s72Var) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xs5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        ot5.m54012m(s72Var);
                    }
                });
            }
            synchronized (f54051p) {
                try {
                    int i10 = f54053r - 1;
                    f54053r = i10;
                    if (i10 == 0) {
                        ScheduledExecutorService scheduledExecutorService = f54052q;
                        if (scheduledExecutorService == null) {
                            throw null;
                        }
                        scheduledExecutorService.shutdown();
                        f54052q = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ys5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        ot5.m54012m(s72Var);
                    }
                });
            }
            synchronized (f54051p) {
                try {
                    int i11 = f54053r - 1;
                    f54053r = i11;
                    if (i11 == 0) {
                        ScheduledExecutorService scheduledExecutorService2 = f54052q;
                        if (scheduledExecutorService2 == null) {
                            throw null;
                        }
                        scheduledExecutorService2.shutdown();
                        f54052q = null;
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m54012m(s72 s72Var) {
        if (s72Var.m55555b()) {
            s72Var.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.vs5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj) {
                    ((gr5) obj).mo46585i();
                }
            });
            s72Var.m55559f();
        }
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: H0 */
    public final int mo50831H0() {
        return this.f54054a.getAudioSessionId();
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: I0 */
    public final long mo50832I0() {
        return this.f54054a.getBufferSizeInFrames();
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: J0 */
    public final long mo50833J0() {
        return this.f54059f.m57592a(m54013f());
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: K0 */
    public final boolean mo50834K0() {
        return this.f54059f.m57595d(m54013f());
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: L0 */
    public final int mo50835L0() {
        return this.f54054a.getSampleRate();
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: e */
    public final boolean mo50836e() {
        return Build.VERSION.SDK_INT >= 29 && this.f54054a.isOffloadedPlayback();
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: f0 */
    public final void mo50837f0(float f10) {
        this.f54054a.setVolume(f10);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AudioTrack m54014g() {
        return this.f54054a;
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: g0 */
    public final void mo50838g0(AudioDeviceInfo audioDeviceInfo) {
        this.f54054a.setPreferredDevice(audioDeviceInfo);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ s72 m54015h() {
        return this.f54063j;
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: h0 */
    public final void mo50839h0(gr5 gr5Var) {
        this.f54063j.m55556c(gr5Var);
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: i */
    public final void mo50840i() {
        if (this.f54059f.m57594c()) {
            this.f54054a.pause();
        }
        if (Build.VERSION.SDK_INT >= 29 && mo50836e()) {
            nt5 nt5Var = this.f54062i;
            nt5Var.getClass();
            nt5Var.m53619a();
        }
        et5 et5Var = this.f54058e;
        if (et5Var != null) {
            et5Var.m48860d();
            this.f54058e = null;
        }
        final AudioTrack audioTrack = this.f54054a;
        final s72 s72Var = this.f54063j;
        final Handler handlerM52683D = m93.m52683D(null);
        synchronized (f54051p) {
            try {
                if (f54052q == null) {
                    f54052q = m93.m52687H("ExoPlayer:AudioTrackReleaseThread");
                }
                f54053r++;
                f54052q.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zs5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        ot5.m54009b(audioTrack, handlerM52683D, s72Var);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: i0 */
    public final boolean mo50841i0(ByteBuffer byteBuffer, int i10, long j10) throws hr5 {
        at5 at5Var;
        boolean z10 = this.f54060g;
        if (!z10 && this.f54067n == 0) {
            this.f54067n = ku5.m51989s(this.f54055b.f55770a, byteBuffer);
        }
        s72 s72Var = this.f54063j;
        if (s72Var.m55555b()) {
            m54013f();
            int underrunCount = this.f54054a.getUnderrunCount();
            int i11 = this.f54068o;
            this.f54068o = underrunCount;
            if (underrunCount > i11) {
                s72Var.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.ws5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj) {
                        ((gr5) obj).mo46586j();
                    }
                });
                s72Var.m55559f();
            }
        }
        int iRemaining = byteBuffer.remaining();
        boolean z11 = true;
        int iWrite = this.f54054a.write(byteBuffer, byteBuffer.remaining(), 1);
        if (iWrite >= 0) {
            z11 = iWrite == iRemaining;
            if (z10) {
                this.f54065l += (long) iWrite;
                return z11;
            }
            if (z11) {
                this.f54066m += ((long) this.f54067n) * ((long) i10);
            }
            return z11;
        }
        if (iWrite != -6 && iWrite != -32) {
            z11 = false;
        }
        if (z11 && (at5Var = this.f54057d) != null) {
            ut5 ut5Var = ((tt5) at5Var).f57385a;
            if (ut5Var.m56715j() != null) {
                qq5 qq5Var = qq5.f55109g;
                ut5Var.m56714h(qq5Var);
                ut5Var.m56715j().m57535a(qq5Var);
            }
        }
        throw new hr5(iWrite, z11);
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: j */
    public final void mo50842j() {
        if (this.f54064k) {
            return;
        }
        this.f54064k = true;
        this.f54059f.m57596e(m54013f());
        this.f54054a.stop();
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: j0 */
    public final void mo50843j0(oq5 oq5Var) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdM53978a = oq5Var.m53978a();
        if (logSessionIdM53978a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.f54054a.setLogSessionId(logSessionIdM53978a);
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: k */
    public final void mo50844k() {
        this.f54059f.m57593b();
        if (!this.f54064k || mo50836e()) {
            this.f54054a.play();
        }
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final long m54013f() {
        if (!this.f54060g) {
            return this.f54066m;
        }
        long j10 = this.f54065l;
        int i10 = this.f54061h;
        String str = m93.f52494a;
        long j11 = i10;
        return ((j10 + j11) - 1) / j11;
    }

    @Override // com.google.android.gms.internal.ads.ir5
    /* JADX INFO: renamed from: p */
    public final void mo50845p() {
        this.f54059f.m57597f();
        if (!this.f54064k || mo50836e()) {
            this.f54054a.pause();
        }
    }
}
