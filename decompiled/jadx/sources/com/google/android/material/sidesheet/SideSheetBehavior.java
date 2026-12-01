package com.google.android.material.sidesheet;

import ag.C0214h;
import ag.C0218l;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import androidx.customview.view.AbsSavedState;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.C3091e0;
import com.efs.sdk.memleaksdk.monitor.internal.C8375b0;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.umeng.analytics.pro.C11843d0;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p269d.C12910b;
import p333ff.C13670a;
import p503o1.C16638a;
import p646u1.C18939t;
import p646u1.InterfaceC18942w;
import p681vf.C19500h;
import p681vf.InterfaceC19494b;
import p731xf.C20156c;
import p744y1.C20379c;

/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0734c<V> implements InterfaceC19494b {

    /* JADX INFO: renamed from: a */
    public AbstractC10444d f63399a;

    /* JADX INFO: renamed from: b */
    public float f63400b;

    /* JADX INFO: renamed from: c */
    public C0214h f63401c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f63402d;

    /* JADX INFO: renamed from: e */
    public C0218l f63403e;

    /* JADX INFO: renamed from: f */
    public final SideSheetBehavior<V>.C10440c f63404f;

    /* JADX INFO: renamed from: g */
    public float f63405g;

    /* JADX INFO: renamed from: h */
    public boolean f63406h;

    /* JADX INFO: renamed from: i */
    public int f63407i;

    /* JADX INFO: renamed from: j */
    public int f63408j;

    /* JADX INFO: renamed from: k */
    public C20379c f63409k;

    /* JADX INFO: renamed from: l */
    public boolean f63410l;

    /* JADX INFO: renamed from: m */
    public float f63411m;

    /* JADX INFO: renamed from: n */
    public int f63412n;

    /* JADX INFO: renamed from: o */
    public int f63413o;

    /* JADX INFO: renamed from: p */
    public int f63414p;

    /* JADX INFO: renamed from: q */
    public int f63415q;

    /* JADX INFO: renamed from: r */
    public WeakReference<V> f63416r;

    /* JADX INFO: renamed from: s */
    public WeakReference<View> f63417s;

    /* JADX INFO: renamed from: t */
    public int f63418t;

    /* JADX INFO: renamed from: u */
    public VelocityTracker f63419u;

    /* JADX INFO: renamed from: v */
    public C19500h f63420v;

    /* JADX INFO: renamed from: w */
    public int f63421w;

    /* JADX INFO: renamed from: x */
    public final Set<AbstractC10450j> f63422x;

    /* JADX INFO: renamed from: y */
    public final C20379c.c f63423y;

    /* JADX INFO: renamed from: z */
    public static final int f63398z = R$string.side_sheet_accessibility_pane_title;

    /* JADX INFO: renamed from: A */
    public static final int f63397A = R$style.Widget_Material3_SideSheet;

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    public class C10438a extends C20379c.c {
        public C10438a() {
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: a */
        public int mo4632a(View view, int i10, int i11) {
            return C16638a.m83414b(i10, SideSheetBehavior.this.f63399a.mo60972g(), SideSheetBehavior.this.f63399a.mo60971f());
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: b */
        public int mo4633b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: d */
        public int mo4634d(View view) {
            return SideSheetBehavior.this.f63412n + SideSheetBehavior.this.m60946k0();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: j */
        public void mo4639j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f63406h) {
                SideSheetBehavior.this.m60926G0(1);
            }
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: k */
        public void mo4640k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM60941f0 = SideSheetBehavior.this.m60941f0();
            if (viewM60941f0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM60941f0.getLayoutParams()) != null) {
                SideSheetBehavior.this.f63399a.mo60981p(marginLayoutParams, view.getLeft(), view.getRight());
                viewM60941f0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m60937a0(view, i10);
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: l */
        public void mo4641l(View view, float f10, float f11) {
            int iM60935W = SideSheetBehavior.this.m60935W(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m60907L0(view, iM60935W, sideSheetBehavior.m60929K0());
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: m */
        public boolean mo4642m(View view, int i10) {
            return (SideSheetBehavior.this.f63407i == 1 || SideSheetBehavior.this.f63416r == null || SideSheetBehavior.this.f63416r.get() != view) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    public class C10439b extends AnimatorListenerAdapter {
        public C10439b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.m60926G0(5);
            if (SideSheetBehavior.this.f63416r == null || SideSheetBehavior.this.f63416r.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.f63416r.get()).requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c */
    public class C10440c {

        /* JADX INFO: renamed from: a */
        public int f63426a;

        /* JADX INFO: renamed from: b */
        public boolean f63427b;

        /* JADX INFO: renamed from: c */
        public final Runnable f63428c = new Runnable() { // from class: com.google.android.material.sidesheet.i
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C10440c.m60964a(this.f63440a);
            }
        };

        public C10440c() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m60964a(C10440c c10440c) {
            c10440c.f63427b = false;
            if (SideSheetBehavior.this.f63409k != null && SideSheetBehavior.this.f63409k.m96143m(true)) {
                c10440c.m60965b(c10440c.f63426a);
            } else if (SideSheetBehavior.this.f63407i == 2) {
                SideSheetBehavior.this.m60926G0(c10440c.f63426a);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m60965b(int i10) {
            if (SideSheetBehavior.this.f63416r == null || SideSheetBehavior.this.f63416r.get() == null) {
                return;
            }
            this.f63426a = i10;
            if (this.f63427b) {
                return;
            }
            C0762c1.m4003g0((View) SideSheetBehavior.this.f63416r.get(), this.f63428c);
            this.f63427b = true;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63404f = new C10440c();
        this.f63406h = true;
        this.f63407i = 5;
        this.f63408j = 5;
        this.f63411m = 0.1f;
        this.f63418t = -1;
        this.f63422x = new LinkedHashSet();
        this.f63423y = new C10438a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SideSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_backgroundTint)) {
            this.f63402d = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.SideSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_shapeAppearance)) {
            this.f63403e = C0218l.m1013e(context, attributeSet, 0, f63397A).m1053m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            m60921B0(typedArrayObtainStyledAttributes.getResourceId(R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId, -1));
        }
        m60918Z(context);
        this.f63405g = typedArrayObtainStyledAttributes.getDimension(R$styleable.SideSheetBehavior_Layout_android_elevation, -1.0f);
        m60922C0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f63400b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: A0 */
    private void m60901A0(V v10, Runnable runnable) {
        if (m60957v0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: H0 */
    private boolean m60902H0() {
        if (this.f63409k != null) {
            return this.f63406h || this.f63407i == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ boolean m60903I(SideSheetBehavior sideSheetBehavior, int i10, View view, InterfaceC18942w.a aVar) {
        sideSheetBehavior.m60925F0(i10);
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m60904J(SideSheetBehavior sideSheetBehavior, int i10) {
        V v10 = sideSheetBehavior.f63416r.get();
        if (v10 != null) {
            sideSheetBehavior.m60907L0(v10, i10, false);
        }
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m60905K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.f63399a.mo60980o(marginLayoutParams, C13670a.m72988c(i10, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public void m60907L0(View view, int i10, boolean z10) {
        if (!m60958w0(view, i10, z10)) {
            m60926G0(i10);
        } else {
            m60926G0(2);
            this.f63404f.m60965b(i10);
        }
    }

    /* JADX INFO: renamed from: M0 */
    private void m60909M0() {
        V v10;
        WeakReference<V> weakReference = this.f63416r;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        C0762c1.m4007i0(v10, RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        C0762c1.m4007i0(v10, 1048576);
        if (this.f63407i != 5) {
            m60920y0(v10, C18939t.a.f96193y, 5);
        }
        if (this.f63407i != 3) {
            m60920y0(v10, C18939t.a.f96191w, 3);
        }
    }

    /* JADX INFO: renamed from: Y */
    private InterfaceC18942w m60917Y(final int i10) {
        return new InterfaceC18942w() { // from class: com.google.android.material.sidesheet.f
            @Override // p646u1.InterfaceC18942w
            /* JADX INFO: renamed from: a */
            public final boolean mo4625a(View view, InterfaceC18942w.a aVar) {
                return SideSheetBehavior.m60903I(this.f63432a, i10, view, aVar);
            }
        };
    }

    /* JADX INFO: renamed from: Z */
    private void m60918Z(Context context) {
        if (this.f63403e == null) {
            return;
        }
        C0214h c0214h = new C0214h(this.f63403e);
        this.f63401c = c0214h;
        c0214h.m956Q(context);
        ColorStateList colorStateList = this.f63402d;
        if (colorStateList != null) {
            this.f63401c.m966b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f63401c.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: c0 */
    private int m60919c0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), MemoryConstants.f12967GB);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: y0 */
    private void m60920y0(V v10, C18939t.a aVar, int i10) {
        C0762c1.m4011k0(v10, aVar, null, m60917Y(i10));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: B */
    public void mo3704B(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.getSuperState() != null) {
            super.mo3704B(coordinatorLayout, v10, savedState.getSuperState());
        }
        int i10 = savedState.state;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f63407i = i10;
        this.f63408j = i10;
    }

    /* JADX INFO: renamed from: B0 */
    public void m60921B0(int i10) {
        this.f63418t = i10;
        m60936X();
        WeakReference<V> weakReference = this.f63416r;
        if (weakReference != null) {
            V v10 = weakReference.get();
            if (i10 == -1 || !C0762c1.m3983T(v10)) {
                return;
            }
            v10.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: C */
    public Parcelable mo3705C(CoordinatorLayout coordinatorLayout, V v10) {
        return new SavedState(super.mo3705C(coordinatorLayout, v10), (SideSheetBehavior<?>) this);
    }

    /* JADX INFO: renamed from: C0 */
    public void m60922C0(boolean z10) {
        this.f63406h = z10;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m60923D0(int i10) {
        AbstractC10444d abstractC10444d = this.f63399a;
        if (abstractC10444d == null || abstractC10444d.mo60975j() != i10) {
            if (i10 == 0) {
                this.f63399a = new C10442b(this);
                if (this.f63403e == null || m60954s0()) {
                    return;
                }
                C0218l.b bVarM1030v = this.f63403e.m1030v();
                bVarM1030v.m1051E(LlmConfig.TEMPERATURE_MIN).m1062w(LlmConfig.TEMPERATURE_MIN);
                m60931O0(bVarM1030v.m1053m());
                return;
            }
            if (i10 != 1) {
                C11843d0.m64994a("Invalid sheet edge position value: ", i10, ". Must be 0 or 1.");
                return;
            }
            this.f63399a = new C10441a(this);
            if (this.f63403e == null || m60953r0()) {
                return;
            }
            C0218l.b bVarM1030v2 = this.f63403e.m1030v();
            bVarM1030v2.m1047A(LlmConfig.TEMPERATURE_MIN).m1058s(LlmConfig.TEMPERATURE_MIN);
            m60931O0(bVarM1030v2.m1053m());
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m60924E0(V v10, int i10) {
        m60923D0(C0830t.m4300b(((CoordinatorLayout.C0737f) v10.getLayoutParams()).f3653c, i10) == 3 ? 1 : 0);
    }

    /* JADX INFO: renamed from: F0 */
    public void m60925F0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference<V> weakReference = this.f63416r;
        if (weakReference == null || weakReference.get() == null) {
            m60926G0(i10);
        } else {
            m60901A0(this.f63416r.get(), new Runnable() { // from class: com.google.android.material.sidesheet.g
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m60904J(this.f63434a, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m60926G0(int i10) {
        V v10;
        if (this.f63407i == i10) {
            return;
        }
        this.f63407i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f63408j = i10;
        }
        WeakReference<V> weakReference = this.f63416r;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        m60932P0(v10);
        Iterator<AbstractC10450j> it = this.f63422x.iterator();
        while (it.hasNext()) {
            it.next().m60982a(v10, i10);
        }
        m60909M0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: H */
    public boolean mo3710H(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f63407i == 1 && actionMasked == 0) {
            return true;
        }
        if (m60902H0()) {
            this.f63409k.m96118F(motionEvent);
        }
        if (actionMasked == 0) {
            m60960z0();
        }
        if (this.f63419u == null) {
            this.f63419u = VelocityTracker.obtain();
        }
        this.f63419u.addMovement(motionEvent);
        if (m60902H0() && actionMasked == 2 && !this.f63410l && m60955t0(motionEvent)) {
            this.f63409k.m96132b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f63410l;
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m60927I0(View view, float f10) {
        return this.f63399a.mo60979n(view, f10);
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m60928J0(V v10) {
        return (v10.isShown() || C0762c1.m4020p(v10) != null) && this.f63406h;
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m60929K0() {
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m60930N0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.f63416r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v10 = this.f63416r.get();
        View viewM60941f0 = m60941f0();
        if (viewM60941f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM60941f0.getLayoutParams()) == null) {
            return;
        }
        this.f63399a.mo60980o(marginLayoutParams, (int) ((this.f63412n * v10.getScaleX()) + this.f63415q));
        viewM60941f0.requestLayout();
    }

    /* JADX INFO: renamed from: O0 */
    public final void m60931O0(C0218l c0218l) {
        C0214h c0214h = this.f63401c;
        if (c0214h != null) {
            c0214h.setShapeAppearanceModel(c0218l);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m60932P0(View view) {
        int i10 = this.f63407i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: U */
    public final int m60933U(int i10, V v10) {
        int i11 = this.f63407i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f63399a.mo60973h(v10);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f63399a.mo60970e();
        }
        C8375b0.m44340a("Unexpected value: ", this.f63407i);
        return 0;
    }

    /* JADX INFO: renamed from: V */
    public final float m60934V(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: renamed from: W */
    public final int m60935W(View view, float f10, float f11) {
        if (m60956u0(f10)) {
            return 3;
        }
        if (m60927I0(view, f10)) {
            return (this.f63399a.mo60978m(f10, f11) || this.f63399a.mo60977l(view)) ? 5 : 3;
        }
        if (f10 != LlmConfig.TEMPERATURE_MIN && C10445e.m60984a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - m60942g0()) < Math.abs(left - this.f63399a.mo60970e()) ? 3 : 5;
    }

    /* JADX INFO: renamed from: X */
    public final void m60936X() {
        WeakReference<View> weakReference = this.f63417s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f63417s = null;
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: a */
    public void mo59850a(C12910b c12910b) {
        C19500h c19500h = this.f63420v;
        if (c19500h == null) {
            return;
        }
        c19500h.m93677l(c12910b, m60943h0());
        m60930N0();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m60937a0(View view, int i10) {
        if (this.f63422x.isEmpty()) {
            return;
        }
        float fMo60967b = this.f63399a.mo60967b(i10);
        Iterator<AbstractC10450j> it = this.f63422x.iterator();
        while (it.hasNext()) {
            it.next().m60983b(view, fMo60967b);
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: b */
    public void mo59852b() {
        C19500h c19500h = this.f63420v;
        if (c19500h == null) {
            return;
        }
        c19500h.m93671f();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m60938b0(View view) {
        if (C0762c1.m4020p(view) == null) {
            C0762c1.m4025r0(view, view.getResources().getString(f63398z));
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: c */
    public void mo59855c() {
        C19500h c19500h = this.f63420v;
        if (c19500h == null) {
            return;
        }
        C12910b c12910bM93650c = c19500h.m93650c();
        if (c12910bM93650c == null || Build.VERSION.SDK_INT < 34) {
            m60925F0(5);
        } else {
            this.f63420v.m93673h(c12910bM93650c, m60943h0(), new C10439b(), m60940e0());
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: d */
    public void mo59858d(C12910b c12910b) {
        C19500h c19500h = this.f63420v;
        if (c19500h == null) {
            return;
        }
        c19500h.m93675j(c12910b);
    }

    /* JADX INFO: renamed from: d0 */
    public int m60939d0() {
        return this.f63412n;
    }

    /* JADX INFO: renamed from: e0 */
    public final ValueAnimator.AnimatorUpdateListener m60940e0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewM60941f0 = m60941f0();
        if (viewM60941f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM60941f0.getLayoutParams()) == null) {
            return null;
        }
        final int iMo60968c = this.f63399a.mo60968c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.sidesheet.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.m60905K(this.f63436a, marginLayoutParams, iMo60968c, viewM60941f0, valueAnimator);
            }
        };
    }

    /* JADX INFO: renamed from: f0 */
    public View m60941f0() {
        WeakReference<View> weakReference = this.f63417s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public int m60942g0() {
        return this.f63399a.mo60969d();
    }

    /* JADX INFO: renamed from: h0 */
    public final int m60943h0() {
        AbstractC10444d abstractC10444d = this.f63399a;
        return (abstractC10444d == null || abstractC10444d.mo60975j() == 0) ? 5 : 3;
    }

    /* JADX INFO: renamed from: i0 */
    public float m60944i0() {
        return this.f63411m;
    }

    /* JADX INFO: renamed from: j0 */
    public float m60945j0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: k */
    public void mo3717k(CoordinatorLayout.C0737f c0737f) {
        super.mo3717k(c0737f);
        this.f63416r = null;
        this.f63409k = null;
        this.f63420v = null;
    }

    /* JADX INFO: renamed from: k0 */
    public int m60946k0() {
        return this.f63415q;
    }

    /* JADX INFO: renamed from: l0 */
    public int m60947l0(int i10) {
        if (i10 == 3) {
            return m60942g0();
        }
        if (i10 == 5) {
            return this.f63399a.mo60970e();
        }
        C3091e0.m13616a("Invalid state to get outer edge offset: ", i10);
        return 0;
    }

    /* JADX INFO: renamed from: m0 */
    public int m60948m0() {
        return this.f63414p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: n */
    public void mo3720n() {
        super.mo3720n();
        this.f63416r = null;
        this.f63409k = null;
        this.f63420v = null;
    }

    /* JADX INFO: renamed from: n0 */
    public int m60949n0() {
        return this.f63413o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: o */
    public boolean mo3721o(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        C20379c c20379c;
        if (!m60928J0(v10)) {
            this.f63410l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m60960z0();
        }
        if (this.f63419u == null) {
            this.f63419u = VelocityTracker.obtain();
        }
        this.f63419u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f63421w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f63410l) {
            this.f63410l = false;
            return false;
        }
        return (this.f63410l || (c20379c = this.f63409k) == null || !c20379c.m96128P(motionEvent)) ? false : true;
    }

    /* JADX INFO: renamed from: o0 */
    public int m60950o0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: p */
    public boolean mo3722p(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (C0762c1.m4036x(coordinatorLayout) && !C0762c1.m4036x(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f63416r == null) {
            this.f63416r = new WeakReference<>(v10);
            this.f63420v = new C19500h(v10);
            C0214h c0214h = this.f63401c;
            if (c0214h != null) {
                C0762c1.m4027s0(v10, c0214h);
                C0214h c0214h2 = this.f63401c;
                float fM4032v = this.f63405g;
                if (fM4032v == -1.0f) {
                    fM4032v = C0762c1.m4032v(v10);
                }
                c0214h2.m965a0(fM4032v);
            } else {
                ColorStateList colorStateList = this.f63402d;
                if (colorStateList != null) {
                    C0762c1.m4029t0(v10, colorStateList);
                }
            }
            m60932P0(v10);
            m60909M0();
            if (C0762c1.m4038y(v10) == 0) {
                C0762c1.m4037x0(v10, 1);
            }
            m60938b0(v10);
        }
        m60924E0(v10, i10);
        if (this.f63409k == null) {
            this.f63409k = C20379c.m96112o(coordinatorLayout, this.f63423y);
        }
        int iMo60973h = this.f63399a.mo60973h(v10);
        coordinatorLayout.m3664C(v10, i10);
        this.f63413o = coordinatorLayout.getWidth();
        this.f63414p = this.f63399a.mo60974i(coordinatorLayout);
        this.f63412n = v10.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        this.f63415q = marginLayoutParams != null ? this.f63399a.mo60966a(marginLayoutParams) : 0;
        C0762c1.m3988Y(v10, m60933U(iMo60973h, v10));
        m60959x0(coordinatorLayout);
        for (AbstractC10450j abstractC10450j : this.f63422x) {
            if (abstractC10450j instanceof AbstractC10450j) {
                abstractC10450j.m60985c(v10);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public C20379c m60951p0() {
        return this.f63409k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: q */
    public boolean mo3723q(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(m60919c0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), m60919c0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public final CoordinatorLayout.C0737f m60952q0() {
        V v10;
        WeakReference<V> weakReference = this.f63416r;
        if (weakReference == null || (v10 = weakReference.get()) == null || !(v10.getLayoutParams() instanceof CoordinatorLayout.C0737f)) {
            return null;
        }
        return (CoordinatorLayout.C0737f) v10.getLayoutParams();
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m60953r0() {
        CoordinatorLayout.C0737f c0737fM60952q0 = m60952q0();
        return c0737fM60952q0 != null && ((ViewGroup.MarginLayoutParams) c0737fM60952q0).leftMargin > 0;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m60954s0() {
        CoordinatorLayout.C0737f c0737fM60952q0 = m60952q0();
        return c0737fM60952q0 != null && ((ViewGroup.MarginLayoutParams) c0737fM60952q0).rightMargin > 0;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m60955t0(MotionEvent motionEvent) {
        return m60902H0() && m60934V((float) this.f63421w, motionEvent.getX()) > ((float) this.f63409k.m96154z());
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m60956u0(float f10) {
        return this.f63399a.mo60976k(f10);
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m60957v0(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && C0762c1.m3982S(v10);
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m60958w0(View view, int i10, boolean z10) {
        int iM60947l0 = m60947l0(i10);
        C20379c c20379cM60951p0 = m60951p0();
        if (c20379cM60951p0 == null) {
            return false;
        }
        if (z10) {
            return c20379cM60951p0.m96127O(iM60947l0, view.getTop());
        }
        return c20379cM60951p0.m96129Q(view, iM60947l0, view.getTop());
    }

    /* JADX INFO: renamed from: x0 */
    public final void m60959x0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f63417s != null || (i10 = this.f63418t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f63417s = new WeakReference<>(viewFindViewById);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m60960z0() {
        VelocityTracker velocityTracker = this.f63419u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f63419u = null;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10437a();
        final int state;

        /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$SavedState$a */
        public class C10437a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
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
            this.state = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.state);
        }

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.state = sideSheetBehavior.f63407i;
        }
    }

    public SideSheetBehavior() {
        this.f63404f = new C10440c();
        this.f63406h = true;
        this.f63407i = 5;
        this.f63408j = 5;
        this.f63411m = 0.1f;
        this.f63418t = -1;
        this.f63422x = new LinkedHashSet();
        this.f63423y = new C10438a();
    }
}
