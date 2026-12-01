package md;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.video.DummySurface;
import com.zijun.voicelib.llm.LlmConfig;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: md.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C15964m {

    /* JADX INFO: renamed from: a */
    public final C15956e f84585a = new C15956e();

    /* JADX INFO: renamed from: b */
    public final b f84586b;

    /* JADX INFO: renamed from: c */
    public final e f84587c;

    /* JADX INFO: renamed from: d */
    public boolean f84588d;

    /* JADX INFO: renamed from: e */
    public Surface f84589e;

    /* JADX INFO: renamed from: f */
    public float f84590f;

    /* JADX INFO: renamed from: g */
    public float f84591g;

    /* JADX INFO: renamed from: h */
    public float f84592h;

    /* JADX INFO: renamed from: i */
    public float f84593i;

    /* JADX INFO: renamed from: j */
    public int f84594j;

    /* JADX INFO: renamed from: k */
    public long f84595k;

    /* JADX INFO: renamed from: l */
    public long f84596l;

    /* JADX INFO: renamed from: m */
    public long f84597m;

    /* JADX INFO: renamed from: n */
    public long f84598n;

    /* JADX INFO: renamed from: o */
    public long f84599o;

    /* JADX INFO: renamed from: p */
    public long f84600p;

    /* JADX INFO: renamed from: q */
    public long f84601q;

    /* JADX INFO: renamed from: md.m$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m81550a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == LlmConfig.TEMPERATURE_MIN ? 0 : 1);
            } catch (IllegalStateException e10) {
                C15710s.m80712d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: renamed from: md.m$b */
    public interface b {

        /* JADX INFO: renamed from: md.m$b$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo81531a(Display display);
        }

        /* JADX INFO: renamed from: a */
        void mo81551a();

        /* JADX INFO: renamed from: b */
        void mo81552b(a aVar);
    }

    /* JADX INFO: renamed from: md.m$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final WindowManager f84602a;

        public c(WindowManager windowManager) {
            this.f84602a = windowManager;
        }

        /* JADX INFO: renamed from: c */
        public static b m81553c(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        @Override // md.C15964m.b
        /* JADX INFO: renamed from: a */
        public void mo81551a() {
        }

        @Override // md.C15964m.b
        /* JADX INFO: renamed from: b */
        public void mo81552b(b.a aVar) {
            aVar.mo81531a(this.f84602a.getDefaultDisplay());
        }
    }

    /* JADX INFO: renamed from: md.m$d */
    public static final class d implements b, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        public final DisplayManager f84603a;

        /* JADX INFO: renamed from: b */
        public b.a f84604b;

        public d(DisplayManager displayManager) {
            this.f84603a = displayManager;
        }

        /* JADX INFO: renamed from: d */
        public static b m81554d(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        @Override // md.C15964m.b
        /* JADX INFO: renamed from: a */
        public void mo81551a() {
            this.f84603a.unregisterDisplayListener(this);
            this.f84604b = null;
        }

        @Override // md.C15964m.b
        /* JADX INFO: renamed from: b */
        public void mo81552b(b.a aVar) {
            this.f84604b = aVar;
            this.f84603a.registerDisplayListener(this, C15703m0.m80656u());
            aVar.mo81531a(m81555c());
        }

        /* JADX INFO: renamed from: c */
        public final Display m81555c() {
            return this.f84603a.getDisplay(0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            b.a aVar = this.f84604b;
            if (aVar == null || i10 != 0) {
                return;
            }
            aVar.mo81531a(m81555c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: renamed from: md.m$e */
    public static final class e implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f */
        public static final e f84605f = new e();

        /* JADX INFO: renamed from: a */
        public volatile long f84606a = -9223372036854775807L;

        /* JADX INFO: renamed from: b */
        public final Handler f84607b;

        /* JADX INFO: renamed from: c */
        public final HandlerThread f84608c;

        /* JADX INFO: renamed from: d */
        public Choreographer f84609d;

        /* JADX INFO: renamed from: e */
        public int f84610e;

        public e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f84608c = handlerThread;
            handlerThread.start();
            Handler handlerM80654t = C15703m0.m80654t(handlerThread.getLooper(), this);
            this.f84607b = handlerM80654t;
            handlerM80654t.sendEmptyMessage(0);
        }

        /* JADX INFO: renamed from: d */
        public static e m81556d() {
            return f84605f;
        }

        /* JADX INFO: renamed from: a */
        public void m81557a() {
            this.f84607b.sendEmptyMessage(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m81558b() {
            Choreographer choreographer = this.f84609d;
            if (choreographer != null) {
                int i10 = this.f84610e + 1;
                this.f84610e = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m81559c() {
            try {
                this.f84609d = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                C15710s.m80718j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f84606a = j10;
            ((Choreographer) C15678a.m80393e(this.f84609d)).postFrameCallbackDelayed(this, 500L);
        }

        /* JADX INFO: renamed from: e */
        public void m81560e() {
            this.f84607b.sendEmptyMessage(2);
        }

        /* JADX INFO: renamed from: f */
        public final void m81561f() {
            Choreographer choreographer = this.f84609d;
            if (choreographer != null) {
                int i10 = this.f84610e - 1;
                this.f84610e = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f84606a = -9223372036854775807L;
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                m81559c();
                return true;
            }
            if (i10 == 1) {
                m81558b();
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            m81561f();
            return true;
        }
    }

    public C15964m(Context context) {
        b bVarM81535f = m81535f(context);
        this.f84586b = bVarM81535f;
        this.f84587c = bVarM81535f != null ? e.m81556d() : null;
        this.f84595k = -9223372036854775807L;
        this.f84596l = -9223372036854775807L;
        this.f84590f = -1.0f;
        this.f84593i = 1.0f;
        this.f84594j = 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81533c(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    /* JADX INFO: renamed from: e */
    public static long m81534e(long j10, long j11, long j12) {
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

    /* JADX INFO: renamed from: f */
    public static b m81535f(Context context) {
        b bVarM81554d = null;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            bVarM81554d = C15703m0.f83822a >= 17 ? d.m81554d(applicationContext) : null;
            if (bVarM81554d == null) {
                return c.m81553c(applicationContext);
            }
        }
        return bVarM81554d;
    }

    /* JADX INFO: renamed from: b */
    public long m81536b(long j10) {
        long j11;
        if (this.f84600p == -1 || !this.f84585a.m81474e()) {
            j11 = j10;
        } else {
            long jM81470a = this.f84601q + ((long) ((this.f84585a.m81470a() * (this.f84597m - this.f84600p)) / this.f84593i));
            if (m81533c(j10, jM81470a)) {
                j11 = jM81470a;
            } else {
                m81545n();
                j11 = j10;
            }
        }
        this.f84598n = this.f84597m;
        this.f84599o = j11;
        e eVar = this.f84587c;
        if (eVar != null && this.f84595k != -9223372036854775807L) {
            long j12 = eVar.f84606a;
            if (j12 != -9223372036854775807L) {
                return m81534e(j11, j12, this.f84595k) - this.f84596l;
            }
        }
        return j11;
    }

    /* JADX INFO: renamed from: d */
    public final void m81537d() {
        Surface surface;
        if (C15703m0.f83822a < 30 || (surface = this.f84589e) == null || this.f84594j == Integer.MIN_VALUE || this.f84592h == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        this.f84592h = LlmConfig.TEMPERATURE_MIN;
        a.m81550a(surface, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: g */
    public void m81538g(float f10) {
        this.f84590f = f10;
        this.f84585a.m81476g();
        m81548q();
    }

    /* JADX INFO: renamed from: h */
    public void m81539h(long j10) {
        long j11 = this.f84598n;
        if (j11 != -1) {
            this.f84600p = j11;
            this.f84601q = this.f84599o;
        }
        this.f84597m++;
        this.f84585a.m81475f(j10 * 1000);
        m81548q();
    }

    /* JADX INFO: renamed from: i */
    public void m81540i(float f10) {
        this.f84593i = f10;
        m81545n();
        m81549r(false);
    }

    /* JADX INFO: renamed from: j */
    public void m81541j() {
        m81545n();
    }

    /* JADX INFO: renamed from: k */
    public void m81542k() {
        this.f84588d = true;
        m81545n();
        if (this.f84586b != null) {
            ((e) C15678a.m80393e(this.f84587c)).m81557a();
            this.f84586b.mo81552b(new b.a() { // from class: md.l
                @Override // md.C15964m.b.a
                /* JADX INFO: renamed from: a */
                public final void mo81531a(Display display) {
                    this.f84584a.m81547p(display);
                }
            });
        }
        m81549r(false);
    }

    /* JADX INFO: renamed from: l */
    public void m81543l() {
        this.f84588d = false;
        b bVar = this.f84586b;
        if (bVar != null) {
            bVar.mo81551a();
            ((e) C15678a.m80393e(this.f84587c)).m81560e();
        }
        m81537d();
    }

    /* JADX INFO: renamed from: m */
    public void m81544m(Surface surface) {
        if (surface instanceof DummySurface) {
            surface = null;
        }
        if (this.f84589e == surface) {
            return;
        }
        m81537d();
        this.f84589e = surface;
        m81549r(true);
    }

    /* JADX INFO: renamed from: n */
    public final void m81545n() {
        this.f84597m = 0L;
        this.f84600p = -1L;
        this.f84598n = -1L;
    }

    /* JADX INFO: renamed from: o */
    public void m81546o(int i10) {
        if (this.f84594j == i10) {
            return;
        }
        this.f84594j = i10;
        m81549r(true);
    }

    /* JADX INFO: renamed from: p */
    public final void m81547p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f84595k = refreshRate;
            this.f84596l = (refreshRate * 80) / 100;
        } else {
            C15710s.m80717i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f84595k = -9223372036854775807L;
            this.f84596l = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m81548q() {
        if (C15703m0.f83822a < 30 || this.f84589e == null) {
            return;
        }
        float fM81471b = this.f84585a.m81474e() ? this.f84585a.m81471b() : this.f84590f;
        float f10 = this.f84591g;
        if (fM81471b == f10) {
            return;
        }
        if (fM81471b != -1.0f && f10 != -1.0f) {
            if (Math.abs(fM81471b - this.f84591g) < ((!this.f84585a.m81474e() || this.f84585a.m81473d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM81471b == -1.0f && this.f84585a.m81472c() < 30) {
            return;
        }
        this.f84591g = fM81471b;
        m81549r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX INFO: renamed from: r */
    public final void m81549r(boolean z10) {
        Surface surface;
        float f10;
        if (C15703m0.f83822a < 30 || (surface = this.f84589e) == null || this.f84594j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f84588d) {
            float f11 = this.f84591g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f84593i;
            } else {
                f10 = LlmConfig.TEMPERATURE_MIN;
            }
        } else {
            f10 = LlmConfig.TEMPERATURE_MIN;
        }
        if (z10 || this.f84592h != f10) {
            this.f84592h = f10;
            a.m81550a(surface, f10);
        }
    }
}
