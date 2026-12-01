package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C0750a;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.R$attr;
import androidx.drawerlayout.R$dimen;
import androidx.drawerlayout.R$styleable;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.math.C17283a;
import p402j1.C14715a;
import p447l1.C15613h;
import p470m1.C15846a;
import p490n6.C16412h0;
import p588qo.C17791b;
import p646u1.C18939t;
import p646u1.InterfaceC18942w;
import p744y1.C20379c;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* JADX INFO: renamed from: L */
    public static final int[] f3953L = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: M */
    public static final int[] f3954M = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: N */
    public static final boolean f3955N = true;

    /* JADX INFO: renamed from: O */
    public static final boolean f3956O = true;

    /* JADX INFO: renamed from: P */
    public static boolean f3957P;

    /* JADX INFO: renamed from: A */
    public CharSequence f3958A;

    /* JADX INFO: renamed from: B */
    public Object f3959B;

    /* JADX INFO: renamed from: C */
    public boolean f3960C;

    /* JADX INFO: renamed from: D */
    public Drawable f3961D;

    /* JADX INFO: renamed from: E */
    public Drawable f3962E;

    /* JADX INFO: renamed from: F */
    public Drawable f3963F;

    /* JADX INFO: renamed from: G */
    public Drawable f3964G;

    /* JADX INFO: renamed from: H */
    public final ArrayList<View> f3965H;

    /* JADX INFO: renamed from: I */
    public Rect f3966I;

    /* JADX INFO: renamed from: J */
    public Matrix f3967J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC18942w f3968K;

    /* JADX INFO: renamed from: a */
    public final C0907d f3969a;

    /* JADX INFO: renamed from: b */
    public float f3970b;

    /* JADX INFO: renamed from: c */
    public int f3971c;

    /* JADX INFO: renamed from: d */
    public int f3972d;

    /* JADX INFO: renamed from: e */
    public float f3973e;

    /* JADX INFO: renamed from: f */
    public Paint f3974f;

    /* JADX INFO: renamed from: g */
    public final C20379c f3975g;

    /* JADX INFO: renamed from: h */
    public final C20379c f3976h;

    /* JADX INFO: renamed from: i */
    public final C0911h f3977i;

    /* JADX INFO: renamed from: j */
    public final C0911h f3978j;

    /* JADX INFO: renamed from: k */
    public int f3979k;

    /* JADX INFO: renamed from: l */
    public boolean f3980l;

    /* JADX INFO: renamed from: m */
    public boolean f3981m;

    /* JADX INFO: renamed from: n */
    public int f3982n;

    /* JADX INFO: renamed from: o */
    public int f3983o;

    /* JADX INFO: renamed from: p */
    public int f3984p;

    /* JADX INFO: renamed from: q */
    public int f3985q;

    /* JADX INFO: renamed from: r */
    public boolean f3986r;

    /* JADX INFO: renamed from: s */
    public InterfaceC0908e f3987s;

    /* JADX INFO: renamed from: t */
    public List<InterfaceC0908e> f3988t;

    /* JADX INFO: renamed from: u */
    public float f3989u;

    /* JADX INFO: renamed from: v */
    public float f3990v;

    /* JADX INFO: renamed from: w */
    public Drawable f3991w;

    /* JADX INFO: renamed from: x */
    public Drawable f3992x;

    /* JADX INFO: renamed from: y */
    public Drawable f3993y;

    /* JADX INFO: renamed from: z */
    public CharSequence f3994z;

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    public class C0904a implements InterfaceC18942w {
        public C0904a() {
        }

        @Override // p646u1.InterfaceC18942w
        /* JADX INFO: renamed from: a */
        public boolean mo4625a(View view, InterfaceC18942w.a aVar) {
            if (!DrawerLayout.this.m4619x(view) || DrawerLayout.this.getDrawerLockMode(view) == 2) {
                return false;
            }
            DrawerLayout.this.m4602d(view);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    public class ViewOnApplyWindowInsetsListenerC0905b implements View.OnApplyWindowInsetsListener {
        public ViewOnApplyWindowInsetsListenerC0905b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m4593J(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    public class C0906c extends C0750a {

        /* JADX INFO: renamed from: d */
        public final Rect f3997d = new Rect();

        public C0906c() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: a */
        public boolean mo3804a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo3804a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM4612n = DrawerLayout.this.m4612n();
            if (viewM4612n == null) {
                return true;
            }
            CharSequence drawerTitle = DrawerLayout.this.getDrawerTitle(DrawerLayout.this.m4613o(viewM4612n));
            if (drawerTitle == null) {
                return true;
            }
            text.add(drawerTitle);
            return true;
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: f */
        public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3808f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            if (DrawerLayout.f3955N) {
                super.mo3809g(view, c18939t);
            } else {
                C18939t c18939tM91938W = C18939t.m91938W(c18939t);
                super.mo3809g(view, c18939tM91938W);
                c18939t.m91946C0(view);
                Object objM3964G = C0762c1.m3964G(view);
                if (objM3964G instanceof View) {
                    c18939t.m92014v0((View) objM3964G);
                }
                m4627o(c18939t, c18939tM91938W);
                c18939tM91938W.m91971Y();
                m4626n(c18939t, (ViewGroup) view);
            }
            c18939t.m91986g0("androidx.drawerlayout.widget.DrawerLayout");
            c18939t.m91999n0(false);
            c18939t.m92001o0(false);
            c18939t.m91972Z(C18939t.a.f96173e);
            c18939t.m91972Z(C18939t.a.f96174f);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: i */
        public boolean mo3811i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f3955N || DrawerLayout.m4583v(view)) {
                return super.mo3811i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* JADX INFO: renamed from: n */
        public final void m4626n(C18939t c18939t, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.m4583v(childAt)) {
                    c18939t.m91977c(childAt);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public final void m4627o(C18939t c18939t, C18939t c18939t2) {
            Rect rect = this.f3997d;
            c18939t2.m91994l(rect);
            c18939t.m91980d0(rect);
            c18939t.m91956H0(c18939t2.m91969T());
            c18939t.m92010t0(c18939t2.m92013v());
            c18939t.m91986g0(c18939t2.m92000o());
            c18939t.m91993k0(c18939t2.m92005r());
            c18939t.m91995l0(c18939t2.m91957I());
            c18939t.m92001o0(c18939t2.m91960K());
            c18939t.m91974a0(c18939t2.m91947D());
            c18939t.m91942A0(c18939t2.m91966Q());
            c18939t.m91973a(c18939t2.m91988i());
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    public static final class C0907d extends C0750a {
        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            if (DrawerLayout.m4583v(view)) {
                return;
            }
            c18939t.m92014v0(null);
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    public interface InterfaceC0908e {
        /* JADX INFO: renamed from: a */
        void mo4628a(View view);

        /* JADX INFO: renamed from: b */
        void mo4629b(View view);

        /* JADX INFO: renamed from: c */
        void mo4630c(int i10);

        /* JADX INFO: renamed from: d */
        void mo4631d(View view, float f10);
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$g */
    public static abstract class AbstractC0910g implements InterfaceC0908e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0908e
        /* JADX INFO: renamed from: c */
        public void mo4630c(int i10) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0908e
        /* JADX INFO: renamed from: d */
        public void mo4631d(View view, float f10) {
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$h */
    public class C0911h extends C20379c.c {

        /* JADX INFO: renamed from: a */
        public final int f4003a;

        /* JADX INFO: renamed from: b */
        public C20379c f4004b;

        /* JADX INFO: renamed from: c */
        public final Runnable f4005c = new a();

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0911h.this.m4644o();
            }
        }

        public C0911h(int i10) {
            this.f4003a = i10;
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: a */
        public int mo4632a(View view, int i10, int i11) {
            if (DrawerLayout.this.m4601c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: b */
        public int mo4633b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: d */
        public int mo4634d(View view) {
            if (DrawerLayout.this.m4620y(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: f */
        public void mo4635f(int i10, int i11) {
            int i12 = i10 & 1;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewM4610l = i12 == 1 ? drawerLayout.m4610l(3) : drawerLayout.m4610l(5);
            if (viewM4610l == null || DrawerLayout.this.getDrawerLockMode(viewM4610l) != 0) {
                return;
            }
            this.f4004b.m96132b(viewM4610l, i11);
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: g */
        public boolean mo4636g(int i10) {
            return false;
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: h */
        public void mo4637h(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.f4005c, 160L);
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: i */
        public void mo4638i(View view, int i10) {
            ((C0909f) view.getLayoutParams()).f4001c = false;
            m4643n();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: j */
        public void mo4639j(int i10) {
            DrawerLayout.this.m4598O(i10, this.f4004b.m96150v());
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: k */
        public void mo4640k(View view, int i10, int i11, int i12, int i13) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.m4601c(view, 3) ? i10 + width : DrawerLayout.this.getWidth() - i10) / width;
            DrawerLayout.this.m4595L(view, width2);
            view.setVisibility(width2 == LlmConfig.TEMPERATURE_MIN ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: l */
        public void mo4641l(View view, float f10, float f11) {
            int i10;
            float fM4614p = DrawerLayout.this.m4614p(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m4601c(view, 3)) {
                i10 = (f10 > LlmConfig.TEMPERATURE_MIN || (f10 == LlmConfig.TEMPERATURE_MIN && fM4614p > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < LlmConfig.TEMPERATURE_MIN || (f10 == LlmConfig.TEMPERATURE_MIN && fM4614p > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f4004b.m96127O(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: m */
        public boolean mo4642m(View view, int i10) {
            return DrawerLayout.this.m4620y(view) && DrawerLayout.this.m4601c(view, this.f4003a) && DrawerLayout.this.getDrawerLockMode(view) == 0;
        }

        /* JADX INFO: renamed from: n */
        public final void m4643n() {
            View viewM4610l = DrawerLayout.this.m4610l(this.f4003a == 3 ? 5 : 3);
            if (viewM4610l != null) {
                DrawerLayout.this.m4602d(viewM4610l);
            }
        }

        /* JADX INFO: renamed from: o */
        public void m4644o() {
            View viewM4610l;
            int width;
            int iM96152x = this.f4004b.m96152x();
            boolean z10 = this.f4003a == 3;
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (z10) {
                viewM4610l = drawerLayout.m4610l(3);
                width = (viewM4610l != null ? -viewM4610l.getWidth() : 0) + iM96152x;
            } else {
                viewM4610l = drawerLayout.m4610l(5);
                width = DrawerLayout.this.getWidth() - iM96152x;
            }
            if (viewM4610l != null) {
                if (((!z10 || viewM4610l.getLeft() >= width) && (z10 || viewM4610l.getLeft() <= width)) || DrawerLayout.this.getDrawerLockMode(viewM4610l) != 0) {
                    return;
                }
                C0909f c0909f = (C0909f) viewM4610l.getLayoutParams();
                this.f4004b.m96129Q(viewM4610l, width, viewM4610l.getTop());
                c0909f.f4001c = true;
                DrawerLayout.this.invalidate();
                m4643n();
                DrawerLayout.this.m4600b();
            }
        }

        /* JADX INFO: renamed from: p */
        public void m4645p() {
            DrawerLayout.this.removeCallbacks(this.f4005c);
        }

        /* JADX INFO: renamed from: q */
        public void m4646q(C20379c c20379c) {
            this.f4004b = c20379c;
        }
    }

    static {
        f3957P = Build.VERSION.SDK_INT >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3969a = new C0907d();
        this.f3972d = -1728053248;
        this.f3974f = new Paint();
        this.f3981m = true;
        this.f3982n = 3;
        this.f3983o = 3;
        this.f3984p = 3;
        this.f3985q = 3;
        this.f3961D = null;
        this.f3962E = null;
        this.f3963F = null;
        this.f3964G = null;
        this.f3968K = new C0904a();
        setDescendantFocusability(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        float f10 = getResources().getDisplayMetrics().density;
        this.f3971c = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        C0911h c0911h = new C0911h(3);
        this.f3977i = c0911h;
        C0911h c0911h2 = new C0911h(5);
        this.f3978j = c0911h2;
        C20379c c20379cM96111n = C20379c.m96111n(this, 1.0f, c0911h);
        this.f3975g = c20379cM96111n;
        c20379cM96111n.m96125M(1);
        c20379cM96111n.m96126N(f11);
        c0911h.m4646q(c20379cM96111n);
        C20379c c20379cM96111n2 = C20379c.m96111n(this, 1.0f, c0911h2);
        this.f3976h = c20379cM96111n2;
        c20379cM96111n2.m96125M(2);
        c20379cM96111n2.m96126N(f11);
        c0911h2.m4646q(c20379cM96111n2);
        setFocusableInTouchMode(true);
        C0762c1.m4037x0(this, 1);
        C0762c1.m4019o0(this, new C0906c());
        setMotionEventSplittingEnabled(false);
        if (C0762c1.m4036x(this)) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0905b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f3953L);
            try {
                this.f3991w = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.DrawerLayout, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(R$styleable.DrawerLayout_elevation)) {
                this.f3970b = typedArrayObtainStyledAttributes2.getDimension(R$styleable.DrawerLayout_elevation, LlmConfig.TEMPERATURE_MIN);
            } else {
                this.f3970b = getResources().getDimension(R$dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f3965H = new ArrayList<>();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: r */
    public static String m4581r(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m4582s(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m4583v(View view) {
        return (C0762c1.m4038y(view) == 4 || C0762c1.m4038y(view) == 2) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m4584A(float f10, float f11, View view) {
        if (this.f3966I == null) {
            this.f3966I = new Rect();
        }
        view.getHitRect(this.f3966I);
        return this.f3966I.contains((int) f10, (int) f11);
    }

    /* JADX INFO: renamed from: B */
    public final void m4585B(Drawable drawable, int i10) {
        if (drawable == null || !C15846a.m81052h(drawable)) {
            return;
        }
        C15846a.m81057m(drawable, i10);
    }

    /* JADX INFO: renamed from: C */
    public void m4586C(View view, float f10) {
        float fM4614p = m4614p(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fM4614p * width));
        if (!m4601c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        m4595L(view, f10);
    }

    /* JADX INFO: renamed from: D */
    public void m4587D(View view) {
        m4588E(view, true);
    }

    /* JADX INFO: renamed from: E */
    public void m4588E(View view, boolean z10) {
        if (!m4620y(view)) {
            C17283a.m84787a("View ", view, " is not a sliding drawer");
            return;
        }
        C0909f c0909f = (C0909f) view.getLayoutParams();
        if (this.f3981m) {
            c0909f.f4000b = 1.0f;
            c0909f.f4002d = 1;
            m4597N(view, true);
            m4596M(view);
        } else if (z10) {
            c0909f.f4002d |= 2;
            if (m4601c(view, 3)) {
                this.f3975g.m96129Q(view, 0, view.getTop());
            } else {
                this.f3976h.m96129Q(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m4586C(view, 1.0f);
            m4598O(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: F */
    public void m4589F(InterfaceC0908e interfaceC0908e) {
        List<InterfaceC0908e> list;
        if (interfaceC0908e == null || (list = this.f3988t) == null) {
            return;
        }
        list.remove(interfaceC0908e);
    }

    /* JADX INFO: renamed from: G */
    public final Drawable m4590G() {
        int iM3952A = C0762c1.m3952A(this);
        if (iM3952A == 0) {
            Drawable drawable = this.f3961D;
            if (drawable != null) {
                m4585B(drawable, iM3952A);
                return this.f3961D;
            }
        } else {
            Drawable drawable2 = this.f3962E;
            if (drawable2 != null) {
                m4585B(drawable2, iM3952A);
                return this.f3962E;
            }
        }
        return this.f3963F;
    }

    /* JADX INFO: renamed from: H */
    public final Drawable m4591H() {
        int iM3952A = C0762c1.m3952A(this);
        if (iM3952A == 0) {
            Drawable drawable = this.f3962E;
            if (drawable != null) {
                m4585B(drawable, iM3952A);
                return this.f3962E;
            }
        } else {
            Drawable drawable2 = this.f3961D;
            if (drawable2 != null) {
                m4585B(drawable2, iM3952A);
                return this.f3961D;
            }
        }
        return this.f3964G;
    }

    /* JADX INFO: renamed from: I */
    public final void m4592I() {
        if (f3956O) {
            return;
        }
        this.f3992x = m4590G();
        this.f3993y = m4591H();
    }

    /* JADX INFO: renamed from: J */
    public void m4593J(Object obj, boolean z10) {
        this.f3959B = obj;
        this.f3960C = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    /* JADX INFO: renamed from: K */
    public void m4594K(int i10, int i11) {
        View viewM4610l;
        int iM4300b = C0830t.m4300b(i11, C0762c1.m3952A(this));
        if (i11 == 3) {
            this.f3982n = i10;
        } else if (i11 == 5) {
            this.f3983o = i10;
        } else if (i11 == 8388611) {
            this.f3984p = i10;
        } else if (i11 == 8388613) {
            this.f3985q = i10;
        }
        if (i10 != 0) {
            (iM4300b == 3 ? this.f3975g : this.f3976h).m96131a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewM4610l = m4610l(iM4300b)) != null) {
                m4587D(viewM4610l);
                return;
            }
            return;
        }
        View viewM4610l2 = m4610l(iM4300b);
        if (viewM4610l2 != null) {
            m4602d(viewM4610l2);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m4595L(View view, float f10) {
        C0909f c0909f = (C0909f) view.getLayoutParams();
        if (f10 == c0909f.f4000b) {
            return;
        }
        c0909f.f4000b = f10;
        m4608j(view, f10);
    }

    /* JADX INFO: renamed from: M */
    public final void m4596M(View view) {
        C18939t.a aVar = C18939t.a.f96193y;
        C0762c1.m4007i0(view, aVar.m92024b());
        if (!m4619x(view) || getDrawerLockMode(view) == 2) {
            return;
        }
        C0762c1.m4011k0(view, aVar, null, this.f3968K);
    }

    /* JADX INFO: renamed from: N */
    public final void m4597N(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || m4620y(childAt)) && !(z10 && childAt == view)) {
                C0762c1.m4037x0(childAt, 4);
            } else {
                C0762c1.m4037x0(childAt, 1);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public void m4598O(int i10, View view) {
        int i11;
        int iM96113A = this.f3975g.m96113A();
        int iM96113A2 = this.f3976h.m96113A();
        if (iM96113A == 1 || iM96113A2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (iM96113A != 2 && iM96113A2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((C0909f) view.getLayoutParams()).f4000b;
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                m4606h(view);
            } else if (f10 == 1.0f) {
                m4607i(view);
            }
        }
        if (i11 != this.f3979k) {
            this.f3979k = i11;
            List<InterfaceC0908e> list = this.f3988t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3988t.get(size).mo4630c(i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4599a(InterfaceC0908e interfaceC0908e) {
        if (interfaceC0908e == null) {
            return;
        }
        if (this.f3988t == null) {
            this.f3988t = new ArrayList();
        }
        this.f3988t.add(interfaceC0908e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!m4620y(childAt)) {
                this.f3965H.add(childAt);
            } else if (m4619x(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.f3965H.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = this.f3965H.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.f3965H.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (m4611m() != null || m4620y(view)) {
            C0762c1.m4037x0(view, 4);
        } else {
            C0762c1.m4037x0(view, 1);
        }
        if (f3955N) {
            return;
        }
        C0762c1.m4019o0(view, this.f3969a);
    }

    /* JADX INFO: renamed from: b */
    public void m4600b() {
        if (this.f3986r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f3986r = true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m4601c(View view, int i10) {
        return (m4613o(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0909f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = LlmConfig.TEMPERATURE_MIN;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((C0909f) getChildAt(i10).getLayoutParams()).f4000b);
        }
        this.f3973e = fMax;
        boolean zM96143m = this.f3975g.m96143m(true);
        boolean zM96143m2 = this.f3976h.m96143m(true);
        if (zM96143m || zM96143m2) {
            C0762c1.m4001f0(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4602d(View view) {
        m4603e(view, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f3973e <= LlmConfig.TEMPERATURE_MIN) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (m4584A(x10, y10, childAt) && !m4618w(childAt) && m4609k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zM4618w = m4618w(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zM4618w) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && m4582s(childAt) && m4620y(childAt) && childAt.getHeight() >= height) {
                    if (m4601c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f3973e;
        if (f10 > LlmConfig.TEMPERATURE_MIN && zM4618w) {
            int i13 = this.f3972d;
            this.f3974f.setColor((i13 & 16777215) | (((int) ((((-16777216) & i13) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, LlmConfig.TEMPERATURE_MIN, width, getHeight(), this.f3974f);
            return zDrawChild;
        }
        if (this.f3992x != null && m4601c(view, 3)) {
            int intrinsicWidth = this.f3992x.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(right2 / this.f3975g.m96152x(), 1.0f));
            this.f3992x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f3992x.setAlpha((int) (fMax * 255.0f));
            this.f3992x.draw(canvas);
            return zDrawChild;
        }
        if (this.f3993y != null && m4601c(view, 5)) {
            int intrinsicWidth2 = this.f3993y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min((getWidth() - left2) / this.f3976h.m96152x(), 1.0f));
            this.f3993y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f3993y.setAlpha((int) (fMax2 * 255.0f));
            this.f3993y.draw(canvas);
        }
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    public void m4603e(View view, boolean z10) {
        if (!m4620y(view)) {
            C17283a.m84787a("View ", view, " is not a sliding drawer");
            return;
        }
        C0909f c0909f = (C0909f) view.getLayoutParams();
        if (this.f3981m) {
            c0909f.f4000b = LlmConfig.TEMPERATURE_MIN;
            c0909f.f4002d = 0;
        } else if (z10) {
            c0909f.f4002d |= 4;
            if (m4601c(view, 3)) {
                this.f3975g.m96129Q(view, -view.getWidth(), view.getTop());
            } else {
                this.f3976h.m96129Q(view, getWidth(), view.getTop());
            }
        } else {
            m4586C(view, LlmConfig.TEMPERATURE_MIN);
            m4598O(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: f */
    public void m4604f() {
        m4605g(false);
    }

    /* JADX INFO: renamed from: g */
    public void m4605g(boolean z10) {
        int childCount = getChildCount();
        boolean zM96129Q = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C0909f c0909f = (C0909f) childAt.getLayoutParams();
            if (m4620y(childAt) && (!z10 || c0909f.f4001c)) {
                zM96129Q |= m4601c(childAt, 3) ? this.f3975g.m96129Q(childAt, -childAt.getWidth(), childAt.getTop()) : this.f3976h.m96129Q(childAt, getWidth(), childAt.getTop());
                c0909f.f4001c = false;
            }
        }
        this.f3977i.m4645p();
        this.f3978j.m4645p();
        if (zM96129Q) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0909f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0909f) {
            return new C0909f((C0909f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0909f((ViewGroup.MarginLayoutParams) layoutParams) : new C0909f(layoutParams);
    }

    public float getDrawerElevation() {
        return f3956O ? this.f3970b : LlmConfig.TEMPERATURE_MIN;
    }

    public int getDrawerLockMode(int i10) {
        int iM3952A = C0762c1.m3952A(this);
        if (i10 == 3) {
            int i11 = this.f3982n;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iM3952A == 0 ? this.f3984p : this.f3985q;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f3983o;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iM3952A == 0 ? this.f3985q : this.f3984p;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f3984p;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iM3952A == 0 ? this.f3982n : this.f3983o;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f3985q;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iM3952A == 0 ? this.f3983o : this.f3982n;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    public CharSequence getDrawerTitle(int i10) {
        int iM4300b = C0830t.m4300b(i10, C0762c1.m3952A(this));
        if (iM4300b == 3) {
            return this.f3994z;
        }
        if (iM4300b == 5) {
            return this.f3958A;
        }
        return null;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f3991w;
    }

    /* JADX INFO: renamed from: h */
    public void m4606h(View view) {
        View rootView;
        C0909f c0909f = (C0909f) view.getLayoutParams();
        if ((c0909f.f4002d & 1) == 1) {
            c0909f.f4002d = 0;
            List<InterfaceC0908e> list = this.f3988t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3988t.get(size).mo4629b(view);
                }
            }
            m4597N(view, false);
            m4596M(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m4607i(View view) {
        C0909f c0909f = (C0909f) view.getLayoutParams();
        if ((c0909f.f4002d & 1) == 0) {
            c0909f.f4002d = 1;
            List<InterfaceC0908e> list = this.f3988t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3988t.get(size).mo4628a(view);
                }
            }
            m4597N(view, true);
            m4596M(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m4608j(View view, float f10) {
        List<InterfaceC0908e> list = this.f3988t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3988t.get(size).mo4631d(view, f10);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4609k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM4615q = m4615q(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM4615q);
            motionEventM4615q.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* JADX INFO: renamed from: l */
    public View m4610l(int i10) {
        int iM4300b = C0830t.m4300b(i10, C0762c1.m3952A(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((m4613o(childAt) & 7) == iM4300b) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public View m4611m() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((C0909f) childAt.getLayoutParams()).f4002d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public View m4612n() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m4620y(childAt) && m4621z(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public int m4613o(View view) {
        return C0830t.m4300b(((C0909f) view.getLayoutParams()).f3999a, C0762c1.m3952A(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3981m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3981m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3960C || this.f3991w == null) {
            return;
        }
        Object obj = this.f3959B;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f3991w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f3991w.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewM96148t;
        int actionMasked = motionEvent.getActionMasked();
        boolean zM96128P = this.f3975g.m96128P(motionEvent) | this.f3976h.m96128P(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m4605g(true);
                this.f3986r = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m4605g(true);
                    this.f3986r = false;
                }
            } else if (this.f3975g.m96134d(3)) {
                this.f3977i.m4645p();
                this.f3978j.m4645p();
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f3989u = x10;
            this.f3990v = y10;
            z10 = this.f3973e > LlmConfig.TEMPERATURE_MIN && (viewM96148t = this.f3975g.m96148t((int) x10, (int) y10)) != null && m4618w(viewM96148t);
            this.f3986r = false;
        }
        return zM96128P || z10 || m4616t() || this.f3986r;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !m4617u()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewM4612n = m4612n();
        if (viewM4612n != null && getDrawerLockMode(viewM4612n) == 0) {
            m4604f();
        }
        return viewM4612n != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.f3980l = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C0909f c0909f = (C0909f) childAt.getLayoutParams();
                if (m4618w(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) c0909f).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) c0909f).topMargin, childAt.getMeasuredWidth() + i17, ((ViewGroup.MarginLayoutParams) c0909f).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m4601c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (c0909f.f4000b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (c0909f.f4000b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != c0909f.f4000b ? z11 : false;
                    int i19 = c0909f.f3999a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) c0909f).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = ((ViewGroup.MarginLayoutParams) c0909f).bottomMargin;
                            if (i23 > i20 - i24) {
                                i21 = (i20 - i24) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) c0909f).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) c0909f).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) c0909f).bottomMargin);
                    }
                    if (z12) {
                        m4595L(childAt, f10);
                    }
                    int i27 = c0909f.f4000b > LlmConfig.TEMPERATURE_MIN ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (f3957P && (rootWindowInsets = getRootWindowInsets()) != null) {
            C15613h c15613hM3868h = C0758b2.m3859x(rootWindowInsets).m3868h();
            C20379c c20379c = this.f3975g;
            c20379c.m96124L(Math.max(c20379c.m96151w(), c15613hM3868h.f83544a));
            C20379c c20379c2 = this.f3976h;
            c20379c2.m96124L(Math.max(c20379c2.m96151w(), c15613hM3868h.f83546c));
        }
        this.f3980l = false;
        this.f3981m = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                C16412h0.m82600a("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
                return;
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.f3959B != null && C0762c1.m4036x(this);
        int iM3952A = C0762c1.m3952A(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0909f c0909f = (C0909f) childAt.getLayoutParams();
                if (z10) {
                    int iM4300b = C0830t.m4300b(c0909f.f3999a, iM3952A);
                    boolean zM4036x = C0762c1.m4036x(childAt);
                    Object obj = this.f3959B;
                    if (zM4036x) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) obj;
                        if (iM4300b == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iM4300b == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) obj;
                        if (iM4300b == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iM4300b == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c0909f).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c0909f).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c0909f).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c0909f).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m4618w(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c0909f).leftMargin) - ((ViewGroup.MarginLayoutParams) c0909f).rightMargin, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c0909f).topMargin) - ((ViewGroup.MarginLayoutParams) c0909f).bottomMargin, MemoryConstants.f12967GB));
                } else {
                    if (!m4620y(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f3956O) {
                        float fM4032v = C0762c1.m4032v(childAt);
                        float f10 = this.f3970b;
                        if (fM4032v != f10) {
                            C0762c1.m4035w0(childAt, f10);
                        }
                    }
                    int iM4613o = m4613o(childAt) & 7;
                    boolean z13 = iM4613o == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        C17791b.m87018a("Child drawer has absolute gravity ", m4581r(iM4613o), " but this DrawerLayout already has a drawer view along that edge");
                        return;
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f3971c + ((ViewGroup.MarginLayoutParams) c0909f).leftMargin + ((ViewGroup.MarginLayoutParams) c0909f).rightMargin, ((ViewGroup.MarginLayoutParams) c0909f).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) c0909f).topMargin + ((ViewGroup.MarginLayoutParams) c0909f).bottomMargin, ((ViewGroup.MarginLayoutParams) c0909f).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewM4610l;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.openDrawerGravity;
        if (i10 != 0 && (viewM4610l = m4610l(i10)) != null) {
            m4587D(viewM4610l);
        }
        int i11 = savedState.lockModeLeft;
        if (i11 != 3) {
            m4594K(i11, 3);
        }
        int i12 = savedState.lockModeRight;
        if (i12 != 3) {
            m4594K(i12, 5);
        }
        int i13 = savedState.lockModeStart;
        if (i13 != 3) {
            m4594K(i13, 8388611);
        }
        int i14 = savedState.lockModeEnd;
        if (i14 != 3) {
            m4594K(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        m4592I();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C0909f c0909f = (C0909f) getChildAt(i10).getLayoutParams();
            int i11 = c0909f.f4002d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                savedState.openDrawerGravity = c0909f.f3999a;
                break;
            }
        }
        savedState.lockModeLeft = this.f3982n;
        savedState.lockModeRight = this.f3983o;
        savedState.lockModeStart = this.f3984p;
        savedState.lockModeEnd = this.f3985q;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewM4611m;
        this.f3975g.m96118F(motionEvent);
        this.f3976h.m96118F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f3989u = x10;
            this.f3990v = y10;
            this.f3986r = false;
        } else if (action == 1) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            View viewM96148t = this.f3975g.m96148t((int) x11, (int) y11);
            if (viewM96148t != null && m4618w(viewM96148t)) {
                float f10 = x11 - this.f3989u;
                float f11 = y11 - this.f3990v;
                int iM96154z = this.f3975g.m96154z();
                z10 = (f10 * f10) + (f11 * f11) >= ((float) (iM96154z * iM96154z)) || (viewM4611m = m4611m()) == null || getDrawerLockMode(viewM4611m) == 2;
            }
            m4605g(z10);
        } else if (action == 3) {
            m4605g(true);
            this.f3986r = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public float m4614p(View view) {
        return ((C0909f) view.getLayoutParams()).f4000b;
    }

    /* JADX INFO: renamed from: q */
    public final MotionEvent m4615q(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f3967J == null) {
                this.f3967J = new Matrix();
            }
            matrix.invert(this.f3967J);
            motionEventObtain.transform(this.f3967J);
        }
        return motionEventObtain;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            m4605g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f3980l) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.f3970b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (m4620y(childAt)) {
                C0762c1.m4035w0(childAt, this.f3970b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC0908e interfaceC0908e) {
        InterfaceC0908e interfaceC0908e2 = this.f3987s;
        if (interfaceC0908e2 != null) {
            m4589F(interfaceC0908e2);
        }
        if (interfaceC0908e != null) {
            m4599a(interfaceC0908e);
        }
        this.f3987s = interfaceC0908e;
    }

    public void setDrawerLockMode(int i10) {
        m4594K(i10, 3);
        m4594K(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f3972d = i10;
        invalidate();
    }

    public void setStatusBarBackground(int i10) {
        this.f3991w = i10 != 0 ? C14715a.m76423d(getContext(), i10) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f3991w = new ColorDrawable(i10);
        invalidate();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4616t() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((C0909f) getChildAt(i10).getLayoutParams()).f4001c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m4617u() {
        return m4612n() != null;
    }

    /* JADX INFO: renamed from: w */
    public boolean m4618w(View view) {
        return ((C0909f) view.getLayoutParams()).f3999a == 0;
    }

    /* JADX INFO: renamed from: x */
    public boolean m4619x(View view) {
        if (m4620y(view)) {
            return (((C0909f) view.getLayoutParams()).f4002d & 1) == 1;
        }
        C17283a.m84787a("View ", view, " is not a drawer");
        return false;
    }

    /* JADX INFO: renamed from: y */
    public boolean m4620y(View view) {
        int iM4300b = C0830t.m4300b(((C0909f) view.getLayoutParams()).f3999a, C0762c1.m3952A(view));
        return ((iM4300b & 3) == 0 && (iM4300b & 5) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public boolean m4621z(View view) {
        if (m4620y(view)) {
            return ((C0909f) view.getLayoutParams()).f4000b > LlmConfig.TEMPERATURE_MIN;
        }
        C17283a.m84787a("View ", view, " is not a drawer");
        return false;
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f3991w = drawable;
        invalidate();
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    public static class C0909f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f3999a;

        /* JADX INFO: renamed from: b */
        public float f4000b;

        /* JADX INFO: renamed from: c */
        public boolean f4001c;

        /* JADX INFO: renamed from: d */
        public int f4002d;

        public C0909f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3999a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f3954M);
            this.f3999a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0909f(int i10, int i11) {
            super(i10, i11);
            this.f3999a = 0;
        }

        public C0909f(C0909f c0909f) {
            super((ViewGroup.MarginLayoutParams) c0909f);
            this.f3999a = 0;
            this.f3999a = c0909f.f3999a;
        }

        public C0909f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3999a = 0;
        }

        public C0909f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3999a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0909f(getContext(), attributeSet);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0903a();
        int lockModeEnd;
        int lockModeLeft;
        int lockModeRight;
        int lockModeStart;
        int openDrawerGravity;

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$SavedState$a */
        public class C0903a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            this.openDrawerGravity = 0;
            this.openDrawerGravity = parcel.readInt();
            this.lockModeLeft = parcel.readInt();
            this.lockModeRight = parcel.readInt();
            this.lockModeStart = parcel.readInt();
            this.lockModeEnd = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.openDrawerGravity);
            parcel.writeInt(this.lockModeLeft);
            parcel.writeInt(this.lockModeRight);
            parcel.writeInt(this.lockModeStart);
            parcel.writeInt(this.lockModeEnd);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.openDrawerGravity = 0;
        }
    }

    public int getDrawerLockMode(View view) {
        if (m4620y(view)) {
            return getDrawerLockMode(((C0909f) view.getLayoutParams()).f3999a);
        }
        C17283a.m84787a("View ", view, " is not a drawer");
        return 0;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }
}
