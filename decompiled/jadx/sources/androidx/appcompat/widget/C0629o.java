package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0868e;
import p355h.C14083a;

/* JADX INFO: renamed from: androidx.appcompat.widget.o */
/* JADX INFO: loaded from: classes.dex */
public class C0629o {

    /* JADX INFO: renamed from: a */
    public final ImageView f2666a;

    /* JADX INFO: renamed from: b */
    public C0642u0 f2667b;

    /* JADX INFO: renamed from: c */
    public C0642u0 f2668c;

    /* JADX INFO: renamed from: d */
    public C0642u0 f2669d;

    /* JADX INFO: renamed from: e */
    public int f2670e = 0;

    public C0629o(ImageView imageView) {
        this.f2666a = imageView;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2695a(Drawable drawable) {
        if (this.f2669d == null) {
            this.f2669d = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2669d;
        c0642u0.m2767a();
        ColorStateList colorStateListM4399a = C0868e.m4399a(this.f2666a);
        if (colorStateListM4399a != null) {
            c0642u0.f2749d = true;
            c0642u0.f2746a = colorStateListM4399a;
        }
        PorterDuff.Mode modeM4400b = C0868e.m4400b(this.f2666a);
        if (modeM4400b != null) {
            c0642u0.f2748c = true;
            c0642u0.f2747b = modeM4400b;
        }
        if (!c0642u0.f2749d && !c0642u0.f2748c) {
            return false;
        }
        C0617i.m2581i(drawable, c0642u0, this.f2666a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m2696b() {
        if (this.f2666a.getDrawable() != null) {
            this.f2666a.getDrawable().setLevel(this.f2670e);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2697c() {
        Drawable drawable = this.f2666a.getDrawable();
        if (drawable != null) {
            C0612f0.m2538b(drawable);
        }
        if (drawable != null) {
            if (m2706l() && m2695a(drawable)) {
                return;
            }
            C0642u0 c0642u0 = this.f2668c;
            if (c0642u0 != null) {
                C0617i.m2581i(drawable, c0642u0, this.f2666a.getDrawableState());
                return;
            }
            C0642u0 c0642u1 = this.f2667b;
            if (c0642u1 != null) {
                C0617i.m2581i(drawable, c0642u1, this.f2666a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public ColorStateList m2698d() {
        C0642u0 c0642u0 = this.f2668c;
        if (c0642u0 != null) {
            return c0642u0.f2746a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode m2699e() {
        C0642u0 c0642u0 = this.f2668c;
        if (c0642u0 != null) {
            return c0642u0.f2747b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m2700f() {
        return !(this.f2666a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: g */
    public void m2701g(AttributeSet attributeSet, int i10) {
        int iM2789n;
        C0646w0 c0646w0M2775v = C0646w0.m2775v(this.f2666a.getContext(), attributeSet, R$styleable.AppCompatImageView, i10, 0);
        ImageView imageView = this.f2666a;
        C0762c1.m4015m0(imageView, imageView.getContext(), R$styleable.AppCompatImageView, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        try {
            Drawable drawable = this.f2666a.getDrawable();
            if (drawable == null && (iM2789n = c0646w0M2775v.m2789n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = C14083a.m74069b(this.f2666a.getContext(), iM2789n)) != null) {
                this.f2666a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0612f0.m2538b(drawable);
            }
            if (c0646w0M2775v.m2794s(R$styleable.AppCompatImageView_tint)) {
                C0868e.m4401c(this.f2666a, c0646w0M2775v.m2778c(R$styleable.AppCompatImageView_tint));
            }
            if (c0646w0M2775v.m2794s(R$styleable.AppCompatImageView_tintMode)) {
                C0868e.m4402d(this.f2666a, C0612f0.m2540d(c0646w0M2775v.m2786k(R$styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            c0646w0M2775v.m2796x();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m2702h(Drawable drawable) {
        this.f2670e = drawable.getLevel();
    }

    /* JADX INFO: renamed from: i */
    public void m2703i(int i10) {
        ImageView imageView = this.f2666a;
        if (i10 != 0) {
            Drawable drawableM74069b = C14083a.m74069b(imageView.getContext(), i10);
            if (drawableM74069b != null) {
                C0612f0.m2538b(drawableM74069b);
            }
            this.f2666a.setImageDrawable(drawableM74069b);
        } else {
            imageView.setImageDrawable(null);
        }
        m2697c();
    }

    /* JADX INFO: renamed from: j */
    public void m2704j(ColorStateList colorStateList) {
        if (this.f2668c == null) {
            this.f2668c = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2668c;
        c0642u0.f2746a = colorStateList;
        c0642u0.f2749d = true;
        m2697c();
    }

    /* JADX INFO: renamed from: k */
    public void m2705k(PorterDuff.Mode mode) {
        if (this.f2668c == null) {
            this.f2668c = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2668c;
        c0642u0.f2747b = mode;
        c0642u0.f2748c = true;
        m2697c();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2706l() {
        return this.f2667b != null;
    }
}
