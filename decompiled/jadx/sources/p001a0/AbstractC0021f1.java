package p001a0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0667d;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p022b0.AbstractC1391m;
import p038c0.C2082p;
import p381i0.C14429a;
import p614rp.C18248r0;
import p630t1.C18595i;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0021f1 {

    /* JADX INFO: renamed from: a */
    public int f35a = new C14429a().m75363a();

    /* JADX INFO: renamed from: a0.f1$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo82a(AbstractC0021f1 abstractC0021f1);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m60a(AbstractC0021f1 abstractC0021f1, C20355x0 c20355x0) {
        abstractC0021f1.mo70j();
        if (!(abstractC0021f1.mo72l() != null)) {
            C18248r0.m88772a("One and only one callback is allowed.");
            return;
        }
        ImageCapture.OnImageSavedCallback onImageSavedCallbackMo72l = abstractC0021f1.mo72l();
        Objects.requireNonNull(onImageSavedCallbackMo72l);
        onImageSavedCallbackMo72l.mo3040d(c20355x0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m61b(AbstractC0021f1 abstractC0021f1, ImageCapture.C0660f c0660f) {
        ImageCapture.OnImageSavedCallback onImageSavedCallbackMo72l = abstractC0021f1.mo72l();
        Objects.requireNonNull(onImageSavedCallbackMo72l);
        Objects.requireNonNull(c0660f);
        onImageSavedCallbackMo72l.mo3039c(c0660f);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m62c(AbstractC0021f1 abstractC0021f1, InterfaceC0667d interfaceC0667d) {
        ImageCapture.AbstractC0659e abstractC0659eMo70j = abstractC0021f1.mo70j();
        Objects.requireNonNull(abstractC0659eMo70j);
        Objects.requireNonNull(interfaceC0667d);
        abstractC0659eMo70j.m3069c(interfaceC0667d);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m63d(AbstractC0021f1 abstractC0021f1, Bitmap bitmap) {
        if (abstractC0021f1.mo72l() != null) {
            abstractC0021f1.mo72l().m3037a(bitmap);
        } else {
            abstractC0021f1.mo70j();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m64e(AbstractC0021f1 abstractC0021f1, int i10) {
        if (abstractC0021f1.mo72l() != null) {
            abstractC0021f1.mo72l().onCaptureProcessProgressed(i10);
        } else {
            abstractC0021f1.mo70j();
        }
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC0021f1 m65q(Executor executor, ImageCapture.AbstractC0659e abstractC0659e, ImageCapture.OnImageSavedCallback onImageSavedCallback, ImageCapture.OutputFileOptions outputFileOptions, Rect rect, Matrix matrix, int i10, int i11, int i12, List<AbstractC1391m> list) {
        C18595i.m90002b((onImageSavedCallback == null) == (outputFileOptions == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        C18595i.m90002b(!(onImageSavedCallback == null), "One and only one on-disk or in-memory callback should be present.");
        return new C0024h(executor, abstractC0659e, onImageSavedCallback, outputFileOptions, rect, matrix, i10, i11, i12, list);
    }

    /* JADX INFO: renamed from: f */
    public boolean m66f() {
        C2082p.m8933a();
        int i10 = this.f35a;
        if (i10 <= 0) {
            return false;
        }
        this.f35a = i10 - 1;
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract Executor mo67g();

    /* JADX INFO: renamed from: h */
    public abstract int mo68h();

    /* JADX INFO: renamed from: i */
    public abstract Rect mo69i();

    /* JADX INFO: renamed from: j */
    public abstract ImageCapture.AbstractC0659e mo70j();

    /* JADX INFO: renamed from: k */
    public abstract int mo71k();

    /* JADX INFO: renamed from: l */
    public abstract ImageCapture.OnImageSavedCallback mo72l();

    /* JADX INFO: renamed from: m */
    public abstract ImageCapture.OutputFileOptions mo73m();

    /* JADX INFO: renamed from: n */
    public abstract int mo74n();

    /* JADX INFO: renamed from: o */
    public abstract Matrix mo75o();

    /* JADX INFO: renamed from: p */
    public abstract List<AbstractC1391m> mo76p();

    /* JADX INFO: renamed from: r */
    public void m77r(final int i10) {
        mo67g().execute(new Runnable() { // from class: a0.b1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0021f1.m64e(this.f13a, i10);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public void m78s(final C20355x0 c20355x0) {
        mo67g().execute(new Runnable() { // from class: a0.a1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0021f1.m60a(this.f2a, c20355x0);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m79t(final Bitmap bitmap) {
        mo67g().execute(new Runnable() { // from class: a0.d1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0021f1.m63d(this.f21a, bitmap);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public void m80u(final ImageCapture.C0660f c0660f) {
        mo67g().execute(new Runnable() { // from class: a0.e1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0021f1.m61b(this.f29a, c0660f);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public void m81v(final InterfaceC0667d interfaceC0667d) {
        mo67g().execute(new Runnable() { // from class: a0.c1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0021f1.m62c(this.f17a, interfaceC0667d);
            }
        });
    }
}
