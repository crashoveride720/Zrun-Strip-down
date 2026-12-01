package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0865b;
import p355h.C14083a;
import p470m1.C15846a;

/* JADX INFO: renamed from: androidx.appcompat.widget.g */
/* JADX INFO: loaded from: classes.dex */
public class C0613g {

    /* JADX INFO: renamed from: a */
    public final CheckedTextView f2542a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f2543b = null;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f2544c = null;

    /* JADX INFO: renamed from: d */
    public boolean f2545d = false;

    /* JADX INFO: renamed from: e */
    public boolean f2546e = false;

    /* JADX INFO: renamed from: f */
    public boolean f2547f;

    public C0613g(CheckedTextView checkedTextView) {
        this.f2542a = checkedTextView;
    }

    /* JADX INFO: renamed from: a */
    public void m2541a() {
        Drawable drawableM4376a = C0865b.m4376a(this.f2542a);
        if (drawableM4376a != null) {
            if (this.f2545d || this.f2546e) {
                Drawable drawableMutate = C15846a.m81062r(drawableM4376a).mutate();
                if (this.f2545d) {
                    C15846a.m81059o(drawableMutate, this.f2543b);
                }
                if (this.f2546e) {
                    C15846a.m81060p(drawableMutate, this.f2544c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2542a.getDrawableState());
                }
                this.f2542a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m2542b() {
        return this.f2543b;
    }

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode m2543c() {
        return this.f2544c;
    }

    /* JADX INFO: renamed from: d */
    public void m2544d(AttributeSet attributeSet, int i10) {
        int iM2789n;
        int iM2789n2;
        C0646w0 c0646w0M2775v = C0646w0.m2775v(this.f2542a.getContext(), attributeSet, R$styleable.CheckedTextView, i10, 0);
        CheckedTextView checkedTextView = this.f2542a;
        C0762c1.m4015m0(checkedTextView, checkedTextView.getContext(), R$styleable.CheckedTextView, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        try {
            if (c0646w0M2775v.m2794s(R$styleable.CheckedTextView_checkMarkCompat) && (iM2789n2 = c0646w0M2775v.m2789n(R$styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f2542a;
                    checkedTextView2.setCheckMarkDrawable(C14083a.m74069b(checkedTextView2.getContext(), iM2789n2));
                } catch (Resources.NotFoundException unused) {
                    if (c0646w0M2775v.m2794s(R$styleable.CheckedTextView_android_checkMark)) {
                        CheckedTextView checkedTextView3 = this.f2542a;
                        checkedTextView3.setCheckMarkDrawable(C14083a.m74069b(checkedTextView3.getContext(), iM2789n));
                    }
                }
            } else if (c0646w0M2775v.m2794s(R$styleable.CheckedTextView_android_checkMark) && (iM2789n = c0646w0M2775v.m2789n(R$styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f2542a;
                checkedTextView4.setCheckMarkDrawable(C14083a.m74069b(checkedTextView4.getContext(), iM2789n));
            }
            if (c0646w0M2775v.m2794s(R$styleable.CheckedTextView_checkMarkTint)) {
                C0865b.m4377b(this.f2542a, c0646w0M2775v.m2778c(R$styleable.CheckedTextView_checkMarkTint));
            }
            if (c0646w0M2775v.m2794s(R$styleable.CheckedTextView_checkMarkTintMode)) {
                C0865b.m4378c(this.f2542a, C0612f0.m2540d(c0646w0M2775v.m2786k(R$styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
        } finally {
            c0646w0M2775v.m2796x();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m2545e() {
        if (this.f2547f) {
            this.f2547f = false;
        } else {
            this.f2547f = true;
            m2541a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2546f(ColorStateList colorStateList) {
        this.f2543b = colorStateList;
        this.f2545d = true;
        m2541a();
    }

    /* JADX INFO: renamed from: g */
    public void m2547g(PorterDuff.Mode mode) {
        this.f2544c = mode;
        this.f2546e = true;
        m2541a();
    }
}
