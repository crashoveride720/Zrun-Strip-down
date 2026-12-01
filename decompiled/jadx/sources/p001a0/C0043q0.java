package p001a0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0667d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p022b0.InterfaceC1408q0;
import p022b0.InterfaceC1416s0;
import p518og.InterfaceFutureC16850n;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.q0 */
/* JADX INFO: loaded from: classes.dex */
public class C0043q0 {

    /* JADX INFO: renamed from: a */
    public final int f84a;

    /* JADX INFO: renamed from: b */
    public final ImageCapture.OutputFileOptions f85b;

    /* JADX INFO: renamed from: c */
    public final Rect f86c;

    /* JADX INFO: renamed from: d */
    public final int f87d;

    /* JADX INFO: renamed from: e */
    public final int f88e;

    /* JADX INFO: renamed from: f */
    public final Matrix f89f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC0053v0 f90g;

    /* JADX INFO: renamed from: h */
    public final String f91h;

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC16850n<Void> f93j;

    /* JADX INFO: renamed from: k */
    public int f94k = -1;

    /* JADX INFO: renamed from: i */
    public final List<Integer> f92i = new ArrayList();

    public C0043q0(InterfaceC1408q0 interfaceC1408q0, ImageCapture.OutputFileOptions outputFileOptions, Rect rect, int i10, int i11, Matrix matrix, InterfaceC0053v0 interfaceC0053v0, InterfaceFutureC16850n<Void> interfaceFutureC16850n, int i12) {
        this.f84a = i12;
        this.f85b = outputFileOptions;
        this.f88e = i11;
        this.f87d = i10;
        this.f86c = rect;
        this.f89f = matrix;
        this.f90g = interfaceC0053v0;
        this.f91h = String.valueOf(interfaceC1408q0.hashCode());
        List<InterfaceC1416s0> listMo7511a = interfaceC1408q0.mo7511a();
        Objects.requireNonNull(listMo7511a);
        Iterator<InterfaceC1416s0> it = listMo7511a.iterator();
        while (it.hasNext()) {
            this.f92i.add(Integer.valueOf(it.next().getId()));
        }
        this.f93j = interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceFutureC16850n<Void> m119a() {
        return this.f93j;
    }

    /* JADX INFO: renamed from: b */
    public Rect m120b() {
        return this.f86c;
    }

    /* JADX INFO: renamed from: c */
    public int m121c() {
        return this.f88e;
    }

    /* JADX INFO: renamed from: d */
    public ImageCapture.OutputFileOptions m122d() {
        return this.f85b;
    }

    /* JADX INFO: renamed from: e */
    public int m123e() {
        return this.f84a;
    }

    /* JADX INFO: renamed from: f */
    public int m124f() {
        return this.f87d;
    }

    /* JADX INFO: renamed from: g */
    public Matrix m125g() {
        return this.f89f;
    }

    /* JADX INFO: renamed from: h */
    public List<Integer> m126h() {
        return this.f92i;
    }

    /* JADX INFO: renamed from: i */
    public String m127i() {
        return this.f91h;
    }

    /* JADX INFO: renamed from: j */
    public boolean m128j() {
        return this.f90g.isAborted();
    }

    /* JADX INFO: renamed from: k */
    public boolean m129k() {
        return m122d() == null;
    }

    /* JADX INFO: renamed from: l */
    public void m130l(C20355x0 c20355x0) {
        this.f90g.mo144d(c20355x0);
    }

    /* JADX INFO: renamed from: m */
    public void m131m(int i10) {
        if (this.f94k != i10) {
            this.f94k = i10;
            this.f90g.onCaptureProcessProgressed(i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m132n() {
        this.f90g.mo142b();
    }

    /* JADX INFO: renamed from: o */
    public void m133o(ImageCapture.C0660f c0660f) {
        this.f90g.mo145e(c0660f);
    }

    /* JADX INFO: renamed from: p */
    public void m134p(InterfaceC0667d interfaceC0667d) {
        this.f90g.mo146f(interfaceC0667d);
    }

    /* JADX INFO: renamed from: q */
    public void m135q() {
        if (this.f94k != -1) {
            m131m(100);
        }
        this.f90g.mo147g();
    }

    /* JADX INFO: renamed from: r */
    public void m136r(Bitmap bitmap) {
        this.f90g.mo141a(bitmap);
    }

    /* JADX INFO: renamed from: s */
    public void m137s(C20355x0 c20355x0) {
        this.f90g.mo143c(c20355x0);
    }
}
