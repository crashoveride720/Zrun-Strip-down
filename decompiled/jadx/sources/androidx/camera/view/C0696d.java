package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.C0696d;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p293e0.C13238n;
import p402j1.C14715a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;
import p742y.C20308i2;

/* JADX INFO: renamed from: androidx.camera.view.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0696d extends AbstractC0695c {

    /* JADX INFO: renamed from: e */
    public SurfaceView f3001e;

    /* JADX INFO: renamed from: f */
    public final b f3002f;

    /* JADX INFO: renamed from: androidx.camera.view.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m3238a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.d$b */
    public class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a */
        public Size f3003a;

        /* JADX INFO: renamed from: b */
        public C20308i2 f3004b;

        /* JADX INFO: renamed from: c */
        public C20308i2 f3005c;

        /* JADX INFO: renamed from: d */
        public AbstractC0695c.a f3006d;

        /* JADX INFO: renamed from: e */
        public Size f3007e;

        /* JADX INFO: renamed from: f */
        public boolean f3008f = false;

        /* JADX INFO: renamed from: g */
        public boolean f3009g = false;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m3239a(AbstractC0695c.a aVar, C20308i2.g gVar) {
            C20303h1.m95784a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.mo3233a();
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m3240b() {
            return (this.f3008f || this.f3004b == null || !Objects.equals(this.f3003a, this.f3007e)) ? false : true;
        }

        /* JADX INFO: renamed from: c */
        public final void m3241c() {
            if (this.f3004b != null) {
                C20303h1.m95784a("SurfaceViewImpl", "Request canceled: " + this.f3004b);
                this.f3004b.m95820v();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m3242d() {
            if (this.f3004b != null) {
                C20303h1.m95784a("SurfaceViewImpl", "Surface closed " + this.f3004b);
                this.f3004b.m95811m().mo7631d();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m3243e(C20308i2 c20308i2, AbstractC0695c.a aVar) {
            m3241c();
            if (this.f3009g) {
                this.f3009g = false;
                c20308i2.m95815q();
                return;
            }
            this.f3004b = c20308i2;
            this.f3006d = aVar;
            Size sizeM95813o = c20308i2.m95813o();
            this.f3003a = sizeM95813o;
            this.f3008f = false;
            if (m3244f()) {
                return;
            }
            C20303h1.m95784a("SurfaceViewImpl", "Wait for new Surface creation.");
            C0696d.this.f3001e.getHolder().setFixedSize(sizeM95813o.getWidth(), sizeM95813o.getHeight());
        }

        /* JADX INFO: renamed from: f */
        public final boolean m3244f() {
            Surface surface = C0696d.this.f3001e.getHolder().getSurface();
            if (!m3240b()) {
                return false;
            }
            C20303h1.m95784a("SurfaceViewImpl", "Surface set on Preview.");
            final AbstractC0695c.a aVar = this.f3006d;
            C20308i2 c20308i2 = this.f3004b;
            Objects.requireNonNull(c20308i2);
            c20308i2.m95817s(surface, C14715a.m76426g(C0696d.this.f3001e.getContext()), new InterfaceC18587a() { // from class: t0.r
                @Override // p630t1.InterfaceC18587a
                public final void accept(Object obj) {
                    C0696d.b.m3239a(aVar, (C20308i2.g) obj);
                }
            });
            this.f3008f = true;
            C0696d.this.m3229f();
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            C20303h1.m95784a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.f3007e = new Size(i11, i12);
            m3244f();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            C20308i2 c20308i2;
            C20303h1.m95784a("SurfaceViewImpl", "Surface created.");
            if (!this.f3009g || (c20308i2 = this.f3005c) == null) {
                return;
            }
            c20308i2.m95815q();
            this.f3005c = null;
            this.f3009g = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C20303h1.m95784a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f3008f) {
                m3242d();
            } else {
                m3241c();
            }
            this.f3009g = true;
            C20308i2 c20308i2 = this.f3004b;
            if (c20308i2 != null) {
                this.f3005c = c20308i2;
            }
            this.f3008f = false;
            this.f3004b = null;
            this.f3006d = null;
            this.f3007e = null;
            this.f3003a = null;
        }
    }

    public C0696d(FrameLayout frameLayout, C0694b c0694b) {
        super(frameLayout, c0694b);
        this.f3002f = new b();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m3235k(Semaphore semaphore, int i10) {
        if (i10 == 0) {
            C20303h1.m95784a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            C20303h1.m95786c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
        }
        semaphore.release();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m3236m(SurfaceView surfaceView, Size size, C20308i2 c20308i2) {
        return surfaceView != null && Objects.equals(size, c20308i2.m95813o());
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: b */
    public View mo3225b() {
        return this.f3001e;
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: c */
    public Bitmap mo3226c() {
        SurfaceView surfaceView = this.f3001e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f3001e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f3001e.getWidth(), this.f3001e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.m3238a(this.f3001e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: t0.q
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                C0696d.m3235k(semaphore, i10);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                C20303h1.m95786c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e10) {
            C20303h1.m95787d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e10);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: d */
    public void mo3227d() {
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: e */
    public void mo3228e() {
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: g */
    public void mo3230g(final C20308i2 c20308i2, final AbstractC0695c.a aVar) {
        if (!m3236m(this.f3001e, this.f2997a, c20308i2)) {
            this.f2997a = c20308i2.m95813o();
            m3237l();
        }
        if (aVar != null) {
            c20308i2.m95808j(C14715a.m76426g(this.f3001e.getContext()), new Runnable() { // from class: t0.o
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo3233a();
                }
            });
        }
        this.f3001e.post(new Runnable() { // from class: t0.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f94398a.f3002f.m3243e(c20308i2, aVar);
            }
        });
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<Void> mo3232i() {
        return C13238n.m71009p(null);
    }

    /* JADX INFO: renamed from: l */
    public void m3237l() {
        C18595i.m90007g(this.f2998b);
        C18595i.m90007g(this.f2997a);
        SurfaceView surfaceView = new SurfaceView(this.f2998b.getContext());
        this.f3001e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f2997a.getWidth(), this.f2997a.getHeight()));
        this.f2998b.removeAllViews();
        this.f2998b.addView(this.f3001e);
        this.f3001e.getHolder().addCallback(this.f3002f);
    }
}
