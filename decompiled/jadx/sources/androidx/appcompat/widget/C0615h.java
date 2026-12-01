package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0866c;
import p355h.C14083a;
import p470m1.C15846a;

/* JADX INFO: renamed from: androidx.appcompat.widget.h */
/* JADX INFO: loaded from: classes.dex */
public class C0615h {

    /* JADX INFO: renamed from: a */
    public final CompoundButton f2568a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f2569b = null;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f2570c = null;

    /* JADX INFO: renamed from: d */
    public boolean f2571d = false;

    /* JADX INFO: renamed from: e */
    public boolean f2572e = false;

    /* JADX INFO: renamed from: f */
    public boolean f2573f;

    public C0615h(CompoundButton compoundButton) {
        this.f2568a = compoundButton;
    }

    /* JADX INFO: renamed from: a */
    public void m2570a() {
        Drawable drawableM4381a = C0866c.m4381a(this.f2568a);
        if (drawableM4381a != null) {
            if (this.f2571d || this.f2572e) {
                Drawable drawableMutate = C15846a.m81062r(drawableM4381a).mutate();
                if (this.f2571d) {
                    C15846a.m81059o(drawableMutate, this.f2569b);
                }
                if (this.f2572e) {
                    C15846a.m81060p(drawableMutate, this.f2570c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2568a.getDrawableState());
                }
                this.f2568a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m2571b() {
        return this.f2569b;
    }

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode m2572c() {
        return this.f2570c;
    }

    /* JADX INFO: renamed from: d */
    public void m2573d(AttributeSet attributeSet, int i10) {
        int iM2789n;
        int iM2789n2;
        C0646w0 c0646w0M2775v = C0646w0.m2775v(this.f2568a.getContext(), attributeSet, R$styleable.CompoundButton, i10, 0);
        CompoundButton compoundButton = this.f2568a;
        C0762c1.m4015m0(compoundButton, compoundButton.getContext(), R$styleable.CompoundButton, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        try {
            if (c0646w0M2775v.m2794s(R$styleable.CompoundButton_buttonCompat) && (iM2789n2 = c0646w0M2775v.m2789n(R$styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f2568a;
                    compoundButton2.setButtonDrawable(C14083a.m74069b(compoundButton2.getContext(), iM2789n2));
                } catch (Resources.NotFoundException unused) {
                    if (c0646w0M2775v.m2794s(R$styleable.CompoundButton_android_button)) {
                        CompoundButton compoundButton3 = this.f2568a;
                        compoundButton3.setButtonDrawable(C14083a.m74069b(compoundButton3.getContext(), iM2789n));
                    }
                }
            } else if (c0646w0M2775v.m2794s(R$styleable.CompoundButton_android_button) && (iM2789n = c0646w0M2775v.m2789n(R$styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton4 = this.f2568a;
                compoundButton4.setButtonDrawable(C14083a.m74069b(compoundButton4.getContext(), iM2789n));
            }
            if (c0646w0M2775v.m2794s(R$styleable.CompoundButton_buttonTint)) {
                C0866c.m4384d(this.f2568a, c0646w0M2775v.m2778c(R$styleable.CompoundButton_buttonTint));
            }
            if (c0646w0M2775v.m2794s(R$styleable.CompoundButton_buttonTintMode)) {
                C0866c.m4385e(this.f2568a, C0612f0.m2540d(c0646w0M2775v.m2786k(R$styleable.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            c0646w0M2775v.m2796x();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m2574e() {
        if (this.f2573f) {
            this.f2573f = false;
        } else {
            this.f2573f = true;
            m2570a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2575f(ColorStateList colorStateList) {
        this.f2569b = colorStateList;
        this.f2571d = true;
        m2570a();
    }

    /* JADX INFO: renamed from: g */
    public void m2576g(PorterDuff.Mode mode) {
        this.f2570c = mode;
        this.f2572e = true;
        m2570a();
    }
}
