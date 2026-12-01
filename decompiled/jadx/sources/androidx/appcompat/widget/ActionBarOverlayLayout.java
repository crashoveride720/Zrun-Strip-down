package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0791j0;
import androidx.core.view.InterfaceC0779g0;
import androidx.core.view.InterfaceC0783h0;
import androidx.core.view.InterfaceC0787i0;
import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15613h;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0606d0, InterfaceC0787i0, InterfaceC0779g0, InterfaceC0783h0 {

    /* JADX INFO: renamed from: G */
    public static final int[] f2218G = {R$attr.actionBarSize, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: H */
    public static final C0758b2 f2219H = new C0758b2.a().m3886d(C15613h.m80136b(0, 1, 0, 1)).m3883a();

    /* JADX INFO: renamed from: I */
    public static final Rect f2220I = new Rect();

    /* JADX INFO: renamed from: A */
    public ViewPropertyAnimator f2221A;

    /* JADX INFO: renamed from: B */
    public final AnimatorListenerAdapter f2222B;

    /* JADX INFO: renamed from: C */
    public final Runnable f2223C;

    /* JADX INFO: renamed from: D */
    public final Runnable f2224D;

    /* JADX INFO: renamed from: E */
    public final C0791j0 f2225E;

    /* JADX INFO: renamed from: F */
    public final C0551f f2226F;

    /* JADX INFO: renamed from: a */
    public int f2227a;

    /* JADX INFO: renamed from: b */
    public int f2228b;

    /* JADX INFO: renamed from: c */
    public ContentFrameLayout f2229c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f2230d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0609e0 f2231e;

    /* JADX INFO: renamed from: f */
    public Drawable f2232f;

    /* JADX INFO: renamed from: g */
    public boolean f2233g;

    /* JADX INFO: renamed from: h */
    public boolean f2234h;

    /* JADX INFO: renamed from: i */
    public boolean f2235i;

    /* JADX INFO: renamed from: j */
    public boolean f2236j;

    /* JADX INFO: renamed from: k */
    public int f2237k;

    /* JADX INFO: renamed from: l */
    public int f2238l;

    /* JADX INFO: renamed from: m */
    public final Rect f2239m;

    /* JADX INFO: renamed from: n */
    public final Rect f2240n;

    /* JADX INFO: renamed from: o */
    public final Rect f2241o;

    /* JADX INFO: renamed from: p */
    public final Rect f2242p;

    /* JADX INFO: renamed from: q */
    public final Rect f2243q;

    /* JADX INFO: renamed from: r */
    public final Rect f2244r;

    /* JADX INFO: renamed from: s */
    public final Rect f2245s;

    /* JADX INFO: renamed from: t */
    public final Rect f2246t;

    /* JADX INFO: renamed from: u */
    public C0758b2 f2247u;

    /* JADX INFO: renamed from: v */
    public C0758b2 f2248v;

    /* JADX INFO: renamed from: w */
    public C0758b2 f2249w;

    /* JADX INFO: renamed from: x */
    public C0758b2 f2250x;

    /* JADX INFO: renamed from: y */
    public InterfaceC0549d f2251y;

    /* JADX INFO: renamed from: z */
    public OverScroller f2252z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    public class C0546a extends AnimatorListenerAdapter {
        public C0546a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f2221A = null;
            actionBarOverlayLayout.f2236j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f2221A = null;
            actionBarOverlayLayout.f2236j = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    public class RunnableC0547b implements Runnable {
        public RunnableC0547b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m2274p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f2221A = actionBarOverlayLayout.f2230d.animate().translationY(LlmConfig.TEMPERATURE_MIN).setListener(ActionBarOverlayLayout.this.f2222B);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    public class RunnableC0548c implements Runnable {
        public RunnableC0548c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m2274p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f2221A = actionBarOverlayLayout.f2230d.animate().translationY(-ActionBarOverlayLayout.this.f2230d.getHeight()).setListener(ActionBarOverlayLayout.this.f2222B);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    public interface InterfaceC0549d {
        /* JADX INFO: renamed from: a */
        void mo2050a();

        /* JADX INFO: renamed from: b */
        void mo2051b();

        /* JADX INFO: renamed from: c */
        void mo2052c(boolean z10);

        /* JADX INFO: renamed from: d */
        void mo2053d();

        /* JADX INFO: renamed from: e */
        void mo2054e();

        void onWindowVisibilityChanged(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$f */
    public static final class C0551f extends View {
        public C0551f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2228b = 0;
        this.f2239m = new Rect();
        this.f2240n = new Rect();
        this.f2241o = new Rect();
        this.f2242p = new Rect();
        this.f2243q = new Rect();
        this.f2244r = new Rect();
        this.f2245s = new Rect();
        this.f2246t = new Rect();
        C0758b2 c0758b2 = C0758b2.f3712b;
        this.f2247u = c0758b2;
        this.f2248v = c0758b2;
        this.f2249w = c0758b2;
        this.f2250x = c0758b2;
        this.f2222B = new C0546a();
        this.f2223C = new RunnableC0547b();
        this.f2224D = new RunnableC0548c();
        m2258q(context);
        this.f2225E = new C0791j0(this);
        C0551f c0551f = new C0551f(context);
        this.f2226F = c0551f;
        addView(c0551f);
    }

    /* JADX INFO: renamed from: q */
    private void m2258q(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f2218G);
        this.f2227a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f2232f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f2252z = new OverScroller(context);
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: a */
    public boolean mo2259a() {
        m2278u();
        return this.f2231e.mo2487a();
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: b */
    public boolean mo2260b() {
        m2278u();
        return this.f2231e.mo2488b();
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: c */
    public boolean mo2261c() {
        m2278u();
        return this.f2231e.mo2489c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0550e;
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: d */
    public void mo2262d(Menu menu, InterfaceC0540i.a aVar) {
        m2278u();
        this.f2231e.mo2490d(menu, aVar);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f2232f != null) {
            int bottom = this.f2230d.getVisibility() == 0 ? (int) (this.f2230d.getBottom() + this.f2230d.getTranslationY() + 0.5f) : 0;
            this.f2232f.setBounds(0, bottom, getWidth(), this.f2232f.getIntrinsicHeight() + bottom);
            this.f2232f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: e */
    public boolean mo2263e() {
        m2278u();
        return this.f2231e.mo2491e();
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: f */
    public void mo2264f() {
        m2278u();
        this.f2231e.mo2492f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: g */
    public boolean mo2265g() {
        m2278u();
        return this.f2231e.mo2493g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0550e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f2230d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2225E.m4194a();
    }

    public CharSequence getTitle() {
        m2278u();
        return this.f2231e.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: h */
    public void mo2266h(int i10) {
        m2278u();
        if (i10 == 2) {
            this.f2231e.mo2501o();
        } else if (i10 == 5) {
            this.f2231e.mo2509w();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    /* JADX INFO: renamed from: i */
    public void mo2267i() {
        m2278u();
        this.f2231e.mo2503q();
    }

    /* JADX INFO: renamed from: j */
    public final void m2268j() {
        m2274p();
        this.f2224D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final boolean m2269k(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        C0550e c0550e = (C0550e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) c0550e).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) c0550e).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) c0550e).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) c0550e).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) c0550e).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) c0550e).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) c0550e).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) c0550e).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2270l() {
        C0762c1.m4002g(this.f2226F, f2219H, this.f2242p);
        return !this.f2242p.equals(f2220I);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C0550e generateDefaultLayoutParams() {
        return new C0550e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C0550e generateLayoutParams(AttributeSet attributeSet) {
        return new C0550e(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final InterfaceC0609e0 m2273o(View view) {
        if (view instanceof InterfaceC0609e0) {
            return (InterfaceC0609e0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        C18248r0.m88772a("Can't make a decor toolbar out of ".concat(view.getClass().getSimpleName()));
        return null;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m2278u();
        C0758b2 c0758b2M3860y = C0758b2.m3860y(windowInsets, this);
        boolean zM2269k = m2269k(this.f2230d, new Rect(c0758b2M3860y.m3870j(), c0758b2M3860y.m3872l(), c0758b2M3860y.m3871k(), c0758b2M3860y.m3869i()), true, true, false, true);
        C0762c1.m4002g(this, c0758b2M3860y, this.f2239m);
        Rect rect = this.f2239m;
        C0758b2 c0758b2M3874n = c0758b2M3860y.m3874n(rect.left, rect.top, rect.right, rect.bottom);
        this.f2247u = c0758b2M3874n;
        boolean z10 = true;
        if (!this.f2248v.equals(c0758b2M3874n)) {
            this.f2248v = this.f2247u;
            zM2269k = true;
        }
        if (this.f2240n.equals(this.f2239m)) {
            z10 = zM2269k;
        } else {
            this.f2240n.set(this.f2239m);
        }
        if (z10) {
            requestLayout();
        }
        return c0758b2M3860y.m3861a().m3863c().m3862b().m3882w();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2258q(getContext());
        C0762c1.m4013l0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2274p();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C0550e c0550e = (C0550e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) c0550e).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) c0550e).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int measuredHeight;
        m2278u();
        measureChildWithMargins(this.f2230d, i10, 0, i11, 0);
        C0550e c0550e = (C0550e) this.f2230d.getLayoutParams();
        int iMax = Math.max(0, this.f2230d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0550e).leftMargin + ((ViewGroup.MarginLayoutParams) c0550e).rightMargin);
        int iMax2 = Math.max(0, this.f2230d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0550e).topMargin + ((ViewGroup.MarginLayoutParams) c0550e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2230d.getMeasuredState());
        boolean z10 = (C0762c1.m3976M(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f2227a;
            if (this.f2234h && this.f2230d.getTabContainer() != null) {
                measuredHeight += this.f2227a;
            }
        } else {
            measuredHeight = this.f2230d.getVisibility() != 8 ? this.f2230d.getMeasuredHeight() : 0;
        }
        this.f2241o.set(this.f2239m);
        this.f2249w = this.f2247u;
        if (this.f2233g || z10 || !m2270l()) {
            this.f2249w = new C0758b2.a(this.f2249w).m3886d(C15613h.m80136b(this.f2249w.m3870j(), this.f2249w.m3872l() + measuredHeight, this.f2249w.m3871k(), this.f2249w.m3869i())).m3883a();
        } else {
            Rect rect = this.f2241o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f2249w = this.f2249w.m3874n(0, measuredHeight, 0, 0);
        }
        m2269k(this.f2229c, this.f2241o, true, true, true, true);
        if (!this.f2250x.equals(this.f2249w)) {
            C0758b2 c0758b2 = this.f2249w;
            this.f2250x = c0758b2;
            C0762c1.m4004h(this.f2229c, c0758b2);
        }
        measureChildWithMargins(this.f2229c, i10, 0, i11, 0);
        C0550e c0550e2 = (C0550e) this.f2229c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f2229c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0550e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0550e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f2229c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0550e2).topMargin + ((ViewGroup.MarginLayoutParams) c0550e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2229c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f2235i || !z10) {
            return false;
        }
        if (m2280w(f11)) {
            m2268j();
        } else {
            m2279v();
        }
        this.f2236j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f2237k + i11;
        this.f2237k = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f2225E.m4195b(view, view2, i10);
        this.f2237k = getActionBarHideOffset();
        m2274p();
        InterfaceC0549d interfaceC0549d = this.f2251y;
        if (interfaceC0549d != null) {
            interfaceC0549d.mo2054e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f2230d.getVisibility() != 0) {
            return false;
        }
        return this.f2235i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f2235i && !this.f2236j) {
            if (this.f2237k <= this.f2230d.getHeight()) {
                m2277t();
            } else {
                m2276s();
            }
        }
        InterfaceC0549d interfaceC0549d = this.f2251y;
        if (interfaceC0549d != null) {
            interfaceC0549d.mo2051b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        m2278u();
        int i11 = this.f2238l ^ i10;
        this.f2238l = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        InterfaceC0549d interfaceC0549d = this.f2251y;
        if (interfaceC0549d != null) {
            interfaceC0549d.mo2052c(!z11);
            if (z10 || !z11) {
                this.f2251y.mo2050a();
            } else {
                this.f2251y.mo2053d();
            }
        }
        if ((i11 & 256) == 0 || this.f2251y == null) {
            return;
        }
        C0762c1.m4013l0(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f2228b = i10;
        InterfaceC0549d interfaceC0549d = this.f2251y;
        if (interfaceC0549d != null) {
            interfaceC0549d.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m2274p() {
        removeCallbacks(this.f2223C);
        removeCallbacks(this.f2224D);
        ViewPropertyAnimator viewPropertyAnimator = this.f2221A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m2275r() {
        return this.f2233g;
    }

    /* JADX INFO: renamed from: s */
    public final void m2276s() {
        m2274p();
        postDelayed(this.f2224D, 600L);
    }

    public void setActionBarHideOffset(int i10) {
        m2274p();
        this.f2230d.setTranslationY(-Math.max(0, Math.min(i10, this.f2230d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0549d interfaceC0549d) {
        this.f2251y = interfaceC0549d;
        if (getWindowToken() != null) {
            this.f2251y.onWindowVisibilityChanged(this.f2228b);
            int i10 = this.f2238l;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                C0762c1.m4013l0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f2234h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f2235i) {
            this.f2235i = z10;
            if (z10) {
                return;
            }
            m2274p();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        m2278u();
        this.f2231e.setIcon(i10);
    }

    public void setLogo(int i10) {
        m2278u();
        this.f2231e.mo2505s(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f2233g = z10;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    public void setWindowCallback(Window.Callback callback) {
        m2278u();
        this.f2231e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.InterfaceC0606d0
    public void setWindowTitle(CharSequence charSequence) {
        m2278u();
        this.f2231e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final void m2277t() {
        m2274p();
        postDelayed(this.f2223C, 600L);
    }

    /* JADX INFO: renamed from: u */
    public void m2278u() {
        if (this.f2229c == null) {
            this.f2229c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
            this.f2230d = (ActionBarContainer) findViewById(R$id.action_bar_container);
            this.f2231e = m2273o(findViewById(R$id.action_bar));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m2279v() {
        m2274p();
        this.f2223C.run();
    }

    /* JADX INFO: renamed from: w */
    public final boolean m2280w(float f10) {
        this.f2252z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f2252z.getFinalY() > this.f2230d.getHeight();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    public static class C0550e extends ViewGroup.MarginLayoutParams {
        public C0550e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0550e(int i10, int i11) {
            super(i10, i11);
        }

        public C0550e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    public void setIcon(Drawable drawable) {
        m2278u();
        this.f2231e.setIcon(drawable);
    }

    @Override // androidx.core.view.InterfaceC0783h0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }
}
