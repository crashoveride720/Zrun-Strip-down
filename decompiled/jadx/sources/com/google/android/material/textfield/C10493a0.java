package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0646w0;
import androidx.core.view.C0762c1;
import androidx.core.view.C0842w;
import androidx.core.widget.C0872i;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10412w;
import com.google.android.material.internal.CheckableImageButton;
import p490n6.C16412h0;
import p646u1.C18939t;
import p731xf.C20156c;

/* JADX INFO: renamed from: com.google.android.material.textfield.a0 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class C10493a0 extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f63717a;

    /* JADX INFO: renamed from: b */
    public final TextView f63718b;

    /* JADX INFO: renamed from: c */
    public CharSequence f63719c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f63720d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f63721e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f63722f;

    /* JADX INFO: renamed from: g */
    public int f63723g;

    /* JADX INFO: renamed from: h */
    public ImageView.ScaleType f63724h;

    /* JADX INFO: renamed from: i */
    public View.OnLongClickListener f63725i;

    /* JADX INFO: renamed from: j */
    public boolean f63726j;

    public C10493a0(TextInputLayout textInputLayout, C0646w0 c0646w0) {
        super(textInputLayout.getContext());
        this.f63717a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f63720d = checkableImageButton;
        C10516u.m61430e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f63718b = appCompatTextView;
        m61271j(c0646w0);
        m61270i(c0646w0);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* JADX INFO: renamed from: A */
    public void m61259A(C18939t c18939t) {
        if (this.f63718b.getVisibility() != 0) {
            c18939t.m91954G0(this.f63720d);
        } else {
            c18939t.m92006r0(this.f63718b);
            c18939t.m91954G0(this.f63718b);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m61260B() {
        EditText editText = this.f63717a.f63662d;
        if (editText == null) {
            return;
        }
        C0762c1.m3957C0(this.f63718b, m61272k() ? 0 : C0762c1.m3962F(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: C */
    public final void m61261C() {
        int i10 = (this.f63719c == null || this.f63726j) ? 8 : 0;
        setVisibility((this.f63720d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f63718b.setVisibility(i10);
        this.f63717a.m61227m0();
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m61262a() {
        return this.f63719c;
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m61263b() {
        return this.f63718b.getTextColors();
    }

    /* JADX INFO: renamed from: c */
    public int m61264c() {
        return C0762c1.m3962F(this) + C0762c1.m3962F(this.f63718b) + (m61272k() ? this.f63720d.getMeasuredWidth() + C0842w.m4317a((ViewGroup.MarginLayoutParams) this.f63720d.getLayoutParams()) : 0);
    }

    /* JADX INFO: renamed from: d */
    public TextView m61265d() {
        return this.f63718b;
    }

    /* JADX INFO: renamed from: e */
    public CharSequence m61266e() {
        return this.f63720d.getContentDescription();
    }

    /* JADX INFO: renamed from: f */
    public Drawable m61267f() {
        return this.f63720d.getDrawable();
    }

    /* JADX INFO: renamed from: g */
    public int m61268g() {
        return this.f63723g;
    }

    /* JADX INFO: renamed from: h */
    public ImageView.ScaleType m61269h() {
        return this.f63724h;
    }

    /* JADX INFO: renamed from: i */
    public final void m61270i(C0646w0 c0646w0) {
        this.f63718b.setVisibility(8);
        this.f63718b.setId(R$id.textinput_prefix_text);
        this.f63718b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C0762c1.m4023q0(this.f63718b, 1);
        m61276o(c0646w0.m2789n(R$styleable.TextInputLayout_prefixTextAppearance, 0));
        if (c0646w0.m2794s(R$styleable.TextInputLayout_prefixTextColor)) {
            m61277p(c0646w0.m2778c(R$styleable.TextInputLayout_prefixTextColor));
        }
        m61275n(c0646w0.m2791p(R$styleable.TextInputLayout_prefixText));
    }

    /* JADX INFO: renamed from: j */
    public final void m61271j(C0646w0 c0646w0) {
        if (C20156c.m95370j(getContext())) {
            C0842w.m4319c((ViewGroup.MarginLayoutParams) this.f63720d.getLayoutParams(), 0);
        }
        m61282u(null);
        m61283v(null);
        if (c0646w0.m2794s(R$styleable.TextInputLayout_startIconTint)) {
            this.f63721e = C20156c.m95362b(getContext(), c0646w0, R$styleable.TextInputLayout_startIconTint);
        }
        if (c0646w0.m2794s(R$styleable.TextInputLayout_startIconTintMode)) {
            this.f63722f = C10412w.m60790i(c0646w0.m2786k(R$styleable.TextInputLayout_startIconTintMode, -1), null);
        }
        if (c0646w0.m2794s(R$styleable.TextInputLayout_startIconDrawable)) {
            m61280s(c0646w0.m2782g(R$styleable.TextInputLayout_startIconDrawable));
            if (c0646w0.m2794s(R$styleable.TextInputLayout_startIconContentDescription)) {
                m61279r(c0646w0.m2791p(R$styleable.TextInputLayout_startIconContentDescription));
            }
            m61278q(c0646w0.m2776a(R$styleable.TextInputLayout_startIconCheckable, true));
        }
        m61281t(c0646w0.m2781f(R$styleable.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size)));
        if (c0646w0.m2794s(R$styleable.TextInputLayout_startIconScaleType)) {
            m61284w(C10516u.m61427b(c0646w0.m2786k(R$styleable.TextInputLayout_startIconScaleType, -1)));
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m61272k() {
        return this.f63720d.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: l */
    public void m61273l(boolean z10) {
        this.f63726j = z10;
        m61261C();
    }

    /* JADX INFO: renamed from: m */
    public void m61274m() {
        C10516u.m61429d(this.f63717a, this.f63720d, this.f63721e);
    }

    /* JADX INFO: renamed from: n */
    public void m61275n(CharSequence charSequence) {
        this.f63719c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f63718b.setText(charSequence);
        m61261C();
    }

    /* JADX INFO: renamed from: o */
    public void m61276o(int i10) {
        C0872i.m4435p(this.f63718b, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m61260B();
    }

    /* JADX INFO: renamed from: p */
    public void m61277p(ColorStateList colorStateList) {
        this.f63718b.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: q */
    public void m61278q(boolean z10) {
        this.f63720d.setCheckable(z10);
    }

    /* JADX INFO: renamed from: r */
    public void m61279r(CharSequence charSequence) {
        if (m61266e() != charSequence) {
            this.f63720d.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m61280s(Drawable drawable) {
        this.f63720d.setImageDrawable(drawable);
        if (drawable != null) {
            C10516u.m61426a(this.f63717a, this.f63720d, this.f63721e, this.f63722f);
            m61287z(true);
            m61274m();
        } else {
            m61287z(false);
            m61282u(null);
            m61283v(null);
            m61279r(null);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m61281t(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("startIconSize cannot be less than 0");
        } else if (i10 != this.f63723g) {
            this.f63723g = i10;
            C10516u.m61432g(this.f63720d, i10);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m61282u(View.OnClickListener onClickListener) {
        C10516u.m61433h(this.f63720d, onClickListener, this.f63725i);
    }

    /* JADX INFO: renamed from: v */
    public void m61283v(View.OnLongClickListener onLongClickListener) {
        this.f63725i = onLongClickListener;
        C10516u.m61434i(this.f63720d, onLongClickListener);
    }

    /* JADX INFO: renamed from: w */
    public void m61284w(ImageView.ScaleType scaleType) {
        this.f63724h = scaleType;
        C10516u.m61435j(this.f63720d, scaleType);
    }

    /* JADX INFO: renamed from: x */
    public void m61285x(ColorStateList colorStateList) {
        if (this.f63721e != colorStateList) {
            this.f63721e = colorStateList;
            C10516u.m61426a(this.f63717a, this.f63720d, colorStateList, this.f63722f);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m61286y(PorterDuff.Mode mode) {
        if (this.f63722f != mode) {
            this.f63722f = mode;
            C10516u.m61426a(this.f63717a, this.f63720d, this.f63721e, mode);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m61287z(boolean z10) {
        if (m61272k() != z10) {
            this.f63720d.setVisibility(z10 ? 0 : 8);
            m61260B();
            m61261C();
        }
    }
}
