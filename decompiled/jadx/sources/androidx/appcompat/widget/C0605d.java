package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;

/* JADX INFO: renamed from: androidx.appcompat.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C0605d {

    /* JADX INFO: renamed from: a */
    public final View f2522a;

    /* JADX INFO: renamed from: d */
    public C0642u0 f2525d;

    /* JADX INFO: renamed from: e */
    public C0642u0 f2526e;

    /* JADX INFO: renamed from: f */
    public C0642u0 f2527f;

    /* JADX INFO: renamed from: c */
    public int f2524c = -1;

    /* JADX INFO: renamed from: b */
    public final C0617i f2523b = C0617i.m2578b();

    public C0605d(View view) {
        this.f2522a = view;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2521a(Drawable drawable) {
        if (this.f2527f == null) {
            this.f2527f = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2527f;
        c0642u0.m2767a();
        ColorStateList colorStateListM4026s = C0762c1.m4026s(this.f2522a);
        if (colorStateListM4026s != null) {
            c0642u0.f2749d = true;
            c0642u0.f2746a = colorStateListM4026s;
        }
        PorterDuff.Mode modeM4028t = C0762c1.m4028t(this.f2522a);
        if (modeM4028t != null) {
            c0642u0.f2748c = true;
            c0642u0.f2747b = modeM4028t;
        }
        if (!c0642u0.f2749d && !c0642u0.f2748c) {
            return false;
        }
        C0617i.m2581i(drawable, c0642u0, this.f2522a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m2522b() {
        Drawable background = this.f2522a.getBackground();
        if (background != null) {
            if (m2531k() && m2521a(background)) {
                return;
            }
            C0642u0 c0642u0 = this.f2526e;
            if (c0642u0 != null) {
                C0617i.m2581i(background, c0642u0, this.f2522a.getDrawableState());
                return;
            }
            C0642u0 c0642u1 = this.f2525d;
            if (c0642u1 != null) {
                C0617i.m2581i(background, c0642u1, this.f2522a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m2523c() {
        C0642u0 c0642u0 = this.f2526e;
        if (c0642u0 != null) {
            return c0642u0.f2746a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public PorterDuff.Mode m2524d() {
        C0642u0 c0642u0 = this.f2526e;
        if (c0642u0 != null) {
            return c0642u0.f2747b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m2525e(AttributeSet attributeSet, int i10) {
        C0646w0 c0646w0M2775v = C0646w0.m2775v(this.f2522a.getContext(), attributeSet, R$styleable.ViewBackgroundHelper, i10, 0);
        View view = this.f2522a;
        C0762c1.m4015m0(view, view.getContext(), R$styleable.ViewBackgroundHelper, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        try {
            if (c0646w0M2775v.m2794s(R$styleable.ViewBackgroundHelper_android_background)) {
                this.f2524c = c0646w0M2775v.m2789n(R$styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListM2584f = this.f2523b.m2584f(this.f2522a.getContext(), this.f2524c);
                if (colorStateListM2584f != null) {
                    m2528h(colorStateListM2584f);
                }
            }
            if (c0646w0M2775v.m2794s(R$styleable.ViewBackgroundHelper_backgroundTint)) {
                C0762c1.m4029t0(this.f2522a, c0646w0M2775v.m2778c(R$styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (c0646w0M2775v.m2794s(R$styleable.ViewBackgroundHelper_backgroundTintMode)) {
                C0762c1.m4031u0(this.f2522a, C0612f0.m2540d(c0646w0M2775v.m2786k(R$styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            c0646w0M2775v.m2796x();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2526f(Drawable drawable) {
        this.f2524c = -1;
        m2528h(null);
        m2522b();
    }

    /* JADX INFO: renamed from: g */
    public void m2527g(int i10) {
        this.f2524c = i10;
        C0617i c0617i = this.f2523b;
        m2528h(c0617i != null ? c0617i.m2584f(this.f2522a.getContext(), i10) : null);
        m2522b();
    }

    /* JADX INFO: renamed from: h */
    public void m2528h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2525d == null) {
                this.f2525d = new C0642u0();
            }
            C0642u0 c0642u0 = this.f2525d;
            c0642u0.f2746a = colorStateList;
            c0642u0.f2749d = true;
        } else {
            this.f2525d = null;
        }
        m2522b();
    }

    /* JADX INFO: renamed from: i */
    public void m2529i(ColorStateList colorStateList) {
        if (this.f2526e == null) {
            this.f2526e = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2526e;
        c0642u0.f2746a = colorStateList;
        c0642u0.f2749d = true;
        m2522b();
    }

    /* JADX INFO: renamed from: j */
    public void m2530j(PorterDuff.Mode mode) {
        if (this.f2526e == null) {
            this.f2526e = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2526e;
        c0642u0.f2747b = mode;
        c0642u0.f2748c = true;
        m2522b();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2531k() {
        return this.f2525d != null;
    }
}
