package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0872i;
import com.baidu.location.BDLocation;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p333ff.C13670a;
import p333ff.C13671b;
import p681vf.C19501i;
import p731xf.C20156c;

/* JADX INFO: renamed from: com.google.android.material.textfield.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C10517v {

    /* JADX INFO: renamed from: A */
    public ColorStateList f63802A;

    /* JADX INFO: renamed from: B */
    public Typeface f63803B;

    /* JADX INFO: renamed from: a */
    public final int f63804a;

    /* JADX INFO: renamed from: b */
    public final int f63805b;

    /* JADX INFO: renamed from: c */
    public final int f63806c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f63807d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f63808e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f63809f;

    /* JADX INFO: renamed from: g */
    public final Context f63810g;

    /* JADX INFO: renamed from: h */
    public final TextInputLayout f63811h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f63812i;

    /* JADX INFO: renamed from: j */
    public int f63813j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f63814k;

    /* JADX INFO: renamed from: l */
    public Animator f63815l;

    /* JADX INFO: renamed from: m */
    public final float f63816m;

    /* JADX INFO: renamed from: n */
    public int f63817n;

    /* JADX INFO: renamed from: o */
    public int f63818o;

    /* JADX INFO: renamed from: p */
    public CharSequence f63819p;

    /* JADX INFO: renamed from: q */
    public boolean f63820q;

    /* JADX INFO: renamed from: r */
    public TextView f63821r;

    /* JADX INFO: renamed from: s */
    public CharSequence f63822s;

    /* JADX INFO: renamed from: t */
    public int f63823t;

    /* JADX INFO: renamed from: u */
    public int f63824u;

    /* JADX INFO: renamed from: v */
    public ColorStateList f63825v;

    /* JADX INFO: renamed from: w */
    public CharSequence f63826w;

    /* JADX INFO: renamed from: x */
    public boolean f63827x;

    /* JADX INFO: renamed from: y */
    public TextView f63828y;

    /* JADX INFO: renamed from: z */
    public int f63829z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.v$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f63830a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextView f63831b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f63832c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ TextView f63833d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f63830a = i10;
            this.f63831b = textView;
            this.f63832c = i11;
            this.f63833d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10517v.this.f63817n = this.f63830a;
            C10517v.this.f63815l = null;
            TextView textView = this.f63831b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f63832c == 1 && C10517v.this.f63821r != null) {
                    C10517v.this.f63821r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f63833d;
            if (textView2 != null) {
                textView2.setTranslationY(LlmConfig.TEMPERATURE_MIN);
                this.f63833d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f63833d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f63833d.setAlpha(LlmConfig.TEMPERATURE_MIN);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.v$b */
    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C10517v.this.f63811h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C10517v(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f63810g = context;
        this.f63811h = textInputLayout;
        this.f63816m = context.getResources().getDimensionPixelSize(R$dimen.design_textinput_caption_translate_y);
        this.f63804a = C19501i.m93683f(context, R$attr.motionDurationShort4, Command.CMD_GET_DEVICE_CONFIG_INFO);
        this.f63805b = C19501i.m93683f(context, R$attr.motionDurationMedium4, BDLocation.TypeServerError);
        this.f63806c = C19501i.m93683f(context, R$attr.motionDurationShort4, BDLocation.TypeServerError);
        this.f63807d = C19501i.m93684g(context, R$attr.motionEasingEmphasizedDecelerateInterpolator, C13670a.f76476d);
        int i10 = R$attr.motionEasingEmphasizedDecelerateInterpolator;
        TimeInterpolator timeInterpolator = C13670a.f76473a;
        this.f63808e = C19501i.m93684g(context, i10, timeInterpolator);
        this.f63809f = C19501i.m93684g(context, R$attr.motionEasingLinearInterpolator, timeInterpolator);
    }

    /* JADX INFO: renamed from: A */
    public boolean m61440A() {
        return this.f63820q;
    }

    /* JADX INFO: renamed from: B */
    public boolean m61441B() {
        return this.f63827x;
    }

    /* JADX INFO: renamed from: C */
    public void m61442C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f63812i == null) {
            return;
        }
        if (!m61480z(i10) || (frameLayout = this.f63814k) == null) {
            this.f63812i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f63813j - 1;
        this.f63813j = i11;
        m61454O(this.f63812i, i11);
    }

    /* JADX INFO: renamed from: D */
    public final void m61443D(int i10, int i11) {
        TextView textViewM61467m;
        TextView textViewM61467m2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM61467m2 = m61467m(i11)) != null) {
            textViewM61467m2.setVisibility(0);
            textViewM61467m2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM61467m = m61467m(i10)) != null) {
            textViewM61467m.setVisibility(4);
            if (i10 == 1) {
                textViewM61467m.setText((CharSequence) null);
            }
        }
        this.f63817n = i11;
    }

    /* JADX INFO: renamed from: E */
    public void m61444E(int i10) {
        this.f63823t = i10;
        TextView textView = this.f63821r;
        if (textView != null) {
            C0762c1.m4023q0(textView, i10);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m61445F(CharSequence charSequence) {
        this.f63822s = charSequence;
        TextView textView = this.f63821r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m61446G(boolean z10) {
        if (this.f63820q == z10) {
            return;
        }
        m61462h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f63810g);
            this.f63821r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            this.f63821r.setTextAlignment(5);
            Typeface typeface = this.f63803B;
            if (typeface != null) {
                this.f63821r.setTypeface(typeface);
            }
            m61447H(this.f63824u);
            m61448I(this.f63825v);
            m61445F(this.f63822s);
            m61444E(this.f63823t);
            this.f63821r.setVisibility(4);
            m61459e(this.f63821r, 0);
        } else {
            m61477w();
            m61442C(this.f63821r, 0);
            this.f63821r = null;
            this.f63811h.m61229n0();
            this.f63811h.m61251y0();
        }
        this.f63820q = z10;
    }

    /* JADX INFO: renamed from: H */
    public void m61447H(int i10) {
        this.f63824u = i10;
        TextView textView = this.f63821r;
        if (textView != null) {
            this.f63811h.m61211a0(textView, i10);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m61448I(ColorStateList colorStateList) {
        this.f63825v = colorStateList;
        TextView textView = this.f63821r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: J */
    public void m61449J(int i10) {
        this.f63829z = i10;
        TextView textView = this.f63828y;
        if (textView != null) {
            C0872i.m4435p(textView, i10);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m61450K(boolean z10) {
        if (this.f63827x == z10) {
            return;
        }
        m61462h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f63810g);
            this.f63828y = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            this.f63828y.setTextAlignment(5);
            Typeface typeface = this.f63803B;
            if (typeface != null) {
                this.f63828y.setTypeface(typeface);
            }
            this.f63828y.setVisibility(4);
            C0762c1.m4023q0(this.f63828y, 1);
            m61449J(this.f63829z);
            m61451L(this.f63802A);
            m61459e(this.f63828y, 1);
            this.f63828y.setAccessibilityDelegate(new b());
        } else {
            m61478x();
            m61442C(this.f63828y, 1);
            this.f63828y = null;
            this.f63811h.m61229n0();
            this.f63811h.m61251y0();
        }
        this.f63827x = z10;
    }

    /* JADX INFO: renamed from: L */
    public void m61451L(ColorStateList colorStateList) {
        this.f63802A = colorStateList;
        TextView textView = this.f63828y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: M */
    public final void m61452M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m61453N(Typeface typeface) {
        if (typeface != this.f63803B) {
            this.f63803B = typeface;
            m61452M(this.f63821r, typeface);
            m61452M(this.f63828y, typeface);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m61454O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m61455P(TextView textView, CharSequence charSequence) {
        if (C0762c1.m3983T(this.f63811h) && this.f63811h.isEnabled()) {
            return (this.f63818o == this.f63817n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public void m61456Q(CharSequence charSequence) {
        m61462h();
        this.f63819p = charSequence;
        this.f63821r.setText(charSequence);
        int i10 = this.f63817n;
        if (i10 != 1) {
            this.f63818o = 1;
        }
        m61458S(i10, this.f63818o, m61455P(this.f63821r, charSequence));
    }

    /* JADX INFO: renamed from: R */
    public void m61457R(CharSequence charSequence) {
        m61462h();
        this.f63826w = charSequence;
        this.f63828y.setText(charSequence);
        int i10 = this.f63817n;
        if (i10 != 2) {
            this.f63818o = 2;
        }
        m61458S(i10, this.f63818o, m61455P(this.f63828y, charSequence));
    }

    /* JADX INFO: renamed from: S */
    public final void m61458S(int i10, int i11, boolean z10) {
        C10517v c10517v;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f63815l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c10517v = this;
            c10517v.m61463i(arrayList, this.f63827x, this.f63828y, 2, i10, i11);
            c10517v.m61463i(arrayList, c10517v.f63820q, c10517v.f63821r, 1, i10, i11);
            C13671b.m72989a(animatorSet, arrayList);
            animatorSet.addListener(c10517v.new a(i11, m61467m(i10), i10, m61467m(i11)));
            animatorSet.start();
        } else {
            c10517v = this;
            m61443D(i10, i11);
        }
        c10517v.f63811h.m61229n0();
        c10517v.f63811h.m61239s0(z10);
        c10517v.f63811h.m61251y0();
    }

    /* JADX INFO: renamed from: e */
    public void m61459e(TextView textView, int i10) {
        if (this.f63812i == null && this.f63814k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f63810g);
            this.f63812i = linearLayout;
            linearLayout.setOrientation(0);
            this.f63811h.addView(this.f63812i, -1, -2);
            this.f63814k = new FrameLayout(this.f63810g);
            this.f63812i.addView(this.f63814k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f63811h.getEditText() != null) {
                m61460f();
            }
        }
        if (m61480z(i10)) {
            this.f63814k.setVisibility(0);
            this.f63814k.addView(textView);
        } else {
            this.f63812i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f63812i.setVisibility(0);
        this.f63813j++;
    }

    /* JADX INFO: renamed from: f */
    public void m61460f() {
        if (m61461g()) {
            EditText editText = this.f63811h.getEditText();
            boolean zM95370j = C20156c.m95370j(this.f63810g);
            C0762c1.m3957C0(this.f63812i, m61476v(zM95370j, R$dimen.material_helper_text_font_1_3_padding_horizontal, C0762c1.m3962F(editText)), m61476v(zM95370j, R$dimen.material_helper_text_font_1_3_padding_top, this.f63810g.getResources().getDimensionPixelSize(R$dimen.material_helper_text_default_padding_top)), m61476v(zM95370j, R$dimen.material_helper_text_font_1_3_padding_horizontal, C0762c1.m3960E(editText)), 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m61461g() {
        return (this.f63812i == null || this.f63811h.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public void m61462h() {
        Animator animator = this.f63815l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m61463i(List<Animator> list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorM61464j = m61464j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorM61464j.setStartDelay(this.f63806c);
            }
            list.add(objectAnimatorM61464j);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM61465k = m61465k(textView);
            objectAnimatorM61465k.setStartDelay(this.f63806c);
            list.add(objectAnimatorM61465k);
        }
    }

    /* JADX INFO: renamed from: j */
    public final ObjectAnimator m61464j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN);
        objectAnimatorOfFloat.setDuration(z10 ? this.f63805b : this.f63806c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f63808e : this.f63809f);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: k */
    public final ObjectAnimator m61465k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f63816m, LlmConfig.TEMPERATURE_MIN);
        objectAnimatorOfFloat.setDuration(this.f63804a);
        objectAnimatorOfFloat.setInterpolator(this.f63807d);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: l */
    public boolean m61466l() {
        return m61479y(this.f63818o);
    }

    /* JADX INFO: renamed from: m */
    public final TextView m61467m(int i10) {
        if (i10 == 1) {
            return this.f63821r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f63828y;
    }

    /* JADX INFO: renamed from: n */
    public int m61468n() {
        return this.f63823t;
    }

    /* JADX INFO: renamed from: o */
    public CharSequence m61469o() {
        return this.f63822s;
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m61470p() {
        return this.f63819p;
    }

    /* JADX INFO: renamed from: q */
    public int m61471q() {
        TextView textView = this.f63821r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public ColorStateList m61472r() {
        TextView textView = this.f63821r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m61473s() {
        return this.f63826w;
    }

    /* JADX INFO: renamed from: t */
    public View m61474t() {
        return this.f63828y;
    }

    /* JADX INFO: renamed from: u */
    public int m61475u() {
        TextView textView = this.f63828y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    public final int m61476v(boolean z10, int i10, int i11) {
        return z10 ? this.f63810g.getResources().getDimensionPixelSize(i10) : i11;
    }

    /* JADX INFO: renamed from: w */
    public void m61477w() {
        this.f63819p = null;
        m61462h();
        if (this.f63817n == 1) {
            if (!this.f63827x || TextUtils.isEmpty(this.f63826w)) {
                this.f63818o = 0;
            } else {
                this.f63818o = 2;
            }
        }
        m61458S(this.f63817n, this.f63818o, m61455P(this.f63821r, ""));
    }

    /* JADX INFO: renamed from: x */
    public void m61478x() {
        m61462h();
        int i10 = this.f63817n;
        if (i10 == 2) {
            this.f63818o = 0;
        }
        m61458S(i10, this.f63818o, m61455P(this.f63828y, ""));
    }

    /* JADX INFO: renamed from: y */
    public final boolean m61479y(int i10) {
        return (i10 != 1 || this.f63821r == null || TextUtils.isEmpty(this.f63819p)) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public boolean m61480z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
