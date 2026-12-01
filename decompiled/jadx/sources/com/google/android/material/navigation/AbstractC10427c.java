package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.appcompat.widget.C0601b1;
import androidx.core.view.C0762c1;
import androidx.core.view.C0811o0;
import androidx.core.widget.C0872i;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$string;
import com.google.android.material.badge.C10280a;
import com.google.android.material.badge.C10281b;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p402j1.C14715a;
import p470m1.C15846a;
import p646u1.C18939t;
import p681vf.C19501i;
import p731xf.C20156c;
import p757yf.C20665b;

/* JADX INFO: renamed from: com.google.android.material.navigation.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10427c extends FrameLayout implements InterfaceC0541j.a {

    /* JADX INFO: renamed from: G */
    public static final int[] f63273G = {R.attr.state_checked};

    /* JADX INFO: renamed from: H */
    public static final d f63274H;

    /* JADX INFO: renamed from: I */
    public static final d f63275I;

    /* JADX INFO: renamed from: A */
    public boolean f63276A;

    /* JADX INFO: renamed from: B */
    public int f63277B;

    /* JADX INFO: renamed from: C */
    public int f63278C;

    /* JADX INFO: renamed from: D */
    public boolean f63279D;

    /* JADX INFO: renamed from: E */
    public int f63280E;

    /* JADX INFO: renamed from: F */
    public C10280a f63281F;

    /* JADX INFO: renamed from: a */
    public boolean f63282a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f63283b;

    /* JADX INFO: renamed from: c */
    public Drawable f63284c;

    /* JADX INFO: renamed from: d */
    public int f63285d;

    /* JADX INFO: renamed from: e */
    public int f63286e;

    /* JADX INFO: renamed from: f */
    public int f63287f;

    /* JADX INFO: renamed from: g */
    public float f63288g;

    /* JADX INFO: renamed from: h */
    public float f63289h;

    /* JADX INFO: renamed from: i */
    public float f63290i;

    /* JADX INFO: renamed from: j */
    public int f63291j;

    /* JADX INFO: renamed from: k */
    public boolean f63292k;

    /* JADX INFO: renamed from: l */
    public final FrameLayout f63293l;

    /* JADX INFO: renamed from: m */
    public final View f63294m;

    /* JADX INFO: renamed from: n */
    public final ImageView f63295n;

    /* JADX INFO: renamed from: o */
    public final ViewGroup f63296o;

    /* JADX INFO: renamed from: p */
    public final TextView f63297p;

    /* JADX INFO: renamed from: q */
    public final TextView f63298q;

    /* JADX INFO: renamed from: r */
    public int f63299r;

    /* JADX INFO: renamed from: s */
    public int f63300s;

    /* JADX INFO: renamed from: t */
    public C0538g f63301t;

    /* JADX INFO: renamed from: u */
    public ColorStateList f63302u;

    /* JADX INFO: renamed from: v */
    public Drawable f63303v;

    /* JADX INFO: renamed from: w */
    public Drawable f63304w;

    /* JADX INFO: renamed from: x */
    public ValueAnimator f63305x;

    /* JADX INFO: renamed from: y */
    public d f63306y;

    /* JADX INFO: renamed from: z */
    public float f63307z;

    /* JADX INFO: renamed from: com.google.android.material.navigation.c$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (AbstractC10427c.this.f63295n.getVisibility() == 0) {
                AbstractC10427c abstractC10427c = AbstractC10427c.this;
                abstractC10427c.m60855w(abstractC10427c.f63295n);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.c$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f63309a;

        public b(int i10) {
            this.f63309a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC10427c.this.m60856x(this.f63309a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.c$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f63311a;

        public c(float f10) {
            this.f63311a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AbstractC10427c.this.m60852q(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f63311a);
        }
    }

    static {
        a aVar = null;
        f63274H = new d(aVar);
        f63275I = new e(aVar);
    }

    public AbstractC10427c(Context context) {
        super(context);
        this.f63282a = false;
        this.f63299r = -1;
        this.f63300s = 0;
        this.f63306y = f63274H;
        this.f63307z = LlmConfig.TEMPERATURE_MIN;
        this.f63276A = false;
        this.f63277B = 0;
        this.f63278C = 0;
        this.f63279D = false;
        this.f63280E = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f63293l = (FrameLayout) findViewById(R$id.navigation_bar_item_icon_container);
        this.f63294m = findViewById(R$id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(R$id.navigation_bar_item_icon_view);
        this.f63295n = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.navigation_bar_item_labels_group);
        this.f63296o = viewGroup;
        TextView textView = (TextView) findViewById(R$id.navigation_bar_item_small_label_view);
        this.f63297p = textView;
        TextView textView2 = (TextView) findViewById(R$id.navigation_bar_item_large_label_view);
        this.f63298q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f63285d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f63286e = viewGroup.getPaddingBottom();
        this.f63287f = getResources().getDimensionPixelSize(R$dimen.m3_navigation_item_active_indicator_label_padding);
        C0762c1.m4037x0(textView, 2);
        C0762c1.m4037x0(textView2, 2);
        setFocusable(true);
        m60843g(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f63293l;
        return frameLayout != null ? frameLayout : this.f63295n;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof AbstractC10427c) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        C10280a c10280a = this.f63281F;
        int minimumWidth = c10280a == null ? 0 : c10280a.getMinimumWidth() - this.f63281F.m59686l();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f63295n.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    /* JADX INFO: renamed from: i */
    public static Drawable m60838i(ColorStateList colorStateList) {
        return new RippleDrawable(C20665b.m97266a(colorStateList), null, null);
    }

    /* JADX INFO: renamed from: r */
    public static void m60839r(TextView textView, int i10) {
        C0872i.m4435p(textView, i10);
        int iM95369i = C20156c.m95369i(textView.getContext(), i10, 0);
        if (iM95369i != 0) {
            textView.setTextSize(0, iM95369i);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m60840s(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    /* JADX INFO: renamed from: t */
    public static void m60841t(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: z */
    public static void m60842z(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: d */
    public void mo2075d(C0538g c0538g, int i10) {
        this.f63301t = c0538g;
        setCheckable(c0538g.isCheckable());
        setChecked(c0538g.isChecked());
        setEnabled(c0538g.isEnabled());
        setIcon(c0538g.getIcon());
        setTitle(c0538g.getTitle());
        setId(c0538g.getItemId());
        if (!TextUtils.isEmpty(c0538g.getContentDescription())) {
            setContentDescription(c0538g.getContentDescription());
        }
        C0601b1.m2515a(this, !TextUtils.isEmpty(c0538g.getTooltipText()) ? c0538g.getTooltipText() : c0538g.getTitle());
        setVisibility(c0538g.isVisible() ? 0 : 8);
        this.f63282a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f63293l;
        if (frameLayout != null && this.f63276A) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: e */
    public boolean mo2076e() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m60843g(float f10, float f11) {
        this.f63288g = f10 - f11;
        this.f63289h = (f11 * 1.0f) / f10;
        this.f63290i = (f10 * 1.0f) / f11;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f63294m;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public C10280a getBadge() {
        return this.f63281F;
    }

    public int getItemBackgroundResId() {
        return R$drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    public C0538g getItemData() {
        return this.f63301t;
    }

    public int getItemDefaultMarginResId() {
        return R$dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f63299r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f63296o.getLayoutParams();
        return getSuggestedIconHeight() + (this.f63296o.getVisibility() == 0 ? this.f63287f : 0) + layoutParams.topMargin + this.f63296o.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f63296o.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f63296o.getMeasuredWidth() + layoutParams.rightMargin);
    }

    /* JADX INFO: renamed from: h */
    public void m60844h() {
        m60851p();
        this.f63301t = null;
        this.f63307z = LlmConfig.TEMPERATURE_MIN;
        this.f63282a = false;
    }

    /* JADX INFO: renamed from: j */
    public final FrameLayout m60845j(View view) {
        ImageView imageView = this.f63295n;
        if (view == imageView && C10281b.f62346a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m60846k() {
        return this.f63281F != null;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m60847l() {
        return this.f63279D && this.f63291j == 2;
    }

    /* JADX INFO: renamed from: m */
    public final void m60848m(float f10) {
        if (!this.f63276A || !this.f63282a || !C0762c1.m3982S(this)) {
            m60852q(f10, f10);
            return;
        }
        ValueAnimator valueAnimator = this.f63305x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f63305x = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f63307z, f10);
        this.f63305x = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new c(f10));
        this.f63305x.setInterpolator(C19501i.m93684g(getContext(), R$attr.motionEasingEmphasizedInterpolator, C13670a.f76474b));
        this.f63305x.setDuration(C19501i.m93683f(getContext(), R$attr.motionDurationLong2, getResources().getInteger(R$integer.material_motion_duration_long_1)));
        this.f63305x.start();
    }

    /* JADX INFO: renamed from: n */
    public final void m60849n() {
        C0538g c0538g = this.f63301t;
        if (c0538g != null) {
            setChecked(c0538g.isChecked());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m60850o() {
        Drawable drawableM60838i = this.f63284c;
        RippleDrawable rippleDrawable = null;
        boolean z10 = true;
        if (this.f63283b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f63276A && getActiveIndicatorDrawable() != null && this.f63293l != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(C20665b.m97269d(this.f63283b), null, activeIndicatorDrawable);
                z10 = false;
            } else if (drawableM60838i == null) {
                drawableM60838i = m60838i(this.f63283b);
            }
        }
        FrameLayout frameLayout = this.f63293l;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.f63293l.setForeground(rippleDrawable);
        }
        C0762c1.m4027s0(this, drawableM60838i);
        setDefaultFocusHighlightEnabled(z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        C0538g c0538g = this.f63301t;
        if (c0538g != null && c0538g.isCheckable() && this.f63301t.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f63273G);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C10280a c10280a = this.f63281F;
        if (c10280a != null && c10280a.isVisible()) {
            CharSequence title = this.f63301t.getTitle();
            if (!TextUtils.isEmpty(this.f63301t.getContentDescription())) {
                title = this.f63301t.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f63281F.m59683i()));
        }
        C18939t c18939tM91935J0 = C18939t.m91935J0(accessibilityNodeInfo);
        c18939tM91935J0.m91991j0(C18939t.f.m92037a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            c18939tM91935J0.m91987h0(false);
            c18939tM91935J0.m91972Z(C18939t.a.f96177i);
        }
        c18939tM91935J0.m92018x0(getResources().getString(R$string.item_view_role_description));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new b(i10));
    }

    /* JADX INFO: renamed from: p */
    public void m60851p() {
        m60854v(this.f63295n);
    }

    /* JADX INFO: renamed from: q */
    public final void m60852q(float f10, float f11) {
        View view = this.f63294m;
        if (view != null) {
            this.f63306y.m60861d(f10, f11, view);
        }
        this.f63307z = f10;
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f63294m;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m60850o();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f63276A = z10;
        m60850o();
        View view = this.f63294m;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.f63278C = i10;
        m60856x(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.f63287f != i10) {
            this.f63287f = i10;
            m60849n();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.f63280E = i10;
        m60856x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f63279D = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f63277B = i10;
        m60856x(getWidth());
    }

    public void setBadge(C10280a c10280a) {
        if (this.f63281F == c10280a) {
            return;
        }
        if (m60846k() && this.f63295n != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            m60854v(this.f63295n);
        }
        this.f63281F = c10280a;
        ImageView imageView = this.f63295n;
        if (imageView != null) {
            m60853u(imageView);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    public void setChecked(boolean z10) {
        TextView textView = this.f63298q;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f63298q;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f63297p;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f63297p;
        textView4.setPivotY(textView4.getBaseline());
        m60848m(z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN);
        int i10 = this.f63291j;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    m60841t(getIconOrContainer(), this.f63285d, 49);
                    m60842z(this.f63296o, this.f63286e);
                    this.f63298q.setVisibility(0);
                } else {
                    m60841t(getIconOrContainer(), this.f63285d, 17);
                    m60842z(this.f63296o, 0);
                    this.f63298q.setVisibility(4);
                }
                this.f63297p.setVisibility(4);
            } else if (i10 == 1) {
                m60842z(this.f63296o, this.f63286e);
                if (z10) {
                    m60841t(getIconOrContainer(), (int) (this.f63285d + this.f63288g), 49);
                    m60840s(this.f63298q, 1.0f, 1.0f, 0);
                    TextView textView5 = this.f63297p;
                    float f10 = this.f63289h;
                    m60840s(textView5, f10, f10, 4);
                } else {
                    m60841t(getIconOrContainer(), this.f63285d, 49);
                    TextView textView6 = this.f63298q;
                    float f11 = this.f63290i;
                    m60840s(textView6, f11, f11, 4);
                    m60840s(this.f63297p, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                m60841t(getIconOrContainer(), this.f63285d, 17);
                this.f63298q.setVisibility(8);
                this.f63297p.setVisibility(8);
            }
        } else if (this.f63292k) {
            if (z10) {
                m60841t(getIconOrContainer(), this.f63285d, 49);
                m60842z(this.f63296o, this.f63286e);
                this.f63298q.setVisibility(0);
            } else {
                m60841t(getIconOrContainer(), this.f63285d, 17);
                m60842z(this.f63296o, 0);
                this.f63298q.setVisibility(4);
            }
            this.f63297p.setVisibility(4);
        } else {
            m60842z(this.f63296o, this.f63286e);
            if (z10) {
                m60841t(getIconOrContainer(), (int) (this.f63285d + this.f63288g), 49);
                m60840s(this.f63298q, 1.0f, 1.0f, 0);
                TextView textView7 = this.f63297p;
                float f12 = this.f63289h;
                m60840s(textView7, f12, f12, 4);
            } else {
                m60841t(getIconOrContainer(), this.f63285d, 49);
                TextView textView8 = this.f63298q;
                float f13 = this.f63290i;
                m60840s(textView8, f13, f13, 4);
                m60840s(this.f63297p, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f63297p.setEnabled(z10);
        this.f63298q.setEnabled(z10);
        this.f63295n.setEnabled(z10);
        if (z10) {
            C0762c1.m3959D0(this, C0811o0.m4235b(getContext(), 1002));
        } else {
            C0762c1.m3959D0(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f63303v) {
            return;
        }
        this.f63303v = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C15846a.m81062r(drawable).mutate();
            this.f63304w = drawable;
            ColorStateList colorStateList = this.f63302u;
            if (colorStateList != null) {
                C15846a.m81059o(drawable, colorStateList);
            }
        }
        this.f63295n.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f63295n.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f63295n.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f63302u = colorStateList;
        if (this.f63301t == null || (drawable = this.f63304w) == null) {
            return;
        }
        C15846a.m81059o(drawable, colorStateList);
        this.f63304w.invalidateSelf();
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f63284c = drawable;
        m60850o();
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f63286e != i10) {
            this.f63286e = i10;
            m60849n();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f63285d != i10) {
            this.f63285d = i10;
            m60849n();
        }
    }

    public void setItemPosition(int i10) {
        this.f63299r = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f63283b = colorStateList;
        m60850o();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f63291j != i10) {
            this.f63291j = i10;
            m60857y();
            m60856x(getWidth());
            m60849n();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f63292k != z10) {
            this.f63292k = z10;
            m60849n();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.f63300s = i10;
        m60839r(this.f63298q, i10);
        m60843g(this.f63297p.getTextSize(), this.f63298q.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f63300s);
        TextView textView = this.f63298q;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i10) {
        m60839r(this.f63297p, i10);
        m60843g(this.f63297p.getTextSize(), this.f63298q.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f63297p.setTextColor(colorStateList);
            this.f63298q.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f63297p.setText(charSequence);
        this.f63298q.setText(charSequence);
        C0538g c0538g = this.f63301t;
        if (c0538g == null || TextUtils.isEmpty(c0538g.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0538g c0538g2 = this.f63301t;
        if (c0538g2 != null && !TextUtils.isEmpty(c0538g2.getTooltipText())) {
            charSequence = this.f63301t.getTooltipText();
        }
        C0601b1.m2515a(this, charSequence);
    }

    /* JADX INFO: renamed from: u */
    public final void m60853u(View view) {
        if (m60846k() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C10281b.m59701a(this.f63281F, view, m60845j(view));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m60854v(View view) {
        if (m60846k()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C10281b.m59704d(this.f63281F, view);
            }
            this.f63281F = null;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m60855w(View view) {
        if (m60846k()) {
            C10281b.m59705e(this.f63281F, view, m60845j(view));
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m60856x(int i10) {
        if (this.f63294m == null || i10 <= 0) {
            return;
        }
        int iMin = Math.min(this.f63277B, i10 - (this.f63280E * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f63294m.getLayoutParams();
        layoutParams.height = m60847l() ? iMin : this.f63278C;
        layoutParams.width = iMin;
        this.f63294m.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: y */
    public final void m60857y() {
        if (m60847l()) {
            this.f63306y = f63275I;
        } else {
            this.f63306y = f63274H;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.c$d */
    public static class d {
        public d() {
        }

        /* JADX INFO: renamed from: a */
        public float m60858a(float f10, float f11) {
            return C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, 1.0f, f11 == LlmConfig.TEMPERATURE_MIN ? 0.8f : 0.0f, f11 == LlmConfig.TEMPERATURE_MIN ? 1.0f : 0.2f, f10);
        }

        /* JADX INFO: renamed from: b */
        public float m60859b(float f10, float f11) {
            return C13670a.m72986a(0.4f, 1.0f, f10);
        }

        /* JADX INFO: renamed from: c */
        public float mo60860c(float f10, float f11) {
            return 1.0f;
        }

        /* JADX INFO: renamed from: d */
        public void m60861d(float f10, float f11, View view) {
            view.setScaleX(m60859b(f10, f11));
            view.setScaleY(mo60860c(f10, f11));
            view.setAlpha(m60858a(f10, f11));
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.c$e */
    public static class e extends d {
        public e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.AbstractC10427c.d
        /* JADX INFO: renamed from: c */
        public float mo60860c(float f10, float f11) {
            return m60859b(f10, f11);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : C14715a.m76423d(getContext(), i10));
    }
}
