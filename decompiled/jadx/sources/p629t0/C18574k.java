package p629t0;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import androidx.camera.view.C0694b;
import p038c0.C2082p;
import p742y.AbstractC20315k1;

/* JADX INFO: renamed from: t0.k */
/* JADX INFO: loaded from: classes.dex */
public class C18574k extends AbstractC20315k1 {

    /* JADX INFO: renamed from: e */
    public static final PointF f94384e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b */
    public final C0694b f94385b;

    /* JADX INFO: renamed from: c */
    public Rect f94386c = null;

    /* JADX INFO: renamed from: d */
    public Matrix f94387d;

    public C18574k(C0694b c0694b) {
        this.f94385b = c0694b;
    }

    /* JADX INFO: renamed from: b */
    public void m89984b(Size size, int i10) {
        Rect rect;
        C2082p.m8933a();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f94386c) != null) {
                    this.f94387d = this.f94385b.m3208c(size, i10, rect);
                    return;
                }
                this.f94387d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m89985c(Rect rect) {
        m95875a(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f94386c = rect;
        }
    }
}
