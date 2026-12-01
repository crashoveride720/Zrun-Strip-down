package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import com.zijun.voicelib.llm.LlmConfig;
import p470m1.C15846a;

/* JADX INFO: renamed from: androidx.appcompat.widget.w */
/* JADX INFO: loaded from: classes.dex */
public class C0645w extends C0635r {

    /* JADX INFO: renamed from: d */
    public final SeekBar f2752d;

    /* JADX INFO: renamed from: e */
    public Drawable f2753e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f2754f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f2755g;

    /* JADX INFO: renamed from: h */
    public boolean f2756h;

    /* JADX INFO: renamed from: i */
    public boolean f2757i;

    public C0645w(SeekBar seekBar) {
        super(seekBar);
        this.f2754f = null;
        this.f2755g = null;
        this.f2756h = false;
        this.f2757i = false;
        this.f2752d = seekBar;
    }

    @Override // androidx.appcompat.widget.C0635r
    /* JADX INFO: renamed from: c */
    public void mo2750c(AttributeSet attributeSet, int i10) {
        super.mo2750c(attributeSet, i10);
        C0646w0 c0646w0M2775v = C0646w0.m2775v(this.f2752d.getContext(), attributeSet, R$styleable.AppCompatSeekBar, i10, 0);
        SeekBar seekBar = this.f2752d;
        C0762c1.m4015m0(seekBar, seekBar.getContext(), R$styleable.AppCompatSeekBar, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        Drawable drawableM2783h = c0646w0M2775v.m2783h(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableM2783h != null) {
            this.f2752d.setThumb(drawableM2783h);
        }
        m2772j(c0646w0M2775v.m2782g(R$styleable.AppCompatSeekBar_tickMark));
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f2755g = C0612f0.m2540d(c0646w0M2775v.m2786k(R$styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f2755g);
            this.f2757i = true;
        }
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f2754f = c0646w0M2775v.m2778c(R$styleable.AppCompatSeekBar_tickMarkTint);
            this.f2756h = true;
        }
        c0646w0M2775v.m2796x();
        m2768f();
    }

    /* JADX INFO: renamed from: f */
    public final void m2768f() {
        Drawable drawable = this.f2753e;
        if (drawable != null) {
            if (this.f2756h || this.f2757i) {
                Drawable drawableM81062r = C15846a.m81062r(drawable.mutate());
                this.f2753e = drawableM81062r;
                if (this.f2756h) {
                    C15846a.m81059o(drawableM81062r, this.f2754f);
                }
                if (this.f2757i) {
                    C15846a.m81060p(this.f2753e, this.f2755g);
                }
                if (this.f2753e.isStateful()) {
                    this.f2753e.setState(this.f2752d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m2769g(Canvas canvas) {
        if (this.f2753e != null) {
            int max = this.f2752d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2753e.getIntrinsicWidth();
                int intrinsicHeight = this.f2753e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2753e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f2752d.getWidth() - this.f2752d.getPaddingLeft()) - this.f2752d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f2752d.getPaddingLeft(), this.f2752d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f2753e.draw(canvas);
                    canvas.translate(width, LlmConfig.TEMPERATURE_MIN);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m2770h() {
        Drawable drawable = this.f2753e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f2752d.getDrawableState())) {
            this.f2752d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m2771i() {
        Drawable drawable = this.f2753e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m2772j(Drawable drawable) {
        Drawable drawable2 = this.f2753e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2753e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f2752d);
            C15846a.m81057m(drawable, this.f2752d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f2752d.getDrawableState());
            }
            m2768f();
        }
        this.f2752d.invalidate();
    }
}
