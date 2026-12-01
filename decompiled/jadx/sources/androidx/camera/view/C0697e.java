package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.C0697e;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p002a1.C0064c;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p402j1.C14715a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;
import p742y.C20308i2;

/* JADX INFO: renamed from: androidx.camera.view.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0697e extends AbstractC0695c {

    /* JADX INFO: renamed from: e */
    public TextureView f3011e;

    /* JADX INFO: renamed from: f */
    public SurfaceTexture f3012f;

    /* JADX INFO: renamed from: g */
    public InterfaceFutureC16850n<C20308i2.g> f3013g;

    /* JADX INFO: renamed from: h */
    public C20308i2 f3014h;

    /* JADX INFO: renamed from: i */
    public boolean f3015i;

    /* JADX INFO: renamed from: j */
    public SurfaceTexture f3016j;

    /* JADX INFO: renamed from: k */
    public AtomicReference<C0064c.a<Void>> f3017k;

    /* JADX INFO: renamed from: l */
    public AbstractC0695c.a f3018l;

    /* JADX INFO: renamed from: m */
    public Executor f3019m;

    /* JADX INFO: renamed from: androidx.camera.view.e$a */
    public class a implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: androidx.camera.view.e$a$a, reason: collision with other inner class name */
        public class C21410a implements InterfaceC13227c<C20308i2.g> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SurfaceTexture f3021a;

            public C21410a(SurfaceTexture surfaceTexture) {
                this.f3021a = surfaceTexture;
            }

            @Override // p293e0.InterfaceC13227c
            /* JADX INFO: renamed from: a */
            public void mo190a(Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }

            @Override // p293e0.InterfaceC13227c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(C20308i2.g gVar) {
                C18595i.m90010j(gVar.mo95826a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                C20303h1.m95784a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f3021a.release();
                C0697e c0697e = C0697e.this;
                if (c0697e.f3016j != null) {
                    c0697e.f3016j = null;
                }
            }
        }

        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C20303h1.m95784a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            C0697e c0697e = C0697e.this;
            c0697e.f3012f = surfaceTexture;
            if (c0697e.f3013g == null) {
                c0697e.m3252q();
                return;
            }
            C18595i.m90007g(c0697e.f3014h);
            C20303h1.m95784a("TextureViewImpl", "Surface invalidated " + C0697e.this.f3014h);
            C0697e.this.f3014h.m95811m().mo7631d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C0697e c0697e = C0697e.this;
            c0697e.f3012f = null;
            InterfaceFutureC16850n<C20308i2.g> interfaceFutureC16850n = c0697e.f3013g;
            if (interfaceFutureC16850n == null) {
                C20303h1.m95784a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            C13238n.m71003j(interfaceFutureC16850n, new C21410a(surfaceTexture), C14715a.m76426g(C0697e.this.f3011e.getContext()));
            C0697e.this.f3016j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C20303h1.m95784a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            C0064c.a<Void> andSet = C0697e.this.f3017k.getAndSet(null);
            if (andSet != null) {
                andSet.m264c(null);
            }
            C0697e.this.getClass();
            Executor executor = C0697e.this.f3019m;
        }
    }

    public C0697e(FrameLayout frameLayout, C0694b c0694b) {
        super(frameLayout, c0694b);
        this.f3015i = false;
        this.f3017k = new AtomicReference<>();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m3245j(C0697e c0697e, Surface surface, final C0064c.a aVar) {
        c0697e.getClass();
        C20303h1.m95784a("TextureViewImpl", "Surface set on Preview.");
        C20308i2 c20308i2 = c0697e.f3014h;
        Executor executorM69824a = C12936a.m69824a();
        Objects.requireNonNull(aVar);
        c20308i2.m95817s(surface, executorM69824a, new InterfaceC18587a() { // from class: t0.s
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                aVar.m264c((C20308i2.g) obj);
            }
        });
        return "provideSurface[request=" + c0697e.f3014h + " surface=" + surface + "]";
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m3246k(C0697e c0697e, Surface surface, InterfaceFutureC16850n interfaceFutureC16850n, C20308i2 c20308i2) {
        c0697e.getClass();
        C20303h1.m95784a("TextureViewImpl", "Safe to release surface.");
        c0697e.m3250o();
        surface.release();
        if (c0697e.f3013g == interfaceFutureC16850n) {
            c0697e.f3013g = null;
        }
        if (c0697e.f3014h == c20308i2) {
            c0697e.f3014h = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m3247l(C0697e c0697e, C20308i2 c20308i2) {
        C20308i2 c20308i3 = c0697e.f3014h;
        if (c20308i3 != null && c20308i3 == c20308i2) {
            c0697e.f3014h = null;
            c0697e.f3013g = null;
        }
        c0697e.m3250o();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m3248m(C0697e c0697e, C0064c.a aVar) {
        c0697e.f3017k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: b */
    public View mo3225b() {
        return this.f3011e;
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: c */
    public Bitmap mo3226c() {
        TextureView textureView = this.f3011e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f3011e.getBitmap();
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: d */
    public void mo3227d() {
        m3251p();
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: e */
    public void mo3228e() {
        this.f3015i = true;
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: g */
    public void mo3230g(final C20308i2 c20308i2, AbstractC0695c.a aVar) {
        this.f2997a = c20308i2.m95813o();
        this.f3018l = aVar;
        m3249n();
        C20308i2 c20308i3 = this.f3014h;
        if (c20308i3 != null) {
            c20308i3.m95820v();
        }
        this.f3014h = c20308i2;
        c20308i2.m95808j(C14715a.m76426g(this.f3011e.getContext()), new Runnable() { // from class: t0.t
            @Override // java.lang.Runnable
            public final void run() {
                C0697e.m3247l(this.f94404a, c20308i2);
            }
        });
        m3252q();
    }

    @Override // androidx.camera.view.AbstractC0695c
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<Void> mo3232i() {
        return C0064c.m261a(new C0064c.c() { // from class: t0.u
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C0697e.m3248m(this.f94406a, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public void m3249n() {
        C18595i.m90007g(this.f2998b);
        C18595i.m90007g(this.f2997a);
        TextureView textureView = new TextureView(this.f2998b.getContext());
        this.f3011e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f2997a.getWidth(), this.f2997a.getHeight()));
        this.f3011e.setSurfaceTextureListener(new a());
        this.f2998b.removeAllViews();
        this.f2998b.addView(this.f3011e);
    }

    /* JADX INFO: renamed from: o */
    public final void m3250o() {
        AbstractC0695c.a aVar = this.f3018l;
        if (aVar != null) {
            aVar.mo3233a();
            this.f3018l = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m3251p() {
        if (!this.f3015i || this.f3016j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f3011e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f3016j;
        if (surfaceTexture != surfaceTexture2) {
            this.f3011e.setSurfaceTexture(surfaceTexture2);
            this.f3016j = null;
            this.f3015i = false;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m3252q() {
        SurfaceTexture surfaceTexture;
        Size size = this.f2997a;
        if (size == null || (surfaceTexture = this.f3012f) == null || this.f3014h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f2997a.getHeight());
        final Surface surface = new Surface(this.f3012f);
        final C20308i2 c20308i2 = this.f3014h;
        final InterfaceFutureC16850n<C20308i2.g> interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: t0.v
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C0697e.m3245j(this.f94407a, surface, aVar);
            }
        });
        this.f3013g = interfaceFutureC16850nM261a;
        interfaceFutureC16850nM261a.mo245e(new Runnable() { // from class: t0.w
            @Override // java.lang.Runnable
            public final void run() {
                C0697e.m3246k(this.f94409a, surface, interfaceFutureC16850nM261a, c20308i2);
            }
        }, C14715a.m76426g(this.f3011e.getContext()));
        m3229f();
    }
}
