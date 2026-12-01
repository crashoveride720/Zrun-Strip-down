package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.C0762c1;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p646u1.C18922c;
import p646u1.C18939t;
import p681vf.C19501i;

/* JADX INFO: renamed from: com.google.android.material.textfield.p */
/* JADX INFO: loaded from: classes4.dex */
public class C10511p extends AbstractC10515t {

    /* JADX INFO: renamed from: s */
    public static final boolean f63752s = true;

    /* JADX INFO: renamed from: e */
    public final int f63753e;

    /* JADX INFO: renamed from: f */
    public final int f63754f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f63755g;

    /* JADX INFO: renamed from: h */
    public AutoCompleteTextView f63756h;

    /* JADX INFO: renamed from: i */
    public final View.OnClickListener f63757i;

    /* JADX INFO: renamed from: j */
    public final View.OnFocusChangeListener f63758j;

    /* JADX INFO: renamed from: k */
    public final C18922c.a f63759k;

    /* JADX INFO: renamed from: l */
    public boolean f63760l;

    /* JADX INFO: renamed from: m */
    public boolean f63761m;

    /* JADX INFO: renamed from: n */
    public boolean f63762n;

    /* JADX INFO: renamed from: o */
    public long f63763o;

    /* JADX INFO: renamed from: p */
    public AccessibilityManager f63764p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f63765q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f63766r;

    /* JADX INFO: renamed from: com.google.android.material.textfield.p$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10511p.this.m61425r();
            C10511p.this.f63766r.start();
        }
    }

    public C10511p(C10514s c10514s) {
        super(c10514s);
        this.f63757i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f63748a.m61331J();
            }
        };
        this.f63758j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C10511p.m61325y(this.f63749a, view, z10);
            }
        };
        this.f63759k = new C18922c.a() { // from class: com.google.android.material.textfield.n
            @Override // p646u1.C18922c.a
            public final void onTouchExplorationStateChanged(boolean z10) {
                C10511p.m61323w(this.f63750a, z10);
            }
        };
        this.f63763o = Long.MAX_VALUE;
        this.f63754f = C19501i.m93683f(c10514s.getContext(), R$attr.motionDurationShort3, 67);
        this.f63753e = C19501i.m93683f(c10514s.getContext(), R$attr.motionDurationShort3, 50);
        this.f63755g = C19501i.m93684g(c10514s.getContext(), R$attr.motionEasingLinearInterpolator, C13670a.f76473a);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m61317A(C10511p c10511p) {
        c10511p.m61332K();
        c10511p.m61329H(false);
    }

    /* JADX INFO: renamed from: D */
    public static AutoCompleteTextView m61320D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        C3552j.m15396a("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        return null;
    }

    /* JADX INFO: renamed from: F */
    private void m61321F() {
        this.f63766r = m61327E(this.f63754f, LlmConfig.TEMPERATURE_MIN, 1.0f);
        ValueAnimator valueAnimatorM61327E = m61327E(this.f63753e, 1.0f, LlmConfig.TEMPERATURE_MIN);
        this.f63765q = valueAnimatorM61327E;
        valueAnimatorM61327E.addListener(new a());
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m61322v(C10511p c10511p) {
        boolean zIsPopupShowing = c10511p.f63756h.isPopupShowing();
        c10511p.m61329H(zIsPopupShowing);
        c10511p.f63761m = zIsPopupShowing;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m61323w(C10511p c10511p, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = c10511p.f63756h;
        if (autoCompleteTextView == null || C10512q.m61342a(autoCompleteTextView)) {
            return;
        }
        C0762c1.m4037x0(c10511p.f63801d, z10 ? 2 : 1);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m61324x(C10511p c10511p, ValueAnimator valueAnimator) {
        c10511p.getClass();
        c10511p.f63801d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m61325y(C10511p c10511p, View view, boolean z10) {
        c10511p.f63760l = z10;
        c10511p.m61425r();
        if (z10) {
            return;
        }
        c10511p.m61329H(false);
        c10511p.f63761m = false;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m61326z(C10511p c10511p, View view, MotionEvent motionEvent) {
        c10511p.getClass();
        if (motionEvent.getAction() == 1) {
            if (c10511p.m61328G()) {
                c10511p.f63761m = false;
            }
            c10511p.m61331J();
            c10511p.m61332K();
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final ValueAnimator m61327E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f63755g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C10511p.m61324x(this.f63745a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m61328G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f63763o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: renamed from: H */
    public final void m61329H(boolean z10) {
        if (this.f63762n != z10) {
            this.f63762n = z10;
            this.f63766r.cancel();
            this.f63765q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: I */
    public final void m61330I() {
        this.f63756h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C10511p.m61326z(this.f63746a, view, motionEvent);
            }
        });
        if (f63752s) {
            this.f63756h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    C10511p.m61317A(this.f63747a);
                }
            });
        }
        this.f63756h.setThreshold(0);
    }

    /* JADX INFO: renamed from: J */
    public final void m61331J() {
        if (this.f63756h == null) {
            return;
        }
        if (m61328G()) {
            this.f63761m = false;
        }
        if (this.f63761m) {
            this.f63761m = false;
            return;
        }
        boolean z10 = f63752s;
        boolean z11 = this.f63762n;
        if (z10) {
            m61329H(!z11);
        } else {
            this.f63762n = !z11;
            m61425r();
        }
        boolean z12 = this.f63762n;
        AutoCompleteTextView autoCompleteTextView = this.f63756h;
        if (!z12) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            this.f63756h.showDropDown();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m61332K() {
        this.f63761m = true;
        this.f63763o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: a */
    public void mo61299a(Editable editable) {
        if (this.f63764p.isTouchExplorationEnabled() && C10512q.m61342a(this.f63756h) && !this.f63801d.hasFocus()) {
            this.f63756h.dismissDropDown();
        }
        this.f63756h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                C10511p.m61322v(this.f63751a);
            }
        });
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: c */
    public int mo61300c() {
        return R$string.exposed_dropdown_menu_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: d */
    public int mo61301d() {
        return f63752s ? R$drawable.mtrl_dropdown_arrow : R$drawable.mtrl_ic_arrow_drop_down;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo61302e() {
        return this.f63758j;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo61303f() {
        return this.f63757i;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: h */
    public C18922c.a mo61333h() {
        return this.f63759k;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: i */
    public boolean mo61334i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: j */
    public boolean mo61335j() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: k */
    public boolean mo61336k() {
        return this.f63760l;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: l */
    public boolean mo61337l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: m */
    public boolean mo61338m() {
        return this.f63762n;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: n */
    public void mo61305n(EditText editText) {
        this.f63756h = m61320D(editText);
        m61330I();
        this.f63798a.setErrorIconDrawable((Drawable) null);
        if (!C10512q.m61342a(editText) && this.f63764p.isTouchExplorationEnabled()) {
            C0762c1.m4037x0(this.f63801d, 2);
        }
        this.f63798a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: o */
    public void mo61339o(View view, C18939t c18939t) {
        if (!C10512q.m61342a(this.f63756h)) {
            c18939t.m91986g0(Spinner.class.getName());
        }
        if (c18939t.m91967R()) {
            c18939t.m92004q0(null);
        }
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: p */
    public void mo61340p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f63764p.isEnabled() || C10512q.m61342a(this.f63756h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f63762n && !this.f63756h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            m61331J();
            m61332K();
        }
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: s */
    public void mo61307s() {
        m61321F();
        this.f63764p = (AccessibilityManager) this.f63800c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: t */
    public boolean mo61341t() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: u */
    public void mo61308u() {
        AutoCompleteTextView autoCompleteTextView = this.f63756h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f63752s) {
                this.f63756h.setOnDismissListener(null);
            }
        }
    }
}
