package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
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
import com.baidu.p055ar.C3091e0;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10408s;
import com.google.android.material.internal.C10412w;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p355h.C14083a;
import p470m1.C15846a;
import p490n6.C16412h0;
import p646u1.C18922c;
import p731xf.C20156c;

/* JADX INFO: renamed from: com.google.android.material.textfield.s */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class C10514s extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f63768a;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f63769b;

    /* JADX INFO: renamed from: c */
    public final CheckableImageButton f63770c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f63771d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f63772e;

    /* JADX INFO: renamed from: f */
    public View.OnLongClickListener f63773f;

    /* JADX INFO: renamed from: g */
    public final CheckableImageButton f63774g;

    /* JADX INFO: renamed from: h */
    public final d f63775h;

    /* JADX INFO: renamed from: i */
    public int f63776i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet<TextInputLayout.InterfaceC10491g> f63777j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f63778k;

    /* JADX INFO: renamed from: l */
    public PorterDuff.Mode f63779l;

    /* JADX INFO: renamed from: m */
    public int f63780m;

    /* JADX INFO: renamed from: n */
    public ImageView.ScaleType f63781n;

    /* JADX INFO: renamed from: o */
    public View.OnLongClickListener f63782o;

    /* JADX INFO: renamed from: p */
    public CharSequence f63783p;

    /* JADX INFO: renamed from: q */
    public final TextView f63784q;

    /* JADX INFO: renamed from: r */
    public boolean f63785r;

    /* JADX INFO: renamed from: s */
    public EditText f63786s;

    /* JADX INFO: renamed from: t */
    public final AccessibilityManager f63787t;

    /* JADX INFO: renamed from: u */
    public C18922c.a f63788u;

    /* JADX INFO: renamed from: v */
    public final TextWatcher f63789v;

    /* JADX INFO: renamed from: w */
    public final TextInputLayout.InterfaceC10490f f63790w;

    /* JADX INFO: renamed from: com.google.android.material.textfield.s$a */
    public class a extends C10408s {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C10514s.this.m61394m().mo61299a(editable);
        }

        @Override // com.google.android.material.internal.C10408s, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            C10514s.this.m61394m().mo61424b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.s$b */
    public class b implements TextInputLayout.InterfaceC10490f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC10490f
        /* JADX INFO: renamed from: a */
        public void mo61257a(TextInputLayout textInputLayout) {
            if (C10514s.this.f63786s == textInputLayout.getEditText()) {
                return;
            }
            if (C10514s.this.f63786s != null) {
                C10514s.this.f63786s.removeTextChangedListener(C10514s.this.f63789v);
                if (C10514s.this.f63786s.getOnFocusChangeListener() == C10514s.this.m61394m().mo61302e()) {
                    C10514s.this.f63786s.setOnFocusChangeListener(null);
                }
            }
            C10514s.this.f63786s = textInputLayout.getEditText();
            if (C10514s.this.f63786s != null) {
                C10514s.this.f63786s.addTextChangedListener(C10514s.this.f63789v);
            }
            C10514s.this.m61394m().mo61305n(C10514s.this.f63786s);
            C10514s c10514s = C10514s.this;
            c10514s.m61385h0(c10514s.m61394m());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.s$c */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C10514s.this.m61382g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C10514s.this.m61362M();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.s$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final SparseArray<AbstractC10515t> f63794a = new SparseArray<>();

        /* JADX INFO: renamed from: b */
        public final C10514s f63795b;

        /* JADX INFO: renamed from: c */
        public final int f63796c;

        /* JADX INFO: renamed from: d */
        public final int f63797d;

        public d(C10514s c10514s, C0646w0 c0646w0) {
            this.f63795b = c10514s;
            this.f63796c = c0646w0.m2789n(R$styleable.TextInputLayout_endIconDrawable, 0);
            this.f63797d = c0646w0.m2789n(R$styleable.TextInputLayout_passwordToggleDrawable, 0);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC10515t m61422b(int i10) {
            if (i10 == -1) {
                return new C10502g(this.f63795b);
            }
            if (i10 == 0) {
                return new C10519x(this.f63795b);
            }
            if (i10 == 1) {
                return new C10521z(this.f63795b, this.f63797d);
            }
            if (i10 == 2) {
                return new C10501f(this.f63795b);
            }
            if (i10 == 3) {
                return new C10511p(this.f63795b);
            }
            C3091e0.m13616a("Invalid end icon mode: ", i10);
            return null;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC10515t m61423c(int i10) {
            AbstractC10515t abstractC10515t = this.f63794a.get(i10);
            if (abstractC10515t != null) {
                return abstractC10515t;
            }
            AbstractC10515t abstractC10515tM61422b = m61422b(i10);
            this.f63794a.append(i10, abstractC10515tM61422b);
            return abstractC10515tM61422b;
        }
    }

    public C10514s(TextInputLayout textInputLayout, C0646w0 c0646w0) {
        super(textInputLayout.getContext());
        this.f63776i = 0;
        this.f63777j = new LinkedHashSet<>();
        this.f63789v = new a();
        b bVar = new b();
        this.f63790w = bVar;
        this.f63787t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f63768a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f63769b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM61386i = m61386i(this, layoutInflaterFrom, R$id.text_input_error_icon);
        this.f63770c = checkableImageButtonM61386i;
        CheckableImageButton checkableImageButtonM61386i2 = m61386i(frameLayout, layoutInflaterFrom, R$id.text_input_end_icon);
        this.f63774g = checkableImageButtonM61386i2;
        this.f63775h = new d(this, c0646w0);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f63784q = appCompatTextView;
        m61352C(c0646w0);
        m61351B(c0646w0);
        m61353D(c0646w0);
        frameLayout.addView(checkableImageButtonM61386i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM61386i);
        textInputLayout.m61219i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* JADX INFO: renamed from: A */
    public boolean m61350A() {
        return this.f63776i != 0;
    }

    /* JADX INFO: renamed from: B */
    public final void m61351B(C0646w0 c0646w0) {
        if (!c0646w0.m2794s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (c0646w0.m2794s(R$styleable.TextInputLayout_endIconTint)) {
                this.f63778k = C20156c.m95362b(getContext(), c0646w0, R$styleable.TextInputLayout_endIconTint);
            }
            if (c0646w0.m2794s(R$styleable.TextInputLayout_endIconTintMode)) {
                this.f63779l = C10412w.m60790i(c0646w0.m2786k(R$styleable.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (c0646w0.m2794s(R$styleable.TextInputLayout_endIconMode)) {
            m61370U(c0646w0.m2786k(R$styleable.TextInputLayout_endIconMode, 0));
            if (c0646w0.m2794s(R$styleable.TextInputLayout_endIconContentDescription)) {
                m61366Q(c0646w0.m2791p(R$styleable.TextInputLayout_endIconContentDescription));
            }
            m61364O(c0646w0.m2776a(R$styleable.TextInputLayout_endIconCheckable, true));
        } else if (c0646w0.m2794s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (c0646w0.m2794s(R$styleable.TextInputLayout_passwordToggleTint)) {
                this.f63778k = C20156c.m95362b(getContext(), c0646w0, R$styleable.TextInputLayout_passwordToggleTint);
            }
            if (c0646w0.m2794s(R$styleable.TextInputLayout_passwordToggleTintMode)) {
                this.f63779l = C10412w.m60790i(c0646w0.m2786k(R$styleable.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            m61370U(c0646w0.m2776a(R$styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            m61366Q(c0646w0.m2791p(R$styleable.TextInputLayout_passwordToggleContentDescription));
        }
        m61369T(c0646w0.m2781f(R$styleable.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size)));
        if (c0646w0.m2794s(R$styleable.TextInputLayout_endIconScaleType)) {
            m61373X(C10516u.m61427b(c0646w0.m2786k(R$styleable.TextInputLayout_endIconScaleType, -1)));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m61352C(C0646w0 c0646w0) {
        if (c0646w0.m2794s(R$styleable.TextInputLayout_errorIconTint)) {
            this.f63771d = C20156c.m95362b(getContext(), c0646w0, R$styleable.TextInputLayout_errorIconTint);
        }
        if (c0646w0.m2794s(R$styleable.TextInputLayout_errorIconTintMode)) {
            this.f63772e = C10412w.m60790i(c0646w0.m2786k(R$styleable.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (c0646w0.m2794s(R$styleable.TextInputLayout_errorIconDrawable)) {
            m61378c0(c0646w0.m2782g(R$styleable.TextInputLayout_errorIconDrawable));
        }
        this.f63770c.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        C0762c1.m4037x0(this.f63770c, 2);
        this.f63770c.setClickable(false);
        this.f63770c.setPressable(false);
        this.f63770c.setFocusable(false);
    }

    /* JADX INFO: renamed from: D */
    public final void m61353D(C0646w0 c0646w0) {
        this.f63784q.setVisibility(8);
        this.f63784q.setId(R$id.textinput_suffix_text);
        this.f63784q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        C0762c1.m4023q0(this.f63784q, 1);
        m61403q0(c0646w0.m2789n(R$styleable.TextInputLayout_suffixTextAppearance, 0));
        if (c0646w0.m2794s(R$styleable.TextInputLayout_suffixTextColor)) {
            m61405r0(c0646w0.m2778c(R$styleable.TextInputLayout_suffixTextColor));
        }
        m61401p0(c0646w0.m2791p(R$styleable.TextInputLayout_suffixText));
    }

    /* JADX INFO: renamed from: E */
    public boolean m61354E() {
        return m61350A() && this.f63774g.isChecked();
    }

    /* JADX INFO: renamed from: F */
    public boolean m61355F() {
        return this.f63769b.getVisibility() == 0 && this.f63774g.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: G */
    public boolean m61356G() {
        return this.f63770c.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: H */
    public void m61357H(boolean z10) {
        this.f63785r = z10;
        m61419y0();
    }

    /* JADX INFO: renamed from: I */
    public void m61358I() {
        m61415w0();
        m61360K();
        m61359J();
        if (m61394m().mo61341t()) {
            m61411u0(this.f63768a.m61212b0());
        }
    }

    /* JADX INFO: renamed from: J */
    public void m61359J() {
        C10516u.m61429d(this.f63768a, this.f63774g, this.f63778k);
    }

    /* JADX INFO: renamed from: K */
    public void m61360K() {
        C10516u.m61429d(this.f63768a, this.f63770c, this.f63771d);
    }

    /* JADX INFO: renamed from: L */
    public void m61361L(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC10515t abstractC10515tM61394m = m61394m();
        boolean z12 = true;
        if (!abstractC10515tM61394m.mo61337l() || (zIsChecked = this.f63774g.isChecked()) == abstractC10515tM61394m.mo61338m()) {
            z11 = false;
        } else {
            this.f63774g.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!abstractC10515tM61394m.mo61335j() || (zIsActivated = this.f63774g.isActivated()) == abstractC10515tM61394m.mo61336k()) {
            z12 = z11;
        } else {
            m61363N(!zIsActivated);
        }
        if (z10 || z12) {
            m61359J();
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m61362M() {
        AccessibilityManager accessibilityManager;
        C18922c.a aVar = this.f63788u;
        if (aVar == null || (accessibilityManager = this.f63787t) == null) {
            return;
        }
        C18922c.m91918b(accessibilityManager, aVar);
    }

    /* JADX INFO: renamed from: N */
    public void m61363N(boolean z10) {
        this.f63774g.setActivated(z10);
    }

    /* JADX INFO: renamed from: O */
    public void m61364O(boolean z10) {
        this.f63774g.setCheckable(z10);
    }

    /* JADX INFO: renamed from: P */
    public void m61365P(int i10) {
        m61366Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: Q */
    public void m61366Q(CharSequence charSequence) {
        if (m61392l() != charSequence) {
            this.f63774g.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m61367R(int i10) {
        m61368S(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    /* JADX INFO: renamed from: S */
    public void m61368S(Drawable drawable) {
        this.f63774g.setImageDrawable(drawable);
        if (drawable != null) {
            C10516u.m61426a(this.f63768a, this.f63774g, this.f63778k, this.f63779l);
            m61359J();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m61369T(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("endIconSize cannot be less than 0");
        } else if (i10 != this.f63780m) {
            this.f63780m = i10;
            C10516u.m61432g(this.f63774g, i10);
            C10516u.m61432g(this.f63770c, i10);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m61370U(int i10) {
        if (this.f63776i == i10) {
            return;
        }
        m61409t0(m61394m());
        int i11 = this.f63776i;
        this.f63776i = i10;
        m61388j(i11);
        m61376a0(i10 != 0);
        AbstractC10515t abstractC10515tM61394m = m61394m();
        m61367R(m61408t(abstractC10515tM61394m));
        m61365P(abstractC10515tM61394m.mo61300c());
        m61364O(abstractC10515tM61394m.mo61337l());
        if (!abstractC10515tM61394m.mo61334i(this.f63768a.getBoxBackgroundMode())) {
            C10513r.m61343a("The current box background mode ", this.f63768a.getBoxBackgroundMode(), " is not supported by the end icon mode ", i10);
            return;
        }
        m61407s0(abstractC10515tM61394m);
        m61371V(abstractC10515tM61394m.mo61303f());
        EditText editText = this.f63786s;
        if (editText != null) {
            abstractC10515tM61394m.mo61305n(editText);
            m61385h0(abstractC10515tM61394m);
        }
        C10516u.m61426a(this.f63768a, this.f63774g, this.f63778k, this.f63779l);
        m61361L(true);
    }

    /* JADX INFO: renamed from: V */
    public void m61371V(View.OnClickListener onClickListener) {
        C10516u.m61433h(this.f63774g, onClickListener, this.f63782o);
    }

    /* JADX INFO: renamed from: W */
    public void m61372W(View.OnLongClickListener onLongClickListener) {
        this.f63782o = onLongClickListener;
        C10516u.m61434i(this.f63774g, onLongClickListener);
    }

    /* JADX INFO: renamed from: X */
    public void m61373X(ImageView.ScaleType scaleType) {
        this.f63781n = scaleType;
        C10516u.m61435j(this.f63774g, scaleType);
        C10516u.m61435j(this.f63770c, scaleType);
    }

    /* JADX INFO: renamed from: Y */
    public void m61374Y(ColorStateList colorStateList) {
        if (this.f63778k != colorStateList) {
            this.f63778k = colorStateList;
            C10516u.m61426a(this.f63768a, this.f63774g, colorStateList, this.f63779l);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m61375Z(PorterDuff.Mode mode) {
        if (this.f63779l != mode) {
            this.f63779l = mode;
            C10516u.m61426a(this.f63768a, this.f63774g, this.f63778k, mode);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m61376a0(boolean z10) {
        if (m61355F() != z10) {
            this.f63774g.setVisibility(z10 ? 0 : 8);
            m61413v0();
            m61417x0();
            this.f63768a.m61227m0();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m61377b0(int i10) {
        m61378c0(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
        m61360K();
    }

    /* JADX INFO: renamed from: c0 */
    public void m61378c0(Drawable drawable) {
        this.f63770c.setImageDrawable(drawable);
        m61415w0();
        C10516u.m61426a(this.f63768a, this.f63770c, this.f63771d, this.f63772e);
    }

    /* JADX INFO: renamed from: d0 */
    public void m61379d0(View.OnClickListener onClickListener) {
        C10516u.m61433h(this.f63770c, onClickListener, this.f63773f);
    }

    /* JADX INFO: renamed from: e0 */
    public void m61380e0(View.OnLongClickListener onLongClickListener) {
        this.f63773f = onLongClickListener;
        C10516u.m61434i(this.f63770c, onLongClickListener);
    }

    /* JADX INFO: renamed from: f0 */
    public void m61381f0(ColorStateList colorStateList) {
        if (this.f63771d != colorStateList) {
            this.f63771d = colorStateList;
            C10516u.m61426a(this.f63768a, this.f63770c, colorStateList, this.f63772e);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m61382g() {
        if (this.f63788u == null || this.f63787t == null || !C0762c1.m3982S(this)) {
            return;
        }
        C18922c.m91917a(this.f63787t, this.f63788u);
    }

    /* JADX INFO: renamed from: g0 */
    public void m61383g0(PorterDuff.Mode mode) {
        if (this.f63772e != mode) {
            this.f63772e = mode;
            C10516u.m61426a(this.f63768a, this.f63770c, this.f63771d, mode);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m61384h() {
        this.f63774g.performClick();
        this.f63774g.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m61385h0(AbstractC10515t abstractC10515t) {
        if (this.f63786s == null) {
            return;
        }
        if (abstractC10515t.mo61302e() != null) {
            this.f63786s.setOnFocusChangeListener(abstractC10515t.mo61302e());
        }
        if (abstractC10515t.mo61304g() != null) {
            this.f63774g.setOnFocusChangeListener(abstractC10515t.mo61304g());
        }
    }

    /* JADX INFO: renamed from: i */
    public final CheckableImageButton m61386i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R$layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        C10516u.m61430e(checkableImageButton);
        if (C20156c.m95370j(getContext())) {
            C0842w.m4320d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: i0 */
    public void m61387i0(int i10) {
        m61389j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: j */
    public final void m61388j(int i10) {
        Iterator<TextInputLayout.InterfaceC10491g> it = this.f63777j.iterator();
        while (it.hasNext()) {
            it.next().m61258a(this.f63768a, i10);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m61389j0(CharSequence charSequence) {
        this.f63774g.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: k */
    public CheckableImageButton m61390k() {
        if (m61356G()) {
            return this.f63770c;
        }
        if (m61350A() && m61355F()) {
            return this.f63774g;
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public void m61391k0(int i10) {
        m61393l0(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    /* JADX INFO: renamed from: l */
    public CharSequence m61392l() {
        return this.f63774g.getContentDescription();
    }

    /* JADX INFO: renamed from: l0 */
    public void m61393l0(Drawable drawable) {
        this.f63774g.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: m */
    public AbstractC10515t m61394m() {
        return this.f63775h.m61423c(this.f63776i);
    }

    /* JADX INFO: renamed from: m0 */
    public void m61395m0(boolean z10) {
        if (z10 && this.f63776i != 1) {
            m61370U(1);
        } else {
            if (z10) {
                return;
            }
            m61370U(0);
        }
    }

    /* JADX INFO: renamed from: n */
    public Drawable m61396n() {
        return this.f63774g.getDrawable();
    }

    /* JADX INFO: renamed from: n0 */
    public void m61397n0(ColorStateList colorStateList) {
        this.f63778k = colorStateList;
        C10516u.m61426a(this.f63768a, this.f63774g, colorStateList, this.f63779l);
    }

    /* JADX INFO: renamed from: o */
    public int m61398o() {
        return this.f63780m;
    }

    /* JADX INFO: renamed from: o0 */
    public void m61399o0(PorterDuff.Mode mode) {
        this.f63779l = mode;
        C10516u.m61426a(this.f63768a, this.f63774g, this.f63778k, mode);
    }

    /* JADX INFO: renamed from: p */
    public int m61400p() {
        return this.f63776i;
    }

    /* JADX INFO: renamed from: p0 */
    public void m61401p0(CharSequence charSequence) {
        this.f63783p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f63784q.setText(charSequence);
        m61419y0();
    }

    /* JADX INFO: renamed from: q */
    public ImageView.ScaleType m61402q() {
        return this.f63781n;
    }

    /* JADX INFO: renamed from: q0 */
    public void m61403q0(int i10) {
        C0872i.m4435p(this.f63784q, i10);
    }

    /* JADX INFO: renamed from: r */
    public CheckableImageButton m61404r() {
        return this.f63774g;
    }

    /* JADX INFO: renamed from: r0 */
    public void m61405r0(ColorStateList colorStateList) {
        this.f63784q.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: s */
    public Drawable m61406s() {
        return this.f63770c.getDrawable();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m61407s0(AbstractC10515t abstractC10515t) {
        abstractC10515t.mo61307s();
        this.f63788u = abstractC10515t.mo61333h();
        m61382g();
    }

    /* JADX INFO: renamed from: t */
    public final int m61408t(AbstractC10515t abstractC10515t) {
        int i10 = this.f63775h.f63796c;
        return i10 == 0 ? abstractC10515t.mo61301d() : i10;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m61409t0(AbstractC10515t abstractC10515t) {
        m61362M();
        this.f63788u = null;
        abstractC10515t.mo61308u();
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m61410u() {
        return this.f63774g.getContentDescription();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m61411u0(boolean z10) {
        if (!z10 || m61396n() == null) {
            C10516u.m61426a(this.f63768a, this.f63774g, this.f63778k, this.f63779l);
            return;
        }
        Drawable drawableMutate = C15846a.m81062r(m61396n()).mutate();
        C15846a.m81058n(drawableMutate, this.f63768a.getErrorCurrentTextColors());
        this.f63774g.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: v */
    public Drawable m61412v() {
        return this.f63774g.getDrawable();
    }

    /* JADX INFO: renamed from: v0 */
    public final void m61413v0() {
        this.f63769b.setVisibility((this.f63774g.getVisibility() != 0 || m61356G()) ? 8 : 0);
        setVisibility((m61355F() || m61356G() || ((this.f63783p == null || this.f63785r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: w */
    public CharSequence m61414w() {
        return this.f63783p;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m61415w0() {
        this.f63770c.setVisibility(m61406s() != null && this.f63768a.m61199N() && this.f63768a.m61212b0() ? 0 : 8);
        m61413v0();
        m61417x0();
        if (m61350A()) {
            return;
        }
        this.f63768a.m61227m0();
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m61416x() {
        return this.f63784q.getTextColors();
    }

    /* JADX INFO: renamed from: x0 */
    public void m61417x0() {
        if (this.f63768a.f63662d == null) {
            return;
        }
        C0762c1.m3957C0(this.f63784q, getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.f63768a.f63662d.getPaddingTop(), (m61355F() || m61356G()) ? 0 : C0762c1.m3960E(this.f63768a.f63662d), this.f63768a.f63662d.getPaddingBottom());
    }

    /* JADX INFO: renamed from: y */
    public int m61418y() {
        return C0762c1.m3960E(this) + C0762c1.m3960E(this.f63784q) + ((m61355F() || m61356G()) ? this.f63774g.getMeasuredWidth() + C0842w.m4318b((ViewGroup.MarginLayoutParams) this.f63774g.getLayoutParams()) : 0);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m61419y0() {
        int visibility = this.f63784q.getVisibility();
        int i10 = (this.f63783p == null || this.f63785r) ? 8 : 0;
        if (visibility != i10) {
            m61394m().mo61306q(i10 == 0);
        }
        m61413v0();
        this.f63784q.setVisibility(i10);
        this.f63768a.m61227m0();
    }

    /* JADX INFO: renamed from: z */
    public TextView m61420z() {
        return this.f63784q;
    }
}
