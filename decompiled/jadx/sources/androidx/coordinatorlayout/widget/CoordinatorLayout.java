package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.R$attr;
import androidx.coordinatorlayout.R$style;
import androidx.coordinatorlayout.R$styleable;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0791j0;
import androidx.core.view.C0830t;
import androidx.core.view.InterfaceC0779g0;
import androidx.core.view.InterfaceC0783h0;
import androidx.core.view.InterfaceC0795k0;
import androidx.customview.view.AbsSavedState;
import androidx.room.C1205k0;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.crypto.engines.C17168a;
import p278d8.C13026c;
import p402j1.C14715a;
import p470m1.C15846a;
import p614rp.C18246q0;
import p614rp.C18248r0;
import p630t1.C18589c;
import p630t1.C18593g;
import p630t1.InterfaceC18591e;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0779g0, InterfaceC0783h0 {

    /* JADX INFO: renamed from: t */
    public static final String f3625t;

    /* JADX INFO: renamed from: u */
    public static final Class<?>[] f3626u;

    /* JADX INFO: renamed from: v */
    public static final ThreadLocal<Map<String, Constructor<AbstractC0734c>>> f3627v;

    /* JADX INFO: renamed from: w */
    public static final Comparator<View> f3628w;

    /* JADX INFO: renamed from: x */
    public static final InterfaceC18591e<Rect> f3629x;

    /* JADX INFO: renamed from: a */
    public final List<View> f3630a;

    /* JADX INFO: renamed from: b */
    public final C0740a<View> f3631b;

    /* JADX INFO: renamed from: c */
    public final List<View> f3632c;

    /* JADX INFO: renamed from: d */
    public Paint f3633d;

    /* JADX INFO: renamed from: e */
    public final int[] f3634e;

    /* JADX INFO: renamed from: f */
    public final int[] f3635f;

    /* JADX INFO: renamed from: g */
    public boolean f3636g;

    /* JADX INFO: renamed from: h */
    public boolean f3637h;

    /* JADX INFO: renamed from: i */
    public int[] f3638i;

    /* JADX INFO: renamed from: j */
    public View f3639j;

    /* JADX INFO: renamed from: k */
    public View f3640k;

    /* JADX INFO: renamed from: l */
    public ViewTreeObserverOnPreDrawListenerC0738g f3641l;

    /* JADX INFO: renamed from: m */
    public boolean f3642m;

    /* JADX INFO: renamed from: n */
    public C0758b2 f3643n;

    /* JADX INFO: renamed from: o */
    public boolean f3644o;

    /* JADX INFO: renamed from: p */
    public Drawable f3645p;

    /* JADX INFO: renamed from: q */
    public ViewGroup.OnHierarchyChangeListener f3646q;

    /* JADX INFO: renamed from: r */
    public InterfaceC0795k0 f3647r;

    /* JADX INFO: renamed from: s */
    public final C0791j0 f3648s;

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    public class C0732a implements InterfaceC0795k0 {
        public C0732a() {
        }

        @Override // androidx.core.view.InterfaceC0795k0
        public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
            return CoordinatorLayout.this.m3674R(c0758b2);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    public interface InterfaceC0733b {
        AbstractC0734c getBehavior();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface InterfaceC0735d {
        Class<? extends AbstractC0734c> value();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    public class ViewGroupOnHierarchyChangeListenerC0736e implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroupOnHierarchyChangeListenerC0736e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3646q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m3663B(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3646q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    public class ViewTreeObserverOnPreDrawListenerC0738g implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC0738g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m3663B(0);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    public static class C0739h implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM3977N = C0762c1.m3977N(view);
            float fM3977N2 = C0762c1.m3977N(view2);
            if (fM3977N > fM3977N2) {
                return -1;
            }
            return fM3977N < fM3977N2 ? 1 : 0;
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        f3625t = r10 != null ? r10.getName() : null;
        f3628w = new C0739h();
        f3626u = new Class[]{Context.class, AttributeSet.class};
        f3627v = new ThreadLocal<>();
        f3629x = new C18593g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        Context context2;
        CoordinatorLayout coordinatorLayout;
        super(context, attributeSet, i10);
        this.f3630a = new ArrayList();
        this.f3631b = new C0740a<>();
        this.f3632c = new ArrayList();
        this.f3634e = new int[2];
        this.f3635f = new int[2];
        this.f3648s = new C0791j0(this);
        TypedArray typedArrayObtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, 0, R$style.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, i10, 0);
        if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            C0762c1.m4015m0(coordinatorLayout, context2, R$styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, 0, R$style.Widget_Support_CoordinatorLayout);
        } else {
            context2 = context;
            coordinatorLayout = this;
            C0762c1.m4015m0(coordinatorLayout, context2, R$styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f3638i = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f3638i.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr = coordinatorLayout.f3638i;
                iArr[i11] = (int) (iArr[i11] * f10);
            }
        }
        coordinatorLayout.f3645p = typedArrayObtainStyledAttributes.getDrawable(R$styleable.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        m3675S();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0736e());
        if (C0762c1.m4038y(this) == 0) {
            C0762c1.m4037x0(this, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static AbstractC0734c m3655E(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f3625t;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<AbstractC0734c>>> threadLocal = f3627v;
            Map<String, Constructor<AbstractC0734c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<AbstractC0734c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f3626u);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            C13026c.m70180a("Could not inflate Behavior subclass ".concat(str), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m3656J(Rect rect) {
        rect.setEmpty();
        f3629x.mo75878a(rect);
    }

    /* JADX INFO: renamed from: M */
    public static int m3657M(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    /* JADX INFO: renamed from: N */
    public static int m3658N(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        return (i10 & 112) == 0 ? i10 | 48 : i10;
    }

    /* JADX INFO: renamed from: O */
    public static int m3659O(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static Rect m3660a() {
        Rect rectMo75879b = f3629x.mo75879b();
        return rectMo75879b == null ? new Rect() : rectMo75879b;
    }

    /* JADX INFO: renamed from: d */
    private static int m3661d(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    /* JADX INFO: renamed from: A */
    public void m3662A(View view, int i10) {
        AbstractC0734c abstractC0734cM3738f;
        C0737f c0737f = (C0737f) view.getLayoutParams();
        if (c0737f.f3661k != null) {
            Rect rectM3660a = m3660a();
            Rect rectM3660a2 = m3660a();
            Rect rectM3660a3 = m3660a();
            m3686m(c0737f.f3661k, rectM3660a);
            m3685l(view, false, rectM3660a2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m3688o(i10, rectM3660a, rectM3660a3, c0737f, measuredWidth, measuredHeight);
            boolean z10 = (rectM3660a3.left == rectM3660a2.left && rectM3660a3.top == rectM3660a2.top) ? false : true;
            m3678e(c0737f, rectM3660a3, measuredWidth, measuredHeight);
            int i11 = rectM3660a3.left - rectM3660a2.left;
            int i12 = rectM3660a3.top - rectM3660a2.top;
            if (i11 != 0) {
                C0762c1.m3988Y(view, i11);
            }
            if (i12 != 0) {
                C0762c1.m3989Z(view, i12);
            }
            if (z10 && (abstractC0734cM3738f = c0737f.m3738f()) != null) {
                abstractC0734cM3738f.mo3718l(this, view, c0737f.f3661k);
            }
            m3656J(rectM3660a);
            m3656J(rectM3660a2);
            m3656J(rectM3660a3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX INFO: renamed from: B */
    public final void m3663B(int i10) {
        int i11;
        AbstractC0734c abstractC0734cM3738f;
        boolean zMo3718l;
        int iM3952A = C0762c1.m3952A(this);
        int size = this.f3630a.size();
        Rect rectM3660a = m3660a();
        Rect rectM3660a2 = m3660a();
        Rect rectM3660a3 = m3660a();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.f3630a.get(i12);
            C0737f c0737f = (C0737f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (c0737f.f3662l == this.f3630a.get(i13)) {
                        m3662A(view, iM3952A);
                    }
                }
                m3685l(view, true, rectM3660a2);
                if (c0737f.f3657g != 0 && !rectM3660a2.isEmpty()) {
                    int iM4300b = C0830t.m4300b(c0737f.f3657g, iM3952A);
                    int i14 = iM4300b & 112;
                    if (i14 == 48) {
                        rectM3660a.top = Math.max(rectM3660a.top, rectM3660a2.bottom);
                    } else if (i14 == 80) {
                        rectM3660a.bottom = Math.max(rectM3660a.bottom, getHeight() - rectM3660a2.top);
                    }
                    int i15 = iM4300b & 7;
                    if (i15 == 3) {
                        rectM3660a.left = Math.max(rectM3660a.left, rectM3660a2.right);
                    } else if (i15 == 5) {
                        rectM3660a.right = Math.max(rectM3660a.right, getWidth() - rectM3660a2.left);
                    }
                }
                if (c0737f.f3658h != 0 && view.getVisibility() == 0) {
                    m3699z(view, rectM3660a, iM3952A);
                }
                if (i10 != 2) {
                    m3690q(view, rectM3660a3);
                    if (!rectM3660a3.equals(rectM3660a2)) {
                        m3669I(view, rectM3660a2);
                        for (i11 = i12 + 1; i11 < size; i11++) {
                            View view2 = this.f3630a.get(i11);
                            C0737f c0737f2 = (C0737f) view2.getLayoutParams();
                            abstractC0734cM3738f = c0737f2.m3738f();
                            if (abstractC0734cM3738f == null && abstractC0734cM3738f.mo3715i(this, view2, view)) {
                                if (i10 == 0 && c0737f2.m3739g()) {
                                    c0737f2.m3743k();
                                } else {
                                    if (i10 != 2) {
                                        zMo3718l = abstractC0734cM3738f.mo3718l(this, view2, view);
                                    } else {
                                        abstractC0734cM3738f.mo3719m(this, view2, view);
                                        zMo3718l = true;
                                    }
                                    if (i10 == 1) {
                                        c0737f2.m3748p(zMo3718l);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i11 < size) {
                        View view3 = this.f3630a.get(i11);
                        C0737f c0737f3 = (C0737f) view3.getLayoutParams();
                        abstractC0734cM3738f = c0737f3.m3738f();
                        if (abstractC0734cM3738f == null) {
                        }
                    }
                }
            }
        }
        m3656J(rectM3660a);
        m3656J(rectM3660a2);
        m3656J(rectM3660a3);
    }

    /* JADX INFO: renamed from: C */
    public void m3664C(View view, int i10) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        if (c0737f.m3733a()) {
            C18248r0.m88772a("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
            return;
        }
        View view2 = c0737f.f3661k;
        if (view2 != null) {
            m3696w(view, view2, i10);
            return;
        }
        int i11 = c0737f.f3655e;
        if (i11 >= 0) {
            m3697x(view, i11, i10);
        } else {
            m3695v(view, i10);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m3665D(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m3666F(AbstractC0734c abstractC0734c, View view, MotionEvent motionEvent, int i10) {
        if (i10 == 0) {
            return abstractC0734c.mo3721o(this, view, motionEvent);
        }
        if (i10 == 1) {
            return abstractC0734c.mo3710H(this, view, motionEvent);
        }
        C18246q0.m88765a();
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m3667G(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f3632c;
        m3692s(list);
        int size = list.size();
        MotionEvent motionEventM3698y = null;
        boolean zM3666F = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = list.get(i11);
            C0737f c0737f = (C0737f) view.getLayoutParams();
            AbstractC0734c abstractC0734cM3738f = c0737f.m3738f();
            if (!(zM3666F || z10) || actionMasked == 0) {
                if (!z10 && !zM3666F && abstractC0734cM3738f != null && (zM3666F = m3666F(abstractC0734cM3738f, view, motionEvent, i10))) {
                    this.f3639j = view;
                    if (actionMasked != 3 && actionMasked != 1) {
                        for (int i12 = 0; i12 < i11; i12++) {
                            View view2 = list.get(i12);
                            AbstractC0734c abstractC0734cM3738f2 = ((C0737f) view2.getLayoutParams()).m3738f();
                            if (abstractC0734cM3738f2 != null) {
                                if (motionEventM3698y == null) {
                                    motionEventM3698y = m3698y(motionEvent);
                                }
                                m3666F(abstractC0734cM3738f2, view2, motionEventM3698y, i10);
                            }
                        }
                    }
                }
                boolean zM3735c = c0737f.m3735c();
                boolean zM3741i = c0737f.m3741i(this, view);
                z10 = zM3741i && !zM3735c;
                if (zM3741i && !z10) {
                    break;
                }
            } else if (abstractC0734cM3738f != null) {
                if (motionEventM3698y == null) {
                    motionEventM3698y = m3698y(motionEvent);
                }
                m3666F(abstractC0734cM3738f, view, motionEventM3698y, i10);
            }
        }
        list.clear();
        if (motionEventM3698y != null) {
            motionEventM3698y.recycle();
        }
        return zM3666F;
    }

    /* JADX INFO: renamed from: H */
    public final void m3668H() {
        this.f3630a.clear();
        this.f3631b.m3756c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C0737f c0737fM3691r = m3691r(childAt);
            c0737fM3691r.m3736d(this, childAt);
            this.f3631b.m3755b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (c0737fM3691r.m3734b(this, childAt, childAt2)) {
                        if (!this.f3631b.m3757d(childAt2)) {
                            this.f3631b.m3755b(childAt2);
                        }
                        this.f3631b.m3754a(childAt2, childAt);
                    }
                }
            }
        }
        this.f3630a.addAll(this.f3631b.m3763j());
        Collections.reverse(this.f3630a);
    }

    /* JADX INFO: renamed from: I */
    public void m3669I(View view, Rect rect) {
        ((C0737f) view.getLayoutParams()).m3749q(rect);
    }

    /* JADX INFO: renamed from: K */
    public void m3670K() {
        if (this.f3637h && this.f3641l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3641l);
        }
        this.f3642m = false;
    }

    /* JADX INFO: renamed from: L */
    public final void m3671L() {
        View view = this.f3639j;
        if (view != null) {
            AbstractC0734c abstractC0734cM3738f = ((C0737f) view.getLayoutParams()).m3738f();
            if (abstractC0734cM3738f != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
                abstractC0734cM3738f.mo3710H(this, this.f3639j, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f3639j = null;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((C0737f) getChildAt(i10).getLayoutParams()).m3745m();
        }
        this.f3636g = false;
    }

    /* JADX INFO: renamed from: P */
    public final void m3672P(View view, int i10) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        int i11 = c0737f.f3659i;
        if (i11 != i10) {
            C0762c1.m3988Y(view, i10 - i11);
            c0737f.f3659i = i10;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m3673Q(View view, int i10) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        int i11 = c0737f.f3660j;
        if (i11 != i10) {
            C0762c1.m3989Z(view, i10 - i11);
            c0737f.f3660j = i10;
        }
    }

    /* JADX INFO: renamed from: R */
    public final C0758b2 m3674R(C0758b2 c0758b2) {
        if (C18589c.m89993a(this.f3643n, c0758b2)) {
            return c0758b2;
        }
        this.f3643n = c0758b2;
        boolean z10 = false;
        boolean z11 = c0758b2 != null && c0758b2.m3872l() > 0;
        this.f3644o = z11;
        if (!z11 && getBackground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        C0758b2 c0758b2M3679f = m3679f(c0758b2);
        requestLayout();
        return c0758b2M3679f;
    }

    /* JADX INFO: renamed from: S */
    public final void m3675S() {
        if (!C0762c1.m4036x(this)) {
            C0762c1.m3955B0(this, null);
            return;
        }
        if (this.f3647r == null) {
            this.f3647r = new C0732a();
        }
        C0762c1.m3955B0(this, this.f3647r);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: renamed from: b */
    public void m3676b() {
        if (this.f3637h) {
            if (this.f3641l == null) {
                this.f3641l = new ViewTreeObserverOnPreDrawListenerC0738g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3641l);
        }
        this.f3642m = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m3677c() {
        int childCount = getChildCount();
        MotionEvent motionEventObtain = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            AbstractC0734c abstractC0734cM3738f = ((C0737f) childAt.getLayoutParams()).m3738f();
            if (abstractC0734cM3738f != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
                }
                abstractC0734cM3738f.mo3721o(this, childAt, motionEventObtain);
            }
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0737f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        AbstractC0734c abstractC0734c = c0737f.f3651a;
        if (abstractC0734c != null) {
            float fM3714h = abstractC0734c.m3714h(this, view);
            if (fM3714h > LlmConfig.TEMPERATURE_MIN) {
                if (this.f3633d == null) {
                    this.f3633d = new Paint();
                }
                this.f3633d.setColor(c0737f.f3651a.m3713g(this, view));
                this.f3633d.setAlpha(m3661d(Math.round(fM3714h * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f3633d);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3645p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3678e(C0737f c0737f, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) c0737f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    /* JADX INFO: renamed from: f */
    public final C0758b2 m3679f(C0758b2 c0758b2) {
        AbstractC0734c abstractC0734cM3738f;
        if (c0758b2.m3875p()) {
            return c0758b2;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (C0762c1.m4036x(childAt) && (abstractC0734cM3738f = ((C0737f) childAt.getLayoutParams()).m3738f()) != null) {
                c0758b2 = abstractC0734cM3738f.m3716j(this, childAt, c0758b2);
                if (c0758b2.m3875p()) {
                    return c0758b2;
                }
            }
        }
        return c0758b2;
    }

    /* JADX INFO: renamed from: g */
    public void m3680g(View view) {
        ArrayList<View> arrayListM3761h = this.f3631b.m3761h(view);
        if (arrayListM3761h == null || arrayListM3761h.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayListM3761h.size(); i10++) {
            View view2 = arrayListM3761h.get(i10);
            AbstractC0734c abstractC0734cM3738f = ((C0737f) view2.getLayoutParams()).m3738f();
            if (abstractC0734cM3738f != null) {
                abstractC0734cM3738f.mo3718l(this, view2, view);
            }
        }
    }

    public List<View> getDependencies(View view) {
        List<View> listM3762i = this.f3631b.m3762i(view);
        return listM3762i == null ? Collections.EMPTY_LIST : listM3762i;
    }

    public final List<View> getDependencySortedChildren() {
        m3668H();
        return Collections.unmodifiableList(this.f3630a);
    }

    public List<View> getDependents(View view) {
        List<View> listM3760g = this.f3631b.m3760g(view);
        return listM3760g == null ? Collections.EMPTY_LIST : listM3760g;
    }

    public final C0758b2 getLastWindowInsets() {
        return this.f3643n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3648s.m4194a();
    }

    public Drawable getStatusBarBackground() {
        return this.f3645p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX INFO: renamed from: h */
    public void m3681h() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m3693t(getChildAt(i10))) {
                z10 = true;
                break;
            }
        }
        if (z10 != this.f3642m) {
            if (z10) {
                m3676b();
            } else {
                m3670K();
            }
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C0737f generateDefaultLayoutParams() {
        return new C0737f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C0737f generateLayoutParams(AttributeSet attributeSet) {
        return new C0737f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C0737f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0737f) {
            return new C0737f((C0737f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0737f((ViewGroup.MarginLayoutParams) layoutParams) : new C0737f(layoutParams);
    }

    /* JADX INFO: renamed from: l */
    public void m3685l(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            m3686m(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: m */
    public void m3686m(View view, Rect rect) {
        C0741b.m3766a(this, view, rect);
    }

    /* JADX INFO: renamed from: n */
    public void m3687n(View view, int i10, Rect rect, Rect rect2) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m3688o(i10, rect, rect2, c0737f, measuredWidth, measuredHeight);
        m3678e(c0737f, rect2, measuredWidth, measuredHeight);
    }

    /* JADX INFO: renamed from: o */
    public final void m3688o(int i10, Rect rect, Rect rect2, C0737f c0737f, int i11, int i12) {
        int iWidth;
        int iHeight;
        int iM4300b = C0830t.m4300b(m3657M(c0737f.f3653c), i10);
        int iM4300b2 = C0830t.m4300b(m3658N(c0737f.f3654d), i10);
        int i13 = iM4300b & 7;
        int i14 = iM4300b & 112;
        int i15 = iM4300b2 & 7;
        int i16 = iM4300b2 & 112;
        if (i15 != 1) {
            iWidth = i15 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i16 != 16) {
            iHeight = i16 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i13 == 1) {
            iWidth -= i11 / 2;
        } else if (i13 != 5) {
            iWidth -= i11;
        }
        if (i14 == 16) {
            iHeight -= i12 / 2;
        } else if (i14 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m3671L();
        if (this.f3642m) {
            if (this.f3641l == null) {
                this.f3641l = new ViewTreeObserverOnPreDrawListenerC0738g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3641l);
        }
        if (this.f3643n == null && C0762c1.m4036x(this)) {
            C0762c1.m4013l0(this);
        }
        this.f3637h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3671L();
        if (this.f3642m && this.f3641l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3641l);
        }
        View view = this.f3640k;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f3637h = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3644o || this.f3645p == null) {
            return;
        }
        C0758b2 c0758b2 = this.f3643n;
        int iM3872l = c0758b2 != null ? c0758b2.m3872l() : 0;
        if (iM3872l > 0) {
            this.f3645p.setBounds(0, 0, getWidth(), iM3872l);
            this.f3645p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m3671L();
        }
        boolean zM3667G = m3667G(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM3667G;
        }
        this.f3639j = null;
        m3671L();
        return zM3667G;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AbstractC0734c abstractC0734cM3738f;
        int iM3952A = C0762c1.m3952A(this);
        int size = this.f3630a.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = this.f3630a.get(i14);
            if (view.getVisibility() != 8 && ((abstractC0734cM3738f = ((C0737f) view.getLayoutParams()).m3738f()) == null || !abstractC0734cM3738f.mo3722p(this, view, iM3952A))) {
                m3664C(view, iM3952A);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        AbstractC0734c abstractC0734cM3738f;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        int i22;
        int i23;
        boolean zMo3723q;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m3668H();
        coordinatorLayout.m3681h();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iM3952A = C0762c1.m3952A(coordinatorLayout);
        boolean z10 = iM3952A == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f3643n != null && C0762c1.m4036x(coordinatorLayout);
        int size3 = coordinatorLayout.f3630a.size();
        int i26 = 0;
        int iCombineMeasuredStates = 0;
        while (i26 < size3) {
            View view2 = coordinatorLayout.f3630a.get(i26);
            int i27 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i17 = size3;
                i13 = i26;
                i18 = paddingLeft;
                i15 = iM3952A;
                suggestedMinimumWidth = i27;
                i22 = paddingRight;
            } else {
                C0737f c0737f = (C0737f) view2.getLayoutParams();
                int i28 = c0737f.f3655e;
                if (i28 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                } else {
                    int iM3689p = coordinatorLayout.m3689p(i28);
                    int iM4300b = C0830t.m4300b(m3659O(c0737f.f3653c), iM3952A) & 7;
                    i12 = suggestedMinimumHeight;
                    if ((iM4300b != 3 || z10) && !(iM4300b == 5 && z10)) {
                        if ((iM4300b == 5 && !z10) || (iM4300b == 3 && z10)) {
                            iMax = Math.max(0, iM3689p - paddingLeft);
                        }
                        if (z11 || C0762c1.m4036x(view2)) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int iM3870j = coordinatorLayout.f3643n.m3870j() + coordinatorLayout.f3643n.m3871k();
                            int iM3872l = coordinatorLayout.f3643n.m3872l() + coordinatorLayout.f3643n.m3869i();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM3870j, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM3872l, mode2);
                        }
                        abstractC0734cM3738f = c0737f.m3738f();
                        if (abstractC0734cM3738f != null) {
                            i17 = size3;
                            int i29 = iMakeMeasureSpec;
                            view = view2;
                            int i30 = i12;
                            i15 = iM3952A;
                            i16 = i30;
                            i18 = paddingLeft;
                            i19 = i27;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                            int i31 = iMakeMeasureSpec2;
                            zMo3723q = abstractC0734cM3738f.mo3723q(this, view, i29, i14, i31, 0);
                            i21 = i29;
                            i20 = i31;
                            if (zMo3723q) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin + ((ViewGroup.MarginLayoutParams) c0737f).rightMargin);
                            int iMax2 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin + ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i32 = i12;
                            i15 = iM3952A;
                            i16 = i32;
                            i17 = size3;
                            i18 = paddingLeft;
                            i19 = i27;
                            i20 = iMakeMeasureSpec2;
                            i21 = iMakeMeasureSpec;
                            view = view2;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.m3665D(view3, i21, i14, i20, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin + ((ViewGroup.MarginLayoutParams) c0737f).rightMargin);
                        int iMax3 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin + ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM3689p);
                    }
                    int i33 = i26;
                    i14 = iMax;
                    i13 = i33;
                    if (z11) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    abstractC0734cM3738f = c0737f.m3738f();
                    if (abstractC0734cM3738f != null) {
                        i17 = size3;
                        int i210 = iMakeMeasureSpec;
                        view = view2;
                        int i34 = i12;
                        i15 = iM3952A;
                        i16 = i34;
                        i18 = paddingLeft;
                        i19 = i27;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                        int i35 = iMakeMeasureSpec2;
                        zMo3723q = abstractC0734cM3738f.mo3723q(this, view, i210, i14, i35, 0);
                        i21 = i210;
                        i20 = i35;
                        if (zMo3723q) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin + ((ViewGroup.MarginLayoutParams) c0737f).rightMargin);
                        int iMax4 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin + ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i36 = i12;
                        i15 = iM3952A;
                        i16 = i36;
                        i17 = size3;
                        i18 = paddingLeft;
                        i19 = i27;
                        i20 = iMakeMeasureSpec2;
                        i21 = iMakeMeasureSpec;
                        view = view2;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.m3665D(view4, i21, i14, i20, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin + ((ViewGroup.MarginLayoutParams) c0737f).rightMargin);
                    int iMax5 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin + ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i13 = i26;
                i14 = 0;
                if (z11) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                abstractC0734cM3738f = c0737f.m3738f();
                if (abstractC0734cM3738f != null) {
                    i17 = size3;
                    int i211 = iMakeMeasureSpec;
                    view = view2;
                    int i37 = i12;
                    i15 = iM3952A;
                    i16 = i37;
                    i18 = paddingLeft;
                    i19 = i27;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                    int i38 = iMakeMeasureSpec2;
                    zMo3723q = abstractC0734cM3738f.mo3723q(this, view, i211, i14, i38, 0);
                    i21 = i211;
                    i20 = i38;
                    if (zMo3723q) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin + ((ViewGroup.MarginLayoutParams) c0737f).rightMargin);
                    int iMax6 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin + ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i39 = i12;
                    i15 = iM3952A;
                    i16 = i39;
                    i17 = size3;
                    i18 = paddingLeft;
                    i19 = i27;
                    i20 = iMakeMeasureSpec2;
                    i21 = iMakeMeasureSpec;
                    view = view2;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.m3665D(view5, i21, i14, i20, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin + ((ViewGroup.MarginLayoutParams) c0737f).rightMargin);
                int iMax7 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin + ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i26 = i13 + 1;
            paddingLeft = i18;
            paddingRight = i22;
            iM3952A = i15;
            size3 = i17;
        }
        int i40 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & i40), View.resolveSizeAndState(suggestedMinimumHeight, i11, i40 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        AbstractC0734c abstractC0734cM3738f;
        View view2;
        float f12;
        float f13;
        boolean z11;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zM3724r = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
                z11 = z10;
            } else {
                C0737f c0737f = (C0737f) childAt.getLayoutParams();
                if (c0737f.m3742j(0) && (abstractC0734cM3738f = c0737f.m3738f()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    zM3724r |= abstractC0734cM3738f.m3724r(this, childAt, view2, f12, f13, z11);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
            z10 = z11;
        }
        if (zM3724r) {
            m3663B(1);
        }
        return zM3724r;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        AbstractC0734c abstractC0734cM3738f;
        View view2;
        float f12;
        float f13;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zMo3725s = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
            } else {
                C0737f c0737f = (C0737f) childAt.getLayoutParams();
                if (c0737f.m3742j(0) && (abstractC0734cM3738f = c0737f.m3738f()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    zMo3725s |= abstractC0734cM3738f.mo3725s(this, childAt, view2, f12, f13);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
        }
        return zMo3725s;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        AbstractC0734c abstractC0734cM3738f;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0737f c0737f = (C0737f) childAt.getLayoutParams();
                if (c0737f.m3742j(i12) && (abstractC0734cM3738f = c0737f.m3738f()) != null) {
                    int[] iArr2 = this.f3634e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0734cM3738f.mo3727u(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f3634e;
                    iMax = i10 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f3634e;
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            m3663B(1);
        }
    }

    @Override // androidx.core.view.InterfaceC0783h0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        AbstractC0734c abstractC0734cM3738f;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C0737f c0737f = (C0737f) childAt.getLayoutParams();
                if (c0737f.m3742j(i14) && (abstractC0734cM3738f = c0737f.m3738f()) != null) {
                    int[] iArr2 = this.f3634e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0734cM3738f.mo3730x(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f3634e;
                    iMax = i12 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f3634e;
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            m3663B(1);
        }
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        AbstractC0734c abstractC0734cM3738f;
        View view3;
        View view4;
        int i12;
        int i13;
        this.f3648s.m4196c(view, view2, i10, i11);
        this.f3640k = view2;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            C0737f c0737f = (C0737f) childAt.getLayoutParams();
            if (c0737f.m3742j(i11) && (abstractC0734cM3738f = c0737f.m3738f()) != null) {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
                abstractC0734cM3738f.m3732z(this, childAt, view3, view4, i12, i13);
            } else {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
            }
            i14++;
            view = view3;
            view2 = view4;
            i10 = i12;
            i11 = i13;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        SparseArray<Parcelable> sparseArray = savedState.behaviorStates;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            AbstractC0734c abstractC0734cM3738f = m3691r(childAt).m3738f();
            if (id2 != -1 && abstractC0734cM3738f != null && (parcelable2 = sparseArray.get(id2)) != null) {
                abstractC0734cM3738f.mo3704B(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableMo3705C;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            AbstractC0734c abstractC0734cM3738f = ((C0737f) childAt.getLayoutParams()).m3738f();
            if (id2 != -1 && abstractC0734cM3738f != null && (parcelableMo3705C = abstractC0734cM3738f.mo3705C(this, childAt)) != null) {
                sparseArray.append(id2, parcelableMo3705C);
            }
        }
        savedState.behaviorStates = sparseArray;
        return savedState;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0737f c0737f = (C0737f) childAt.getLayoutParams();
                AbstractC0734c abstractC0734cM3738f = c0737f.m3738f();
                if (abstractC0734cM3738f != null) {
                    boolean zMo3707E = abstractC0734cM3738f.mo3707E(this, childAt, view, view2, i10, i11);
                    z10 |= zMo3707E;
                    c0737f.m3750r(i11, zMo3707E);
                } else {
                    c0737f.m3750r(i11, false);
                }
            }
        }
        return z10;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onStopNestedScroll(View view, int i10) {
        this.f3648s.m4198e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C0737f c0737f = (C0737f) childAt.getLayoutParams();
            if (c0737f.m3742j(i10)) {
                AbstractC0734c abstractC0734cM3738f = c0737f.m3738f();
                if (abstractC0734cM3738f != null) {
                    abstractC0734cM3738f.mo3709G(this, childAt, view, i10);
                }
                c0737f.m3744l(i10);
                c0737f.m3743k();
            }
        }
        this.f3640k = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM3667G;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f3639j;
        boolean z10 = false;
        if (view != null) {
            AbstractC0734c abstractC0734cM3738f = ((C0737f) view.getLayoutParams()).m3738f();
            zM3667G = abstractC0734cM3738f != null ? abstractC0734cM3738f.mo3710H(this, this.f3639j, motionEvent) : false;
        } else {
            zM3667G = m3667G(motionEvent, 1);
            if (actionMasked != 0 && zM3667G) {
                z10 = true;
            }
        }
        if (this.f3639j == null || actionMasked == 3) {
            zM3667G |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventM3698y = m3698y(motionEvent);
            super.onTouchEvent(motionEventM3698y);
            motionEventM3698y.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zM3667G;
        }
        this.f3639j = null;
        m3671L();
        return zM3667G;
    }

    /* JADX INFO: renamed from: p */
    public final int m3689p(int i10) {
        int[] iArr = this.f3638i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public void m3690q(View view, Rect rect) {
        rect.set(((C0737f) view.getLayoutParams()).m3740h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public C0737f m3691r(View view) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        if (!c0737f.f3652b) {
            if (view instanceof InterfaceC0733b) {
                AbstractC0734c behavior = ((InterfaceC0733b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c0737f.m3747o(behavior);
                c0737f.f3652b = true;
                return c0737f;
            }
            InterfaceC0735d interfaceC0735d = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC0735d = (InterfaceC0735d) superclass.getAnnotation(InterfaceC0735d.class);
                if (interfaceC0735d != null) {
                    break;
                }
            }
            if (interfaceC0735d != null) {
                try {
                    c0737f.m3747o(interfaceC0735d.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC0735d.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            c0737f.f3652b = true;
        }
        return c0737f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        AbstractC0734c abstractC0734cM3738f = ((C0737f) view.getLayoutParams()).m3738f();
        if (abstractC0734cM3738f == null || !abstractC0734cM3738f.mo3703A(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f3636g) {
            return;
        }
        if (this.f3639j == null) {
            m3677c();
        }
        m3671L();
        this.f3636g = true;
    }

    /* JADX INFO: renamed from: s */
    public final void m3692s(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator<View> comparator = f3628w;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        m3675S();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3646q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f3645p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3645p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f3645p.setState(getDrawableState());
                }
                C15846a.m81057m(this.f3645p, C0762c1.m3952A(this));
                this.f3645p.setVisible(getVisibility() == 0, false);
                this.f3645p.setCallback(this);
            }
            C0762c1.m4001f0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? C14715a.m76423d(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f3645p;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f3645p.setVisible(z10, false);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3693t(View view) {
        return this.f3631b.m3764k(view);
    }

    /* JADX INFO: renamed from: u */
    public boolean m3694u(View view, int i10, int i11) {
        Rect rectM3660a = m3660a();
        m3686m(view, rectM3660a);
        try {
            return rectM3660a.contains(i10, i11);
        } finally {
            m3656J(rectM3660a);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m3695v(View view, int i10) {
        C0737f c0737f = (C0737f) view.getLayoutParams();
        Rect rectM3660a = m3660a();
        rectM3660a.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0737f).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
        if (this.f3643n != null && C0762c1.m4036x(this) && !C0762c1.m4036x(view)) {
            rectM3660a.left += this.f3643n.m3870j();
            rectM3660a.top += this.f3643n.m3872l();
            rectM3660a.right -= this.f3643n.m3871k();
            rectM3660a.bottom -= this.f3643n.m3869i();
        }
        Rect rectM3660a2 = m3660a();
        C0830t.m4299a(m3658N(c0737f.f3653c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM3660a, rectM3660a2, i10);
        view.layout(rectM3660a2.left, rectM3660a2.top, rectM3660a2.right, rectM3660a2.bottom);
        m3656J(rectM3660a);
        m3656J(rectM3660a2);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3645p;
    }

    /* JADX INFO: renamed from: w */
    public final void m3696w(View view, View view2, int i10) {
        Rect rectM3660a = m3660a();
        Rect rectM3660a2 = m3660a();
        try {
            m3686m(view2, rectM3660a);
            m3687n(view, i10, rectM3660a, rectM3660a2);
            view.layout(rectM3660a2.left, rectM3660a2.top, rectM3660a2.right, rectM3660a2.bottom);
        } finally {
            m3656J(rectM3660a);
            m3656J(rectM3660a2);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m3697x(View view, int i10, int i11) {
        int i12;
        C0737f c0737f = (C0737f) view.getLayoutParams();
        int iM4300b = C0830t.m4300b(m3659O(c0737f.f3653c), i11);
        int i13 = iM4300b & 7;
        int i14 = iM4300b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int iM3689p = m3689p(i10) - measuredWidth;
        if (i13 == 1) {
            iM3689p += measuredWidth / 2;
        } else if (i13 == 5) {
            iM3689p += measuredWidth;
        }
        if (i14 != 16) {
            i12 = i14 != 80 ? 0 : measuredHeight;
        } else {
            i12 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin, Math.min(iM3689p, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0737f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: y */
    public final MotionEvent m3698y(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: z */
    public final void m3699z(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (C0762c1.m3983T(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0737f c0737f = (C0737f) view.getLayoutParams();
            AbstractC0734c abstractC0734cM3738f = c0737f.m3738f();
            Rect rectM3660a = m3660a();
            Rect rectM3660a2 = m3660a();
            rectM3660a2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC0734cM3738f == null || !abstractC0734cM3738f.mo3712f(this, view, rectM3660a)) {
                rectM3660a.set(rectM3660a2);
            } else if (!rectM3660a2.contains(rectM3660a)) {
                C17168a.m84758a("Rect should be within the child's bounds. Rect:", rectM3660a.toShortString(), " | Bounds:", rectM3660a2.toShortString());
                return;
            }
            m3656J(rectM3660a2);
            if (rectM3660a.isEmpty()) {
                m3656J(rectM3660a);
                return;
            }
            int iM4300b = C0830t.m4300b(c0737f.f3658h, i10);
            boolean z12 = true;
            if ((iM4300b & 48) != 48 || (i15 = (rectM3660a.top - ((ViewGroup.MarginLayoutParams) c0737f).topMargin) - c0737f.f3660j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                m3673Q(view, i16 - i15);
                z10 = true;
            }
            if ((iM4300b & 80) == 80 && (height = ((getHeight() - rectM3660a.bottom) - ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin) + c0737f.f3660j) < (i14 = rect.bottom)) {
                m3673Q(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                m3673Q(view, 0);
            }
            if ((iM4300b & 3) != 3 || (i12 = (rectM3660a.left - ((ViewGroup.MarginLayoutParams) c0737f).leftMargin) - c0737f.f3659i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                m3672P(view, i13 - i12);
                z11 = true;
            }
            if ((iM4300b & 5) != 5 || (width = ((getWidth() - rectM3660a.right) - ((ViewGroup.MarginLayoutParams) c0737f).rightMargin) + c0737f.f3659i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                m3672P(view, width - i11);
            }
            if (!z12) {
                m3672P(view, 0);
            }
            m3656J(rectM3660a);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    public static abstract class AbstractC0734c<V extends View> {
        public AbstractC0734c() {
        }

        /* JADX INFO: renamed from: A */
        public boolean mo3703A(CoordinatorLayout coordinatorLayout, V v10, Rect rect, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: B */
        public void mo3704B(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: C */
        public Parcelable mo3705C(CoordinatorLayout coordinatorLayout, V v10) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* JADX INFO: renamed from: D */
        public boolean m3706D(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10) {
            return false;
        }

        /* JADX INFO: renamed from: E */
        public boolean mo3707E(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
            if (i11 == 0) {
                return m3706D(coordinatorLayout, v10, view, view2, i10);
            }
            return false;
        }

        @Deprecated
        /* JADX INFO: renamed from: F */
        public void m3708F(CoordinatorLayout coordinatorLayout, V v10, View view) {
        }

        /* JADX INFO: renamed from: G */
        public void mo3709G(CoordinatorLayout coordinatorLayout, V v10, View view, int i10) {
            if (i10 == 0) {
                m3708F(coordinatorLayout, v10, view);
            }
        }

        /* JADX INFO: renamed from: H */
        public boolean mo3710H(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public boolean m3711e(CoordinatorLayout coordinatorLayout, V v10) {
            return m3714h(coordinatorLayout, v10) > LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: f */
        public boolean mo3712f(CoordinatorLayout coordinatorLayout, V v10, Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: g */
        public int m3713g(CoordinatorLayout coordinatorLayout, V v10) {
            return -16777216;
        }

        /* JADX INFO: renamed from: h */
        public float m3714h(CoordinatorLayout coordinatorLayout, V v10) {
            return LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: i */
        public boolean mo3715i(CoordinatorLayout coordinatorLayout, V v10, View view) {
            return false;
        }

        /* JADX INFO: renamed from: j */
        public C0758b2 m3716j(CoordinatorLayout coordinatorLayout, V v10, C0758b2 c0758b2) {
            return c0758b2;
        }

        /* JADX INFO: renamed from: k */
        public void mo3717k(C0737f c0737f) {
        }

        /* JADX INFO: renamed from: l */
        public boolean mo3718l(CoordinatorLayout coordinatorLayout, V v10, View view) {
            return false;
        }

        /* JADX INFO: renamed from: m */
        public void mo3719m(CoordinatorLayout coordinatorLayout, V v10, View view) {
        }

        /* JADX INFO: renamed from: n */
        public void mo3720n() {
        }

        /* JADX INFO: renamed from: o */
        public boolean mo3721o(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: p */
        public boolean mo3722p(CoordinatorLayout coordinatorLayout, V v10, int i10) {
            return false;
        }

        /* JADX INFO: renamed from: q */
        public boolean mo3723q(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public boolean m3724r(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: s */
        public boolean mo3725s(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11) {
            return false;
        }

        @Deprecated
        /* JADX INFO: renamed from: t */
        public void m3726t(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr) {
        }

        /* JADX INFO: renamed from: u */
        public void mo3727u(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
            if (i12 == 0) {
                m3726t(coordinatorLayout, v10, view, i10, i11, iArr);
            }
        }

        @Deprecated
        /* JADX INFO: renamed from: v */
        public void m3728v(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13) {
        }

        @Deprecated
        /* JADX INFO: renamed from: w */
        public void m3729w(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                m3728v(coordinatorLayout, v10, view, i10, i11, i12, i13);
            }
        }

        /* JADX INFO: renamed from: x */
        public void mo3730x(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            m3729w(coordinatorLayout, v10, view, i10, i11, i12, i13, i14);
        }

        @Deprecated
        /* JADX INFO: renamed from: y */
        public void m3731y(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10) {
        }

        /* JADX INFO: renamed from: z */
        public void m3732z(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
            if (i11 == 0) {
                m3731y(coordinatorLayout, v10, view, view2, i10);
            }
        }

        public AbstractC0734c(Context context, AttributeSet attributeSet) {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0731a();
        SparseArray<Parcelable> behaviorStates;

        /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState$a */
        public class C0731a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.behaviorStates = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.behaviorStates.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.behaviorStates;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.behaviorStates.keyAt(i11);
                parcelableArr[i11] = this.behaviorStates.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    public static class C0737f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public AbstractC0734c f3651a;

        /* JADX INFO: renamed from: b */
        public boolean f3652b;

        /* JADX INFO: renamed from: c */
        public int f3653c;

        /* JADX INFO: renamed from: d */
        public int f3654d;

        /* JADX INFO: renamed from: e */
        public int f3655e;

        /* JADX INFO: renamed from: f */
        public int f3656f;

        /* JADX INFO: renamed from: g */
        public int f3657g;

        /* JADX INFO: renamed from: h */
        public int f3658h;

        /* JADX INFO: renamed from: i */
        public int f3659i;

        /* JADX INFO: renamed from: j */
        public int f3660j;

        /* JADX INFO: renamed from: k */
        public View f3661k;

        /* JADX INFO: renamed from: l */
        public View f3662l;

        /* JADX INFO: renamed from: m */
        public boolean f3663m;

        /* JADX INFO: renamed from: n */
        public boolean f3664n;

        /* JADX INFO: renamed from: o */
        public boolean f3665o;

        /* JADX INFO: renamed from: p */
        public boolean f3666p;

        /* JADX INFO: renamed from: q */
        public final Rect f3667q;

        /* JADX INFO: renamed from: r */
        public Object f3668r;

        public C0737f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3652b = false;
            this.f3653c = 0;
            this.f3654d = 0;
            this.f3655e = -1;
            this.f3656f = -1;
            this.f3657g = 0;
            this.f3658h = 0;
            this.f3667q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout_Layout);
            this.f3653c = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f3656f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f3654d = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f3655e = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f3657g = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f3658h = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.CoordinatorLayout_Layout_layout_behavior);
            this.f3652b = zHasValue;
            if (zHasValue) {
                this.f3651a = CoordinatorLayout.m3655E(context, attributeSet, typedArrayObtainStyledAttributes.getString(R$styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC0734c abstractC0734c = this.f3651a;
            if (abstractC0734c != null) {
                abstractC0734c.mo3717k(this);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m3733a() {
            return this.f3661k == null && this.f3656f != -1;
        }

        /* JADX INFO: renamed from: b */
        public boolean m3734b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f3662l || m3751s(view2, C0762c1.m3952A(coordinatorLayout))) {
                return true;
            }
            AbstractC0734c abstractC0734c = this.f3651a;
            return abstractC0734c != null && abstractC0734c.mo3715i(coordinatorLayout, view, view2);
        }

        /* JADX INFO: renamed from: c */
        public boolean m3735c() {
            if (this.f3651a == null) {
                this.f3663m = false;
            }
            return this.f3663m;
        }

        /* JADX INFO: renamed from: d */
        public View m3736d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f3656f == -1) {
                this.f3662l = null;
                this.f3661k = null;
                return null;
            }
            if (this.f3661k == null || !m3752t(view, coordinatorLayout)) {
                m3746n(view, coordinatorLayout);
            }
            return this.f3661k;
        }

        /* JADX INFO: renamed from: e */
        public int m3737e() {
            return this.f3656f;
        }

        /* JADX INFO: renamed from: f */
        public AbstractC0734c m3738f() {
            return this.f3651a;
        }

        /* JADX INFO: renamed from: g */
        public boolean m3739g() {
            return this.f3666p;
        }

        /* JADX INFO: renamed from: h */
        public Rect m3740h() {
            return this.f3667q;
        }

        /* JADX INFO: renamed from: i */
        public boolean m3741i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f3663m;
            if (z10) {
                return true;
            }
            AbstractC0734c abstractC0734c = this.f3651a;
            boolean zM3711e = (abstractC0734c != null ? abstractC0734c.m3711e(coordinatorLayout, view) : false) | z10;
            this.f3663m = zM3711e;
            return zM3711e;
        }

        /* JADX INFO: renamed from: j */
        public boolean m3742j(int i10) {
            if (i10 == 0) {
                return this.f3664n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f3665o;
        }

        /* JADX INFO: renamed from: k */
        public void m3743k() {
            this.f3666p = false;
        }

        /* JADX INFO: renamed from: l */
        public void m3744l(int i10) {
            m3750r(i10, false);
        }

        /* JADX INFO: renamed from: m */
        public void m3745m() {
            this.f3663m = false;
        }

        /* JADX INFO: renamed from: n */
        public final void m3746n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f3656f);
            this.f3661k = viewFindViewById;
            if (viewFindViewById == null) {
                if (!coordinatorLayout.isInEditMode()) {
                    C1205k0.m6521a("Could not find CoordinatorLayout descendant view with id ", coordinatorLayout.getResources().getResourceName(this.f3656f), " to anchor view ", view);
                    return;
                } else {
                    this.f3662l = null;
                    this.f3661k = null;
                    return;
                }
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    C18248r0.m88772a("View can not be anchored to the the parent CoordinatorLayout");
                    return;
                } else {
                    this.f3662l = null;
                    this.f3661k = null;
                    return;
                }
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        C18248r0.m88772a("Anchor must not be a descendant of the anchored view");
                        return;
                    } else {
                        this.f3662l = null;
                        this.f3661k = null;
                        return;
                    }
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f3662l = viewFindViewById;
        }

        /* JADX INFO: renamed from: o */
        public void m3747o(AbstractC0734c abstractC0734c) {
            AbstractC0734c abstractC0734c2 = this.f3651a;
            if (abstractC0734c2 != abstractC0734c) {
                if (abstractC0734c2 != null) {
                    abstractC0734c2.mo3720n();
                }
                this.f3651a = abstractC0734c;
                this.f3668r = null;
                this.f3652b = true;
                if (abstractC0734c != null) {
                    abstractC0734c.mo3717k(this);
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public void m3748p(boolean z10) {
            this.f3666p = z10;
        }

        /* JADX INFO: renamed from: q */
        public void m3749q(Rect rect) {
            this.f3667q.set(rect);
        }

        /* JADX INFO: renamed from: r */
        public void m3750r(int i10, boolean z10) {
            if (i10 == 0) {
                this.f3664n = z10;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f3665o = z10;
            }
        }

        /* JADX INFO: renamed from: s */
        public final boolean m3751s(View view, int i10) {
            int iM4300b = C0830t.m4300b(((C0737f) view.getLayoutParams()).f3657g, i10);
            return iM4300b != 0 && (C0830t.m4300b(this.f3658h, i10) & iM4300b) == iM4300b;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m3752t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f3661k.getId() != this.f3656f) {
                return false;
            }
            View view2 = this.f3661k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f3662l = null;
                    this.f3661k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f3662l = view2;
            return true;
        }

        public C0737f(int i10, int i11) {
            super(i10, i11);
            this.f3652b = false;
            this.f3653c = 0;
            this.f3654d = 0;
            this.f3655e = -1;
            this.f3656f = -1;
            this.f3657g = 0;
            this.f3658h = 0;
            this.f3667q = new Rect();
        }

        public C0737f(C0737f c0737f) {
            super((ViewGroup.MarginLayoutParams) c0737f);
            this.f3652b = false;
            this.f3653c = 0;
            this.f3654d = 0;
            this.f3655e = -1;
            this.f3656f = -1;
            this.f3657g = 0;
            this.f3658h = 0;
            this.f3667q = new Rect();
        }

        public C0737f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3652b = false;
            this.f3653c = 0;
            this.f3654d = 0;
            this.f3655e = -1;
            this.f3656f = -1;
            this.f3657g = 0;
            this.f3658h = 0;
            this.f3667q = new Rect();
        }

        public C0737f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3652b = false;
            this.f3653c = 0;
            this.f3654d = 0;
            this.f3655e = -1;
            this.f3656f = -1;
            this.f3657g = 0;
            this.f3658h = 0;
            this.f3667q = new Rect();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f3635f);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }
}
