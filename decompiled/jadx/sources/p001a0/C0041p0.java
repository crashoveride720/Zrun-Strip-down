package p001a0;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0667d;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.util.Objects;
import java.util.concurrent.Executor;
import p022b0.C1374h2;
import p270d0.C12936a;
import p356h0.C14085b;
import p401j0.C14711b;
import p425k0.AbstractC15126b0;
import p425k0.C15163u;
import p425k0.C15171y;
import p425k0.InterfaceC15124a0;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.p0 */
/* JADX INFO: loaded from: classes.dex */
public class C0041p0 {

    /* JADX INFO: renamed from: a */
    public final Executor f69a;

    /* JADX INFO: renamed from: b */
    public final C15171y f70b;

    /* JADX INFO: renamed from: c */
    public a f71c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15124a0<b, AbstractC15126b0<InterfaceC0667d>> f72d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15124a0<C0056x.a, AbstractC15126b0<byte[]>> f73e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15124a0<C0026i.b, AbstractC15126b0<byte[]>> f74f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15124a0<C0008b0.a, ImageCapture.C0660f> f75g;

    /* JADX INFO: renamed from: h */
    public InterfaceC15124a0<AbstractC15126b0<byte[]>, AbstractC15126b0<Bitmap>> f76h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15124a0<AbstractC15126b0<InterfaceC0667d>, InterfaceC0667d> f77i;

    /* JADX INFO: renamed from: j */
    public InterfaceC15124a0<AbstractC15126b0<byte[]>, AbstractC15126b0<InterfaceC0667d>> f78j;

    /* JADX INFO: renamed from: k */
    public InterfaceC15124a0<AbstractC15126b0<InterfaceC0667d>, Bitmap> f79k;

    /* JADX INFO: renamed from: l */
    public InterfaceC15124a0<AbstractC15126b0<Bitmap>, AbstractC15126b0<Bitmap>> f80l;

    /* JADX INFO: renamed from: m */
    public final C1374h2 f81m;

    /* JADX INFO: renamed from: n */
    public final boolean f82n;

    /* JADX INFO: renamed from: a0.p0$a */
    public static abstract class a {
        /* JADX INFO: renamed from: e */
        public static a m117e(int i10, int i11) {
            return new C0016e(new C15163u(), new C15163u(), i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public abstract C15163u<b> mo43a();

        /* JADX INFO: renamed from: b */
        public abstract int mo44b();

        /* JADX INFO: renamed from: c */
        public abstract int mo45c();

        /* JADX INFO: renamed from: d */
        public abstract C15163u<b> mo46d();
    }

    /* JADX INFO: renamed from: a0.p0$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m118c(C0043q0 c0043q0, InterfaceC0667d interfaceC0667d) {
            return new C0019f(c0043q0, interfaceC0667d);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC0667d mo48a();

        /* JADX INFO: renamed from: b */
        public abstract C0043q0 mo49b();
    }

    public C0041p0(Executor executor, C15171y c15171y, C1374h2 c1374h2) {
        if (C14085b.m74071b(LowMemoryQuirk.class) != null) {
            this.f69a = C12936a.m69829f(executor);
        } else {
            this.f69a = executor;
        }
        this.f70b = c15171y;
        this.f81m = c1374h2;
        this.f82n = c1374h2.m7333a(IncorrectJpegMetadataQuirk.class);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m102b(final C0041p0 c0041p0, final b bVar) {
        c0041p0.getClass();
        if (bVar.mo49b().m128j()) {
            bVar.mo48a().close();
        } else {
            c0041p0.f69a.execute(new Runnable() { // from class: a0.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53a.m112k(bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m104d(final C0041p0 c0041p0, final b bVar) {
        c0041p0.getClass();
        if (!bVar.mo49b().m128j()) {
            c0041p0.f69a.execute(new Runnable() { // from class: a0.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f51a.m114m(bVar);
                }
            });
        } else {
            C20303h1.m95795l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.mo48a().close();
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m109o(final C0043q0 c0043q0, final C20355x0 c20355x0) {
        C12936a.m69827d().execute(new Runnable() { // from class: a0.o0
            @Override // java.lang.Runnable
            public final void run() {
                c0043q0.m137s(c20355x0);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC15126b0<byte[]> m110i(AbstractC15126b0<byte[]> abstractC15126b0, int i10) throws C20355x0 {
        C18595i.m90009i(C14711b.m76408j(abstractC15126b0.mo78205e()));
        AbstractC15126b0<Bitmap> abstractC15126b0Apply = this.f76h.apply(abstractC15126b0);
        InterfaceC15124a0<AbstractC15126b0<Bitmap>, AbstractC15126b0<Bitmap>> interfaceC15124a0 = this.f80l;
        if (interfaceC15124a0 != null) {
            abstractC15126b0Apply = interfaceC15124a0.apply(abstractC15126b0Apply);
        }
        return this.f74f.apply(C0026i.b.m95c(abstractC15126b0Apply, i10));
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC0667d m111j(b bVar) throws C20355x0 {
        C0043q0 c0043q0Mo49b = bVar.mo49b();
        AbstractC15126b0<InterfaceC0667d> abstractC15126b0Apply = this.f72d.apply(bVar);
        if ((abstractC15126b0Apply.mo78205e() == 35 || this.f80l != null || this.f82n) && this.f71c.mo45c() == 256) {
            AbstractC15126b0<byte[]> abstractC15126b0Apply2 = this.f73e.apply(C0056x.a.m204c(abstractC15126b0Apply, c0043q0Mo49b.m121c()));
            if (this.f80l != null) {
                abstractC15126b0Apply2 = m110i(abstractC15126b0Apply2, c0043q0Mo49b.m121c());
            }
            abstractC15126b0Apply = this.f78j.apply(abstractC15126b0Apply2);
        }
        return this.f77i.apply(abstractC15126b0Apply);
    }

    /* JADX INFO: renamed from: k */
    public void m112k(b bVar) {
        final C0043q0 c0043q0Mo49b = bVar.mo49b();
        try {
            if (bVar.mo49b().m129k()) {
                final InterfaceC0667d interfaceC0667dM111j = m111j(bVar);
                C12936a.m69827d().execute(new Runnable() { // from class: a0.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0043q0Mo49b.m134p(interfaceC0667dM111j);
                    }
                });
            } else {
                final ImageCapture.C0660f c0660fM113l = m113l(bVar);
                C12936a.m69827d().execute(new Runnable() { // from class: a0.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0043q0Mo49b.m133o(c0660fM113l);
                    }
                });
            }
        } catch (OutOfMemoryError e10) {
            m109o(c0043q0Mo49b, new C20355x0(0, "Processing failed due to low memory.", e10));
        } catch (RuntimeException e11) {
            m109o(c0043q0Mo49b, new C20355x0(0, "Processing failed.", e11));
        } catch (C20355x0 e12) {
            m109o(c0043q0Mo49b, e12);
        }
    }

    /* JADX INFO: renamed from: l */
    public ImageCapture.C0660f m113l(b bVar) throws C20355x0 {
        int iMo45c = this.f71c.mo45c();
        C18595i.m90002b(C14711b.m76408j(iMo45c), String.format("On-disk capture only support JPEG and JPEG/R output formats. Output format: %s", Integer.valueOf(iMo45c)));
        C0043q0 c0043q0Mo49b = bVar.mo49b();
        AbstractC15126b0<byte[]> abstractC15126b0Apply = this.f73e.apply(C0056x.a.m204c(this.f72d.apply(bVar), c0043q0Mo49b.m121c()));
        if (abstractC15126b0Apply.m78213i() || this.f80l != null) {
            abstractC15126b0Apply = m110i(abstractC15126b0Apply, c0043q0Mo49b.m121c());
        }
        InterfaceC15124a0<C0008b0.a, ImageCapture.C0660f> interfaceC15124a0 = this.f75g;
        ImageCapture.OutputFileOptions outputFileOptionsM122d = c0043q0Mo49b.m122d();
        Objects.requireNonNull(outputFileOptionsM122d);
        return interfaceC15124a0.apply(C0008b0.a.m36c(abstractC15126b0Apply, outputFileOptionsM122d));
    }

    /* JADX INFO: renamed from: m */
    public void m114m(b bVar) {
        int iMo45c = this.f71c.mo45c();
        C18595i.m90002b(iMo45c == 35 || iMo45c == 256, String.format("Postview only support YUV and JPEG output formats. Output format: %s", Integer.valueOf(iMo45c)));
        final C0043q0 c0043q0Mo49b = bVar.mo49b();
        try {
            final Bitmap bitmapApply = this.f79k.apply(this.f72d.apply(bVar));
            C12936a.m69827d().execute(new Runnable() { // from class: a0.n0
                @Override // java.lang.Runnable
                public final void run() {
                    c0043q0Mo49b.m136r(bitmapApply);
                }
            });
        } catch (Exception e10) {
            bVar.mo48a().close();
            C20303h1.m95787d("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m115n() {
    }

    /* JADX INFO: renamed from: p */
    public Void m116p(a aVar) {
        this.f71c = aVar;
        aVar.mo43a().m78283a(new InterfaceC18587a() { // from class: a0.h0
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C0041p0.m102b(this.f48a, (C0041p0.b) obj);
            }
        });
        aVar.mo46d().m78283a(new InterfaceC18587a() { // from class: a0.i0
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C0041p0.m104d(this.f49a, (C0041p0.b) obj);
            }
        });
        this.f72d = new C0023g0();
        this.f73e = new C0056x(this.f81m);
        this.f76h = new C0005a0();
        this.f74f = new C0026i();
        this.f75g = new C0008b0();
        this.f77i = new C0014d0();
        this.f79k = new C0054w();
        if (aVar.mo44b() == 35 || this.f70b != null || this.f82n) {
            this.f78j = new C0011c0();
        }
        C15171y c15171y = this.f70b;
        if (c15171y == null) {
            return null;
        }
        this.f80l = new C0028j(c15171y);
        return null;
    }

    public C0041p0(Executor executor, C15171y c15171y) {
        this(executor, c15171y, C14085b.m74072c());
    }
}
