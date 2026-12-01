package com.google.android.material.tabs;

import ag.C0214h;
import ag.C0215i;
import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C0601b1;
import androidx.core.view.C0762c1;
import androidx.core.view.C0811o0;
import androidx.core.view.C0842w;
import androidx.core.widget.C0872i;
import androidx.viewpager.widget.AbstractC1259a;
import androidx.viewpager.widget.ViewPager;
import cg.C2194a;
import cg.C2195b;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.badge.C10280a;
import com.google.android.material.badge.C10281b;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p333ff.C13670a;
import p355h.C14083a;
import p470m1.C15846a;
import p490n6.C16412h0;
import p579qf.C17664d;
import p614rp.C18248r0;
import p630t1.C18592f;
import p630t1.C18593g;
import p630t1.InterfaceC18591e;
import p646u1.C18939t;
import p681vf.C19501i;
import p731xf.C20156c;
import p757yf.C20665b;

/* JADX INFO: loaded from: classes4.dex */
@ViewPager.InterfaceC1249e
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: a0 */
    public static final int f63523a0 = R$style.Widget_Design_TabLayout;

    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC18591e<C10478g> f63524b0 = new C18593g(16);

    /* JADX INFO: renamed from: A */
    public int f63525A;

    /* JADX INFO: renamed from: B */
    public int f63526B;

    /* JADX INFO: renamed from: C */
    public int f63527C;

    /* JADX INFO: renamed from: D */
    public int f63528D;

    /* JADX INFO: renamed from: E */
    public boolean f63529E;

    /* JADX INFO: renamed from: F */
    public boolean f63530F;

    /* JADX INFO: renamed from: G */
    public int f63531G;

    /* JADX INFO: renamed from: H */
    public int f63532H;

    /* JADX INFO: renamed from: I */
    public boolean f63533I;

    /* JADX INFO: renamed from: J */
    public C10482a f63534J;

    /* JADX INFO: renamed from: K */
    public final TimeInterpolator f63535K;

    /* JADX INFO: renamed from: L */
    public InterfaceC10474c f63536L;

    /* JADX INFO: renamed from: M */
    public final ArrayList<InterfaceC10474c> f63537M;

    /* JADX INFO: renamed from: N */
    public InterfaceC10474c f63538N;

    /* JADX INFO: renamed from: O */
    public ValueAnimator f63539O;

    /* JADX INFO: renamed from: P */
    public ViewPager f63540P;

    /* JADX INFO: renamed from: Q */
    public AbstractC1259a f63541Q;

    /* JADX INFO: renamed from: R */
    public DataSetObserver f63542R;

    /* JADX INFO: renamed from: S */
    public C10479h f63543S;

    /* JADX INFO: renamed from: T */
    public C10473b f63544T;

    /* JADX INFO: renamed from: U */
    public boolean f63545U;

    /* JADX INFO: renamed from: V */
    public int f63546V;

    /* JADX INFO: renamed from: W */
    public final InterfaceC18591e<C10480i> f63547W;

    /* JADX INFO: renamed from: a */
    public int f63548a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<C10478g> f63549b;

    /* JADX INFO: renamed from: c */
    public C10478g f63550c;

    /* JADX INFO: renamed from: d */
    public final C10477f f63551d;

    /* JADX INFO: renamed from: e */
    public int f63552e;

    /* JADX INFO: renamed from: f */
    public int f63553f;

    /* JADX INFO: renamed from: g */
    public int f63554g;

    /* JADX INFO: renamed from: h */
    public int f63555h;

    /* JADX INFO: renamed from: i */
    public final int f63556i;

    /* JADX INFO: renamed from: j */
    public final int f63557j;

    /* JADX INFO: renamed from: k */
    public int f63558k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f63559l;

    /* JADX INFO: renamed from: m */
    public ColorStateList f63560m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f63561n;

    /* JADX INFO: renamed from: o */
    public Drawable f63562o;

    /* JADX INFO: renamed from: p */
    public int f63563p;

    /* JADX INFO: renamed from: q */
    public PorterDuff.Mode f63564q;

    /* JADX INFO: renamed from: r */
    public float f63565r;

    /* JADX INFO: renamed from: s */
    public float f63566s;

    /* JADX INFO: renamed from: t */
    public float f63567t;

    /* JADX INFO: renamed from: u */
    public final int f63568u;

    /* JADX INFO: renamed from: v */
    public int f63569v;

    /* JADX INFO: renamed from: w */
    public final int f63570w;

    /* JADX INFO: renamed from: x */
    public final int f63571x;

    /* JADX INFO: renamed from: y */
    public final int f63572y;

    /* JADX INFO: renamed from: z */
    public int f63573z;

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$a */
    public class C10472a implements ValueAnimator.AnimatorUpdateListener {
        public C10472a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$b */
    public class C10473b implements ViewPager.InterfaceC1253i {

        /* JADX INFO: renamed from: a */
        public boolean f63575a;

        public C10473b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1253i
        /* JADX INFO: renamed from: a */
        public void mo6719a(ViewPager viewPager, AbstractC1259a abstractC1259a, AbstractC1259a abstractC1259a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f63540P == viewPager) {
                tabLayout.m61080L(abstractC1259a2, this.f63575a);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m61109b(boolean z10) {
            this.f63575a = z10;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$c */
    @Deprecated
    public interface InterfaceC10474c<T extends C10478g> {
        /* JADX INFO: renamed from: a */
        void mo61110a(T t10);

        /* JADX INFO: renamed from: b */
        void mo61111b(T t10);

        /* JADX INFO: renamed from: c */
        void mo61112c(T t10);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$d */
    public interface InterfaceC10475d extends InterfaceC10474c<C10478g> {
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$e */
    public class C10476e extends DataSetObserver {
        public C10476e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m61073E();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m61073E();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$f */
    public class C10477f extends LinearLayout {

        /* JADX INFO: renamed from: a */
        public ValueAnimator f63578a;

        /* JADX INFO: renamed from: b */
        public int f63579b;

        /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$f$a */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ View f63581a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f63582b;

            public a(View view, View view2) {
                this.f63581a = view;
                this.f63582b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C10477f.this.m61122j(this.f63581a, this.f63582b, valueAnimator.getAnimatedFraction());
            }
        }

        public C10477f(Context context) {
            super(context);
            this.f63579b = -1;
            setWillNotDraw(false);
        }

        /* JADX INFO: renamed from: c */
        public void m61115c(int i10, int i11) {
            ValueAnimator valueAnimator = this.f63578a;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f63548a != i10) {
                this.f63578a.cancel();
            }
            m61123k(true, i10, i11);
        }

        /* JADX INFO: renamed from: d */
        public boolean m61116d() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f63562o.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f63562o.getIntrinsicHeight();
            }
            int i10 = TabLayout.this.f63527C;
            if (i10 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i10 != 1) {
                height = 0;
                if (i10 != 2) {
                    iHeight = i10 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f63562o.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f63562o.getBounds();
                TabLayout.this.f63562o.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.f63562o.draw(canvas);
            }
            super.draw(canvas);
        }

        /* JADX INFO: renamed from: e */
        public final void m61117e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f63548a == -1) {
                tabLayout.f63548a = tabLayout.getSelectedTabPosition();
            }
            m61118f(TabLayout.this.f63548a);
        }

        /* JADX INFO: renamed from: f */
        public final void m61118f(int i10) {
            if (TabLayout.this.f63546V == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i10);
                C10482a c10482a = TabLayout.this.f63534J;
                TabLayout tabLayout = TabLayout.this;
                c10482a.m61170c(tabLayout, childAt, tabLayout.f63562o);
                TabLayout.this.f63548a = i10;
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m61119g() {
            m61118f(TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: renamed from: h */
        public void m61120h(int i10, float f10) {
            TabLayout.this.f63548a = Math.round(i10 + f10);
            ValueAnimator valueAnimator = this.f63578a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f63578a.cancel();
            }
            m61122j(getChildAt(i10), getChildAt(i10 + 1), f10);
        }

        /* JADX INFO: renamed from: i */
        public void m61121i(int i10) {
            Rect bounds = TabLayout.this.f63562o.getBounds();
            TabLayout.this.f63562o.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        /* JADX INFO: renamed from: j */
        public final void m61122j(View view, View view2, float f10) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f63562o;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f63562o.getBounds().bottom);
            } else {
                C10482a c10482a = TabLayout.this.f63534J;
                TabLayout tabLayout = TabLayout.this;
                c10482a.mo9297d(tabLayout, view, view2, f10, tabLayout.f63562o);
            }
            C0762c1.m4001f0(this);
        }

        /* JADX INFO: renamed from: k */
        public final void m61123k(boolean z10, int i10, int i11) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f63548a == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                m61119g();
                return;
            }
            TabLayout.this.f63548a = i10;
            a aVar = new a(childAt, childAt2);
            if (!z10) {
                this.f63578a.removeAllUpdateListeners();
                this.f63578a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f63578a = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.f63535K);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(LlmConfig.TEMPERATURE_MIN, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f63578a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m61117e();
            } else {
                m61123k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.f63525A == 1 || tabLayout.f63528D == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) C10412w.m60784c(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != LlmConfig.TEMPERATURE_MIN) {
                            layoutParams.width = iMax;
                            layoutParams.weight = LlmConfig.TEMPERATURE_MIN;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f63525A = 0;
                    tabLayout2.m61088T(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$g */
    public static class C10478g {

        /* JADX INFO: renamed from: a */
        public Object f63584a;

        /* JADX INFO: renamed from: b */
        public Drawable f63585b;

        /* JADX INFO: renamed from: c */
        public CharSequence f63586c;

        /* JADX INFO: renamed from: d */
        public CharSequence f63587d;

        /* JADX INFO: renamed from: f */
        public View f63589f;

        /* JADX INFO: renamed from: h */
        public TabLayout f63591h;

        /* JADX INFO: renamed from: i */
        public C10480i f63592i;

        /* JADX INFO: renamed from: e */
        public int f63588e = -1;

        /* JADX INFO: renamed from: g */
        public int f63590g = 1;

        /* JADX INFO: renamed from: j */
        public int f63593j = -1;

        /* JADX INFO: renamed from: e */
        public View m61128e() {
            return this.f63589f;
        }

        /* JADX INFO: renamed from: f */
        public Drawable m61129f() {
            return this.f63585b;
        }

        /* JADX INFO: renamed from: g */
        public int m61130g() {
            return this.f63588e;
        }

        /* JADX INFO: renamed from: h */
        public int m61131h() {
            return this.f63590g;
        }

        /* JADX INFO: renamed from: i */
        public CharSequence m61132i() {
            return this.f63586c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m61133j() {
            TabLayout tabLayout = this.f63591h;
            if (tabLayout != null) {
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                return selectedTabPosition != -1 && selectedTabPosition == this.f63588e;
            }
            C16412h0.m82600a("Tab not attached to a TabLayout");
            return false;
        }

        /* JADX INFO: renamed from: k */
        public void m61134k() {
            this.f63591h = null;
            this.f63592i = null;
            this.f63584a = null;
            this.f63585b = null;
            this.f63593j = -1;
            this.f63586c = null;
            this.f63587d = null;
            this.f63588e = -1;
            this.f63589f = null;
        }

        /* JADX INFO: renamed from: l */
        public void m61135l() {
            TabLayout tabLayout = this.f63591h;
            if (tabLayout != null) {
                tabLayout.m61078J(this);
            } else {
                C16412h0.m82600a("Tab not attached to a TabLayout");
            }
        }

        /* JADX INFO: renamed from: m */
        public C10478g m61136m(CharSequence charSequence) {
            this.f63587d = charSequence;
            m61142s();
            return this;
        }

        /* JADX INFO: renamed from: n */
        public C10478g m61137n(int i10) {
            return m61138o(LayoutInflater.from(this.f63592i.getContext()).inflate(i10, (ViewGroup) this.f63592i, false));
        }

        /* JADX INFO: renamed from: o */
        public C10478g m61138o(View view) {
            this.f63589f = view;
            m61142s();
            return this;
        }

        /* JADX INFO: renamed from: p */
        public C10478g m61139p(Drawable drawable) {
            this.f63585b = drawable;
            TabLayout tabLayout = this.f63591h;
            if (tabLayout.f63525A == 1 || tabLayout.f63528D == 2) {
                tabLayout.m61088T(true);
            }
            m61142s();
            if (C10281b.f62346a && this.f63592i.m61155l() && this.f63592i.f63601e.isVisible()) {
                this.f63592i.invalidate();
            }
            return this;
        }

        /* JADX INFO: renamed from: q */
        public void m61140q(int i10) {
            this.f63588e = i10;
        }

        /* JADX INFO: renamed from: r */
        public C10478g m61141r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f63587d) && !TextUtils.isEmpty(charSequence)) {
                this.f63592i.setContentDescription(charSequence);
            }
            this.f63586c = charSequence;
            m61142s();
            return this;
        }

        /* JADX INFO: renamed from: s */
        public void m61142s() {
            C10480i c10480i = this.f63592i;
            if (c10480i != null) {
                c10480i.m61163t();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$h */
    public static class C10479h implements ViewPager.InterfaceC1254j {

        /* JADX INFO: renamed from: a */
        public final WeakReference<TabLayout> f63594a;

        /* JADX INFO: renamed from: b */
        public int f63595b;

        /* JADX INFO: renamed from: c */
        public int f63596c;

        public C10479h(TabLayout tabLayout) {
            this.f63594a = new WeakReference<>(tabLayout);
        }

        /* JADX INFO: renamed from: a */
        public void m61143a() {
            this.f63596c = 0;
            this.f63595b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrollStateChanged(int i10) {
            this.f63595b = this.f63596c;
            this.f63596c = i10;
            TabLayout tabLayout = this.f63594a.get();
            if (tabLayout != null) {
                tabLayout.m61089U(this.f63596c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrolled(int i10, float f10, int i11) {
            TabLayout tabLayout = this.f63594a.get();
            if (tabLayout != null) {
                int i12 = this.f63596c;
                boolean z10 = true;
                if (i12 == 2 && this.f63595b != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.f63595b == 0) {
                    z10 = false;
                }
                tabLayout.m61083O(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
            TabLayout tabLayout = this.f63594a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f63596c;
            tabLayout.m61079K(tabLayout.getTabAt(i10), i11 == 0 || (i11 == 2 && this.f63595b == 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$i */
    public final class C10480i extends LinearLayout {

        /* JADX INFO: renamed from: a */
        public C10478g f63597a;

        /* JADX INFO: renamed from: b */
        public TextView f63598b;

        /* JADX INFO: renamed from: c */
        public ImageView f63599c;

        /* JADX INFO: renamed from: d */
        public View f63600d;

        /* JADX INFO: renamed from: e */
        public C10280a f63601e;

        /* JADX INFO: renamed from: f */
        public View f63602f;

        /* JADX INFO: renamed from: g */
        public TextView f63603g;

        /* JADX INFO: renamed from: h */
        public ImageView f63604h;

        /* JADX INFO: renamed from: i */
        public Drawable f63605i;

        /* JADX INFO: renamed from: j */
        public int f63606j;

        /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$i$a */
        public class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ View f63608a;

            public a(View view) {
                this.f63608a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (this.f63608a.getVisibility() == 0) {
                    C10480i.this.m61162s(this.f63608a);
                }
            }
        }

        public C10480i(Context context) {
            super(context);
            this.f63606j = 2;
            m61164u(context);
            C0762c1.m3957C0(this, TabLayout.this.f63552e, TabLayout.this.f63553f, TabLayout.this.f63554g, TabLayout.this.f63555h);
            setGravity(17);
            setOrientation(!TabLayout.this.f63529E ? 1 : 0);
            setClickable(true);
            C0762c1.m3959D0(this, C0811o0.m4235b(getContext(), 1002));
        }

        private C10280a getBadge() {
            return this.f63601e;
        }

        private C10280a getOrCreateBadge() {
            if (this.f63601e == null) {
                this.f63601e = C10280a.m59657d(getContext());
            }
            m61161r();
            C10280a c10280a = this.f63601e;
            if (c10280a != null) {
                return c10280a;
            }
            C18248r0.m88772a("Unable to create badge");
            return null;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f63605i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f63605i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m61149f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        /* JADX INFO: renamed from: g */
        public final float m61150g(Layout layout, int i10, float f10) {
            return layout.getLineWidth(i10) * (f10 / layout.getPaint().getTextSize());
        }

        public int getContentHeight() {
            View[] viewArr = {this.f63598b, this.f63599c, this.f63602f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f63598b, this.f63599c, this.f63602f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public C10478g getTab() {
            return this.f63597a;
        }

        /* JADX INFO: renamed from: h */
        public final void m61151h(boolean z10) {
            setClipChildren(z10);
            setClipToPadding(z10);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z10);
                viewGroup.setClipToPadding(z10);
            }
        }

        /* JADX INFO: renamed from: i */
        public final FrameLayout m61152i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: renamed from: j */
        public final void m61153j(Canvas canvas) {
            Drawable drawable = this.f63605i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f63605i.draw(canvas);
            }
        }

        /* JADX INFO: renamed from: k */
        public final FrameLayout m61154k(View view) {
            if ((view == this.f63599c || view == this.f63598b) && C10281b.f62346a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m61155l() {
            return this.f63601e != null;
        }

        /* JADX INFO: renamed from: m */
        public final void m61156m() {
            ViewGroup viewGroup;
            if (C10281b.f62346a) {
                FrameLayout frameLayoutM61152i = m61152i();
                addView(frameLayoutM61152i, 0);
                viewGroup = frameLayoutM61152i;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, viewGroup, false);
            this.f63599c = imageView;
            viewGroup.addView(imageView, 0);
        }

        /* JADX INFO: renamed from: n */
        public final void m61157n() {
            ViewGroup viewGroup;
            if (C10281b.f62346a) {
                FrameLayout frameLayoutM61152i = m61152i();
                addView(frameLayoutM61152i);
                viewGroup = frameLayoutM61152i;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, viewGroup, false);
            this.f63598b = textView;
            viewGroup.addView(textView);
        }

        /* JADX INFO: renamed from: o */
        public void m61158o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C18939t c18939tM91935J0 = C18939t.m91935J0(accessibilityNodeInfo);
            C10280a c10280a = this.f63601e;
            if (c10280a != null && c10280a.isVisible()) {
                c18939tM91935J0.m91993k0(this.f63601e.m59683i());
            }
            c18939tM91935J0.m91991j0(C18939t.f.m92037a(0, 1, this.f63597a.m61130g(), 1, false, isSelected()));
            if (isSelected()) {
                c18939tM91935J0.m91987h0(false);
                c18939tM91935J0.m91972Z(C18939t.a.f96177i);
            }
            c18939tM91935J0.m92018x0(getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f63569v, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f63598b != null) {
                float f10 = TabLayout.this.f63565r;
                int i12 = this.f63606j;
                ImageView imageView = this.f63599c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f63598b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.f63567t;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f63598b.getTextSize();
                int lineCount = this.f63598b.getLineCount();
                int iM4423d = C0872i.m4423d(this.f63598b);
                if (f10 != textSize || (iM4423d >= 0 && i12 != iM4423d)) {
                    if (TabLayout.this.f63528D != 1 || f10 <= textSize || lineCount != 1 || ((layout = this.f63598b.getLayout()) != null && m61150g(layout, 0, f10) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f63598b.setTextSize(0, f10);
                        this.f63598b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public final void m61159p(View view) {
            if (m61155l() && view != null) {
                m61151h(false);
                C10281b.m59701a(this.f63601e, view, m61154k(view));
                this.f63600d = view;
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f63597a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f63597a.m61135l();
            return true;
        }

        /* JADX INFO: renamed from: q */
        public final void m61160q() {
            if (m61155l()) {
                m61151h(true);
                View view = this.f63600d;
                if (view != null) {
                    C10281b.m59704d(this.f63601e, view);
                    this.f63600d = null;
                }
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m61161r() {
            C10478g c10478g;
            C10478g c10478g2;
            if (m61155l()) {
                if (this.f63602f != null) {
                    m61160q();
                    return;
                }
                if (this.f63599c != null && (c10478g2 = this.f63597a) != null && c10478g2.m61129f() != null) {
                    View view = this.f63600d;
                    ImageView imageView = this.f63599c;
                    if (view == imageView) {
                        m61162s(imageView);
                        return;
                    } else {
                        m61160q();
                        m61159p(this.f63599c);
                        return;
                    }
                }
                if (this.f63598b == null || (c10478g = this.f63597a) == null || c10478g.m61131h() != 1) {
                    m61160q();
                    return;
                }
                View view2 = this.f63600d;
                TextView textView = this.f63598b;
                if (view2 == textView) {
                    m61162s(textView);
                } else {
                    m61160q();
                    m61159p(this.f63598b);
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m61162s(View view) {
            if (m61155l() && view == this.f63600d) {
                C10281b.m59705e(this.f63601e, view, m61154k(view));
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f63598b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f63599c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f63602f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(C10478g c10478g) {
            if (c10478g != this.f63597a) {
                this.f63597a = c10478g;
                m61163t();
            }
        }

        /* JADX INFO: renamed from: t */
        public final void m61163t() {
            m61166w();
            C10478g c10478g = this.f63597a;
            setSelected(c10478g != null && c10478g.m61133j());
        }

        /* JADX INFO: renamed from: u */
        public final void m61164u(Context context) {
            int i10 = TabLayout.this.f63568u;
            if (i10 != 0) {
                Drawable drawableM74069b = C14083a.m74069b(context, i10);
                this.f63605i = drawableM74069b;
                if (drawableM74069b != null && drawableM74069b.isStateful()) {
                    this.f63605i.setState(getDrawableState());
                }
            } else {
                this.f63605i = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (TabLayout.this.f63561n != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListM97266a = C20665b.m97266a(TabLayout.this.f63561n);
                boolean z10 = TabLayout.this.f63533I;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z10) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListM97266a, gradientDrawable3, z10 ? null : gradientDrawable2);
            }
            C0762c1.m4027s0(this, rippleDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX INFO: renamed from: v */
        public final void m61165v() {
            setOrientation(!TabLayout.this.f63529E ? 1 : 0);
            TextView textView = this.f63603g;
            if (textView == null && this.f63604h == null) {
                m61167x(this.f63598b, this.f63599c, true);
            } else {
                m61167x(textView, this.f63604h, false);
            }
        }

        /* JADX INFO: renamed from: w */
        public final void m61166w() {
            ViewParent parent;
            C10478g c10478g = this.f63597a;
            View viewM61128e = c10478g != null ? c10478g.m61128e() : null;
            if (viewM61128e != null) {
                ViewParent parent2 = viewM61128e.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewM61128e);
                    }
                    View view = this.f63602f;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f63602f);
                    }
                    addView(viewM61128e);
                }
                this.f63602f = viewM61128e;
                TextView textView = this.f63598b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f63599c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f63599c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewM61128e.findViewById(R.id.text1);
                this.f63603g = textView2;
                if (textView2 != null) {
                    this.f63606j = C0872i.m4423d(textView2);
                }
                this.f63604h = (ImageView) viewM61128e.findViewById(R.id.icon);
            } else {
                View view2 = this.f63602f;
                if (view2 != null) {
                    removeView(view2);
                    this.f63602f = null;
                }
                this.f63603g = null;
                this.f63604h = null;
            }
            if (this.f63602f == null) {
                if (this.f63599c == null) {
                    m61156m();
                }
                if (this.f63598b == null) {
                    m61157n();
                    this.f63606j = C0872i.m4423d(this.f63598b);
                }
                C0872i.m4435p(this.f63598b, TabLayout.this.f63556i);
                if (!isSelected() || TabLayout.this.f63558k == -1) {
                    C0872i.m4435p(this.f63598b, TabLayout.this.f63557j);
                } else {
                    C0872i.m4435p(this.f63598b, TabLayout.this.f63558k);
                }
                ColorStateList colorStateList = TabLayout.this.f63559l;
                if (colorStateList != null) {
                    this.f63598b.setTextColor(colorStateList);
                }
                m61167x(this.f63598b, this.f63599c, true);
                m61161r();
                m61149f(this.f63599c);
                m61149f(this.f63598b);
            } else {
                TextView textView3 = this.f63603g;
                if (textView3 != null || this.f63604h != null) {
                    m61167x(textView3, this.f63604h, false);
                }
            }
            if (c10478g == null || TextUtils.isEmpty(c10478g.f63587d)) {
                return;
            }
            setContentDescription(c10478g.f63587d);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        /* JADX INFO: renamed from: x */
        public final void m61167x(TextView textView, ImageView imageView, boolean z10) {
            boolean z11;
            C10478g c10478g = this.f63597a;
            Drawable drawableMutate = (c10478g == null || c10478g.m61129f() == null) ? null : C15846a.m81062r(this.f63597a.m61129f()).mutate();
            if (drawableMutate != null) {
                C15846a.m81059o(drawableMutate, TabLayout.this.f63560m);
                PorterDuff.Mode mode = TabLayout.this.f63564q;
                if (mode != null) {
                    C15846a.m81060p(drawableMutate, mode);
                }
            }
            C10478g c10478g2 = this.f63597a;
            CharSequence charSequenceM61132i = c10478g2 != null ? c10478g2.m61132i() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM61132i);
            if (textView != null) {
                if (!zIsEmpty) {
                    z11 = this.f63597a.f63590g == 1;
                }
                textView.setText(!zIsEmpty ? charSequenceM61132i : null);
                textView.setVisibility(z11 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iM60784c = (z11 && imageView.getVisibility() == 0) ? (int) C10412w.m60784c(getContext(), 8) : 0;
                if (TabLayout.this.f63529E) {
                    if (iM60784c != C0842w.m4317a(marginLayoutParams)) {
                        C0842w.m4319c(marginLayoutParams, iM60784c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iM60784c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iM60784c;
                    C0842w.m4319c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C10478g c10478g3 = this.f63597a;
            CharSequence charSequence = c10478g3 != null ? c10478g3.f63587d : null;
            if (zIsEmpty) {
                charSequenceM61132i = charSequence;
            }
            C0601b1.m2515a(this, charSequenceM61132i);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$j */
    public static class C10481j implements InterfaceC10475d {

        /* JADX INFO: renamed from: a */
        public final ViewPager f63610a;

        public C10481j(ViewPager viewPager) {
            this.f63610a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC10474c
        /* JADX INFO: renamed from: a */
        public void mo61110a(C10478g c10478g) {
            this.f63610a.setCurrentItem(c10478g.m61130g());
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC10474c
        /* JADX INFO: renamed from: b */
        public void mo61111b(C10478g c10478g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC10474c
        /* JADX INFO: renamed from: c */
        public void mo61112c(C10478g c10478g) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f63523a0;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f63548a = -1;
        this.f63549b = new ArrayList<>();
        this.f63558k = -1;
        this.f63563p = 0;
        this.f63569v = Integer.MAX_VALUE;
        this.f63531G = -1;
        this.f63537M = new ArrayList<>();
        this.f63547W = new C18592f(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C10477f c10477f = new C10477f(context2);
        this.f63551d = c10477f;
        super.addView(c10477f, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.TabLayout, i10, i11, R$styleable.TabLayout_tabTextAppearance);
        ColorStateList colorStateListM86213f = C17664d.m86213f(getBackground());
        if (colorStateListM86213f != null) {
            C0214h c0214h = new C0214h();
            c0214h.m966b0(colorStateListM86213f);
            c0214h.m956Q(context2);
            c0214h.m965a0(C0762c1.m4032v(this));
            C0762c1.m4027s0(this, c0214h);
        }
        setSelectedTabIndicator(C20156c.m95365e(context2, typedArrayM60772i, R$styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayM60772i.getColor(R$styleable.TabLayout_tabIndicatorColor, 0));
        c10477f.m61121i(typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayM60772i.getInt(R$styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayM60772i.getInt(R$styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayM60772i.getBoolean(R$styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabPadding, 0);
        this.f63555h = dimensionPixelSize;
        this.f63554g = dimensionPixelSize;
        this.f63553f = dimensionPixelSize;
        this.f63552e = dimensionPixelSize;
        this.f63552e = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f63553f = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingTop, this.f63553f);
        this.f63554g = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingEnd, this.f63554g);
        this.f63555h = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingBottom, this.f63555h);
        if (C10409t.m60770g(context2)) {
            this.f63556i = R$attr.textAppearanceTitleSmall;
        } else {
            this.f63556i = R$attr.textAppearanceButton;
        }
        int resourceId = typedArrayM60772i.getResourceId(R$styleable.TabLayout_tabTextAppearance, R$style.TextAppearance_Design_Tab);
        this.f63557j = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R$styleable.TextAppearance);
        try {
            this.f63565r = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R$styleable.TextAppearance_android_textSize, 0);
            this.f63559l = C20156c.m95361a(context2, typedArrayObtainStyledAttributes, androidx.appcompat.R$styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM60772i.hasValue(R$styleable.TabLayout_tabSelectedTextAppearance)) {
                this.f63558k = typedArrayM60772i.getResourceId(R$styleable.TabLayout_tabSelectedTextAppearance, resourceId);
            }
            int i12 = this.f63558k;
            if (i12 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i12, androidx.appcompat.R$styleable.TextAppearance);
                try {
                    this.f63566s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R$styleable.TextAppearance_android_textSize, (int) this.f63565r);
                    ColorStateList colorStateListM95361a = C20156c.m95361a(context2, typedArrayObtainStyledAttributes2, androidx.appcompat.R$styleable.TextAppearance_android_textColor);
                    if (colorStateListM95361a != null) {
                        this.f63559l = m61068t(this.f63559l.getDefaultColor(), colorStateListM95361a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM95361a.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            }
            if (typedArrayM60772i.hasValue(R$styleable.TabLayout_tabTextColor)) {
                this.f63559l = C20156c.m95361a(context2, typedArrayM60772i, R$styleable.TabLayout_tabTextColor);
            }
            if (typedArrayM60772i.hasValue(R$styleable.TabLayout_tabSelectedTextColor)) {
                this.f63559l = m61068t(this.f63559l.getDefaultColor(), typedArrayM60772i.getColor(R$styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f63560m = C20156c.m95361a(context2, typedArrayM60772i, R$styleable.TabLayout_tabIconTint);
            this.f63564q = C10412w.m60790i(typedArrayM60772i.getInt(R$styleable.TabLayout_tabIconTintMode, -1), null);
            this.f63561n = C20156c.m95361a(context2, typedArrayM60772i, R$styleable.TabLayout_tabRippleColor);
            this.f63526B = typedArrayM60772i.getInt(R$styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f63535K = C19501i.m93684g(context2, R$attr.motionEasingEmphasizedInterpolator, C13670a.f76474b);
            this.f63570w = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabMinWidth, -1);
            this.f63571x = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabMaxWidth, -1);
            this.f63568u = typedArrayM60772i.getResourceId(R$styleable.TabLayout_tabBackground, 0);
            this.f63573z = typedArrayM60772i.getDimensionPixelSize(R$styleable.TabLayout_tabContentStart, 0);
            this.f63528D = typedArrayM60772i.getInt(R$styleable.TabLayout_tabMode, 1);
            this.f63525A = typedArrayM60772i.getInt(R$styleable.TabLayout_tabGravity, 0);
            this.f63529E = typedArrayM60772i.getBoolean(R$styleable.TabLayout_tabInlineLabel, false);
            this.f63533I = typedArrayM60772i.getBoolean(R$styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayM60772i.recycle();
            Resources resources = getResources();
            this.f63567t = resources.getDimensionPixelSize(R$dimen.design_tab_text_size_2line);
            this.f63572y = resources.getDimensionPixelSize(R$dimen.design_tab_scrollable_min_width);
            m61100q();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes.recycle();
            throw th3;
        }
    }

    private int getDefaultHeight() {
        int size = this.f63549b.size();
        for (int i10 = 0; i10 < size; i10++) {
            C10478g c10478g = this.f63549b.get(i10);
            if (c10478g != null && c10478g.m61129f() != null && !TextUtils.isEmpty(c10478g.m61132i())) {
                return !this.f63529E ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.f63570w;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.f63528D;
        if (i11 == 0 || i11 == 2) {
            return this.f63572y;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f63551d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        int childCount = this.f63551d.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = this.f63551d.getChildAt(i11);
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                } else {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                    if (childAt instanceof C10480i) {
                        ((C10480i) childAt).m61166w();
                    }
                }
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static ColorStateList m61068t(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    /* JADX INFO: renamed from: A */
    public final void m61069A() {
        if (this.f63539O == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f63539O = valueAnimator;
            valueAnimator.setInterpolator(this.f63535K);
            this.f63539O.setDuration(this.f63526B);
            this.f63539O.addUpdateListener(new C10472a());
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m61070B() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    /* JADX INFO: renamed from: C */
    public boolean m61071C() {
        return this.f63530F;
    }

    /* JADX INFO: renamed from: D */
    public C10478g m61072D() {
        C10478g c10478gM61104v = m61104v();
        c10478gM61104v.f63591h = this;
        c10478gM61104v.f63592i = m61105w(c10478gM61104v);
        if (c10478gM61104v.f63593j != -1) {
            c10478gM61104v.f63592i.setId(c10478gM61104v.f63593j);
        }
        return c10478gM61104v;
    }

    /* JADX INFO: renamed from: E */
    public void m61073E() {
        int currentItem;
        m61075G();
        AbstractC1259a abstractC1259a = this.f63541Q;
        if (abstractC1259a != null) {
            int count = abstractC1259a.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                m61094k(m61072D().m61141r(this.f63541Q.getPageTitle(i10)), false);
            }
            ViewPager viewPager = this.f63540P;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m61078J(getTabAt(currentItem));
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m61074F(C10478g c10478g) {
        return f63524b0.mo75878a(c10478g);
    }

    /* JADX INFO: renamed from: G */
    public void m61075G() {
        for (int childCount = this.f63551d.getChildCount() - 1; childCount >= 0; childCount--) {
            m61077I(childCount);
        }
        Iterator<C10478g> it = this.f63549b.iterator();
        while (it.hasNext()) {
            C10478g next = it.next();
            it.remove();
            next.m61134k();
            m61074F(next);
        }
        this.f63550c = null;
    }

    @Deprecated
    /* JADX INFO: renamed from: H */
    public void m61076H(InterfaceC10474c interfaceC10474c) {
        this.f63537M.remove(interfaceC10474c);
    }

    /* JADX INFO: renamed from: I */
    public final void m61077I(int i10) {
        C10480i c10480i = (C10480i) this.f63551d.getChildAt(i10);
        this.f63551d.removeViewAt(i10);
        if (c10480i != null) {
            c10480i.m61158o();
            this.f63547W.mo75878a(c10480i);
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: J */
    public void m61078J(C10478g c10478g) {
        m61079K(c10478g, true);
    }

    /* JADX INFO: renamed from: K */
    public void m61079K(C10478g c10478g, boolean z10) {
        C10478g c10478g2 = this.f63550c;
        if (c10478g2 == c10478g) {
            if (c10478g2 != null) {
                m61106x(c10478g);
                m61098o(c10478g.m61130g());
                return;
            }
            return;
        }
        int iM61130g = c10478g != null ? c10478g.m61130g() : -1;
        if (z10) {
            if ((c10478g2 == null || c10478g2.m61130g() == -1) && iM61130g != -1) {
                m61081M(iM61130g, LlmConfig.TEMPERATURE_MIN, true);
            } else {
                m61098o(iM61130g);
            }
            if (iM61130g != -1) {
                setSelectedTabView(iM61130g);
            }
        }
        this.f63550c = c10478g;
        if (c10478g2 != null && c10478g2.f63591h != null) {
            m61108z(c10478g2);
        }
        if (c10478g != null) {
            m61107y(c10478g);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m61080L(AbstractC1259a abstractC1259a, boolean z10) {
        DataSetObserver dataSetObserver;
        AbstractC1259a abstractC1259a2 = this.f63541Q;
        if (abstractC1259a2 != null && (dataSetObserver = this.f63542R) != null) {
            abstractC1259a2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f63541Q = abstractC1259a;
        if (z10 && abstractC1259a != null) {
            if (this.f63542R == null) {
                this.f63542R = new C10476e();
            }
            abstractC1259a.registerDataSetObserver(this.f63542R);
        }
        m61073E();
    }

    /* JADX INFO: renamed from: M */
    public void m61081M(int i10, float f10, boolean z10) {
        m61082N(i10, f10, z10, true);
    }

    /* JADX INFO: renamed from: N */
    public void m61082N(int i10, float f10, boolean z10, boolean z11) {
        m61083O(i10, f10, z10, z11, true);
    }

    /* JADX INFO: renamed from: O */
    public void m61083O(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        int iRound = Math.round(i10 + f10);
        if (iRound < 0 || iRound >= this.f63551d.getChildCount()) {
            return;
        }
        if (z11) {
            this.f63551d.m61120h(i10, f10);
        }
        ValueAnimator valueAnimator = this.f63539O;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f63539O.cancel();
        }
        int iM61101r = m61101r(i10, f10);
        int scrollX = getScrollX();
        boolean z13 = (i10 < getSelectedTabPosition() && iM61101r >= scrollX) || (i10 > getSelectedTabPosition() && iM61101r <= scrollX) || i10 == getSelectedTabPosition();
        if (C0762c1.m3952A(this) == 1) {
            z13 = (i10 < getSelectedTabPosition() && iM61101r <= scrollX) || (i10 > getSelectedTabPosition() && iM61101r >= scrollX) || i10 == getSelectedTabPosition();
        }
        if (z13 || this.f63546V == 1 || z12) {
            if (i10 < 0) {
                iM61101r = 0;
            }
            scrollTo(iM61101r, 0);
        }
        if (z10) {
            setSelectedTabView(iRound);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m61084P(ViewPager viewPager, boolean z10) {
        m61085Q(viewPager, z10, false);
    }

    /* JADX INFO: renamed from: Q */
    public final void m61085Q(ViewPager viewPager, boolean z10, boolean z11) {
        ViewPager viewPager2 = this.f63540P;
        if (viewPager2 != null) {
            C10479h c10479h = this.f63543S;
            if (c10479h != null) {
                viewPager2.removeOnPageChangeListener(c10479h);
            }
            C10473b c10473b = this.f63544T;
            if (c10473b != null) {
                this.f63540P.removeOnAdapterChangeListener(c10473b);
            }
        }
        InterfaceC10474c interfaceC10474c = this.f63538N;
        if (interfaceC10474c != null) {
            m61076H(interfaceC10474c);
            this.f63538N = null;
        }
        if (viewPager != null) {
            this.f63540P = viewPager;
            if (this.f63543S == null) {
                this.f63543S = new C10479h(this);
            }
            this.f63543S.m61143a();
            viewPager.addOnPageChangeListener(this.f63543S);
            C10481j c10481j = new C10481j(viewPager);
            this.f63538N = c10481j;
            m61090g(c10481j);
            AbstractC1259a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m61080L(adapter, z10);
            }
            if (this.f63544T == null) {
                this.f63544T = new C10473b();
            }
            this.f63544T.m61109b(z10);
            viewPager.addOnAdapterChangeListener(this.f63544T);
            m61081M(viewPager.getCurrentItem(), LlmConfig.TEMPERATURE_MIN, true);
        } else {
            this.f63540P = null;
            m61080L(null, false);
        }
        this.f63545U = z11;
    }

    /* JADX INFO: renamed from: R */
    public final void m61086R() {
        int size = this.f63549b.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f63549b.get(i10).m61142s();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m61087S(LinearLayout.LayoutParams layoutParams) {
        if (this.f63528D == 1 && this.f63525A == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: T */
    public void m61088T(boolean z10) {
        for (int i10 = 0; i10 < this.f63551d.getChildCount(); i10++) {
            View childAt = this.f63551d.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            m61087S((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public void m61089U(int i10) {
        this.f63546V = i10;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m61097n(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public void m61090g(InterfaceC10474c interfaceC10474c) {
        if (this.f63537M.contains(interfaceC10474c)) {
            return;
        }
        this.f63537M.add(interfaceC10474c);
    }

    public int getSelectedTabPosition() {
        C10478g c10478g = this.f63550c;
        if (c10478g != null) {
            return c10478g.m61130g();
        }
        return -1;
    }

    public C10478g getTabAt(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f63549b.get(i10);
    }

    public int getTabCount() {
        return this.f63549b.size();
    }

    public int getTabGravity() {
        return this.f63525A;
    }

    public ColorStateList getTabIconTint() {
        return this.f63560m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f63532H;
    }

    public int getTabIndicatorGravity() {
        return this.f63527C;
    }

    public int getTabMaxWidth() {
        return this.f63569v;
    }

    public int getTabMode() {
        return this.f63528D;
    }

    public ColorStateList getTabRippleColor() {
        return this.f63561n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f63562o;
    }

    public ColorStateList getTabTextColors() {
        return this.f63559l;
    }

    /* JADX INFO: renamed from: h */
    public void m61091h(InterfaceC10475d interfaceC10475d) {
        m61090g(interfaceC10475d);
    }

    /* JADX INFO: renamed from: i */
    public void m61092i(C10478g c10478g) {
        m61094k(c10478g, this.f63549b.isEmpty());
    }

    /* JADX INFO: renamed from: j */
    public void m61093j(C10478g c10478g, int i10, boolean z10) {
        if (c10478g.f63591h != this) {
            C16412h0.m82600a("Tab belongs to a different TabLayout.");
            return;
        }
        m61102s(c10478g, i10);
        m61096m(c10478g);
        if (z10) {
            c10478g.m61135l();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m61094k(C10478g c10478g, boolean z10) {
        m61093j(c10478g, this.f63549b.size(), z10);
    }

    /* JADX INFO: renamed from: l */
    public final void m61095l(TabItem tabItem) {
        C10478g c10478gM61072D = m61072D();
        CharSequence charSequence = tabItem.f63520a;
        if (charSequence != null) {
            c10478gM61072D.m61141r(charSequence);
        }
        Drawable drawable = tabItem.f63521b;
        if (drawable != null) {
            c10478gM61072D.m61139p(drawable);
        }
        int i10 = tabItem.f63522c;
        if (i10 != 0) {
            c10478gM61072D.m61137n(i10);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            c10478gM61072D.m61136m(tabItem.getContentDescription());
        }
        m61092i(c10478gM61072D);
    }

    /* JADX INFO: renamed from: m */
    public final void m61096m(C10478g c10478g) {
        C10480i c10480i = c10478g.f63592i;
        c10480i.setSelected(false);
        c10480i.setActivated(false);
        this.f63551d.addView(c10480i, c10478g.m61130g(), m61103u());
    }

    /* JADX INFO: renamed from: n */
    public final void m61097n(View view) {
        if (view instanceof TabItem) {
            m61095l((TabItem) view);
        } else {
            C16412h0.m82600a("Only TabItem instances can be added to TabLayout");
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m61098o(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() == null || !C0762c1.m3983T(this) || this.f63551d.m61116d()) {
            m61081M(i10, LlmConfig.TEMPERATURE_MIN, true);
            return;
        }
        int scrollX = getScrollX();
        int iM61101r = m61101r(i10, LlmConfig.TEMPERATURE_MIN);
        if (scrollX != iM61101r) {
            m61069A();
            this.f63539O.setIntValues(scrollX, iM61101r);
            this.f63539O.start();
        }
        this.f63551d.m61115c(i10, this.f63526B);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1006e(this);
        if (this.f63540P == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m61085Q((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f63545U) {
            setupWithViewPager(null);
            this.f63545U = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        for (int i10 = 0; i10 < this.f63551d.getChildCount(); i10++) {
            View childAt = this.f63551d.getChildAt(i10);
            if (childAt instanceof C10480i) {
                ((C10480i) childAt).m61153j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C18939t.m91935J0(accessibilityNodeInfo).m91989i0(C18939t.e.m92036b(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return m61070B() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iRound = Math.round(C10412w.m60784c(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), MemoryConstants.f12967GB);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iM60784c = this.f63571x;
            if (iM60784c <= 0) {
                iM60784c = (int) (size - C10412w.m60784c(getContext(), 56));
            }
            this.f63569v = iM60784c;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.f63528D;
            if (i12 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i12 != 1) {
                if (i12 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), MemoryConstants.f12967GB), ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || m61070B()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m61099p(int i10) {
        if (i10 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i10 == 1) {
            this.f63551d.setGravity(1);
            return;
        } else if (i10 != 2) {
            return;
        }
        this.f63551d.setGravity(8388611);
    }

    /* JADX INFO: renamed from: q */
    public final void m61100q() {
        int i10 = this.f63528D;
        C0762c1.m3957C0(this.f63551d, (i10 == 0 || i10 == 2) ? Math.max(0, this.f63573z - this.f63552e) : 0, 0, 0, 0);
        int i11 = this.f63528D;
        if (i11 == 0) {
            m61099p(this.f63525A);
        } else if (i11 == 1 || i11 == 2) {
            if (this.f63525A == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f63551d.setGravity(1);
        }
        m61088T(true);
    }

    /* JADX INFO: renamed from: r */
    public final int m61101r(int i10, float f10) {
        View childAt;
        int i11 = this.f63528D;
        if ((i11 != 0 && i11 != 2) || (childAt = this.f63551d.getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < this.f63551d.getChildCount() ? this.f63551d.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        return C0762c1.m3952A(this) == 0 ? left + i13 : left - i13;
    }

    /* JADX INFO: renamed from: s */
    public final void m61102s(C10478g c10478g, int i10) {
        c10478g.m61140q(i10);
        this.f63549b.add(i10, c10478g);
        int size = this.f63549b.size();
        int i11 = -1;
        for (int i12 = i10 + 1; i12 < size; i12++) {
            if (this.f63549b.get(i12).m61130g() == this.f63548a) {
                i11 = i12;
            }
            this.f63549b.get(i12).m61140q(i12);
        }
        this.f63548a = i11;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0215i.m1005d(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.f63529E != z10) {
            this.f63529E = z10;
            for (int i10 = 0; i10 < this.f63551d.getChildCount(); i10++) {
                View childAt = this.f63551d.getChildAt(i10);
                if (childAt instanceof C10480i) {
                    ((C10480i) childAt).m61165v();
                }
            }
            m61100q();
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC10474c interfaceC10474c) {
        InterfaceC10474c interfaceC10474c2 = this.f63536L;
        if (interfaceC10474c2 != null) {
            m61076H(interfaceC10474c2);
        }
        this.f63536L = interfaceC10474c;
        if (interfaceC10474c != null) {
            m61090g(interfaceC10474c);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m61069A();
        this.f63539O.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = C15846a.m81062r(drawable).mutate();
        this.f63562o = drawableMutate;
        C17664d.m86218k(drawableMutate, this.f63563p);
        int intrinsicHeight = this.f63531G;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f63562o.getIntrinsicHeight();
        }
        this.f63551d.m61121i(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i10) {
        this.f63563p = i10;
        C17664d.m86218k(this.f63562o, i10);
        m61088T(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.f63527C != i10) {
            this.f63527C = i10;
            C0762c1.m4001f0(this.f63551d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.f63531G = i10;
        this.f63551d.m61121i(i10);
    }

    public void setTabGravity(int i10) {
        if (this.f63525A != i10) {
            this.f63525A = i10;
            m61100q();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f63560m != colorStateList) {
            this.f63560m = colorStateList;
            m61086R();
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(C14083a.m74068a(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.f63532H = i10;
        if (i10 == 0) {
            this.f63534J = new C10482a();
            return;
        }
        if (i10 == 1) {
            this.f63534J = new C2194a();
        } else {
            if (i10 == 2) {
                this.f63534J = new C2195b();
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.f63530F = z10;
        this.f63551d.m61119g();
        C0762c1.m4001f0(this.f63551d);
    }

    public void setTabMode(int i10) {
        if (i10 != this.f63528D) {
            this.f63528D = i10;
            m61100q();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f63561n != colorStateList) {
            this.f63561n = colorStateList;
            for (int i10 = 0; i10 < this.f63551d.getChildCount(); i10++) {
                View childAt = this.f63551d.getChildAt(i10);
                if (childAt instanceof C10480i) {
                    ((C10480i) childAt).m61164u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(C14083a.m74068a(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f63559l != colorStateList) {
            this.f63559l = colorStateList;
            m61086R();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC1259a abstractC1259a) {
        m61080L(abstractC1259a, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.f63533I != z10) {
            this.f63533I = z10;
            for (int i10 = 0; i10 < this.f63551d.getChildCount(); i10++) {
                View childAt = this.f63551d.getChildAt(i10);
                if (childAt instanceof C10480i) {
                    ((C10480i) childAt).m61164u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m61084P(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* JADX INFO: renamed from: u */
    public final LinearLayout.LayoutParams m61103u() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m61087S(layoutParams);
        return layoutParams;
    }

    /* JADX INFO: renamed from: v */
    public C10478g m61104v() {
        C10478g c10478gMo75879b = f63524b0.mo75879b();
        return c10478gMo75879b == null ? new C10478g() : c10478gMo75879b;
    }

    /* JADX INFO: renamed from: w */
    public final C10480i m61105w(C10478g c10478g) {
        InterfaceC18591e<C10480i> interfaceC18591e = this.f63547W;
        C10480i c10480iMo75879b = interfaceC18591e != null ? interfaceC18591e.mo75879b() : null;
        if (c10480iMo75879b == null) {
            c10480iMo75879b = new C10480i(getContext());
        }
        c10480iMo75879b.setTab(c10478g);
        c10480iMo75879b.setFocusable(true);
        c10480iMo75879b.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(c10478g.f63587d)) {
            c10480iMo75879b.setContentDescription(c10478g.f63586c);
            return c10480iMo75879b;
        }
        c10480iMo75879b.setContentDescription(c10478g.f63587d);
        return c10480iMo75879b;
    }

    /* JADX INFO: renamed from: x */
    public final void m61106x(C10478g c10478g) {
        for (int size = this.f63537M.size() - 1; size >= 0; size--) {
            this.f63537M.get(size).mo61112c(c10478g);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m61107y(C10478g c10478g) {
        for (int size = this.f63537M.size() - 1; size >= 0; size--) {
            this.f63537M.get(size).mo61110a(c10478g);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m61108z(C10478g c10478g) {
        for (int size = this.f63537M.size() - 1; size >= 0; size--) {
            this.f63537M.get(size).mo61111b(c10478g);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        m61097n(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m61097n(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        m61097n(view);
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC10475d interfaceC10475d) {
        setOnTabSelectedListener((InterfaceC10474c) interfaceC10475d);
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(C14083a.m74069b(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.tabStyle);
    }

    public TabLayout(Context context) {
        this(context, null);
    }
}
