package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.R$id;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p427k2.C15187a;
import p447l1.C15613h;

/* JADX INFO: renamed from: androidx.core.view.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0812o1 {

    /* JADX INFO: renamed from: a */
    public e f3810a;

    /* JADX INFO: renamed from: androidx.core.view.o1$b */
    public static abstract class b {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        WindowInsets mDispachedInsets;
        private final int mDispatchMode;

        public b(int i10) {
            this.mDispatchMode = i10;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }

        public void onEnd(C0812o1 c0812o1) {
        }

        public void onPrepare(C0812o1 c0812o1) {
        }

        public abstract C0758b2 onProgress(C0758b2 c0758b2, List<C0812o1> list);

        public a onStart(C0812o1 c0812o1, a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o1$c */
    public static class c extends e {

        /* JADX INFO: renamed from: e */
        public static final Interpolator f3813e = new PathInterpolator(LlmConfig.TEMPERATURE_MIN, 1.1f, LlmConfig.TEMPERATURE_MIN, 1.0f);

        /* JADX INFO: renamed from: f */
        public static final Interpolator f3814f = new C15187a();

        /* JADX INFO: renamed from: g */
        public static final Interpolator f3815g = new DecelerateInterpolator();

        /* JADX INFO: renamed from: androidx.core.view.o1$c$a */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            public final b f3816a;

            /* JADX INFO: renamed from: b */
            public C0758b2 f3817b;

            /* JADX INFO: renamed from: androidx.core.view.o1$c$a$a, reason: collision with other inner class name */
            public class C21412a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C0812o1 f3818a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0758b2 f3819b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C0758b2 f3820c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f3821d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f3822e;

                public C21412a(C0812o1 c0812o1, C0758b2 c0758b2, C0758b2 c0758b3, int i10, View view) {
                    this.f3818a = c0812o1;
                    this.f3819b = c0758b2;
                    this.f3820c = c0758b3;
                    this.f3821d = i10;
                    this.f3822e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f3818a.m4243e(valueAnimator.getAnimatedFraction());
                    c.m4254k(this.f3822e, c.m4258o(this.f3819b, this.f3820c, this.f3818a.m4241b(), this.f3821d), Collections.singletonList(this.f3818a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.o1$c$a$b */
            public class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C0812o1 f3824a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ View f3825b;

                public b(C0812o1 c0812o1, View view) {
                    this.f3824a = c0812o1;
                    this.f3825b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f3824a.m4243e(1.0f);
                    c.m4252i(this.f3825b, this.f3824a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.o1$c$a$c, reason: collision with other inner class name */
            public class RunnableC21413c implements Runnable {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ View f3827a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0812o1 f3828b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ a f3829c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ ValueAnimator f3830d;

                public RunnableC21413c(View view, C0812o1 c0812o1, a aVar, ValueAnimator valueAnimator) {
                    this.f3827a = view;
                    this.f3828b = c0812o1;
                    this.f3829c = aVar;
                    this.f3830d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m4255l(this.f3827a, this.f3828b, this.f3829c);
                    this.f3830d.start();
                }
            }

            public a(View view, b bVar) {
                this.f3816a = bVar;
                C0758b2 c0758b2M3966H = C0762c1.m3966H(view);
                this.f3817b = c0758b2M3966H != null ? new C0758b2.a(c0758b2M3966H).m3883a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                int iM4248e;
                if (!view.isLaidOut()) {
                    this.f3817b = C0758b2.m3860y(windowInsets, view);
                    return c.m4256m(view, windowInsets);
                }
                C0758b2 c0758b2M3860y = C0758b2.m3860y(windowInsets, view);
                if (this.f3817b == null) {
                    this.f3817b = C0762c1.m3966H(view);
                }
                if (this.f3817b == null) {
                    this.f3817b = c0758b2M3860y;
                    return c.m4256m(view, windowInsets);
                }
                b bVarM4257n = c.m4257n(view);
                if ((bVarM4257n == null || !Objects.equals(bVarM4257n.mDispachedInsets, windowInsets)) && (iM4248e = c.m4248e(c0758b2M3860y, this.f3817b)) != 0) {
                    C0758b2 c0758b2 = this.f3817b;
                    C0812o1 c0812o1 = new C0812o1(iM4248e, c.m4250g(iM4248e, c0758b2M3860y, c0758b2), 160L);
                    c0812o1.m4243e(LlmConfig.TEMPERATURE_MIN);
                    ValueAnimator duration = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f).setDuration(c0812o1.m4240a());
                    a aVarM4249f = c.m4249f(c0758b2M3860y, c0758b2, iM4248e);
                    c.m4253j(view, c0812o1, windowInsets, false);
                    duration.addUpdateListener(new C21412a(c0812o1, c0758b2M3860y, c0758b2, iM4248e, view));
                    duration.addListener(new b(c0812o1, view));
                    ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(view, new RunnableC21413c(view, c0812o1, aVarM4249f, duration));
                    this.f3817b = c0758b2M3860y;
                    return c.m4256m(view, windowInsets);
                }
                return c.m4256m(view, windowInsets);
            }
        }

        public c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: e */
        public static int m4248e(C0758b2 c0758b2, C0758b2 c0758b3) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!c0758b2.m3866f(i11).equals(c0758b3.m3866f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        /* JADX INFO: renamed from: f */
        public static a m4249f(C0758b2 c0758b2, C0758b2 c0758b3, int i10) {
            C15613h c15613hM3866f = c0758b2.m3866f(i10);
            C15613h c15613hM3866f2 = c0758b3.m3866f(i10);
            return new a(C15613h.m80136b(Math.min(c15613hM3866f.f83544a, c15613hM3866f2.f83544a), Math.min(c15613hM3866f.f83545b, c15613hM3866f2.f83545b), Math.min(c15613hM3866f.f83546c, c15613hM3866f2.f83546c), Math.min(c15613hM3866f.f83547d, c15613hM3866f2.f83547d)), C15613h.m80136b(Math.max(c15613hM3866f.f83544a, c15613hM3866f2.f83544a), Math.max(c15613hM3866f.f83545b, c15613hM3866f2.f83545b), Math.max(c15613hM3866f.f83546c, c15613hM3866f2.f83546c), Math.max(c15613hM3866f.f83547d, c15613hM3866f2.f83547d)));
        }

        /* JADX INFO: renamed from: g */
        public static Interpolator m4250g(int i10, C0758b2 c0758b2, C0758b2 c0758b3) {
            if ((i10 & 8) != 0) {
                return c0758b2.m3866f(C0758b2.l.m3923b()).f83547d > c0758b3.m3866f(C0758b2.l.m3923b()).f83547d ? f3813e : f3814f;
            }
            return f3815g;
        }

        /* JADX INFO: renamed from: h */
        public static View.OnApplyWindowInsetsListener m4251h(View view, b bVar) {
            return new a(view, bVar);
        }

        /* JADX INFO: renamed from: i */
        public static void m4252i(View view, C0812o1 c0812o1) {
            b bVarM4257n = m4257n(view);
            if (bVarM4257n != null) {
                bVarM4257n.onEnd(c0812o1);
                if (bVarM4257n.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m4252i(viewGroup.getChildAt(i10), c0812o1);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public static void m4253j(View view, C0812o1 c0812o1, WindowInsets windowInsets, boolean z10) {
            b bVarM4257n = m4257n(view);
            if (bVarM4257n != null) {
                bVarM4257n.mDispachedInsets = windowInsets;
                if (!z10) {
                    bVarM4257n.onPrepare(c0812o1);
                    z10 = bVarM4257n.getDispatchMode() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m4253j(viewGroup.getChildAt(i10), c0812o1, windowInsets, z10);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public static void m4254k(View view, C0758b2 c0758b2, List<C0812o1> list) {
            b bVarM4257n = m4257n(view);
            if (bVarM4257n != null) {
                c0758b2 = bVarM4257n.onProgress(c0758b2, list);
                if (bVarM4257n.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m4254k(viewGroup.getChildAt(i10), c0758b2, list);
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public static void m4255l(View view, C0812o1 c0812o1, a aVar) {
            b bVarM4257n = m4257n(view);
            if (bVarM4257n != null) {
                bVarM4257n.onStart(c0812o1, aVar);
                if (bVarM4257n.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m4255l(viewGroup.getChildAt(i10), c0812o1, aVar);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public static WindowInsets m4256m(View view, WindowInsets windowInsets) {
            return view.getTag(R$id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: n */
        public static b m4257n(View view) {
            Object tag = view.getTag(R$id.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f3816a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: o */
        public static C0758b2 m4258o(C0758b2 c0758b2, C0758b2 c0758b3, float f10, int i10) {
            C0758b2.a aVar = new C0758b2.a(c0758b2);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    aVar.m3884b(i11, c0758b2.m3866f(i11));
                } else {
                    C15613h c15613hM3866f = c0758b2.m3866f(i11);
                    C15613h c15613hM3866f2 = c0758b3.m3866f(i11);
                    float f11 = 1.0f - f10;
                    aVar.m3884b(i11, C0758b2.m3858o(c15613hM3866f, (int) (((double) ((c15613hM3866f.f83544a - c15613hM3866f2.f83544a) * f11)) + 0.5d), (int) (((double) ((c15613hM3866f.f83545b - c15613hM3866f2.f83545b) * f11)) + 0.5d), (int) (((double) ((c15613hM3866f.f83546c - c15613hM3866f2.f83546c) * f11)) + 0.5d), (int) (((double) ((c15613hM3866f.f83547d - c15613hM3866f2.f83547d) * f11)) + 0.5d)));
                }
            }
            return aVar.m3883a();
        }

        /* JADX INFO: renamed from: p */
        public static void m4259p(View view, b bVar) {
            Object tag = view.getTag(R$id.tag_on_apply_window_listener);
            if (bVar == null) {
                view.setTag(R$id.tag_window_insets_animation_callback, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM4251h = m4251h(view, bVar);
            view.setTag(R$id.tag_window_insets_animation_callback, onApplyWindowInsetsListenerM4251h);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM4251h);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o1$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final int f3837a;

        /* JADX INFO: renamed from: b */
        public float f3838b;

        /* JADX INFO: renamed from: c */
        public final Interpolator f3839c;

        /* JADX INFO: renamed from: d */
        public final long f3840d;

        public e(int i10, Interpolator interpolator, long j10) {
            this.f3837a = i10;
            this.f3839c = interpolator;
            this.f3840d = j10;
        }

        /* JADX INFO: renamed from: a */
        public long mo4264a() {
            return this.f3840d;
        }

        /* JADX INFO: renamed from: b */
        public float mo4265b() {
            Interpolator interpolator = this.f3839c;
            float f10 = this.f3838b;
            return interpolator != null ? interpolator.getInterpolation(f10) : f10;
        }

        /* JADX INFO: renamed from: c */
        public int mo4266c() {
            return this.f3837a;
        }

        /* JADX INFO: renamed from: d */
        public void mo4267d(float f10) {
            this.f3838b = f10;
        }
    }

    public C0812o1(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3810a = new d(i10, interpolator, j10);
        } else {
            this.f3810a = new c(i10, interpolator, j10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m4238d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.m4263h(view, bVar);
        } else {
            c.m4259p(view, bVar);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C0812o1 m4239f(WindowInsetsAnimation windowInsetsAnimation) {
        return new C0812o1(windowInsetsAnimation);
    }

    /* JADX INFO: renamed from: a */
    public long m4240a() {
        return this.f3810a.mo4264a();
    }

    /* JADX INFO: renamed from: b */
    public float m4241b() {
        return this.f3810a.mo4265b();
    }

    /* JADX INFO: renamed from: c */
    public int m4242c() {
        return this.f3810a.mo4266c();
    }

    /* JADX INFO: renamed from: e */
    public void m4243e(float f10) {
        this.f3810a.mo4267d(f10);
    }

    /* JADX INFO: renamed from: androidx.core.view.o1$d */
    public static class d extends e {

        /* JADX INFO: renamed from: e */
        public final WindowInsetsAnimation f3832e;

        /* JADX INFO: renamed from: androidx.core.view.o1$d$a */
        public static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a */
            public final b f3833a;

            /* JADX INFO: renamed from: b */
            public List<C0812o1> f3834b;

            /* JADX INFO: renamed from: c */
            public ArrayList<C0812o1> f3835c;

            /* JADX INFO: renamed from: d */
            public final HashMap<WindowInsetsAnimation, C0812o1> f3836d;

            public a(b bVar) {
                super(bVar.getDispatchMode());
                this.f3836d = new HashMap<>();
                this.f3833a = bVar;
            }

            /* JADX INFO: renamed from: a */
            public final C0812o1 m4268a(WindowInsetsAnimation windowInsetsAnimation) {
                C0812o1 c0812o1 = this.f3836d.get(windowInsetsAnimation);
                if (c0812o1 != null) {
                    return c0812o1;
                }
                C0812o1 c0812o1M4239f = C0812o1.m4239f(windowInsetsAnimation);
                this.f3836d.put(windowInsetsAnimation, c0812o1M4239f);
                return c0812o1M4239f;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3833a.onEnd(m4268a(windowInsetsAnimation));
                this.f3836d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3833a.onPrepare(m4268a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<C0812o1> arrayList = this.f3835c;
                if (arrayList == null) {
                    ArrayList<C0812o1> arrayList2 = new ArrayList<>(list.size());
                    this.f3835c = arrayList2;
                    this.f3834b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM4335a = C0856z1.m4335a(list.get(size));
                    C0812o1 c0812o1M4268a = m4268a(windowInsetsAnimationM4335a);
                    c0812o1M4268a.m4243e(windowInsetsAnimationM4335a.getFraction());
                    this.f3835c.add(c0812o1M4268a);
                }
                return this.f3833a.onProgress(C0758b2.m3859x(windowInsets), this.f3834b).m3882w();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f3833a.onStart(m4268a(windowInsetsAnimation), a.m4244d(bounds)).m4247c();
            }
        }

        public d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f3832e = windowInsetsAnimation;
        }

        /* JADX INFO: renamed from: e */
        public static WindowInsetsAnimation.Bounds m4260e(a aVar) {
            C0844w1.m4322a();
            return C0840v1.m4315a(aVar.m4245a().m80139e(), aVar.m4246b().m80139e());
        }

        /* JADX INFO: renamed from: f */
        public static C15613h m4261f(WindowInsetsAnimation.Bounds bounds) {
            return C15613h.m80138d(bounds.getUpperBound());
        }

        /* JADX INFO: renamed from: g */
        public static C15613h m4262g(WindowInsetsAnimation.Bounds bounds) {
            return C15613h.m80138d(bounds.getLowerBound());
        }

        /* JADX INFO: renamed from: h */
        public static void m4263h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.C0812o1.e
        /* JADX INFO: renamed from: a */
        public long mo4264a() {
            return this.f3832e.getDurationMillis();
        }

        @Override // androidx.core.view.C0812o1.e
        /* JADX INFO: renamed from: b */
        public float mo4265b() {
            return this.f3832e.getInterpolatedFraction();
        }

        @Override // androidx.core.view.C0812o1.e
        /* JADX INFO: renamed from: c */
        public int mo4266c() {
            return this.f3832e.getTypeMask();
        }

        @Override // androidx.core.view.C0812o1.e
        /* JADX INFO: renamed from: d */
        public void mo4267d(float f10) {
            this.f3832e.setFraction(f10);
        }

        public d(int i10, Interpolator interpolator, long j10) {
            this(C0836u1.m4311a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C15613h f3811a;

        /* JADX INFO: renamed from: b */
        public final C15613h f3812b;

        public a(WindowInsetsAnimation.Bounds bounds) {
            this.f3811a = d.m4262g(bounds);
            this.f3812b = d.m4261f(bounds);
        }

        /* JADX INFO: renamed from: d */
        public static a m4244d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        /* JADX INFO: renamed from: a */
        public C15613h m4245a() {
            return this.f3811a;
        }

        /* JADX INFO: renamed from: b */
        public C15613h m4246b() {
            return this.f3812b;
        }

        /* JADX INFO: renamed from: c */
        public WindowInsetsAnimation.Bounds m4247c() {
            return d.m4260e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f3811a + " upper=" + this.f3812b + "}";
        }

        public a(C15613h c15613h, C15613h c15613h2) {
            this.f3811a = c15613h;
            this.f3812b = c15613h2;
        }
    }

    public C0812o1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3810a = new d(windowInsetsAnimation);
        }
    }
}
