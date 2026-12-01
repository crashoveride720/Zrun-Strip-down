package p428k3;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import com.zijun.voicelib.llm.LlmConfig;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: k3.z */
/* JADX INFO: loaded from: classes.dex */
public final class C15229z {

    /* JADX INFO: renamed from: a */
    public final C15207i f82244a = new C15207i();

    /* JADX INFO: renamed from: b */
    public final b f82245b;

    /* JADX INFO: renamed from: c */
    public final c f82246c;

    /* JADX INFO: renamed from: d */
    public boolean f82247d;

    /* JADX INFO: renamed from: e */
    public Surface f82248e;

    /* JADX INFO: renamed from: f */
    public float f82249f;

    /* JADX INFO: renamed from: g */
    public float f82250g;

    /* JADX INFO: renamed from: h */
    public float f82251h;

    /* JADX INFO: renamed from: i */
    public float f82252i;

    /* JADX INFO: renamed from: j */
    public int f82253j;

    /* JADX INFO: renamed from: k */
    public long f82254k;

    /* JADX INFO: renamed from: l */
    public long f82255l;

    /* JADX INFO: renamed from: m */
    public long f82256m;

    /* JADX INFO: renamed from: n */
    public long f82257n;

    /* JADX INFO: renamed from: o */
    public long f82258o;

    /* JADX INFO: renamed from: p */
    public long f82259p;

    /* JADX INFO: renamed from: q */
    public long f82260q;

    /* JADX INFO: renamed from: k3.z$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m78764a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == LlmConfig.TEMPERATURE_MIN ? 0 : 1);
            } catch (IllegalStateException e10) {
                C18642w.m90340e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: renamed from: k3.z$b */
    public final class b implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        public final DisplayManager f82261a;

        public b(DisplayManager displayManager) {
            this.f82261a = displayManager;
        }

        /* JADX INFO: renamed from: a */
        public final Display m78765a() {
            return this.f82261a.getDisplay(0);
        }

        /* JADX INFO: renamed from: b */
        public void m78766b() {
            this.f82261a.registerDisplayListener(this, C18643w0.m90458y());
            C15229z.this.m78761p(m78765a());
        }

        /* JADX INFO: renamed from: c */
        public void m78767c() {
            this.f82261a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                C15229z.this.m78761p(m78765a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: renamed from: k3.z$c */
    public static final class c implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f */
        public static final c f82263f = new c();

        /* JADX INFO: renamed from: a */
        public volatile long f82264a = -9223372036854775807L;

        /* JADX INFO: renamed from: b */
        public final Handler f82265b;

        /* JADX INFO: renamed from: c */
        public final HandlerThread f82266c;

        /* JADX INFO: renamed from: d */
        public Choreographer f82267d;

        /* JADX INFO: renamed from: e */
        public int f82268e;

        public c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f82266c = handlerThread;
            handlerThread.start();
            Handler handlerM90456x = C18643w0.m90456x(handlerThread.getLooper(), this);
            this.f82265b = handlerM90456x;
            handlerM90456x.sendEmptyMessage(1);
        }

        /* JADX INFO: renamed from: d */
        public static c m78768d() {
            return f82263f;
        }

        /* JADX INFO: renamed from: a */
        public void m78769a() {
            this.f82265b.sendEmptyMessage(2);
        }

        /* JADX INFO: renamed from: b */
        public final void m78770b() {
            Choreographer choreographer = this.f82267d;
            if (choreographer != null) {
                int i10 = this.f82268e + 1;
                this.f82268e = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m78771c() {
            try {
                this.f82267d = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                C18642w.m90345j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f82264a = j10;
            ((Choreographer) C18598a.m90016e(this.f82267d)).postFrameCallbackDelayed(this, 500L);
        }

        /* JADX INFO: renamed from: e */
        public void m78772e() {
            this.f82265b.sendEmptyMessage(3);
        }

        /* JADX INFO: renamed from: f */
        public final void m78773f() {
            Choreographer choreographer = this.f82267d;
            if (choreographer != null) {
                int i10 = this.f82268e - 1;
                this.f82268e = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f82264a = -9223372036854775807L;
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                m78771c();
                return true;
            }
            if (i10 == 2) {
                m78770b();
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            m78773f();
            return true;
        }
    }

    public C15229z(Context context) {
        b bVarM78751f = m78751f(context);
        this.f82245b = bVarM78751f;
        this.f82246c = bVarM78751f != null ? c.m78768d() : null;
        this.f82254k = -9223372036854775807L;
        this.f82255l = -9223372036854775807L;
        this.f82249f = -1.0f;
        this.f82252i = 1.0f;
        this.f82253j = 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m78747c(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    /* JADX INFO: renamed from: e */
    public static long m78748e(long j10, long j11, long j12) {
        long j13;
        long j14 = j11 + (((j10 - j11) / j12) * j12);
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            long j15 = j12 + j14;
            j13 = j14;
            j14 = j15;
        }
        return j14 - j10 < j10 - j13 ? j14 : j13;
    }

    /* JADX INFO: renamed from: b */
    public long m78749b(long j10) {
        long j11;
        if (this.f82259p == -1 || !this.f82244a.m78501e()) {
            j11 = j10;
        } else {
            long jM78497a = this.f82260q + ((long) ((this.f82244a.m78497a() * (this.f82256m - this.f82259p)) / this.f82252i));
            if (m78747c(j10, jM78497a)) {
                j11 = jM78497a;
            } else {
                m78759n();
                j11 = j10;
            }
        }
        this.f82257n = this.f82256m;
        this.f82258o = j11;
        c cVar = this.f82246c;
        if (cVar != null && this.f82254k != -9223372036854775807L) {
            long j12 = cVar.f82264a;
            if (j12 != -9223372036854775807L) {
                return m78748e(j11, j12, this.f82254k) - this.f82255l;
            }
        }
        return j11;
    }

    /* JADX INFO: renamed from: d */
    public final void m78750d() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f82248e) == null || this.f82253j == Integer.MIN_VALUE || this.f82251h == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        this.f82251h = LlmConfig.TEMPERATURE_MIN;
        a.m78764a(surface, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: f */
    public final b m78751f(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    /* JADX INFO: renamed from: g */
    public void m78752g(float f10) {
        this.f82249f = f10;
        this.f82244a.m78503g();
        m78762q();
    }

    /* JADX INFO: renamed from: h */
    public void m78753h(long j10) {
        long j11 = this.f82257n;
        if (j11 != -1) {
            this.f82259p = j11;
            this.f82260q = this.f82258o;
        }
        this.f82256m++;
        this.f82244a.m78502f(j10 * 1000);
        m78762q();
    }

    /* JADX INFO: renamed from: i */
    public void m78754i(float f10) {
        this.f82252i = f10;
        m78759n();
        m78763r(false);
    }

    /* JADX INFO: renamed from: j */
    public void m78755j() {
        m78759n();
    }

    /* JADX INFO: renamed from: k */
    public void m78756k() {
        this.f82247d = true;
        m78759n();
        if (this.f82245b != null) {
            ((c) C18598a.m90016e(this.f82246c)).m78769a();
            this.f82245b.m78766b();
        }
        m78763r(false);
    }

    /* JADX INFO: renamed from: l */
    public void m78757l() {
        this.f82247d = false;
        b bVar = this.f82245b;
        if (bVar != null) {
            bVar.m78767c();
            ((c) C18598a.m90016e(this.f82246c)).m78772e();
        }
        m78750d();
    }

    /* JADX INFO: renamed from: m */
    public void m78758m(Surface surface) {
        if (this.f82248e == surface) {
            return;
        }
        m78750d();
        this.f82248e = surface;
        m78763r(true);
    }

    /* JADX INFO: renamed from: n */
    public final void m78759n() {
        this.f82256m = 0L;
        this.f82259p = -1L;
        this.f82257n = -1L;
    }

    /* JADX INFO: renamed from: o */
    public void m78760o(int i10) {
        if (this.f82253j == i10) {
            return;
        }
        this.f82253j = i10;
        m78763r(true);
    }

    /* JADX INFO: renamed from: p */
    public final void m78761p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f82254k = refreshRate;
            this.f82255l = (refreshRate * 80) / 100;
        } else {
            C18642w.m90344i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f82254k = -9223372036854775807L;
            this.f82255l = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m78762q() {
        if (Build.VERSION.SDK_INT < 30 || this.f82248e == null) {
            return;
        }
        float fM78498b = this.f82244a.m78501e() ? this.f82244a.m78498b() : this.f82249f;
        float f10 = this.f82250g;
        if (fM78498b == f10) {
            return;
        }
        if (fM78498b != -1.0f && f10 != -1.0f) {
            if (Math.abs(fM78498b - this.f82250g) < ((!this.f82244a.m78501e() || this.f82244a.m78500d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM78498b == -1.0f && this.f82244a.m78499c() < 30) {
            return;
        }
        this.f82250g = fM78498b;
        m78763r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX INFO: renamed from: r */
    public final void m78763r(boolean z10) {
        Surface surface;
        float f10;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f82248e) == null || this.f82253j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f82247d) {
            float f11 = this.f82250g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f82252i;
            } else {
                f10 = LlmConfig.TEMPERATURE_MIN;
            }
        } else {
            f10 = LlmConfig.TEMPERATURE_MIN;
        }
        if (z10 || this.f82251h != f10) {
            this.f82251h = f10;
            a.m78764a(surface, f10);
        }
    }
}
