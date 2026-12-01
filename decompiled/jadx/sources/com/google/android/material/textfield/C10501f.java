package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p681vf.C19501i;

/* JADX INFO: renamed from: com.google.android.material.textfield.f */
/* JADX INFO: loaded from: classes4.dex */
public class C10501f extends AbstractC10515t {

    /* JADX INFO: renamed from: e */
    public final int f63732e;

    /* JADX INFO: renamed from: f */
    public final int f63733f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f63734g;

    /* JADX INFO: renamed from: h */
    public final TimeInterpolator f63735h;

    /* JADX INFO: renamed from: i */
    public EditText f63736i;

    /* JADX INFO: renamed from: j */
    public final View.OnClickListener f63737j;

    /* JADX INFO: renamed from: k */
    public final View.OnFocusChangeListener f63738k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f63739l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f63740m;

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C10501f.this.f63799b.m61376a0(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10501f.this.f63799b.m61376a0(false);
        }
    }

    public C10501f(C10514s c10514s) {
        super(c10514s);
        this.f63737j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10501f.m61289v(this.f63716a, view);
            }
        };
        this.f63738k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C10501f c10501f = this.f63727a;
                c10501f.m61294A(c10501f.m61298E());
            }
        };
        this.f63732e = C19501i.m93683f(c10514s.getContext(), R$attr.motionDurationShort3, 100);
        this.f63733f = C19501i.m93683f(c10514s.getContext(), R$attr.motionDurationShort3, BNExpandConstraintLayout.MIN_DISTANCE);
        this.f63734g = C19501i.m93684g(c10514s.getContext(), R$attr.motionEasingLinearInterpolator, C13670a.f76473a);
        this.f63735h = C19501i.m93684g(c10514s.getContext(), R$attr.motionEasingEmphasizedInterpolator, C13670a.f76476d);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m61289v(C10501f c10501f, View view) {
        EditText editText = c10501f.f63736i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c10501f.m61425r();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m61291x(C10501f c10501f, ValueAnimator valueAnimator) {
        c10501f.getClass();
        c10501f.f63801d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m61292y(C10501f c10501f, ValueAnimator valueAnimator) {
        c10501f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c10501f.f63801d.setScaleX(fFloatValue);
        c10501f.f63801d.setScaleY(fFloatValue);
    }

    /* JADX INFO: renamed from: A */
    public final void m61294A(boolean z10) {
        boolean z11 = this.f63799b.m61355F() == z10;
        if (z10 && !this.f63739l.isRunning()) {
            this.f63740m.cancel();
            this.f63739l.start();
            if (z11) {
                this.f63739l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f63739l.cancel();
        this.f63740m.start();
        if (z11) {
            this.f63740m.end();
        }
    }

    /* JADX INFO: renamed from: B */
    public final ValueAnimator m61295B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f63734g);
        valueAnimatorOfFloat.setDuration(this.f63732e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C10501f.m61291x(this.f63728a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: C */
    public final ValueAnimator m61296C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f63735h);
        valueAnimatorOfFloat.setDuration(this.f63733f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C10501f.m61292y(this.f63731a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: D */
    public final void m61297D() {
        ValueAnimator valueAnimatorM61296C = m61296C();
        ValueAnimator valueAnimatorM61295B = m61295B(LlmConfig.TEMPERATURE_MIN, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f63739l = animatorSet;
        animatorSet.playTogether(valueAnimatorM61296C, valueAnimatorM61295B);
        this.f63739l.addListener(new a());
        ValueAnimator valueAnimatorM61295B2 = m61295B(1.0f, LlmConfig.TEMPERATURE_MIN);
        this.f63740m = valueAnimatorM61295B2;
        valueAnimatorM61295B2.addListener(new b());
    }

    /* JADX INFO: renamed from: E */
    public final boolean m61298E() {
        EditText editText = this.f63736i;
        if (editText != null) {
            return (editText.hasFocus() || this.f63801d.hasFocus()) && this.f63736i.getText().length() > 0;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: a */
    public void mo61299a(Editable editable) {
        if (this.f63799b.m61414w() != null) {
            return;
        }
        m61294A(m61298E());
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: c */
    public int mo61300c() {
        return R$string.clear_text_end_icon_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: d */
    public int mo61301d() {
        return R$drawable.mtrl_ic_cancel;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo61302e() {
        return this.f63738k;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo61303f() {
        return this.f63737j;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: g */
    public View.OnFocusChangeListener mo61304g() {
        return this.f63738k;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: n */
    public void mo61305n(EditText editText) {
        this.f63736i = editText;
        this.f63798a.setEndIconVisible(m61298E());
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: q */
    public void mo61306q(boolean z10) {
        if (this.f63799b.m61414w() == null) {
            return;
        }
        m61294A(z10);
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: s */
    public void mo61307s() {
        m61297D();
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: u */
    public void mo61308u() {
        EditText editText = this.f63736i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f63730a.m61294A(true);
                }
            });
        }
    }
}
