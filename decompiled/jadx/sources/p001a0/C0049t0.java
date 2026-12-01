package p001a0;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0667d;
import java.util.Objects;
import p002a1.C0064c;
import p038c0.C2082p;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.t0 */
/* JADX INFO: loaded from: classes.dex */
public class C0049t0 implements InterfaceC0053v0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0021f1 f101a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0021f1.a f102b;

    /* JADX INFO: renamed from: e */
    public C0064c.a<Void> f105e;

    /* JADX INFO: renamed from: f */
    public C0064c.a<Void> f106f;

    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<Void> f109i;

    /* JADX INFO: renamed from: g */
    public boolean f107g = false;

    /* JADX INFO: renamed from: h */
    public boolean f108h = false;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n<Void> f103c = C0064c.m261a(new C0064c.c() { // from class: a0.r0
        @Override // p002a1.C0064c.c
        /* JADX INFO: renamed from: a */
        public final Object mo138a(C0064c.a aVar) {
            return C0049t0.m139h(this.f96a, aVar);
        }
    });

    /* JADX INFO: renamed from: d */
    public final InterfaceFutureC16850n<Void> f104d = C0064c.m261a(new C0064c.c() { // from class: a0.s0
        @Override // p002a1.C0064c.c
        /* JADX INFO: renamed from: a */
        public final Object mo138a(C0064c.a aVar) {
            return C0049t0.m140i(this.f98a, aVar);
        }
    });

    public C0049t0(AbstractC0021f1 abstractC0021f1, AbstractC0021f1.a aVar) {
        this.f101a = abstractC0021f1;
        this.f102b = aVar;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m139h(C0049t0 c0049t0, C0064c.a aVar) {
        c0049t0.f105e = aVar;
        return "CaptureCompleteFuture";
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m140i(C0049t0 c0049t0, C0064c.a aVar) {
        c0049t0.f106f = aVar;
        return "RequestCompleteFuture";
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: a */
    public void mo141a(Bitmap bitmap) {
        C2082p.m8933a();
        if (this.f107g) {
            return;
        }
        this.f101a.m79t(bitmap);
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: b */
    public void mo142b() {
        C2082p.m8933a();
        if (this.f107g || this.f108h) {
            return;
        }
        this.f108h = true;
        this.f101a.mo70j();
        ImageCapture.OnImageSavedCallback onImageSavedCallbackMo72l = this.f101a.mo72l();
        if (onImageSavedCallbackMo72l != null) {
            onImageSavedCallbackMo72l.m3038b();
        }
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: c */
    public void mo143c(C20355x0 c20355x0) {
        C2082p.m8933a();
        if (this.f107g) {
            return;
        }
        m151m();
        m154p();
        m155q(c20355x0);
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: d */
    public void mo144d(C20355x0 c20355x0) {
        C2082p.m8933a();
        if (this.f107g) {
            return;
        }
        boolean zM66f = this.f101a.m66f();
        if (!zM66f) {
            m155q(c20355x0);
        }
        m154p();
        this.f105e.m267f(c20355x0);
        if (zM66f) {
            this.f102b.mo82a(this.f101a);
        }
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: e */
    public void mo145e(ImageCapture.C0660f c0660f) {
        C2082p.m8933a();
        if (this.f107g) {
            return;
        }
        m151m();
        m154p();
        this.f101a.m80u(c0660f);
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: f */
    public void mo146f(InterfaceC0667d interfaceC0667d) {
        C2082p.m8933a();
        if (this.f107g) {
            interfaceC0667d.close();
            return;
        }
        m151m();
        m154p();
        this.f101a.m81v(interfaceC0667d);
    }

    @Override // p001a0.InterfaceC0053v0
    /* JADX INFO: renamed from: g */
    public void mo147g() {
        C2082p.m8933a();
        if (this.f107g) {
            return;
        }
        if (!this.f108h) {
            mo142b();
        }
        this.f105e.m264c(null);
    }

    @Override // p001a0.InterfaceC0053v0
    public boolean isAborted() {
        return this.f107g;
    }

    /* JADX INFO: renamed from: j */
    public final void m148j(C20355x0 c20355x0) {
        C2082p.m8933a();
        this.f107g = true;
        InterfaceFutureC16850n<Void> interfaceFutureC16850n = this.f109i;
        Objects.requireNonNull(interfaceFutureC16850n);
        interfaceFutureC16850n.cancel(true);
        this.f105e.m267f(c20355x0);
        this.f106f.m264c(null);
    }

    /* JADX INFO: renamed from: k */
    public void m149k(C20355x0 c20355x0) {
        C2082p.m8933a();
        if (this.f104d.isDone()) {
            return;
        }
        m148j(c20355x0);
        m155q(c20355x0);
    }

    /* JADX INFO: renamed from: l */
    public void m150l() {
        C2082p.m8933a();
        if (this.f104d.isDone()) {
            return;
        }
        m148j(new C20355x0(3, "The request is aborted silently and retried.", null));
        this.f102b.mo82a(this.f101a);
    }

    /* JADX INFO: renamed from: m */
    public final void m151m() {
        C18595i.m90010j(this.f103c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* JADX INFO: renamed from: n */
    public InterfaceFutureC16850n<Void> m152n() {
        C2082p.m8933a();
        return this.f103c;
    }

    /* JADX INFO: renamed from: o */
    public InterfaceFutureC16850n<Void> m153o() {
        C2082p.m8933a();
        return this.f104d;
    }

    @Override // p001a0.InterfaceC0053v0
    public void onCaptureProcessProgressed(int i10) {
        C2082p.m8933a();
        if (this.f107g) {
            return;
        }
        this.f101a.m77r(i10);
    }

    /* JADX INFO: renamed from: p */
    public final void m154p() {
        C18595i.m90010j(!this.f104d.isDone(), "The callback can only complete once.");
        this.f106f.m264c(null);
    }

    /* JADX INFO: renamed from: q */
    public final void m155q(C20355x0 c20355x0) {
        C2082p.m8933a();
        this.f101a.m78s(c20355x0);
    }

    /* JADX INFO: renamed from: r */
    public void m156r(InterfaceFutureC16850n<Void> interfaceFutureC16850n) {
        C2082p.m8933a();
        C18595i.m90010j(this.f109i == null, "CaptureRequestFuture can only be set once.");
        this.f109i = interfaceFutureC16850n;
    }
}
