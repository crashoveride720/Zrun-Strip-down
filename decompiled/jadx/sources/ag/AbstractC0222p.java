package ag;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import p371hf.C14315a;

/* JADX INFO: renamed from: ag.p */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0222p {

    /* JADX INFO: renamed from: c */
    public C0218l f931c;

    /* JADX INFO: renamed from: a */
    public boolean f929a = false;

    /* JADX INFO: renamed from: b */
    public boolean f930b = false;

    /* JADX INFO: renamed from: d */
    public RectF f932d = new RectF();

    /* JADX INFO: renamed from: e */
    public final Path f933e = new Path();

    /* JADX INFO: renamed from: a */
    public static AbstractC0222p m1129a(View view) {
        return Build.VERSION.SDK_INT >= 33 ? new C0224r(view) : new C0223q(view);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1130b(View view);

    /* JADX INFO: renamed from: c */
    public boolean m1131c() {
        return this.f929a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1132d() {
        RectF rectF = this.f932d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    /* JADX INFO: renamed from: e */
    public void m1133e(Canvas canvas, C14315a.a aVar) {
        if (!mo1138j() || this.f933e.isEmpty()) {
            aVar.mo60874a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f933e);
        aVar.mo60874a(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: f */
    public void m1134f(View view, RectF rectF) {
        this.f932d = rectF;
        m1139k();
        mo1130b(view);
    }

    /* JADX INFO: renamed from: g */
    public void m1135g(View view, C0218l c0218l) {
        this.f931c = c0218l;
        m1139k();
        mo1130b(view);
    }

    /* JADX INFO: renamed from: h */
    public void m1136h(View view, boolean z10) {
        if (z10 != this.f929a) {
            this.f929a = z10;
            mo1130b(view);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m1137i(View view, boolean z10) {
        this.f930b = z10;
        mo1130b(view);
    }

    /* JADX INFO: renamed from: j */
    public abstract boolean mo1138j();

    /* JADX INFO: renamed from: k */
    public final void m1139k() {
        if (!m1132d() || this.f931c == null) {
            return;
        }
        C0219m.m1066k().m1071e(this.f931c, 1.0f, this.f932d, this.f933e);
    }
}
