package com.google.android.material.textfield;

import ag.C0214h;
import ag.C0218l;
import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0612f0;
import androidx.appcompat.widget.C0617i;
import androidx.appcompat.widget.C0646w0;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import androidx.core.view.C0842w;
import androidx.core.widget.C0872i;
import androidx.customview.view.AbsSavedState;
import com.baidu.location.BDLocation;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10390a;
import com.google.android.material.internal.C10392c;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.google.android.material.internal.CheckableImageButton;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p333ff.C13670a;
import p355h.C14083a;
import p402j1.C14715a;
import p470m1.C15846a;
import p490n6.C16412h0;
import p517of.C16836a;
import p617s1.C18320a;
import p621s5.C18368c;
import p621s5.C18395r;
import p646u1.C18939t;
import p681vf.C19501i;
import p731xf.C20156c;

/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: C0 */
    public static final int f63629C0 = R$style.Widget_Design_TextInputLayout;

    /* JADX INFO: renamed from: D0 */
    public static final int[][] f63630D0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A */
    public ColorStateList f63631A;

    /* JADX INFO: renamed from: A0 */
    public boolean f63632A0;

    /* JADX INFO: renamed from: B */
    public ColorStateList f63633B;

    /* JADX INFO: renamed from: B0 */
    public boolean f63634B0;

    /* JADX INFO: renamed from: C */
    public boolean f63635C;

    /* JADX INFO: renamed from: D */
    public CharSequence f63636D;

    /* JADX INFO: renamed from: E */
    public boolean f63637E;

    /* JADX INFO: renamed from: F */
    public C0214h f63638F;

    /* JADX INFO: renamed from: G */
    public C0214h f63639G;

    /* JADX INFO: renamed from: H */
    public StateListDrawable f63640H;

    /* JADX INFO: renamed from: I */
    public boolean f63641I;

    /* JADX INFO: renamed from: J */
    public C0214h f63642J;

    /* JADX INFO: renamed from: K */
    public C0214h f63643K;

    /* JADX INFO: renamed from: L */
    public C0218l f63644L;

    /* JADX INFO: renamed from: M */
    public boolean f63645M;

    /* JADX INFO: renamed from: N */
    public final int f63646N;

    /* JADX INFO: renamed from: O */
    public int f63647O;

    /* JADX INFO: renamed from: P */
    public int f63648P;

    /* JADX INFO: renamed from: Q */
    public int f63649Q;

    /* JADX INFO: renamed from: R */
    public int f63650R;

    /* JADX INFO: renamed from: S */
    public int f63651S;

    /* JADX INFO: renamed from: T */
    public int f63652T;

    /* JADX INFO: renamed from: U */
    public int f63653U;

    /* JADX INFO: renamed from: V */
    public final Rect f63654V;

    /* JADX INFO: renamed from: W */
    public final Rect f63655W;

    /* JADX INFO: renamed from: a */
    public final FrameLayout f63656a;

    /* JADX INFO: renamed from: a0 */
    public final RectF f63657a0;

    /* JADX INFO: renamed from: b */
    public final C10493a0 f63658b;

    /* JADX INFO: renamed from: b0 */
    public Typeface f63659b0;

    /* JADX INFO: renamed from: c */
    public final C10514s f63660c;

    /* JADX INFO: renamed from: c0 */
    public Drawable f63661c0;

    /* JADX INFO: renamed from: d */
    public EditText f63662d;

    /* JADX INFO: renamed from: d0 */
    public int f63663d0;

    /* JADX INFO: renamed from: e */
    public CharSequence f63664e;

    /* JADX INFO: renamed from: e0 */
    public final LinkedHashSet<InterfaceC10490f> f63665e0;

    /* JADX INFO: renamed from: f */
    public int f63666f;

    /* JADX INFO: renamed from: f0 */
    public Drawable f63667f0;

    /* JADX INFO: renamed from: g */
    public int f63668g;

    /* JADX INFO: renamed from: g0 */
    public int f63669g0;

    /* JADX INFO: renamed from: h */
    public int f63670h;

    /* JADX INFO: renamed from: h0 */
    public Drawable f63671h0;

    /* JADX INFO: renamed from: i */
    public int f63672i;

    /* JADX INFO: renamed from: i0 */
    public ColorStateList f63673i0;

    /* JADX INFO: renamed from: j */
    public final C10517v f63674j;

    /* JADX INFO: renamed from: j0 */
    public ColorStateList f63675j0;

    /* JADX INFO: renamed from: k */
    public boolean f63676k;

    /* JADX INFO: renamed from: k0 */
    public int f63677k0;

    /* JADX INFO: renamed from: l */
    public int f63678l;

    /* JADX INFO: renamed from: l0 */
    public int f63679l0;

    /* JADX INFO: renamed from: m */
    public boolean f63680m;

    /* JADX INFO: renamed from: m0 */
    public int f63681m0;

    /* JADX INFO: renamed from: n */
    public InterfaceC10489e f63682n;

    /* JADX INFO: renamed from: n0 */
    public ColorStateList f63683n0;

    /* JADX INFO: renamed from: o */
    public TextView f63684o;

    /* JADX INFO: renamed from: o0 */
    public int f63685o0;

    /* JADX INFO: renamed from: p */
    public int f63686p;

    /* JADX INFO: renamed from: p0 */
    public int f63687p0;

    /* JADX INFO: renamed from: q */
    public int f63688q;

    /* JADX INFO: renamed from: q0 */
    public int f63689q0;

    /* JADX INFO: renamed from: r */
    public CharSequence f63690r;

    /* JADX INFO: renamed from: r0 */
    public int f63691r0;

    /* JADX INFO: renamed from: s */
    public boolean f63692s;

    /* JADX INFO: renamed from: s0 */
    public int f63693s0;

    /* JADX INFO: renamed from: t */
    public TextView f63694t;

    /* JADX INFO: renamed from: t0 */
    public int f63695t0;

    /* JADX INFO: renamed from: u */
    public ColorStateList f63696u;

    /* JADX INFO: renamed from: u0 */
    public boolean f63697u0;

    /* JADX INFO: renamed from: v */
    public int f63698v;

    /* JADX INFO: renamed from: v0 */
    public final C10390a f63699v0;

    /* JADX INFO: renamed from: w */
    public C18368c f63700w;

    /* JADX INFO: renamed from: w0 */
    public boolean f63701w0;

    /* JADX INFO: renamed from: x */
    public C18368c f63702x;

    /* JADX INFO: renamed from: x0 */
    public boolean f63703x0;

    /* JADX INFO: renamed from: y */
    public ColorStateList f63704y;

    /* JADX INFO: renamed from: y0 */
    public ValueAnimator f63705y0;

    /* JADX INFO: renamed from: z */
    public ColorStateList f63706z;

    /* JADX INFO: renamed from: z0 */
    public boolean f63707z0;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$a */
    public class C10485a implements TextWatcher {

        /* JADX INFO: renamed from: a */
        public int f63710a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditText f63711b;

        public C10485a(EditText editText) {
            this.f63711b = editText;
            this.f63710a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m61239s0(!textInputLayout.f63632A0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f63676k) {
                textInputLayout2.m61220i0(editable);
            }
            if (TextInputLayout.this.f63692s) {
                TextInputLayout.this.m61247w0(editable);
            }
            int lineCount = this.f63711b.getLineCount();
            int i10 = this.f63710a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int iM3954B = C0762c1.m3954B(this.f63711b);
                    int i11 = TextInputLayout.this.f63695t0;
                    if (iM3954B != i11) {
                        this.f63711b.setMinimumHeight(i11);
                    }
                }
                this.f63710a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$b */
    public class RunnableC10486b implements Runnable {
        public RunnableC10486b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f63660c.m61384h();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$c */
    public class C10487c implements ValueAnimator.AnimatorUpdateListener {
        public C10487c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f63699v0.m60622c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$d */
    public static class C10488d extends C0750a {

        /* JADX INFO: renamed from: d */
        public final TextInputLayout f63715d;

        public C10488d(TextInputLayout textInputLayout) {
            this.f63715d = textInputLayout;
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            EditText editText = this.f63715d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f63715d.getHint();
            CharSequence error = this.f63715d.getError();
            CharSequence placeholderText = this.f63715d.getPlaceholderText();
            int counterMaxLength = this.f63715d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f63715d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM61201P = this.f63715d.m61201P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f63715d.f63658b.m61259A(c18939t);
            if (!zIsEmpty) {
                c18939t.m91952F0(text);
            } else if (!TextUtils.isEmpty(string)) {
                c18939t.m91952F0(string);
                if (!zM61201P && placeholderText != null) {
                    c18939t.m91952F0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c18939t.m91952F0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                c18939t.m92004q0(string);
                c18939t.m91944B0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c18939t.m92008s0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                c18939t.m91997m0(error);
            }
            View viewM61474t = this.f63715d.f63674j.m61474t();
            if (viewM61474t != null) {
                c18939t.m92006r0(viewM61474t);
            }
            this.f63715d.f63660c.m61394m().mo61339o(view, c18939t);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: h */
        public void mo3810h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3810h(view, accessibilityEvent);
            this.f63715d.f63660c.m61394m().mo61340p(view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$e */
    public interface InterfaceC10489e {
        /* JADX INFO: renamed from: a */
        int mo61256a(Editable editable);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$f */
    public interface InterfaceC10490f {
        /* JADX INFO: renamed from: a */
        void mo61257a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$g */
    public interface InterfaceC10491g {
        /* JADX INFO: renamed from: a */
        void m61258a(TextInputLayout textInputLayout, int i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f63629C0;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f63666f = -1;
        this.f63668g = -1;
        this.f63670h = -1;
        this.f63672i = -1;
        this.f63674j = new C10517v(this);
        this.f63682n = new InterfaceC10489e() { // from class: com.google.android.material.textfield.d0
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC10489e
            /* JADX INFO: renamed from: a */
            public final int mo61256a(Editable editable) {
                return TextInputLayout.m61180b(editable);
            }
        };
        this.f63654V = new Rect();
        this.f63655W = new Rect();
        this.f63657a0 = new RectF();
        this.f63665e0 = new LinkedHashSet<>();
        C10390a c10390a = new C10390a(this);
        this.f63699v0 = c10390a;
        this.f63634B0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f63656a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = C13670a.f76473a;
        c10390a.m60632h0(timeInterpolator);
        c10390a.m60626e0(timeInterpolator);
        c10390a.m60610S(8388659);
        C0646w0 c0646w0M60773j = C10409t.m60773j(context2, attributeSet, R$styleable.TextInputLayout, i10, i11, R$styleable.TextInputLayout_counterTextAppearance, R$styleable.TextInputLayout_counterOverflowTextAppearance, R$styleable.TextInputLayout_errorTextAppearance, R$styleable.TextInputLayout_helperTextTextAppearance, R$styleable.TextInputLayout_hintTextAppearance);
        C10493a0 c10493a0 = new C10493a0(this, c0646w0M60773j);
        this.f63658b = c10493a0;
        this.f63635C = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_hintEnabled, true);
        setHint(c0646w0M60773j.m2791p(R$styleable.TextInputLayout_android_hint));
        this.f63703x0 = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.f63701w0 = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_expandedHintEnabled, true);
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_android_minEms)) {
            setMinEms(c0646w0M60773j.m2786k(R$styleable.TextInputLayout_android_minEms, -1));
        } else if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_android_minWidth)) {
            setMinWidth(c0646w0M60773j.m2781f(R$styleable.TextInputLayout_android_minWidth, -1));
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_android_maxEms)) {
            setMaxEms(c0646w0M60773j.m2786k(R$styleable.TextInputLayout_android_maxEms, -1));
        } else if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(c0646w0M60773j.m2781f(R$styleable.TextInputLayout_android_maxWidth, -1));
        }
        this.f63644L = C0218l.m1013e(context2, attributeSet, i10, i11).m1053m();
        this.f63646N = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.f63648P = c0646w0M60773j.m2780e(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f63650R = c0646w0M60773j.m2781f(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.f63651S = c0646w0M60773j.m2781f(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.f63649Q = this.f63650R;
        float fM2779d = c0646w0M60773j.m2779d(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fM2779d2 = c0646w0M60773j.m2779d(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fM2779d3 = c0646w0M60773j.m2779d(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fM2779d4 = c0646w0M60773j.m2779d(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        C0218l.b bVarM1030v = this.f63644L.m1030v();
        if (fM2779d >= LlmConfig.TEMPERATURE_MIN) {
            bVarM1030v.m1047A(fM2779d);
        }
        if (fM2779d2 >= LlmConfig.TEMPERATURE_MIN) {
            bVarM1030v.m1051E(fM2779d2);
        }
        if (fM2779d3 >= LlmConfig.TEMPERATURE_MIN) {
            bVarM1030v.m1062w(fM2779d3);
        }
        if (fM2779d4 >= LlmConfig.TEMPERATURE_MIN) {
            bVarM1030v.m1058s(fM2779d4);
        }
        this.f63644L = bVarM1030v.m1053m();
        ColorStateList colorStateListM95362b = C20156c.m95362b(context2, c0646w0M60773j, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListM95362b != null) {
            int defaultColor = colorStateListM95362b.getDefaultColor();
            this.f63685o0 = defaultColor;
            this.f63653U = defaultColor;
            if (colorStateListM95362b.isStateful()) {
                this.f63687p0 = colorStateListM95362b.getColorForState(new int[]{-16842910}, -1);
                this.f63689q0 = colorStateListM95362b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f63691r0 = colorStateListM95362b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f63689q0 = this.f63685o0;
                ColorStateList colorStateListM74068a = C14083a.m74068a(context2, R$color.mtrl_filled_background_color);
                this.f63687p0 = colorStateListM74068a.getColorForState(new int[]{-16842910}, -1);
                this.f63691r0 = colorStateListM74068a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f63653U = 0;
            this.f63685o0 = 0;
            this.f63687p0 = 0;
            this.f63689q0 = 0;
            this.f63691r0 = 0;
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListM2778c = c0646w0M60773j.m2778c(R$styleable.TextInputLayout_android_textColorHint);
            this.f63675j0 = colorStateListM2778c;
            this.f63673i0 = colorStateListM2778c;
        }
        ColorStateList colorStateListM95362b2 = C20156c.m95362b(context2, c0646w0M60773j, R$styleable.TextInputLayout_boxStrokeColor);
        this.f63681m0 = c0646w0M60773j.m2777b(R$styleable.TextInputLayout_boxStrokeColor, 0);
        this.f63677k0 = C14715a.m76421b(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.f63693s0 = C14715a.m76421b(context2, R$color.mtrl_textinput_disabled_color);
        this.f63679l0 = C14715a.m76421b(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM95362b2 != null) {
            setBoxStrokeColorStateList(colorStateListM95362b2);
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(C20156c.m95362b(context2, c0646w0M60773j, R$styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (c0646w0M60773j.m2789n(R$styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(c0646w0M60773j.m2789n(R$styleable.TextInputLayout_hintTextAppearance, 0));
        }
        this.f63631A = c0646w0M60773j.m2778c(R$styleable.TextInputLayout_cursorColor);
        this.f63633B = c0646w0M60773j.m2778c(R$styleable.TextInputLayout_cursorErrorColor);
        int iM2789n = c0646w0M60773j.m2789n(R$styleable.TextInputLayout_errorTextAppearance, 0);
        CharSequence charSequenceM2791p = c0646w0M60773j.m2791p(R$styleable.TextInputLayout_errorContentDescription);
        int iM2786k = c0646w0M60773j.m2786k(R$styleable.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean zM2776a = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_errorEnabled, false);
        int iM2789n2 = c0646w0M60773j.m2789n(R$styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean zM2776a2 = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceM2791p2 = c0646w0M60773j.m2791p(R$styleable.TextInputLayout_helperText);
        int iM2789n3 = c0646w0M60773j.m2789n(R$styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequenceM2791p3 = c0646w0M60773j.m2791p(R$styleable.TextInputLayout_placeholderText);
        boolean zM2776a3 = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(c0646w0M60773j.m2786k(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.f63688q = c0646w0M60773j.m2789n(R$styleable.TextInputLayout_counterTextAppearance, 0);
        this.f63686p = c0646w0M60773j.m2789n(R$styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(c0646w0M60773j.m2786k(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(charSequenceM2791p);
        setErrorAccessibilityLiveRegion(iM2786k);
        setCounterOverflowTextAppearance(this.f63686p);
        setHelperTextTextAppearance(iM2789n2);
        setErrorTextAppearance(iM2789n);
        setCounterTextAppearance(this.f63688q);
        setPlaceholderText(charSequenceM2791p3);
        setPlaceholderTextAppearance(iM2789n3);
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(c0646w0M60773j.m2778c(R$styleable.TextInputLayout_errorTextColor));
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(c0646w0M60773j.m2778c(R$styleable.TextInputLayout_helperTextTextColor));
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(c0646w0M60773j.m2778c(R$styleable.TextInputLayout_hintTextColor));
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(c0646w0M60773j.m2778c(R$styleable.TextInputLayout_counterTextColor));
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(c0646w0M60773j.m2778c(R$styleable.TextInputLayout_counterOverflowTextColor));
        }
        if (c0646w0M60773j.m2794s(R$styleable.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(c0646w0M60773j.m2778c(R$styleable.TextInputLayout_placeholderTextColor));
        }
        C10514s c10514s = new C10514s(this, c0646w0M60773j);
        this.f63660c = c10514s;
        boolean zM2776a4 = c0646w0M60773j.m2776a(R$styleable.TextInputLayout_android_enabled, true);
        c0646w0M60773j.m2796x();
        C0762c1.m4037x0(this, 2);
        C0762c1.m4041z0(this, 1);
        frameLayout.addView(c10493a0);
        frameLayout.addView(c10514s);
        addView(frameLayout);
        setEnabled(zM2776a4);
        setHelperTextEnabled(zM2776a2);
        setErrorEnabled(zM2776a);
        setCounterEnabled(zM2776a3);
        setHelperText(charSequenceM2791p2);
    }

    /* JADX INFO: renamed from: H */
    public static Drawable m61176H(C0214h c0214h, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{C16836a.m84147j(i11, i10, 0.1f), i10}), c0214h, c0214h);
    }

    /* JADX INFO: renamed from: K */
    public static Drawable m61177K(Context context, C0214h c0214h, int i10, int[][] iArr) {
        int iM84140c = C16836a.m84140c(context, R$attr.colorSurface, "TextInputLayout");
        C0214h c0214h2 = new C0214h(c0214h.m944E());
        int iM84147j = C16836a.m84147j(i10, iM84140c, 0.1f);
        c0214h2.m966b0(new ColorStateList(iArr, new int[]{iM84147j, 0}));
        c0214h2.setTint(iM84140c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM84147j, iM84140c});
        C0214h c0214h3 = new C0214h(c0214h.m944E());
        c0214h3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c0214h2, c0214h3), c0214h});
    }

    /* JADX INFO: renamed from: W */
    public static void m61178W(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                m61178W((ViewGroup) childAt, z10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m61180b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f63662d;
        if (!(editText instanceof AutoCompleteTextView) || C10512q.m61342a(editText)) {
            return this.f63638F;
        }
        int iM84141d = C16836a.m84141d(this.f63662d, R$attr.colorControlHighlight);
        int i10 = this.f63647O;
        if (i10 == 2) {
            return m61177K(getContext(), this.f63638F, iM84141d, f63630D0);
        }
        if (i10 == 1) {
            return m61176H(this.f63638F, this.f63653U, iM84141d, f63630D0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f63640H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f63640H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f63640H.addState(new int[0], m61194G(false));
        }
        return this.f63640H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f63639G == null) {
            this.f63639G = m61194G(true);
        }
        return this.f63639G;
    }

    /* JADX INFO: renamed from: j0 */
    public static void m61187j0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void setEditText(EditText editText) {
        if (this.f63662d != null) {
            C16412h0.m82600a("We already have an EditText, can only have one");
            return;
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f63662d = editText;
        int i10 = this.f63666f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f63670h);
        }
        int i11 = this.f63668g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f63672i);
        }
        this.f63641I = false;
        m61205T();
        setTextInputAccessibilityDelegate(new C10488d(this));
        this.f63699v0.m60634i0(this.f63662d.getTypeface());
        this.f63699v0.m60618a0(this.f63662d.getTextSize());
        this.f63699v0.m60615X(this.f63662d.getLetterSpacing());
        int gravity = this.f63662d.getGravity();
        this.f63699v0.m60610S((gravity & (-113)) | 48);
        this.f63699v0.m60617Z(gravity);
        this.f63695t0 = C0762c1.m3954B(editText);
        this.f63662d.addTextChangedListener(new C10485a(editText));
        if (this.f63673i0 == null) {
            this.f63673i0 = this.f63662d.getHintTextColors();
        }
        if (this.f63635C) {
            if (TextUtils.isEmpty(this.f63636D)) {
                CharSequence hint = this.f63662d.getHint();
                this.f63664e = hint;
                setHint(hint);
                this.f63662d.setHint((CharSequence) null);
            }
            this.f63637E = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m61225l0();
        }
        if (this.f63684o != null) {
            m61220i0(this.f63662d.getText());
        }
        m61229n0();
        this.f63674j.m61460f();
        this.f63658b.bringToFront();
        this.f63660c.bringToFront();
        m61190C();
        this.f63660c.m61417x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m61241t0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f63636D)) {
            return;
        }
        this.f63636D = charSequence;
        this.f63699v0.m60630g0(charSequence);
        if (this.f63697u0) {
            return;
        }
        m61206U();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f63692s == z10) {
            return;
        }
        if (z10) {
            m61221j();
        } else {
            m61209Y();
            this.f63694t = null;
        }
        this.f63692s = z10;
    }

    /* JADX INFO: renamed from: A */
    public final C18368c m61188A() {
        C18368c c18368c = new C18368c();
        c18368c.mo89252g0(C19501i.m93683f(getContext(), R$attr.motionDurationShort2, 87));
        c18368c.mo89255i0(C19501i.m93684g(getContext(), R$attr.motionEasingLinearInterpolator, C13670a.f76473a));
        return c18368c;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m61189B() {
        return this.f63635C && !TextUtils.isEmpty(this.f63636D) && (this.f63638F instanceof C10503h);
    }

    /* JADX INFO: renamed from: C */
    public final void m61190C() {
        Iterator<InterfaceC10490f> it = this.f63665e0.iterator();
        while (it.hasNext()) {
            it.next().mo61257a(this);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m61191D(Canvas canvas) {
        C0214h c0214h;
        if (this.f63643K == null || (c0214h = this.f63642J) == null) {
            return;
        }
        c0214h.draw(canvas);
        if (this.f63662d.isFocused()) {
            Rect bounds = this.f63643K.getBounds();
            Rect bounds2 = this.f63642J.getBounds();
            float fM60650x = this.f63699v0.m60650x();
            int iCenterX = bounds2.centerX();
            bounds.left = C13670a.m72988c(iCenterX, bounds2.left, fM60650x);
            bounds.right = C13670a.m72988c(iCenterX, bounds2.right, fM60650x);
            this.f63643K.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m61192E(Canvas canvas) {
        if (this.f63635C) {
            this.f63699v0.m60638l(canvas);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m61193F(boolean z10) {
        ValueAnimator valueAnimator = this.f63705y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f63705y0.cancel();
        }
        if (z10 && this.f63703x0) {
            m61224l(LlmConfig.TEMPERATURE_MIN);
        } else {
            this.f63699v0.m60622c0(LlmConfig.TEMPERATURE_MIN);
        }
        if (m61189B() && ((C10503h) this.f63638F).m61312r0()) {
            m61250y();
        }
        this.f63697u0 = true;
        m61197L();
        this.f63658b.m61273l(true);
        this.f63660c.m61357H(true);
    }

    /* JADX INFO: renamed from: G */
    public final C0214h m61194G(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : LlmConfig.TEMPERATURE_MIN;
        EditText editText = this.f63662d;
        float popupElevation = editText instanceof C10518w ? ((C10518w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(R$dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C0218l c0218lM1053m = C0218l.m1009a().m1047A(f10).m1051E(f10).m1058s(dimensionPixelOffset).m1062w(dimensionPixelOffset).m1053m();
        EditText editText2 = this.f63662d;
        C0214h c0214hM939m = C0214h.m939m(getContext(), popupElevation, editText2 instanceof C10518w ? ((C10518w) editText2).getDropDownBackgroundTintList() : null);
        c0214hM939m.setShapeAppearanceModel(c0218lM1053m);
        c0214hM939m.m968d0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return c0214hM939m;
    }

    /* JADX INFO: renamed from: I */
    public final int m61195I(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f63662d.getCompoundPaddingLeft() : this.f63660c.m61418y();
        } else {
            compoundPaddingLeft = this.f63658b.m61264c();
        }
        return i10 + compoundPaddingLeft;
    }

    /* JADX INFO: renamed from: J */
    public final int m61196J(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f63662d.getCompoundPaddingRight() : this.f63658b.m61264c();
        } else {
            compoundPaddingRight = this.f63660c.m61418y();
        }
        return i10 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: L */
    public final void m61197L() {
        TextView textView = this.f63694t;
        if (textView == null || !this.f63692s) {
            return;
        }
        textView.setText((CharSequence) null);
        C18395r.m89304a(this.f63656a, this.f63702x);
        this.f63694t.setVisibility(4);
    }

    /* JADX INFO: renamed from: M */
    public boolean m61198M() {
        return this.f63660c.m61355F();
    }

    /* JADX INFO: renamed from: N */
    public boolean m61199N() {
        return this.f63674j.m61440A();
    }

    /* JADX INFO: renamed from: O */
    public boolean m61200O() {
        return this.f63674j.m61441B();
    }

    /* JADX INFO: renamed from: P */
    public final boolean m61201P() {
        return this.f63697u0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m61202Q() {
        if (m61212b0()) {
            return true;
        }
        return this.f63684o != null && this.f63680m;
    }

    /* JADX INFO: renamed from: R */
    public boolean m61203R() {
        return this.f63637E;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m61204S() {
        return this.f63647O == 1 && this.f63662d.getMinLines() <= 1;
    }

    /* JADX INFO: renamed from: T */
    public final void m61205T() {
        m61232p();
        m61233p0();
        m61251y0();
        m61216f0();
        m61222k();
        if (this.f63647O != 0) {
            m61237r0();
        }
        m61210Z();
    }

    /* JADX INFO: renamed from: U */
    public final void m61206U() {
        if (m61189B()) {
            RectF rectF = this.f63657a0;
            this.f63699v0.m60641o(rectF, this.f63662d.getWidth(), this.f63662d.getGravity());
            if (rectF.width() <= LlmConfig.TEMPERATURE_MIN || rectF.height() <= LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            m61230o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f63649Q);
            ((C10503h) this.f63638F).m61315u0(rectF);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m61207V() {
        if (!m61189B() || this.f63697u0) {
            return;
        }
        m61250y();
        m61206U();
    }

    /* JADX INFO: renamed from: X */
    public void m61208X() {
        this.f63658b.m61274m();
    }

    /* JADX INFO: renamed from: Y */
    public final void m61209Y() {
        TextView textView = this.f63694t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m61210Z() {
        EditText editText = this.f63662d;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f63647O;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m61211a0(TextView textView, int i10) {
        try {
            C0872i.m4435p(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        C0872i.m4435p(textView, R$style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(C14715a.m76421b(getContext(), R$color.design_error));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f63656a.addView(view, layoutParams2);
        this.f63656a.setLayoutParams(layoutParams);
        m61237r0();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m61212b0() {
        return this.f63674j.m61466l();
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m61213c0() {
        return (this.f63660c.m61356G() || ((this.f63660c.m61350A() && m61198M()) || this.f63660c.m61414w() != null)) && this.f63660c.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m61214d0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f63658b.getMeasuredWidth() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f63662d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f63664e != null) {
            boolean z10 = this.f63637E;
            this.f63637E = false;
            CharSequence hint = editText.getHint();
            this.f63662d.setHint(this.f63664e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f63662d.setHint(hint);
                this.f63637E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f63656a.getChildCount());
        for (int i11 = 0; i11 < this.f63656a.getChildCount(); i11++) {
            View childAt = this.f63656a.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f63662d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f63632A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f63632A0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m61192E(canvas);
        m61191D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f63707z0) {
            return;
        }
        this.f63707z0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C10390a c10390a = this.f63699v0;
        boolean zM60628f0 = c10390a != null ? c10390a.m60628f0(drawableState) : false;
        if (this.f63662d != null) {
            m61239s0(C0762c1.m3983T(this) && isEnabled());
        }
        m61229n0();
        m61251y0();
        if (zM60628f0) {
            invalidate();
        }
        this.f63707z0 = false;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m61215e0() {
        if (this.f63694t == null || !this.f63692s || TextUtils.isEmpty(this.f63690r)) {
            return;
        }
        this.f63694t.setText(this.f63690r);
        C18395r.m89304a(this.f63656a, this.f63700w);
        this.f63694t.setVisibility(0);
        this.f63694t.bringToFront();
        announceForAccessibility(this.f63690r);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m61216f0() {
        if (this.f63647O == 1) {
            if (C20156c.m95371k(getContext())) {
                this.f63648P = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (C20156c.m95370j(getContext())) {
                this.f63648P = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m61217g0(Rect rect) {
        C0214h c0214h = this.f63642J;
        if (c0214h != null) {
            int i10 = rect.bottom;
            c0214h.setBounds(rect.left, i10 - this.f63650R, rect.right, i10);
        }
        C0214h c0214h2 = this.f63643K;
        if (c0214h2 != null) {
            int i11 = rect.bottom;
            c0214h2.setBounds(rect.left, i11 - this.f63651S, rect.right, i11);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f63662d;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m61244v() : super.getBaseline();
    }

    public C0214h getBoxBackground() {
        int i10 = this.f63647O;
        if (i10 == 1 || i10 == 2) {
            return this.f63638F;
        }
        C11759a0.m64510a();
        return null;
    }

    public int getBoxBackgroundColor() {
        return this.f63653U;
    }

    public int getBoxBackgroundMode() {
        return this.f63647O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f63648P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zM60789h = C10412w.m60789h(this);
        C0218l c0218l = this.f63644L;
        return zM60789h ? c0218l.m1019j().mo926a(this.f63657a0) : c0218l.m1021l().mo926a(this.f63657a0);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zM60789h = C10412w.m60789h(this);
        C0218l c0218l = this.f63644L;
        return zM60789h ? c0218l.m1021l().mo926a(this.f63657a0) : c0218l.m1019j().mo926a(this.f63657a0);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zM60789h = C10412w.m60789h(this);
        C0218l c0218l = this.f63644L;
        return zM60789h ? c0218l.m1026r().mo926a(this.f63657a0) : c0218l.m1028t().mo926a(this.f63657a0);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zM60789h = C10412w.m60789h(this);
        C0218l c0218l = this.f63644L;
        return zM60789h ? c0218l.m1028t().mo926a(this.f63657a0) : c0218l.m1026r().mo926a(this.f63657a0);
    }

    public int getBoxStrokeColor() {
        return this.f63681m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f63683n0;
    }

    public int getBoxStrokeWidth() {
        return this.f63650R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f63651S;
    }

    public int getCounterMaxLength() {
        return this.f63678l;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f63676k && this.f63680m && (textView = this.f63684o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f63706z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f63704y;
    }

    public ColorStateList getCursorColor() {
        return this.f63631A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f63633B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f63673i0;
    }

    public EditText getEditText() {
        return this.f63662d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f63660c.m61392l();
    }

    public Drawable getEndIconDrawable() {
        return this.f63660c.m61396n();
    }

    public int getEndIconMinSize() {
        return this.f63660c.m61398o();
    }

    public int getEndIconMode() {
        return this.f63660c.m61400p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f63660c.m61402q();
    }

    public CheckableImageButton getEndIconView() {
        return this.f63660c.m61404r();
    }

    public CharSequence getError() {
        if (this.f63674j.m61440A()) {
            return this.f63674j.m61470p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f63674j.m61468n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f63674j.m61469o();
    }

    public int getErrorCurrentTextColors() {
        return this.f63674j.m61471q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f63660c.m61406s();
    }

    public CharSequence getHelperText() {
        if (this.f63674j.m61441B()) {
            return this.f63674j.m61473s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f63674j.m61475u();
    }

    public CharSequence getHint() {
        if (this.f63635C) {
            return this.f63636D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f63699v0.m60643q();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.f63699v0.m60646t();
    }

    public ColorStateList getHintTextColor() {
        return this.f63675j0;
    }

    public InterfaceC10489e getLengthCounter() {
        return this.f63682n;
    }

    public int getMaxEms() {
        return this.f63668g;
    }

    public int getMaxWidth() {
        return this.f63672i;
    }

    public int getMinEms() {
        return this.f63666f;
    }

    public int getMinWidth() {
        return this.f63670h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f63660c.m61410u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f63660c.m61412v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f63692s) {
            return this.f63690r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f63698v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f63696u;
    }

    public CharSequence getPrefixText() {
        return this.f63658b.m61262a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f63658b.m61263b();
    }

    public TextView getPrefixTextView() {
        return this.f63658b.m61265d();
    }

    public C0218l getShapeAppearanceModel() {
        return this.f63644L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f63658b.m61266e();
    }

    public Drawable getStartIconDrawable() {
        return this.f63658b.m61267f();
    }

    public int getStartIconMinSize() {
        return this.f63658b.m61268g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f63658b.m61269h();
    }

    public CharSequence getSuffixText() {
        return this.f63660c.m61414w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f63660c.m61416x();
    }

    public TextView getSuffixTextView() {
        return this.f63660c.m61420z();
    }

    public Typeface getTypeface() {
        return this.f63659b0;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m61218h0() {
        if (this.f63684o != null) {
            EditText editText = this.f63662d;
            m61220i0(editText == null ? null : editText.getText());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m61219i(InterfaceC10490f interfaceC10490f) {
        this.f63665e0.add(interfaceC10490f);
        if (this.f63662d != null) {
            interfaceC10490f.mo61257a(this);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m61220i0(Editable editable) {
        int iMo61256a = this.f63682n.mo61256a(editable);
        boolean z10 = this.f63680m;
        int i10 = this.f63678l;
        if (i10 == -1) {
            this.f63684o.setText(String.valueOf(iMo61256a));
            this.f63684o.setContentDescription(null);
            this.f63680m = false;
        } else {
            this.f63680m = iMo61256a > i10;
            m61187j0(getContext(), this.f63684o, iMo61256a, this.f63678l, this.f63680m);
            if (z10 != this.f63680m) {
                m61223k0();
            }
            this.f63684o.setText(C18320a.m88949c().m88956j(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(iMo61256a), Integer.valueOf(this.f63678l))));
        }
        if (this.f63662d == null || z10 == this.f63680m) {
            return;
        }
        m61239s0(false);
        m61251y0();
        m61229n0();
    }

    /* JADX INFO: renamed from: j */
    public final void m61221j() {
        TextView textView = this.f63694t;
        if (textView != null) {
            this.f63656a.addView(textView);
            this.f63694t.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m61222k() {
        if (this.f63662d == null || this.f63647O != 1) {
            return;
        }
        if (C20156c.m95371k(getContext())) {
            EditText editText = this.f63662d;
            C0762c1.m3957C0(editText, C0762c1.m3962F(editText), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), C0762c1.m3960E(this.f63662d), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (C20156c.m95370j(getContext())) {
            EditText editText2 = this.f63662d;
            C0762c1.m3957C0(editText2, C0762c1.m3962F(editText2), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), C0762c1.m3960E(this.f63662d), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m61223k0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f63684o;
        if (textView != null) {
            m61211a0(textView, this.f63680m ? this.f63686p : this.f63688q);
            if (!this.f63680m && (colorStateList2 = this.f63704y) != null) {
                this.f63684o.setTextColor(colorStateList2);
            }
            if (!this.f63680m || (colorStateList = this.f63706z) == null) {
                return;
            }
            this.f63684o.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m61224l(float f10) {
        if (this.f63699v0.m60650x() == f10) {
            return;
        }
        if (this.f63705y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f63705y0 = valueAnimator;
            valueAnimator.setInterpolator(C19501i.m93684g(getContext(), R$attr.motionEasingEmphasizedInterpolator, C13670a.f76474b));
            this.f63705y0.setDuration(C19501i.m93683f(getContext(), R$attr.motionDurationMedium4, BDLocation.TypeServerError));
            this.f63705y0.addUpdateListener(new C10487c());
        }
        this.f63705y0.setFloatValues(this.f63699v0.m60650x(), f10);
        this.f63705y0.start();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m61225l0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM84144g = this.f63631A;
        if (colorStateListM84144g == null) {
            colorStateListM84144g = C16836a.m84144g(getContext(), R$attr.colorControlActivated);
        }
        EditText editText = this.f63662d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = C15846a.m81062r(this.f63662d.getTextCursorDrawable()).mutate();
        if (m61202Q() && (colorStateList = this.f63633B) != null) {
            colorStateListM84144g = colorStateList;
        }
        C15846a.m81059o(drawableMutate, colorStateListM84144g);
    }

    /* JADX INFO: renamed from: m */
    public final void m61226m() {
        C0214h c0214h = this.f63638F;
        if (c0214h == null) {
            return;
        }
        C0218l c0218lM944E = c0214h.m944E();
        C0218l c0218l = this.f63644L;
        if (c0218lM944E != c0218l) {
            this.f63638F.setShapeAppearanceModel(c0218l);
        }
        if (m61246w()) {
            this.f63638F.m975h0(this.f63649Q, this.f63652T);
        }
        int iM61234q = m61234q();
        this.f63653U = iM61234q;
        this.f63638F.m966b0(ColorStateList.valueOf(iM61234q));
        m61228n();
        m61233p0();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX INFO: renamed from: m0 */
    public boolean m61227m0() {
        boolean z10;
        if (this.f63662d == null) {
            return false;
        }
        boolean z11 = true;
        if (m61214d0()) {
            int measuredWidth = this.f63658b.getMeasuredWidth() - this.f63662d.getPaddingLeft();
            if (this.f63661c0 == null || this.f63663d0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f63661c0 = colorDrawable;
                this.f63663d0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrM4420a = C0872i.m4420a(this.f63662d);
            Drawable drawable = drawableArrM4420a[0];
            Drawable drawable2 = this.f63661c0;
            if (drawable != drawable2) {
                C0872i.m4429j(this.f63662d, drawable2, drawableArrM4420a[1], drawableArrM4420a[2], drawableArrM4420a[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f63661c0 != null) {
            Drawable[] drawableArrM4420a2 = C0872i.m4420a(this.f63662d);
            C0872i.m4429j(this.f63662d, null, drawableArrM4420a2[1], drawableArrM4420a2[2], drawableArrM4420a2[3]);
            this.f63661c0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (m61213c0()) {
            int measuredWidth2 = this.f63660c.m61420z().getMeasuredWidth() - this.f63662d.getPaddingRight();
            CheckableImageButton checkableImageButtonM61390k = this.f63660c.m61390k();
            if (checkableImageButtonM61390k != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM61390k.getMeasuredWidth() + C0842w.m4318b((ViewGroup.MarginLayoutParams) checkableImageButtonM61390k.getLayoutParams());
            }
            Drawable[] drawableArrM4420a3 = C0872i.m4420a(this.f63662d);
            Drawable drawable3 = this.f63667f0;
            if (drawable3 != null && this.f63669g0 != measuredWidth2) {
                this.f63669g0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C0872i.m4429j(this.f63662d, drawableArrM4420a3[0], drawableArrM4420a3[1], this.f63667f0, drawableArrM4420a3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f63667f0 = colorDrawable2;
                this.f63669g0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrM4420a3[2];
            Drawable drawable5 = this.f63667f0;
            if (drawable4 != drawable5) {
                this.f63671h0 = drawable4;
                C0872i.m4429j(this.f63662d, drawableArrM4420a3[0], drawableArrM4420a3[1], drawable5, drawableArrM4420a3[3]);
                return true;
            }
        } else if (this.f63667f0 != null) {
            Drawable[] drawableArrM4420a4 = C0872i.m4420a(this.f63662d);
            if (drawableArrM4420a4[2] == this.f63667f0) {
                C0872i.m4429j(this.f63662d, drawableArrM4420a4[0], drawableArrM4420a4[1], this.f63671h0, drawableArrM4420a4[3]);
            } else {
                z11 = z10;
            }
            this.f63667f0 = null;
            return z11;
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m61228n() {
        if (this.f63642J == null || this.f63643K == null) {
            return;
        }
        if (m61248x()) {
            this.f63642J.m966b0(this.f63662d.isFocused() ? ColorStateList.valueOf(this.f63677k0) : ColorStateList.valueOf(this.f63652T));
            this.f63643K.m966b0(ColorStateList.valueOf(this.f63652T));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: n0 */
    public void m61229n0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f63662d;
        if (editText == null || this.f63647O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C0612f0.m2537a(background)) {
            background = background.mutate();
        }
        if (m61212b0()) {
            background.setColorFilter(C0617i.m2579e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f63680m && (textView = this.f63684o) != null) {
            background.setColorFilter(C0617i.m2579e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            C15846a.m81047c(background);
            this.f63662d.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m61230o(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f63646N;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m61231o0() {
        C0762c1.m4027s0(this.f63662d, getEditTextBoxBackground());
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f63699v0.m60600H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f63660c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f63634B0 = false;
        boolean zM61235q0 = m61235q0();
        boolean zM61227m0 = m61227m0();
        if (zM61235q0 || zM61227m0) {
            this.f63662d.post(new Runnable() { // from class: com.google.android.material.textfield.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f63729a.f63662d.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f63662d;
        if (editText != null) {
            Rect rect = this.f63654V;
            C10392c.m60655a(this, editText, rect);
            m61217g0(rect);
            if (this.f63635C) {
                this.f63699v0.m60618a0(this.f63662d.getTextSize());
                int gravity = this.f63662d.getGravity();
                this.f63699v0.m60610S((gravity & (-113)) | 48);
                this.f63699v0.m60617Z(gravity);
                this.f63699v0.m60606O(m61236r(rect));
                this.f63699v0.m60614W(m61242u(rect));
                this.f63699v0.m60602J();
                if (!m61189B() || this.f63697u0) {
                    return;
                }
                m61206U();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f63634B0) {
            this.f63660c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f63634B0 = true;
        }
        m61243u0();
        this.f63660c.m61417x0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.f63708a);
        if (savedState.f63709b) {
            post(new RunnableC10486b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f63645M) {
            float fMo926a = this.f63644L.m1026r().mo926a(this.f63657a0);
            float fMo926a2 = this.f63644L.m1028t().mo926a(this.f63657a0);
            C0218l c0218lM1053m = C0218l.m1009a().m1065z(this.f63644L.m1027s()).m1050D(this.f63644L.m1025q()).m1057r(this.f63644L.m1020k()).m1061v(this.f63644L.m1018i()).m1047A(fMo926a2).m1051E(fMo926a).m1058s(this.f63644L.m1021l().mo926a(this.f63657a0)).m1062w(this.f63644L.m1019j().mo926a(this.f63657a0)).m1053m();
            this.f63645M = z10;
            setShapeAppearanceModel(c0218lM1053m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m61212b0()) {
            savedState.f63708a = getError();
        }
        savedState.f63709b = this.f63660c.m61354E();
        return savedState;
    }

    /* JADX INFO: renamed from: p */
    public final void m61232p() {
        int i10 = this.f63647O;
        if (i10 == 0) {
            this.f63638F = null;
            this.f63642J = null;
            this.f63643K = null;
            return;
        }
        if (i10 == 1) {
            this.f63638F = new C0214h(this.f63644L);
            this.f63642J = new C0214h();
            this.f63643K = new C0214h();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f63647O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f63635C || (this.f63638F instanceof C10503h)) {
                this.f63638F = new C0214h(this.f63644L);
            } else {
                this.f63638F = C10503h.m61310p0(this.f63644L);
            }
            this.f63642J = null;
            this.f63643K = null;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void m61233p0() {
        EditText editText = this.f63662d;
        if (editText == null || this.f63638F == null) {
            return;
        }
        if ((this.f63641I || editText.getBackground() == null) && this.f63647O != 0) {
            m61231o0();
            this.f63641I = true;
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m61234q() {
        return this.f63647O == 1 ? C16836a.m84146i(C16836a.m84142e(this, R$attr.colorSurface, 0), this.f63653U) : this.f63653U;
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m61235q0() {
        int iMax;
        if (this.f63662d == null || this.f63662d.getMeasuredHeight() >= (iMax = Math.max(this.f63660c.getMeasuredHeight(), this.f63658b.getMeasuredHeight()))) {
            return false;
        }
        this.f63662d.setMinimumHeight(iMax);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final Rect m61236r(Rect rect) {
        if (this.f63662d == null) {
            C11759a0.m64510a();
            return null;
        }
        Rect rect2 = this.f63655W;
        boolean zM60789h = C10412w.m60789h(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f63647O;
        if (i10 == 1) {
            rect2.left = m61195I(rect.left, zM60789h);
            rect2.top = rect.top + this.f63648P;
            rect2.right = m61196J(rect.right, zM60789h);
            return rect2;
        }
        int i11 = rect.left;
        if (i10 != 2) {
            rect2.left = m61195I(i11, zM60789h);
            rect2.top = getPaddingTop();
            rect2.right = m61196J(rect.right, zM60789h);
            return rect2;
        }
        rect2.left = i11 + this.f63662d.getPaddingLeft();
        rect2.top = rect.top - m61244v();
        rect2.right = rect.right - this.f63662d.getPaddingRight();
        return rect2;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m61237r0() {
        if (this.f63647O != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f63656a.getLayoutParams();
            int iM61244v = m61244v();
            if (iM61244v != layoutParams.topMargin) {
                layoutParams.topMargin = iM61244v;
                this.f63656a.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m61238s(Rect rect, Rect rect2, float f10) {
        return m61204S() ? (int) (rect2.top + f10) : rect.bottom - this.f63662d.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: s0 */
    public void m61239s0(boolean z10) {
        m61241t0(z10, false);
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f63653U != i10) {
            this.f63653U = i10;
            this.f63685o0 = i10;
            this.f63689q0 = i10;
            this.f63691r0 = i10;
            m61226m();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(C14715a.m76421b(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f63685o0 = defaultColor;
        this.f63653U = defaultColor;
        this.f63687p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f63689q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f63691r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m61226m();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f63647O) {
            return;
        }
        this.f63647O = i10;
        if (this.f63662d != null) {
            m61205T();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f63648P = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f63644L = this.f63644L.m1030v().m1064y(i10, this.f63644L.m1026r()).m1049C(i10, this.f63644L.m1028t()).m1056q(i10, this.f63644L.m1019j()).m1060u(i10, this.f63644L.m1021l()).m1053m();
        m61226m();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f63681m0 != i10) {
            this.f63681m0 = i10;
            m61251y0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f63677k0 = colorStateList.getDefaultColor();
            this.f63693s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f63679l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f63681m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f63681m0 != colorStateList.getDefaultColor()) {
            this.f63681m0 = colorStateList.getDefaultColor();
        }
        m61251y0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f63683n0 != colorStateList) {
            this.f63683n0 = colorStateList;
            m61251y0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f63650R = i10;
        m61251y0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f63651S = i10;
        m61251y0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f63676k != z10) {
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f63684o = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.f63659b0;
                if (typeface != null) {
                    this.f63684o.setTypeface(typeface);
                }
                this.f63684o.setMaxLines(1);
                this.f63674j.m61459e(this.f63684o, 2);
                C0842w.m4320d((ViewGroup.MarginLayoutParams) this.f63684o.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                m61223k0();
                m61218h0();
            } else {
                this.f63674j.m61442C(this.f63684o, 2);
                this.f63684o = null;
            }
            this.f63676k = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f63678l != i10) {
            if (i10 > 0) {
                this.f63678l = i10;
            } else {
                this.f63678l = -1;
            }
            if (this.f63676k) {
                m61218h0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f63686p != i10) {
            this.f63686p = i10;
            m61223k0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f63706z != colorStateList) {
            this.f63706z = colorStateList;
            m61223k0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f63688q != i10) {
            this.f63688q = i10;
            m61223k0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f63704y != colorStateList) {
            this.f63704y = colorStateList;
            m61223k0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f63631A != colorStateList) {
            this.f63631A = colorStateList;
            m61225l0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f63633B != colorStateList) {
            this.f63633B = colorStateList;
            if (m61202Q()) {
                m61225l0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f63673i0 = colorStateList;
        this.f63675j0 = colorStateList;
        if (this.f63662d != null) {
            m61239s0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        m61178W(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f63660c.m61363N(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f63660c.m61364O(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f63660c.m61365P(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f63660c.m61367R(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f63660c.m61369T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f63660c.m61370U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f63660c.m61371V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f63660c.m61372W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f63660c.m61373X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f63660c.m61374Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f63660c.m61375Z(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f63660c.m61376a0(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f63674j.m61440A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C10517v c10517v = this.f63674j;
        if (zIsEmpty) {
            c10517v.m61477w();
        } else {
            c10517v.m61456Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f63674j.m61444E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f63674j.m61445F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f63674j.m61446G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f63660c.m61377b0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f63660c.m61379d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f63660c.m61380e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f63660c.m61381f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f63660c.m61383g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f63674j.m61447H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f63674j.m61448I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f63701w0 != z10) {
            this.f63701w0 = z10;
            m61239s0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m61200O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m61200O()) {
                setHelperTextEnabled(true);
            }
            this.f63674j.m61457R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f63674j.m61451L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f63674j.m61450K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f63674j.m61449J(i10);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f63703x0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f63635C) {
            this.f63635C = z10;
            if (z10) {
                CharSequence hint = this.f63662d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f63636D)) {
                        setHint(hint);
                    }
                    this.f63662d.setHint((CharSequence) null);
                }
                this.f63637E = true;
            } else {
                this.f63637E = false;
                if (!TextUtils.isEmpty(this.f63636D) && TextUtils.isEmpty(this.f63662d.getHint())) {
                    this.f63662d.setHint(this.f63636D);
                }
                setHintInternal(null);
            }
            if (this.f63662d != null) {
                m61237r0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f63699v0.m60607P(i10);
        this.f63675j0 = this.f63699v0.m60642p();
        if (this.f63662d != null) {
            m61239s0(false);
            m61237r0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f63675j0 != colorStateList) {
            if (this.f63673i0 == null) {
                this.f63699v0.m60609R(colorStateList);
            }
            this.f63675j0 = colorStateList;
            if (this.f63662d != null) {
                m61239s0(false);
            }
        }
    }

    public void setLengthCounter(InterfaceC10489e interfaceC10489e) {
        this.f63682n = interfaceC10489e;
    }

    public void setMaxEms(int i10) {
        this.f63668g = i10;
        EditText editText = this.f63662d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f63672i = i10;
        EditText editText = this.f63662d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f63666f = i10;
        EditText editText = this.f63662d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f63670h = i10;
        EditText editText = this.f63662d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f63660c.m61387i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f63660c.m61391k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f63660c.m61395m0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f63660c.m61397n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f63660c.m61399o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f63694t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f63694t = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            C0762c1.m4037x0(this.f63694t, 2);
            C18368c c18368cM61188A = m61188A();
            this.f63700w = c18368cM61188A;
            c18368cM61188A.mo89260l0(67L);
            this.f63702x = m61188A();
            setPlaceholderTextAppearance(this.f63698v);
            setPlaceholderTextColor(this.f63696u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f63692s) {
                setPlaceholderTextEnabled(true);
            }
            this.f63690r = charSequence;
        }
        m61245v0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f63698v = i10;
        TextView textView = this.f63694t;
        if (textView != null) {
            C0872i.m4435p(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f63696u != colorStateList) {
            this.f63696u = colorStateList;
            TextView textView = this.f63694t;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f63658b.m61275n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f63658b.m61276o(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f63658b.m61277p(colorStateList);
    }

    public void setShapeAppearanceModel(C0218l c0218l) {
        C0214h c0214h = this.f63638F;
        if (c0214h == null || c0214h.m944E() == c0218l) {
            return;
        }
        this.f63644L = c0218l;
        m61226m();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f63658b.m61278q(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f63658b.m61281t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f63658b.m61282u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f63658b.m61283v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f63658b.m61284w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f63658b.m61285x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f63658b.m61286y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f63658b.m61287z(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f63660c.m61401p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f63660c.m61403q0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f63660c.m61405r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C10488d c10488d) {
        EditText editText = this.f63662d;
        if (editText != null) {
            C0762c1.m4019o0(editText, c10488d);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f63659b0) {
            this.f63659b0 = typeface;
            this.f63699v0.m60634i0(typeface);
            this.f63674j.m61453N(typeface);
            TextView textView = this.f63684o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final int m61240t(Rect rect, float f10) {
        return m61204S() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f63662d.getCompoundPaddingTop();
    }

    /* JADX INFO: renamed from: t0 */
    public final void m61241t0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f63662d;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f63662d;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f63673i0;
        if (colorStateList2 != null) {
            this.f63699v0.m60604M(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f63673i0;
            int colorForState = this.f63693s0;
            if (colorStateList3 != null) {
                colorForState = colorStateList3.getColorForState(new int[]{-16842910}, colorForState);
            }
            this.f63699v0.m60604M(ColorStateList.valueOf(colorForState));
        } else if (m61212b0()) {
            this.f63699v0.m60604M(this.f63674j.m61472r());
        } else if (this.f63680m && (textView = this.f63684o) != null) {
            this.f63699v0.m60604M(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f63675j0) != null) {
            this.f63699v0.m60609R(colorStateList);
        }
        if (z13 || !this.f63701w0 || (isEnabled() && z12)) {
            if (z11 || this.f63697u0) {
                m61252z(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f63697u0) {
            m61193F(z10);
        }
    }

    /* JADX INFO: renamed from: u */
    public final Rect m61242u(Rect rect) {
        if (this.f63662d == null) {
            C11759a0.m64510a();
            return null;
        }
        Rect rect2 = this.f63655W;
        float fM60649w = this.f63699v0.m60649w();
        rect2.left = rect.left + this.f63662d.getCompoundPaddingLeft();
        rect2.top = m61240t(rect, fM60649w);
        rect2.right = rect.right - this.f63662d.getCompoundPaddingRight();
        rect2.bottom = m61238s(rect, rect2, fM60649w);
        return rect2;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m61243u0() {
        EditText editText;
        if (this.f63694t == null || (editText = this.f63662d) == null) {
            return;
        }
        this.f63694t.setGravity(editText.getGravity());
        this.f63694t.setPadding(this.f63662d.getCompoundPaddingLeft(), this.f63662d.getCompoundPaddingTop(), this.f63662d.getCompoundPaddingRight(), this.f63662d.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: v */
    public final int m61244v() {
        float fM60643q;
        if (!this.f63635C) {
            return 0;
        }
        int i10 = this.f63647O;
        if (i10 == 0) {
            fM60643q = this.f63699v0.m60643q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fM60643q = this.f63699v0.m60643q() / 2.0f;
        }
        return (int) fM60643q;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m61245v0() {
        EditText editText = this.f63662d;
        m61247w0(editText == null ? null : editText.getText());
    }

    /* JADX INFO: renamed from: w */
    public final boolean m61246w() {
        return this.f63647O == 2 && m61248x();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m61247w0(Editable editable) {
        if (this.f63682n.mo61256a(editable) != 0 || this.f63697u0) {
            m61197L();
        } else {
            m61215e0();
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m61248x() {
        return this.f63649Q > -1 && this.f63652T != 0;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m61249x0(boolean z10, boolean z11) {
        int defaultColor = this.f63683n0.getDefaultColor();
        int colorForState = this.f63683n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f63683n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f63652T = colorForState2;
        } else if (z11) {
            this.f63652T = colorForState;
        } else {
            this.f63652T = defaultColor;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m61250y() {
        if (m61189B()) {
            ((C10503h) this.f63638F).m61313s0();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m61251y0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f63638F == null || this.f63647O == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f63662d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f63662d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f63652T = this.f63693s0;
        } else if (m61212b0()) {
            if (this.f63683n0 != null) {
                m61249x0(z11, z10);
            } else {
                this.f63652T = getErrorCurrentTextColors();
            }
        } else if (!this.f63680m || (textView = this.f63684o) == null) {
            if (z11) {
                this.f63652T = this.f63681m0;
            } else if (z10) {
                this.f63652T = this.f63679l0;
            } else {
                this.f63652T = this.f63677k0;
            }
        } else if (this.f63683n0 != null) {
            m61249x0(z11, z10);
        } else {
            this.f63652T = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m61225l0();
        }
        this.f63660c.m61358I();
        m61208X();
        if (this.f63647O == 2) {
            int i10 = this.f63649Q;
            if (z11 && isEnabled()) {
                this.f63649Q = this.f63651S;
            } else {
                this.f63649Q = this.f63650R;
            }
            if (this.f63649Q != i10) {
                m61207V();
            }
        }
        if (this.f63647O == 1) {
            if (!isEnabled()) {
                this.f63653U = this.f63687p0;
            } else if (z10 && !z11) {
                this.f63653U = this.f63691r0;
            } else if (z11) {
                this.f63653U = this.f63689q0;
            } else {
                this.f63653U = this.f63685o0;
            }
        }
        m61226m();
    }

    /* JADX INFO: renamed from: z */
    public final void m61252z(boolean z10) {
        ValueAnimator valueAnimator = this.f63705y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f63705y0.cancel();
        }
        if (z10 && this.f63703x0) {
            m61224l(1.0f);
        } else {
            this.f63699v0.m60622c0(1.0f);
        }
        this.f63697u0 = false;
        if (m61189B()) {
            m61206U();
        }
        m61245v0();
        this.f63658b.m61273l(false);
        this.f63660c.m61357H(false);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f63660c.m61366Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f63660c.m61368S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f63660c.m61378c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f63660c.m61389j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f63660c.m61393l0(drawable);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f63635C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f63658b.m61279r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f63658b.m61280s(drawable);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10484a();

        /* JADX INFO: renamed from: a */
        public CharSequence f63708a;

        /* JADX INFO: renamed from: b */
        public boolean f63709b;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$SavedState$a */
        public class C10484a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f63708a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f63709b = parcel.readInt() == 1;
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f63708a) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f63708a, parcel, i10);
            parcel.writeInt(this.f63709b ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }
}
