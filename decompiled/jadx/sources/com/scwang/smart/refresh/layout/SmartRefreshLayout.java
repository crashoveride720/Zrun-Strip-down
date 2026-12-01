package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.C0762c1;
import androidx.core.view.C0775f0;
import androidx.core.view.C0791j0;
import androidx.core.view.InterfaceC0787i0;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.scwang.smart.refresh.layout.kernel.R$id;
import com.scwang.smart.refresh.layout.kernel.R$string;
import com.scwang.smart.refresh.layout.kernel.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import p419jj.InterfaceC14920a;
import p419jj.InterfaceC14921b;
import p419jj.InterfaceC14922c;
import p419jj.InterfaceC14923d;
import p419jj.InterfaceC14924e;
import p419jj.InterfaceC14925f;
import p440kj.C15420a;
import p440kj.C15422c;
import p440kj.EnumC15421b;
import p461lj.InterfaceC15743b;
import p461lj.InterfaceC15744c;
import p461lj.InterfaceC15745d;
import p461lj.InterfaceC15746e;
import p461lj.InterfaceC15748g;
import p497nj.InterpolatorC16493b;
import p521oj.C16868a;
import p521oj.C16869b;
import p521oj.C16870c;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements InterfaceC14925f, InterfaceC0787i0 {

    /* JADX INFO: renamed from: M0 */
    public static ViewGroup.MarginLayoutParams f66299M0 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* JADX INFO: renamed from: A */
    public int[] f66300A;

    /* JADX INFO: renamed from: A0 */
    public EnumC15421b f66301A0;

    /* JADX INFO: renamed from: B */
    public boolean f66302B;

    /* JADX INFO: renamed from: B0 */
    public long f66303B0;

    /* JADX INFO: renamed from: C */
    public boolean f66304C;

    /* JADX INFO: renamed from: C0 */
    public int f66305C0;

    /* JADX INFO: renamed from: D */
    public boolean f66306D;

    /* JADX INFO: renamed from: D0 */
    public int f66307D0;

    /* JADX INFO: renamed from: E */
    public boolean f66308E;

    /* JADX INFO: renamed from: E0 */
    public boolean f66309E0;

    /* JADX INFO: renamed from: F */
    public boolean f66310F;

    /* JADX INFO: renamed from: F0 */
    public boolean f66311F0;

    /* JADX INFO: renamed from: G */
    public boolean f66312G;

    /* JADX INFO: renamed from: G0 */
    public boolean f66313G0;

    /* JADX INFO: renamed from: H */
    public boolean f66314H;

    /* JADX INFO: renamed from: H0 */
    public boolean f66315H0;

    /* JADX INFO: renamed from: I */
    public boolean f66316I;

    /* JADX INFO: renamed from: I0 */
    public boolean f66317I0;

    /* JADX INFO: renamed from: J */
    public boolean f66318J;

    /* JADX INFO: renamed from: J0 */
    public MotionEvent f66319J0;

    /* JADX INFO: renamed from: K */
    public boolean f66320K;

    /* JADX INFO: renamed from: K0 */
    public Runnable f66321K0;

    /* JADX INFO: renamed from: L */
    public boolean f66322L;

    /* JADX INFO: renamed from: L0 */
    public ValueAnimator f66323L0;

    /* JADX INFO: renamed from: M */
    public boolean f66324M;

    /* JADX INFO: renamed from: N */
    public boolean f66325N;

    /* JADX INFO: renamed from: O */
    public boolean f66326O;

    /* JADX INFO: renamed from: P */
    public boolean f66327P;

    /* JADX INFO: renamed from: Q */
    public boolean f66328Q;

    /* JADX INFO: renamed from: R */
    public boolean f66329R;

    /* JADX INFO: renamed from: S */
    public boolean f66330S;

    /* JADX INFO: renamed from: T */
    public boolean f66331T;

    /* JADX INFO: renamed from: U */
    public boolean f66332U;

    /* JADX INFO: renamed from: V */
    public boolean f66333V;

    /* JADX INFO: renamed from: W */
    public boolean f66334W;

    /* JADX INFO: renamed from: a */
    public int f66335a;

    /* JADX INFO: renamed from: a0 */
    public boolean f66336a0;

    /* JADX INFO: renamed from: b */
    public int f66337b;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC15746e f66338b0;

    /* JADX INFO: renamed from: c */
    public int f66339c;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC15748g f66340c0;

    /* JADX INFO: renamed from: d */
    public int f66341d;

    /* JADX INFO: renamed from: d0 */
    public int f66342d0;

    /* JADX INFO: renamed from: e */
    public int f66343e;

    /* JADX INFO: renamed from: e0 */
    public boolean f66344e0;

    /* JADX INFO: renamed from: f */
    public int f66345f;

    /* JADX INFO: renamed from: f0 */
    public int[] f66346f0;

    /* JADX INFO: renamed from: g */
    public int f66347g;

    /* JADX INFO: renamed from: g0 */
    public C0775f0 f66348g0;

    /* JADX INFO: renamed from: h */
    public float f66349h;

    /* JADX INFO: renamed from: h0 */
    public C0791j0 f66350h0;

    /* JADX INFO: renamed from: i */
    public float f66351i;

    /* JADX INFO: renamed from: i0 */
    public int f66352i0;

    /* JADX INFO: renamed from: j */
    public float f66353j;

    /* JADX INFO: renamed from: j0 */
    public C15420a f66354j0;

    /* JADX INFO: renamed from: k */
    public float f66355k;

    /* JADX INFO: renamed from: k0 */
    public int f66356k0;

    /* JADX INFO: renamed from: l */
    public float f66357l;

    /* JADX INFO: renamed from: l0 */
    public C15420a f66358l0;

    /* JADX INFO: renamed from: m */
    public char f66359m;

    /* JADX INFO: renamed from: m0 */
    public int f66360m0;

    /* JADX INFO: renamed from: n */
    public boolean f66361n;

    /* JADX INFO: renamed from: n0 */
    public int f66362n0;

    /* JADX INFO: renamed from: o */
    public boolean f66363o;

    /* JADX INFO: renamed from: o0 */
    public float f66364o0;

    /* JADX INFO: renamed from: p */
    public boolean f66365p;

    /* JADX INFO: renamed from: p0 */
    public float f66366p0;

    /* JADX INFO: renamed from: q */
    public int f66367q;

    /* JADX INFO: renamed from: q0 */
    public float f66368q0;

    /* JADX INFO: renamed from: r */
    public int f66369r;

    /* JADX INFO: renamed from: r0 */
    public float f66370r0;

    /* JADX INFO: renamed from: s */
    public int f66371s;

    /* JADX INFO: renamed from: s0 */
    public float f66372s0;

    /* JADX INFO: renamed from: t */
    public int f66373t;

    /* JADX INFO: renamed from: t0 */
    public InterfaceC14920a f66374t0;

    /* JADX INFO: renamed from: u */
    public int f66375u;

    /* JADX INFO: renamed from: u0 */
    public InterfaceC14920a f66376u0;

    /* JADX INFO: renamed from: v */
    public int f66377v;

    /* JADX INFO: renamed from: v0 */
    public InterfaceC14921b f66378v0;

    /* JADX INFO: renamed from: w */
    public int f66379w;

    /* JADX INFO: renamed from: w0 */
    public Paint f66380w0;

    /* JADX INFO: renamed from: x */
    public Scroller f66381x;

    /* JADX INFO: renamed from: x0 */
    public Handler f66382x0;

    /* JADX INFO: renamed from: y */
    public VelocityTracker f66383y;

    /* JADX INFO: renamed from: y0 */
    public InterfaceC14924e f66384y0;

    /* JADX INFO: renamed from: z */
    public Interpolator f66385z;

    /* JADX INFO: renamed from: z0 */
    public EnumC15421b f66386z0;

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$a */
    public static /* synthetic */ class C11712a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66387a;

        static {
            int[] iArr = new int[EnumC15421b.values().length];
            f66387a = iArr;
            try {
                iArr[EnumC15421b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66387a[EnumC15421b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66387a[EnumC15421b.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66387a[EnumC15421b.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f66387a[EnumC15421b.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f66387a[EnumC15421b.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f66387a[EnumC15421b.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f66387a[EnumC15421b.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f66387a[EnumC15421b.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f66387a[EnumC15421b.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f66387a[EnumC15421b.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f66387a[EnumC15421b.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$b */
    public class C11713b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f66388a;

        public C11713b(boolean z10) {
            this.f66388a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f66388a);
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$c */
    public class C11714c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f66390a;

        public C11714c(boolean z10) {
            this.f66390a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f66303B0 = System.currentTimeMillis();
                SmartRefreshLayout.this.m63879v(EnumC15421b.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                InterfaceC15746e interfaceC15746e = smartRefreshLayout.f66338b0;
                if (interfaceC15746e == null) {
                    smartRefreshLayout.getClass();
                    SmartRefreshLayout.this.mo63866c(3000);
                } else if (this.f66390a) {
                    interfaceC15746e.mo1340a(smartRefreshLayout);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                InterfaceC14920a interfaceC14920a = smartRefreshLayout2.f66374t0;
                if (interfaceC14920a != null) {
                    float f10 = smartRefreshLayout2.f66364o0;
                    if (f10 < 10.0f) {
                        f10 *= smartRefreshLayout2.f66352i0;
                    }
                    interfaceC14920a.mo76175f(smartRefreshLayout2, smartRefreshLayout2.f66352i0, (int) f10);
                }
                SmartRefreshLayout.this.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$d */
    public class C11715d extends AnimatorListenerAdapter {
        public C11715d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC15421b enumC15421b;
            EnumC15421b enumC15421b2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f66323L0 = null;
                if (smartRefreshLayout.f66337b == 0 && (enumC15421b = smartRefreshLayout.f66386z0) != (enumC15421b2 = EnumC15421b.None) && !enumC15421b.f83216e && !enumC15421b.f83215d) {
                    smartRefreshLayout.m63879v(enumC15421b2);
                    return;
                }
                EnumC15421b enumC15421b3 = smartRefreshLayout.f66386z0;
                if (enumC15421b3 != smartRefreshLayout.f66301A0) {
                    smartRefreshLayout.setViceState(enumC15421b3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$e */
    public class C11716e implements ValueAnimator.AnimatorUpdateListener {
        public C11716e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.f66384y0.mo63887c(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$f */
    public class RunnableC11717f implements Runnable {
        public RunnableC11717f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.m63869l(2000);
            SmartRefreshLayout.this.getClass();
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g */
    public class RunnableC11718g implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f66395a = 0;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f66396b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Boolean f66397c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f66398d;

        public RunnableC11718g(int i10, Boolean bool, boolean z10) {
            this.f66396b = i10;
            this.f66397c = bool;
            this.f66398d = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = this.f66395a;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (i10 == 0) {
                EnumC15421b enumC15421b = smartRefreshLayout.f66386z0;
                EnumC15421b enumC15421b2 = EnumC15421b.None;
                if (enumC15421b == enumC15421b2 && smartRefreshLayout.f66301A0 == EnumC15421b.Refreshing) {
                    smartRefreshLayout.f66301A0 = enumC15421b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f66323L0;
                    if (valueAnimator != null && enumC15421b.f83212a && (enumC15421b.f83215d || enumC15421b == EnumC15421b.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f66323L0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f66323L0 = null;
                        ValueAnimator valueAnimatorMo63886b = smartRefreshLayout2.f66384y0.mo63886b(0);
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (valueAnimatorMo63886b == null) {
                            smartRefreshLayout3.m63879v(enumC15421b2);
                        } else {
                            smartRefreshLayout3.m63879v(EnumC15421b.PullDownCanceled);
                        }
                    } else if (enumC15421b == EnumC15421b.Refreshing && smartRefreshLayout.f66374t0 != null && smartRefreshLayout.f66378v0 != null) {
                        this.f66395a = i10 + 1;
                        smartRefreshLayout.f66382x0.postDelayed(this, this.f66396b);
                        SmartRefreshLayout.this.m63879v(EnumC15421b.RefreshFinish);
                        if (this.f66397c == Boolean.FALSE) {
                            SmartRefreshLayout.this.m63881x(false);
                        }
                    }
                }
                if (this.f66397c == Boolean.TRUE) {
                    SmartRefreshLayout.this.m63881x(true);
                    return;
                }
                return;
            }
            int iMo63857e = smartRefreshLayout.f66374t0.mo63857e(smartRefreshLayout, this.f66398d);
            SmartRefreshLayout.this.getClass();
            if (iMo63857e < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.f66361n || smartRefreshLayout4.f66344e0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f66361n) {
                        float f10 = smartRefreshLayout5.f66355k;
                        smartRefreshLayout5.f66351i = f10;
                        smartRefreshLayout5.f66341d = 0;
                        smartRefreshLayout5.f66361n = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout5.f66353j, (f10 + smartRefreshLayout5.f66337b) - (smartRefreshLayout5.f66335a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout6.f66353j, smartRefreshLayout6.f66355k + smartRefreshLayout6.f66337b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f66344e0) {
                        smartRefreshLayout7.f66342d0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout7.f66353j, smartRefreshLayout7.f66355k, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.f66344e0 = false;
                        smartRefreshLayout8.f66341d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout9.f66337b;
                if (i11 <= 0) {
                    if (i11 < 0) {
                        smartRefreshLayout9.m63867j(0, iMo63857e, smartRefreshLayout9.f66385z, smartRefreshLayout9.f66345f);
                        return;
                    } else {
                        smartRefreshLayout9.f66384y0.mo63887c(0, false);
                        SmartRefreshLayout.this.f66384y0.mo63890f(EnumC15421b.None);
                        return;
                    }
                }
                ValueAnimator valueAnimatorM63867j = smartRefreshLayout9.m63867j(0, iMo63857e, smartRefreshLayout9.f66385z, smartRefreshLayout9.f66345f);
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerMo77385c = smartRefreshLayout10.f66326O ? smartRefreshLayout10.f66378v0.mo77385c(smartRefreshLayout10.f66337b) : null;
                if (valueAnimatorM63867j == null || animatorUpdateListenerMo77385c == null) {
                    return;
                }
                valueAnimatorM63867j.addUpdateListener(animatorUpdateListenerMo77385c);
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h */
    public class RunnableC11719h implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f66400a = 0;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f66401b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f66402c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f66403d;

        /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f66405a;

            /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            public class C21565a extends AnimatorListenerAdapter {
                public C21565a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC11719h runnableC11719h = RunnableC11719h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f66315H0 = false;
                        if (runnableC11719h.f66402c) {
                            smartRefreshLayout.m63881x(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f66386z0 == EnumC15421b.LoadFinish) {
                            smartRefreshLayout2.m63879v(EnumC15421b.None);
                        }
                    }
                }
            }

            public a(int i10) {
                this.f66405a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerMo77385c;
                ValueAnimator valueAnimatorMo63886b;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f66325N || this.f66405a >= 0) {
                    animatorUpdateListenerMo77385c = null;
                } else {
                    animatorUpdateListenerMo77385c = smartRefreshLayout.f66378v0.mo77385c(smartRefreshLayout.f66337b);
                    if (animatorUpdateListenerMo77385c != null) {
                        animatorUpdateListenerMo77385c.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C21565a c21565a = new C21565a();
                RunnableC11719h runnableC11719h = RunnableC11719h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i10 = smartRefreshLayout2.f66337b;
                if (i10 > 0) {
                    valueAnimatorMo63886b = smartRefreshLayout2.f66384y0.mo63886b(0);
                } else {
                    if (animatorUpdateListenerMo77385c != null || i10 == 0) {
                        ValueAnimator valueAnimator = smartRefreshLayout2.f66323L0;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            SmartRefreshLayout.this.f66323L0.cancel();
                            SmartRefreshLayout.this.f66323L0 = null;
                        }
                        SmartRefreshLayout.this.f66384y0.mo63887c(0, false);
                        SmartRefreshLayout.this.f66384y0.mo63890f(EnumC15421b.None);
                    } else if (runnableC11719h.f66402c && smartRefreshLayout2.f66314H) {
                        int i11 = smartRefreshLayout2.f66356k0;
                        if (i10 >= (-i11)) {
                            smartRefreshLayout2.m63879v(EnumC15421b.None);
                        } else {
                            valueAnimatorMo63886b = smartRefreshLayout2.f66384y0.mo63886b(-i11);
                        }
                    } else {
                        valueAnimatorMo63886b = smartRefreshLayout2.f66384y0.mo63886b(0);
                    }
                    valueAnimatorMo63886b = null;
                }
                if (valueAnimatorMo63886b != null) {
                    valueAnimatorMo63886b.addListener(c21565a);
                } else {
                    c21565a.onAnimationEnd(null);
                }
            }
        }

        public RunnableC11719h(int i10, boolean z10, boolean z11) {
            this.f66401b = i10;
            this.f66402c = z10;
            this.f66403d = z11;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            int i10 = this.f66400a;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (i10 == 0) {
                EnumC15421b enumC15421b = smartRefreshLayout.f66386z0;
                EnumC15421b enumC15421b2 = EnumC15421b.None;
                if (enumC15421b == enumC15421b2 && smartRefreshLayout.f66301A0 == EnumC15421b.Loading) {
                    smartRefreshLayout.f66301A0 = enumC15421b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f66323L0;
                    if (valueAnimator != null && ((enumC15421b.f83215d || enumC15421b == EnumC15421b.LoadReleased) && enumC15421b.f83213b)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f66323L0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f66323L0 = null;
                        ValueAnimator valueAnimatorMo63886b = smartRefreshLayout2.f66384y0.mo63886b(0);
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (valueAnimatorMo63886b == null) {
                            smartRefreshLayout3.m63879v(enumC15421b2);
                        } else {
                            smartRefreshLayout3.m63879v(EnumC15421b.PullUpCanceled);
                        }
                    } else if (enumC15421b == EnumC15421b.Loading && smartRefreshLayout.f66376u0 != null && smartRefreshLayout.f66378v0 != null) {
                        this.f66400a = i10 + 1;
                        smartRefreshLayout.f66382x0.postDelayed(this, this.f66401b);
                        SmartRefreshLayout.this.m63879v(EnumC15421b.LoadFinish);
                        return;
                    }
                }
                if (this.f66402c) {
                    SmartRefreshLayout.this.m63881x(true);
                    return;
                }
                return;
            }
            int iMo63857e = smartRefreshLayout.f66376u0.mo63857e(smartRefreshLayout, this.f66403d);
            SmartRefreshLayout.this.getClass();
            if (iMo63857e < Integer.MAX_VALUE) {
                if (this.f66402c) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    z10 = smartRefreshLayout4.f66314H && smartRefreshLayout4.f66337b < 0 && smartRefreshLayout4.f66378v0.mo77390h();
                }
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout5.f66337b;
                int iMax = i11 - (z10 ? Math.max(i11, -smartRefreshLayout5.f66356k0) : 0);
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                if (smartRefreshLayout6.f66361n || smartRefreshLayout6.f66344e0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f66361n) {
                        float f10 = smartRefreshLayout7.f66355k;
                        smartRefreshLayout7.f66351i = f10;
                        smartRefreshLayout7.f66341d = smartRefreshLayout7.f66337b - iMax;
                        smartRefreshLayout7.f66361n = false;
                        float f11 = smartRefreshLayout7.f66312G ? iMax : 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout7.f66353j, f10 + f11 + (smartRefreshLayout7.f66335a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout8.f66353j, smartRefreshLayout8.f66355k + f11, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.f66344e0) {
                        smartRefreshLayout9.f66342d0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout9.f66353j, smartRefreshLayout9.f66355k, 0));
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        smartRefreshLayout10.f66344e0 = false;
                        smartRefreshLayout10.f66341d = 0;
                    }
                }
                SmartRefreshLayout.this.f66382x0.postDelayed(new a(iMax), SmartRefreshLayout.this.f66337b < 0 ? iMo63857e : 0L);
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i */
    public class RunnableC11720i implements Runnable {

        /* JADX INFO: renamed from: c */
        public int f66410c;

        /* JADX INFO: renamed from: f */
        public float f66413f;

        /* JADX INFO: renamed from: a */
        public int f66408a = 0;

        /* JADX INFO: renamed from: b */
        public int f66409b = 10;

        /* JADX INFO: renamed from: e */
        public float f66412e = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: d */
        public long f66411d = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC11720i(float f10, int i10) {
            this.f66413f = f10;
            this.f66410c = i10;
            SmartRefreshLayout.this.f66382x0.postDelayed(this, this.f66409b);
            InterfaceC14924e interfaceC14924e = SmartRefreshLayout.this.f66384y0;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                interfaceC14924e.mo63890f(EnumC15421b.PullDownToRefresh);
            } else {
                interfaceC14924e.mo63890f(EnumC15421b.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f66321K0 != this || smartRefreshLayout.f66386z0.f83217f) {
                return;
            }
            if (Math.abs(smartRefreshLayout.f66337b) >= Math.abs(this.f66410c)) {
                int i10 = this.f66410c;
                float f10 = this.f66413f;
                if (i10 != 0) {
                    int i11 = this.f66408a + 1;
                    this.f66408a = i11;
                    this.f66413f = (float) (((double) f10) * Math.pow(0.44999998807907104d, i11 * 2));
                } else {
                    int i12 = this.f66408a + 1;
                    this.f66408a = i12;
                    this.f66413f = (float) (((double) f10) * Math.pow(0.8500000238418579d, i12 * 2));
                }
            } else {
                double d10 = this.f66413f;
                int i13 = this.f66408a + 1;
                this.f66408a = i13;
                this.f66413f = (float) (d10 * Math.pow(0.949999988079071d, i13 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f11 = this.f66413f * (((jCurrentAnimationTimeMillis - this.f66411d) * 1.0f) / 1000.0f);
            if (Math.abs(f11) >= 1.0f) {
                this.f66411d = jCurrentAnimationTimeMillis;
                float f12 = this.f66412e + f11;
                this.f66412e = f12;
                SmartRefreshLayout.this.m63878u(f12);
                SmartRefreshLayout.this.f66382x0.postDelayed(this, this.f66409b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            EnumC15421b enumC15421b = smartRefreshLayout2.f66301A0;
            boolean z10 = enumC15421b.f83215d;
            if (z10 && enumC15421b.f83212a) {
                smartRefreshLayout2.f66384y0.mo63890f(EnumC15421b.PullDownCanceled);
            } else if (z10 && enumC15421b.f83213b) {
                smartRefreshLayout2.f66384y0.mo63890f(EnumC15421b.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.f66321K0 = null;
            if (Math.abs(smartRefreshLayout3.f66337b) >= Math.abs(this.f66410c)) {
                int iMin = Math.min(Math.max((int) InterpolatorC16493b.m82873i(Math.abs(SmartRefreshLayout.this.f66337b - this.f66410c)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.m63867j(this.f66410c, 0, smartRefreshLayout4.f66385z, iMin);
            }
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j */
    public class RunnableC11721j implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f66415a;

        /* JADX INFO: renamed from: d */
        public float f66418d;

        /* JADX INFO: renamed from: b */
        public int f66416b = 0;

        /* JADX INFO: renamed from: c */
        public int f66417c = 10;

        /* JADX INFO: renamed from: e */
        public float f66419e = 0.98f;

        /* JADX INFO: renamed from: f */
        public long f66420f = 0;

        /* JADX INFO: renamed from: g */
        public long f66421g = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC11721j(float f10) {
            this.f66418d = f10;
            this.f66415a = SmartRefreshLayout.this.f66337b;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x004b  */
        /* JADX WARN: Code duplicated, block: B:33:0x0059  */
        /* JADX WARN: Code duplicated, block: B:36:0x0065  */
        /* JADX WARN: Code duplicated, block: B:40:0x0093  */
        /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[LOOP:0: B:34:0x0061->B:48:0x00a3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:52:0x008b A[SYNTHETIC] */
        /* JADX INFO: renamed from: a */
        public Runnable m63884a() {
            SmartRefreshLayout smartRefreshLayout;
            int i10;
            float fPow;
            int i11;
            int i12;
            float f10;
            EnumC15421b enumC15421b;
            EnumC15421b enumC15421b2;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            EnumC15421b enumC15421b3 = smartRefreshLayout2.f66386z0;
            if (enumC15421b3.f83217f) {
                return null;
            }
            if (smartRefreshLayout2.f66337b != 0) {
                if (enumC15421b3.f83216e || (smartRefreshLayout2.f66331T && smartRefreshLayout2.f66314H && smartRefreshLayout2.f66332U && smartRefreshLayout2.m63876s(smartRefreshLayout2.f66304C))) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.f66386z0 == EnumC15421b.Loading || (smartRefreshLayout3.f66331T && smartRefreshLayout3.f66314H && smartRefreshLayout3.f66332U && smartRefreshLayout3.m63876s(smartRefreshLayout3.f66304C))) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        if (smartRefreshLayout4.f66337b >= (-smartRefreshLayout4.f66356k0)) {
                            smartRefreshLayout = SmartRefreshLayout.this;
                            if (smartRefreshLayout.f66386z0 == EnumC15421b.Refreshing && smartRefreshLayout.f66337b > smartRefreshLayout.f66352i0) {
                                i10 = SmartRefreshLayout.this.f66337b;
                                fPow = this.f66418d;
                                i11 = 0;
                                i12 = i10;
                                while (i10 * i12 > 0) {
                                    i11++;
                                    fPow = (float) (((double) fPow) * Math.pow(this.f66419e, (this.f66417c * i11) / 10.0f));
                                    f10 = ((this.f66417c * 1.0f) / 1000.0f) * fPow;
                                    if (Math.abs(f10) < 1.0f) {
                                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                                        enumC15421b = smartRefreshLayout5.f66386z0;
                                        if (!enumC15421b.f83216e && ((enumC15421b != (enumC15421b2 = EnumC15421b.Refreshing) || i12 <= smartRefreshLayout5.f66352i0) && (enumC15421b == enumC15421b2 || i12 >= (-smartRefreshLayout5.f66356k0)))) {
                                            break;
                                            break;
                                        }
                                        return null;
                                    }
                                    i12 = (int) (i12 + f10);
                                }
                            }
                        } else {
                            i10 = SmartRefreshLayout.this.f66337b;
                            fPow = this.f66418d;
                            i11 = 0;
                            i12 = i10;
                            while (i10 * i12 > 0) {
                                i11++;
                                fPow = (float) (((double) fPow) * Math.pow(this.f66419e, (this.f66417c * i11) / 10.0f));
                                f10 = ((this.f66417c * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f10) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                                    enumC15421b = smartRefreshLayout6.f66386z0;
                                    if (!enumC15421b.f83216e) {
                                    }
                                    return null;
                                }
                                i12 = (int) (i12 + f10);
                            }
                        }
                    } else {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.f66386z0 == EnumC15421b.Refreshing) {
                            i10 = SmartRefreshLayout.this.f66337b;
                            fPow = this.f66418d;
                            i11 = 0;
                            i12 = i10;
                            while (i10 * i12 > 0) {
                                i11++;
                                fPow = (float) (((double) fPow) * Math.pow(this.f66419e, (this.f66417c * i11) / 10.0f));
                                f10 = ((this.f66417c * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f10) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    enumC15421b = smartRefreshLayout7.f66386z0;
                                    if (!enumC15421b.f83216e) {
                                    }
                                    return null;
                                }
                                i12 = (int) (i12 + f10);
                            }
                        }
                    }
                } else {
                    i10 = SmartRefreshLayout.this.f66337b;
                    fPow = this.f66418d;
                    i11 = 0;
                    i12 = i10;
                    while (i10 * i12 > 0) {
                        i11++;
                        fPow = (float) (((double) fPow) * Math.pow(this.f66419e, (this.f66417c * i11) / 10.0f));
                        f10 = ((this.f66417c * 1.0f) / 1000.0f) * fPow;
                        if (Math.abs(f10) < 1.0f) {
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            enumC15421b = smartRefreshLayout8.f66386z0;
                            if (!enumC15421b.f83216e) {
                            }
                            return null;
                        }
                        i12 = (int) (i12 + f10);
                    }
                }
            }
            this.f66420f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f66382x0.postDelayed(this, this.f66417c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f66321K0 != this || smartRefreshLayout.f66386z0.f83217f) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j10 = jCurrentAnimationTimeMillis - this.f66421g;
            float fPow = (float) (((double) this.f66418d) * Math.pow(this.f66419e, (jCurrentAnimationTimeMillis - this.f66420f) / (1000.0f / this.f66417c)));
            this.f66418d = fPow;
            float f10 = fPow * ((j10 * 1.0f) / 1000.0f);
            if (Math.abs(f10) <= 1.0f) {
                SmartRefreshLayout.this.f66321K0 = null;
                return;
            }
            this.f66421g = jCurrentAnimationTimeMillis;
            int i10 = (int) (this.f66415a + f10);
            this.f66415a = i10;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f66337b * i10 > 0) {
                smartRefreshLayout2.f66384y0.mo63887c(i10, true);
                SmartRefreshLayout.this.f66382x0.postDelayed(this, this.f66417c);
                return;
            }
            smartRefreshLayout2.f66321K0 = null;
            smartRefreshLayout2.f66384y0.mo63887c(0, true);
            InterpolatorC16493b.m82868d(SmartRefreshLayout.this.f66378v0.mo77387e(), (int) (-this.f66418d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.f66315H0 || f10 <= LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            smartRefreshLayout3.f66315H0 = false;
        }
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$l */
    public class C11723l implements InterfaceC14924e {
        public C11723l() {
        }

        @Override // p419jj.InterfaceC14924e
        /* JADX INFO: renamed from: a */
        public InterfaceC14924e mo63885a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f66386z0 == EnumC15421b.TwoLevel) {
                smartRefreshLayout.f66384y0.mo63890f(EnumC15421b.TwoLevelFinish);
                if (SmartRefreshLayout.this.f66337b == 0) {
                    mo63887c(0, false);
                    SmartRefreshLayout.this.m63879v(EnumC15421b.None);
                    return this;
                }
                mo63886b(0).setDuration(SmartRefreshLayout.this.f66343e);
            }
            return this;
        }

        @Override // p419jj.InterfaceC14924e
        /* JADX INFO: renamed from: b */
        public ValueAnimator mo63886b(int i10) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m63867j(i10, 0, smartRefreshLayout.f66385z, smartRefreshLayout.f66345f);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
        @Override // p419jj.InterfaceC14924e
        /* JADX INFO: renamed from: c */
        public InterfaceC14924e mo63887c(int i10, boolean z10) {
            int i11;
            boolean z11;
            InterfaceC14920a interfaceC14920a;
            InterfaceC14920a interfaceC14920a2;
            InterfaceC14920a interfaceC14920a3;
            InterfaceC14920a interfaceC14920a4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f66337b != i10 || (((interfaceC14920a3 = smartRefreshLayout.f66374t0) != null && interfaceC14920a3.mo77381d()) || ((interfaceC14920a4 = SmartRefreshLayout.this.f66376u0) != null && interfaceC14920a4.mo77381d()))) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i12 = smartRefreshLayout2.f66337b;
                smartRefreshLayout2.f66337b = i10;
                float f10 = 10.0f;
                if (z10) {
                    EnumC15421b enumC15421b = smartRefreshLayout2.f66301A0;
                    if (enumC15421b.f83215d || enumC15421b.f83216e) {
                        float f11 = i10;
                        float f12 = smartRefreshLayout2.f66368q0;
                        if (f12 < 10.0f) {
                            f12 *= smartRefreshLayout2.f66352i0;
                        }
                        if (f11 <= f12) {
                            float f13 = -i10;
                            float f14 = smartRefreshLayout2.f66370r0;
                            if (f14 < 10.0f) {
                                f14 *= smartRefreshLayout2.f66356k0;
                            }
                            if (f13 > f14 && !smartRefreshLayout2.f66331T) {
                                smartRefreshLayout2.f66384y0.mo63890f(EnumC15421b.ReleaseToLoad);
                            } else if (i10 < 0 && !smartRefreshLayout2.f66331T) {
                                smartRefreshLayout2.f66384y0.mo63890f(EnumC15421b.PullUpToLoad);
                            } else if (i10 > 0) {
                                smartRefreshLayout2.f66384y0.mo63890f(EnumC15421b.PullDownToRefresh);
                            }
                        } else if (smartRefreshLayout2.f66386z0 != EnumC15421b.ReleaseToTwoLevel) {
                            smartRefreshLayout2.f66384y0.mo63890f(EnumC15421b.ReleaseToRefresh);
                        }
                    }
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                if (smartRefreshLayout3.f66378v0 != null) {
                    if (i10 < 0) {
                        i11 = 0;
                        z11 = false;
                    } else if (smartRefreshLayout3.m63877t(smartRefreshLayout3.f66310F, smartRefreshLayout3.f66374t0)) {
                        i11 = i10;
                        z11 = true;
                    } else if (i12 < 0) {
                        z11 = true;
                        i11 = 0;
                    } else {
                        i11 = 0;
                        z11 = false;
                    }
                    if (i10 <= 0) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        if (smartRefreshLayout4.m63877t(smartRefreshLayout4.f66312G, smartRefreshLayout4.f66376u0)) {
                            i11 = i10;
                            z11 = true;
                        } else if (i12 > 0) {
                            z11 = true;
                            i11 = 0;
                        }
                    }
                    if (z11) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        smartRefreshLayout5.f66378v0.mo77389g(i11, smartRefreshLayout5.f66371s, smartRefreshLayout5.f66373t);
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        if (smartRefreshLayout6.f66331T && smartRefreshLayout6.f66332U && smartRefreshLayout6.f66314H) {
                            InterfaceC14920a interfaceC14920a5 = smartRefreshLayout6.f66376u0;
                            if ((interfaceC14920a5 instanceof InterfaceC14922c) && interfaceC14920a5.getSpinnerStyle() == C15422c.f83219d) {
                                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                if (smartRefreshLayout7.m63876s(smartRefreshLayout7.f66304C)) {
                                    SmartRefreshLayout.this.f66376u0.getView().setTranslationY(Math.max(0, i11));
                                }
                            }
                        }
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        boolean z12 = (smartRefreshLayout8.f66306D && (interfaceC14920a2 = smartRefreshLayout8.f66374t0) != null && interfaceC14920a2.getSpinnerStyle() == C15422c.f83221f) || SmartRefreshLayout.this.f66305C0 != 0;
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        boolean z13 = (smartRefreshLayout9.f66308E && (interfaceC14920a = smartRefreshLayout9.f66376u0) != null && interfaceC14920a.getSpinnerStyle() == C15422c.f83221f) || SmartRefreshLayout.this.f66307D0 != 0;
                        if ((z12 && (i11 >= 0 || i12 > 0)) || (z13 && (i11 <= 0 || i12 < 0))) {
                            smartRefreshLayout2.invalidate();
                        }
                    }
                }
                float f15 = 1.0f;
                if ((i10 >= 0 || i12 > 0) && SmartRefreshLayout.this.f66374t0 != null) {
                    int iMax = Math.max(i10, 0);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    int i13 = smartRefreshLayout10.f66352i0;
                    float f16 = smartRefreshLayout10.f66364o0;
                    if (f16 < 10.0f) {
                        f16 *= i13;
                    }
                    int i14 = (int) f16;
                    float f17 = iMax * 1.0f;
                    float f18 = smartRefreshLayout10.f66368q0;
                    if (f18 < 10.0f) {
                        f18 *= i13;
                    }
                    float f19 = f17 / f18;
                    if (smartRefreshLayout10.m63876s(smartRefreshLayout10.f66302B) || (SmartRefreshLayout.this.f66386z0 == EnumC15421b.RefreshFinish && !z10)) {
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        if (i12 != smartRefreshLayout11.f66337b) {
                            C15422c spinnerStyle = smartRefreshLayout11.f66374t0.getSpinnerStyle();
                            C15422c c15422c = C15422c.f83219d;
                            SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                            if (spinnerStyle == c15422c) {
                                smartRefreshLayout12.f66374t0.getView().setTranslationY(SmartRefreshLayout.this.f66337b);
                                SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                                if (smartRefreshLayout13.f66305C0 != 0 && smartRefreshLayout13.f66380w0 != null && !smartRefreshLayout13.m63877t(smartRefreshLayout13.f66310F, smartRefreshLayout13.f66374t0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else {
                                if (smartRefreshLayout12.f66374t0.getSpinnerStyle().f83227c) {
                                    View view = SmartRefreshLayout.this.f66374t0.getView();
                                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f66299M0;
                                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.f66337b - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), MemoryConstants.f12967GB));
                                    int i15 = marginLayoutParams.leftMargin;
                                    int i16 = marginLayoutParams.topMargin + SmartRefreshLayout.this.f66360m0;
                                    view.layout(i15, i16, view.getMeasuredWidth() + i15, view.getMeasuredHeight() + i16);
                                }
                                SmartRefreshLayout.this.f66374t0.mo77382g(z10, f19, iMax, i13, i14);
                            }
                            SmartRefreshLayout.this.f66374t0.mo77382g(z10, f19, iMax, i13, i14);
                        } else {
                            f10 = 10.0f;
                            f15 = 1.0f;
                        }
                        if (z10 && SmartRefreshLayout.this.f66374t0.mo77381d()) {
                            int i17 = (int) SmartRefreshLayout.this.f66353j;
                            int width = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                            smartRefreshLayout14.f66374t0.mo77380c(smartRefreshLayout14.f66353j / (width == 0 ? 1 : width), i17, width);
                        }
                    } else {
                        f10 = 10.0f;
                        f15 = 1.0f;
                    }
                    SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                    if (i12 != smartRefreshLayout15.f66337b) {
                        smartRefreshLayout15.getClass();
                    }
                } else {
                    f10 = 10.0f;
                    f15 = 1.0f;
                }
                if ((i10 <= 0 || i12 < 0) && SmartRefreshLayout.this.f66376u0 != null) {
                    int i18 = -Math.min(i10, 0);
                    SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                    int i19 = smartRefreshLayout16.f66356k0;
                    float f20 = smartRefreshLayout16.f66366p0;
                    if (f20 < f10) {
                        f20 *= i19;
                    }
                    int i20 = (int) f20;
                    float f21 = i18 * f15;
                    float f22 = smartRefreshLayout16.f66370r0;
                    if (f22 < f10) {
                        f22 *= i19;
                    }
                    float f23 = f21 / f22;
                    if (smartRefreshLayout16.m63876s(smartRefreshLayout16.f66304C) || (SmartRefreshLayout.this.f66386z0 == EnumC15421b.LoadFinish && !z10)) {
                        SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                        if (i12 != smartRefreshLayout17.f66337b) {
                            C15422c spinnerStyle2 = smartRefreshLayout17.f66376u0.getSpinnerStyle();
                            C15422c c15422c2 = C15422c.f83219d;
                            SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                            if (spinnerStyle2 == c15422c2) {
                                smartRefreshLayout18.f66376u0.getView().setTranslationY(SmartRefreshLayout.this.f66337b);
                                SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                                if (smartRefreshLayout19.f66307D0 != 0 && smartRefreshLayout19.f66380w0 != null && !smartRefreshLayout19.m63877t(smartRefreshLayout19.f66312G, smartRefreshLayout19.f66376u0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (smartRefreshLayout18.f66376u0.getSpinnerStyle().f83227c) {
                                View view2 = SmartRefreshLayout.this.f66376u0.getView();
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f66299M0;
                                view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.f66337b) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), MemoryConstants.f12967GB));
                                int i21 = marginLayoutParams2.leftMargin;
                                int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.f66362n0;
                                view2.layout(i21, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i21, measuredHeight);
                            }
                            SmartRefreshLayout.this.f66376u0.mo77382g(z10, f23, i18, i19, i20);
                        }
                        if (z10 && SmartRefreshLayout.this.f66376u0.mo77381d()) {
                            int i22 = (int) SmartRefreshLayout.this.f66353j;
                            int width2 = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout20 = SmartRefreshLayout.this;
                            smartRefreshLayout20.f66376u0.mo77380c(smartRefreshLayout20.f66353j / (width2 != 0 ? width2 : 1), i22, width2);
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout21 = SmartRefreshLayout.this;
                    if (i12 != smartRefreshLayout21.f66337b) {
                        smartRefreshLayout21.getClass();
                    }
                }
            }
            return this;
        }

        @Override // p419jj.InterfaceC14924e
        /* JADX INFO: renamed from: d */
        public InterfaceC14924e mo63888d(InterfaceC14920a interfaceC14920a, int i10) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f66380w0 == null && i10 != 0) {
                smartRefreshLayout.f66380w0 = new Paint();
            }
            boolean zEquals = interfaceC14920a.equals(SmartRefreshLayout.this.f66374t0);
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (zEquals) {
                smartRefreshLayout2.f66305C0 = i10;
                return this;
            }
            if (interfaceC14920a.equals(smartRefreshLayout2.f66376u0)) {
                SmartRefreshLayout.this.f66307D0 = i10;
            }
            return this;
        }

        @Override // p419jj.InterfaceC14924e
        /* JADX INFO: renamed from: e */
        public InterfaceC14925f mo63889e() {
            return SmartRefreshLayout.this;
        }

        @Override // p419jj.InterfaceC14924e
        /* JADX INFO: renamed from: f */
        public InterfaceC14924e mo63890f(EnumC15421b enumC15421b) {
            switch (C11712a.f66387a[enumC15421b.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    EnumC15421b enumC15421b2 = smartRefreshLayout.f66386z0;
                    EnumC15421b enumC15421b3 = EnumC15421b.None;
                    if (enumC15421b2 != enumC15421b3 && smartRefreshLayout.f66337b == 0) {
                        smartRefreshLayout.m63879v(enumC15421b3);
                    } else if (smartRefreshLayout.f66337b != 0) {
                        mo63886b(0);
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.f66386z0.f83216e && smartRefreshLayout2.m63876s(smartRefreshLayout2.f66302B)) {
                        SmartRefreshLayout.this.m63879v(EnumC15421b.PullDownToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC15421b.PullDownToRefresh);
                    }
                    break;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m63876s(smartRefreshLayout3.f66304C)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        EnumC15421b enumC15421b4 = smartRefreshLayout4.f66386z0;
                        if (!enumC15421b4.f83216e && !enumC15421b4.f83217f && (!smartRefreshLayout4.f66331T || !smartRefreshLayout4.f66314H || !smartRefreshLayout4.f66332U)) {
                            smartRefreshLayout4.m63879v(EnumC15421b.PullUpToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC15421b.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.f66386z0.f83216e && smartRefreshLayout5.m63876s(smartRefreshLayout5.f66302B)) {
                        SmartRefreshLayout.this.m63879v(EnumC15421b.PullDownCanceled);
                        mo63890f(EnumC15421b.None);
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC15421b.PullDownCanceled);
                    }
                    break;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m63876s(smartRefreshLayout6.f66304C)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.f66386z0.f83216e && (!smartRefreshLayout7.f66331T || !smartRefreshLayout7.f66314H || !smartRefreshLayout7.f66332U)) {
                            smartRefreshLayout7.m63879v(EnumC15421b.PullUpCanceled);
                            mo63890f(EnumC15421b.None);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC15421b.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.f66386z0.f83216e && smartRefreshLayout8.m63876s(smartRefreshLayout8.f66302B)) {
                        SmartRefreshLayout.this.m63879v(EnumC15421b.ReleaseToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC15421b.ReleaseToRefresh);
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.m63876s(smartRefreshLayout9.f66304C)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        EnumC15421b enumC15421b5 = smartRefreshLayout10.f66386z0;
                        if (!enumC15421b5.f83216e && !enumC15421b5.f83217f && (!smartRefreshLayout10.f66331T || !smartRefreshLayout10.f66314H || !smartRefreshLayout10.f66332U)) {
                            smartRefreshLayout10.m63879v(EnumC15421b.ReleaseToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC15421b.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.f66386z0.f83216e && smartRefreshLayout11.m63876s(smartRefreshLayout11.f66302B)) {
                        SmartRefreshLayout.this.m63879v(EnumC15421b.ReleaseToTwoLevel);
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC15421b.ReleaseToTwoLevel);
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.f66386z0.f83216e && smartRefreshLayout12.m63876s(smartRefreshLayout12.f66302B)) {
                        SmartRefreshLayout.this.m63879v(EnumC15421b.RefreshReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC15421b.RefreshReleased);
                    }
                    break;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.f66386z0.f83216e && smartRefreshLayout13.m63876s(smartRefreshLayout13.f66304C)) {
                        SmartRefreshLayout.this.m63879v(EnumC15421b.LoadReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC15421b.LoadReleased);
                    }
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.m63879v(enumC15421b);
                    break;
            }
            return null;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f66343e = 300;
        this.f66345f = 300;
        this.f66357l = 0.5f;
        this.f66359m = 'n';
        this.f66367q = -1;
        this.f66369r = -1;
        this.f66371s = -1;
        this.f66373t = -1;
        this.f66302B = true;
        this.f66304C = false;
        this.f66306D = true;
        this.f66308E = true;
        this.f66310F = true;
        this.f66312G = true;
        this.f66314H = false;
        this.f66316I = true;
        this.f66318J = true;
        this.f66320K = false;
        this.f66322L = true;
        this.f66324M = false;
        this.f66325N = true;
        this.f66326O = true;
        this.f66327P = true;
        this.f66328Q = true;
        this.f66329R = false;
        this.f66330S = false;
        this.f66331T = false;
        this.f66332U = false;
        this.f66333V = false;
        this.f66334W = false;
        this.f66336a0 = false;
        this.f66346f0 = new int[2];
        this.f66348g0 = new C0775f0(this);
        this.f66350h0 = new C0791j0(this);
        C15420a c15420a = C15420a.f83179c;
        this.f66354j0 = c15420a;
        this.f66358l0 = c15420a;
        this.f66364o0 = 2.5f;
        this.f66366p0 = 2.5f;
        this.f66368q0 = 1.0f;
        this.f66370r0 = 1.0f;
        this.f66372s0 = 0.16666667f;
        this.f66384y0 = new C11723l();
        EnumC15421b enumC15421b = EnumC15421b.None;
        this.f66386z0 = enumC15421b;
        this.f66301A0 = enumC15421b;
        this.f66303B0 = 0L;
        this.f66305C0 = 0;
        this.f66307D0 = 0;
        this.f66315H0 = false;
        this.f66317I0 = false;
        this.f66319J0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f66382x0 = new Handler(Looper.getMainLooper());
        this.f66381x = new Scroller(context);
        this.f66383y = VelocityTracker.obtain();
        this.f66347g = context.getResources().getDisplayMetrics().heightPixels;
        this.f66385z = new InterpolatorC16493b(InterpolatorC16493b.f86000b);
        this.f66335a = viewConfiguration.getScaledTouchSlop();
        this.f66375u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f66377v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f66356k0 = InterpolatorC16493b.m82867c(60.0f);
        this.f66352i0 = InterpolatorC16493b.m82867c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        this.f66357l = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.f66357l);
        this.f66364o0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f66364o0);
        this.f66366p0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f66366p0);
        this.f66368q0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f66368q0);
        this.f66370r0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f66370r0);
        this.f66302B = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.f66302B);
        this.f66345f = typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f66345f);
        this.f66304C = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMore, this.f66304C);
        this.f66352i0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderHeight, this.f66352i0);
        this.f66356k0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterHeight, this.f66356k0);
        this.f66360m0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f66360m0);
        this.f66362n0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.f66362n0);
        this.f66329R = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f66329R);
        this.f66330S = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f66330S);
        this.f66310F = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f66310F);
        this.f66312G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f66312G);
        this.f66316I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f66316I);
        this.f66322L = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f66322L);
        this.f66318J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f66318J);
        this.f66324M = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f66324M);
        this.f66325N = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f66325N);
        this.f66326O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f66326O);
        this.f66327P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f66327P);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f66314H);
        this.f66314H = z10;
        this.f66314H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z10);
        this.f66306D = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f66306D);
        this.f66308E = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f66308E);
        this.f66320K = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f66320K);
        this.f66367q = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f66367q);
        this.f66369r = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f66369r);
        this.f66371s = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f66371s);
        this.f66373t = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f66373t);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f66328Q);
        this.f66328Q = z11;
        this.f66348g0.m4149n(z11);
        this.f66333V = this.f66333V || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f66334W = this.f66334W || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f66336a0 = this.f66336a0 || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f66354j0 = typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlHeaderHeight) ? C15420a.f83185i : this.f66354j0;
        this.f66358l0 = typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlFooterHeight) ? C15420a.f83185i : this.f66358l0;
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f66300A = new int[]{color2, color};
            } else {
                this.f66300A = new int[]{color2};
            }
        } else if (color != 0) {
            this.f66300A = new int[]{0, color};
        }
        if (this.f66324M && !this.f66333V && !this.f66304C) {
            this.f66304C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(InterfaceC15743b interfaceC15743b) {
    }

    public static void setDefaultRefreshHeaderCreator(InterfaceC15744c interfaceC15744c) {
    }

    public static void setDefaultRefreshInitializer(InterfaceC15745d interfaceC15745d) {
    }

    @Override // p419jj.InterfaceC14925f
    /* JADX INFO: renamed from: a */
    public InterfaceC14925f mo63864a() {
        return m63873p(true);
    }

    @Override // p419jj.InterfaceC14925f
    /* JADX INFO: renamed from: b */
    public InterfaceC14925f mo63865b(boolean z10) {
        setNestedScrollingEnabled(z10);
        return this;
    }

    @Override // p419jj.InterfaceC14925f
    /* JADX INFO: renamed from: c */
    public InterfaceC14925f mo63866c(int i10) {
        return m63872o(i10, true, Boolean.FALSE);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f66381x.getCurrY();
        if (this.f66381x.computeScrollOffset()) {
            int finalY = this.f66381x.getFinalY();
            if ((finalY >= 0 || !((this.f66302B || this.f66320K) && this.f66378v0.mo77388f())) && (finalY <= 0 || !((this.f66304C || this.f66320K) && this.f66378v0.mo77390h()))) {
                this.f66317I0 = true;
                invalidate();
            } else {
                if (this.f66317I0) {
                    Scroller scroller = this.f66381x;
                    m63868k(finalY > 0 ? -scroller.getCurrVelocity() : scroller.getCurrVelocity());
                }
                this.f66381x.forceFinished(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:124:0x0169  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:135:0x018b  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:152:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:163:0x01de  */
    /* JADX WARN: Code duplicated, block: B:166:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:178:0x020b  */
    /* JADX WARN: Code duplicated, block: B:181:0x023a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0249  */
    /* JADX WARN: Code duplicated, block: B:194:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0269  */
    /* JADX WARN: Code duplicated, block: B:202:0x0287  */
    /* JADX WARN: Code duplicated, block: B:205:0x028e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0290  */
    /* JADX WARN: Code duplicated, block: B:211:0x029a  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:226:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:229:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:232:0x030b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0313  */
    /* JADX WARN: Code duplicated, block: B:244:0x0353  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0105  */
    /* JADX WARN: Code duplicated, block: B:98:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00dc, code lost:
    
        if (r2.f83213b != false) goto L247;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        EnumC15421b enumC15421b;
        EnumC15421b enumC15421b2;
        InterfaceC14921b interfaceC14921b;
        MotionEvent motionEvent2;
        float f10;
        float f11;
        int i10;
        EnumC15421b enumC15421b3;
        long eventTime;
        MotionEvent motionEventObtain;
        EnumC15421b enumC15421b4;
        char c10;
        int i11;
        EnumC15421b enumC15421b5;
        ViewParent parent;
        EnumC15421b enumC15421b6;
        InterfaceC14920a interfaceC14920a;
        InterfaceC14920a interfaceC14920a2;
        int actionMasked = motionEvent.getActionMasked();
        int i12 = 0;
        boolean z10 = actionMasked == 6;
        int actionIndex = z10 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float x10 = 0.0f;
        float y10 = 0.0f;
        for (int i13 = 0; i13 < pointerCount; i13++) {
            if (actionIndex != i13) {
                x10 += motionEvent.getX(i13);
                y10 += motionEvent.getY(i13);
            }
        }
        if (z10) {
            pointerCount--;
        }
        float f12 = pointerCount;
        float f13 = x10 / f12;
        float f14 = y10 / f12;
        if ((actionMasked == 6 || actionMasked == 5) && this.f66361n) {
            this.f66351i += f14 - this.f66355k;
        }
        this.f66353j = f13;
        this.f66355k = f14;
        if (this.f66344e0) {
            int i14 = this.f66342d0;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i14 == this.f66342d0) {
                int i15 = (int) this.f66353j;
                int width = getWidth();
                float f15 = this.f66353j / (width != 0 ? width : 1);
                if (m63876s(this.f66302B) && this.f66337b > 0 && (interfaceC14920a2 = this.f66374t0) != null && interfaceC14920a2.mo77381d()) {
                    this.f66374t0.mo77380c(f15, i15, width);
                    return zDispatchTouchEvent;
                }
                if (m63876s(this.f66304C) && this.f66337b < 0 && (interfaceC14920a = this.f66376u0) != null && interfaceC14920a.mo77381d()) {
                    this.f66376u0.mo77380c(f15, i15, width);
                }
            }
            return zDispatchTouchEvent;
        }
        if (isEnabled() && (this.f66302B || this.f66304C || this.f66320K)) {
            if (!this.f66309E0) {
                if (this.f66311F0) {
                    enumC15421b6 = this.f66386z0;
                    if (enumC15421b6.f83216e) {
                        if (enumC15421b6.f83217f) {
                        }
                    }
                }
                if (!m63875r(actionMasked)) {
                    enumC15421b = this.f66386z0;
                    if (!enumC15421b.f83217f) {
                        if (actionMasked != 0) {
                            this.f66379w = 0;
                            this.f66383y.addMovement(motionEvent);
                            this.f66381x.forceFinished(true);
                            this.f66349h = f13;
                            this.f66351i = f14;
                            this.f66339c = 0;
                            this.f66341d = this.f66337b;
                            this.f66361n = false;
                            this.f66365p = false;
                            this.f66363o = super.dispatchTouchEvent(motionEvent);
                            if (this.f66386z0 != EnumC15421b.TwoLevel) {
                            }
                            interfaceC14921b = this.f66378v0;
                            if (interfaceC14921b != null) {
                                interfaceC14921b.mo77383a(motionEvent);
                            }
                            return true;
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                f10 = f13 - this.f66349h;
                                f11 = f14 - this.f66351i;
                                this.f66383y.addMovement(motionEvent);
                                if (!this.f66361n) {
                                    if (c10 != 'v') {
                                        this.f66359m = 'v';
                                        if (f11 <= LlmConfig.TEMPERATURE_MIN) {
                                            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                                                this.f66361n = true;
                                                this.f66351i = this.f66335a + f14;
                                            }
                                        } else if (f11 < LlmConfig.TEMPERATURE_MIN) {
                                            this.f66361n = true;
                                            this.f66351i = this.f66335a + f14;
                                        }
                                        if (this.f66361n) {
                                            f11 = f14 - this.f66351i;
                                            if (this.f66363o) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            InterfaceC14924e interfaceC14924e = this.f66384y0;
                                            i11 = this.f66337b;
                                            if (i11 <= 0) {
                                                enumC15421b5 = EnumC15421b.PullDownToRefresh;
                                            } else {
                                                enumC15421b5 = EnumC15421b.PullDownToRefresh;
                                            }
                                            interfaceC14924e.mo63890f(enumC15421b5);
                                            parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else {
                                        this.f66359m = 'v';
                                        if (f11 <= LlmConfig.TEMPERATURE_MIN) {
                                            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                                                this.f66361n = true;
                                                this.f66351i = this.f66335a + f14;
                                            }
                                        } else if (f11 < LlmConfig.TEMPERATURE_MIN) {
                                            this.f66361n = true;
                                            this.f66351i = this.f66335a + f14;
                                        }
                                        if (this.f66361n) {
                                            f11 = f14 - this.f66351i;
                                            if (this.f66363o) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            InterfaceC14924e interfaceC14924e2 = this.f66384y0;
                                            i11 = this.f66337b;
                                            if (i11 <= 0) {
                                                enumC15421b5 = EnumC15421b.PullDownToRefresh;
                                            } else {
                                                enumC15421b5 = EnumC15421b.PullDownToRefresh;
                                            }
                                            interfaceC14924e2.mo63890f(enumC15421b5);
                                            parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    }
                                }
                                if (this.f66361n) {
                                    i10 = ((int) f11) + this.f66341d;
                                    enumC15421b3 = this.f66301A0;
                                    if (enumC15421b3.f83212a) {
                                        this.f66339c = i10;
                                        eventTime = motionEvent.getEventTime();
                                        if (this.f66319J0 == null) {
                                            MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 0, this.f66349h + f10, this.f66351i, 0);
                                            this.f66319J0 = motionEventObtain2;
                                            super.dispatchTouchEvent(motionEventObtain2);
                                        }
                                        motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 2, this.f66349h + f10, this.f66351i + i10, 0);
                                        super.dispatchTouchEvent(motionEventObtain);
                                        if (this.f66315H0) {
                                            this.f66315H0 = false;
                                        }
                                        if (i10 <= 0) {
                                            if (i10 < 0) {
                                                i12 = i10;
                                            } else {
                                                i12 = i10;
                                            }
                                        } else if (i10 < 0) {
                                            i12 = i10;
                                        } else {
                                            i12 = i10;
                                        }
                                        enumC15421b4 = this.f66301A0;
                                        if (!enumC15421b4.f83212a) {
                                            if (this.f66319J0 != null) {
                                                this.f66319J0 = null;
                                                motionEventObtain.setAction(3);
                                                super.dispatchTouchEvent(motionEventObtain);
                                            }
                                            motionEventObtain.recycle();
                                            i10 = i12;
                                        } else {
                                            if (this.f66319J0 != null) {
                                                this.f66319J0 = null;
                                                motionEventObtain.setAction(3);
                                                super.dispatchTouchEvent(motionEventObtain);
                                            }
                                            motionEventObtain.recycle();
                                            i10 = i12;
                                        }
                                        if (this.f66337b != 0) {
                                            m63878u(LlmConfig.TEMPERATURE_MIN);
                                        }
                                        return true;
                                    }
                                    this.f66339c = i10;
                                    eventTime = motionEvent.getEventTime();
                                    if (this.f66319J0 == null) {
                                        MotionEvent motionEventObtain3 = MotionEvent.obtain(eventTime, eventTime, 0, this.f66349h + f10, this.f66351i, 0);
                                        this.f66319J0 = motionEventObtain3;
                                        super.dispatchTouchEvent(motionEventObtain3);
                                    }
                                    motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 2, this.f66349h + f10, this.f66351i + i10, 0);
                                    super.dispatchTouchEvent(motionEventObtain);
                                    if (this.f66315H0) {
                                        this.f66315H0 = false;
                                    }
                                    if (i10 <= 0) {
                                        if (i10 < 0) {
                                            i12 = i10;
                                        } else {
                                            i12 = i10;
                                        }
                                    } else if (i10 < 0) {
                                        i12 = i10;
                                    } else {
                                        i12 = i10;
                                    }
                                    enumC15421b4 = this.f66301A0;
                                    if (!enumC15421b4.f83212a) {
                                        if (this.f66319J0 != null) {
                                            this.f66319J0 = null;
                                            motionEventObtain.setAction(3);
                                            super.dispatchTouchEvent(motionEventObtain);
                                        }
                                        motionEventObtain.recycle();
                                        i10 = i12;
                                    } else {
                                        if (this.f66319J0 != null) {
                                            this.f66319J0 = null;
                                            motionEventObtain.setAction(3);
                                            super.dispatchTouchEvent(motionEventObtain);
                                        }
                                        motionEventObtain.recycle();
                                        i10 = i12;
                                    }
                                    if (this.f66337b != 0) {
                                        m63878u(LlmConfig.TEMPERATURE_MIN);
                                    }
                                    return true;
                                    m63878u(i10);
                                    return true;
                                }
                                if (this.f66315H0) {
                                    this.f66315H0 = false;
                                }
                            } else if (actionMasked == 3) {
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }
                        this.f66383y.addMovement(motionEvent);
                        this.f66383y.computeCurrentVelocity(1000, this.f66377v);
                        this.f66379w = (int) this.f66383y.getYVelocity();
                        m63883z(LlmConfig.TEMPERATURE_MIN);
                        this.f66383y.clear();
                        this.f66359m = 'n';
                        motionEvent2 = this.f66319J0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                            this.f66319J0 = null;
                            long eventTime2 = motionEvent.getEventTime();
                            MotionEvent motionEventObtain4 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f66349h, f14, 0);
                            super.dispatchTouchEvent(motionEventObtain4);
                            motionEventObtain4.recycle();
                        }
                        m63880w();
                        if (this.f66361n) {
                            this.f66361n = false;
                            return true;
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                }
                return false;
            }
            EnumC15421b enumC15421b7 = this.f66386z0;
            if ((!enumC15421b7.f83216e && !enumC15421b7.f83217f) || !enumC15421b7.f83212a) {
                if (this.f66311F0) {
                    enumC15421b6 = this.f66386z0;
                    if (enumC15421b6.f83216e) {
                        if (enumC15421b6.f83217f) {
                        }
                    }
                }
                if (!m63875r(actionMasked)) {
                    enumC15421b = this.f66386z0;
                    if (!enumC15421b.f83217f && ((enumC15421b != (enumC15421b2 = EnumC15421b.Loading) || !this.f66330S) && (enumC15421b != EnumC15421b.Refreshing || !this.f66329R))) {
                        if (actionMasked != 0) {
                            this.f66379w = 0;
                            this.f66383y.addMovement(motionEvent);
                            this.f66381x.forceFinished(true);
                            this.f66349h = f13;
                            this.f66351i = f14;
                            this.f66339c = 0;
                            this.f66341d = this.f66337b;
                            this.f66361n = false;
                            this.f66365p = false;
                            this.f66363o = super.dispatchTouchEvent(motionEvent);
                            if (this.f66386z0 != EnumC15421b.TwoLevel && this.f66351i < getMeasuredHeight() * (1.0f - this.f66372s0)) {
                                this.f66359m = 'h';
                                return this.f66363o;
                            }
                            interfaceC14921b = this.f66378v0;
                            if (interfaceC14921b != null) {
                                interfaceC14921b.mo77383a(motionEvent);
                            }
                            return true;
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                f10 = f13 - this.f66349h;
                                f11 = f14 - this.f66351i;
                                this.f66383y.addMovement(motionEvent);
                                if (!this.f66361n && !this.f66365p && (c10 = this.f66359m) != 'h' && this.f66378v0 != null) {
                                    if (c10 != 'v' || (Math.abs(f11) >= this.f66335a && Math.abs(f10) < Math.abs(f11))) {
                                        this.f66359m = 'v';
                                        if (f11 <= LlmConfig.TEMPERATURE_MIN && (this.f66337b < 0 || ((this.f66320K || this.f66302B) && this.f66378v0.mo77388f()))) {
                                            this.f66361n = true;
                                            this.f66351i = f14 - this.f66335a;
                                        } else if (f11 < LlmConfig.TEMPERATURE_MIN && (this.f66337b > 0 || ((this.f66320K || this.f66304C) && ((this.f66386z0 == enumC15421b2 && this.f66315H0) || this.f66378v0.mo77390h())))) {
                                            this.f66361n = true;
                                            this.f66351i = this.f66335a + f14;
                                        }
                                        if (this.f66361n) {
                                            f11 = f14 - this.f66351i;
                                            if (this.f66363o) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            InterfaceC14924e interfaceC14924e3 = this.f66384y0;
                                            i11 = this.f66337b;
                                            if (i11 <= 0 || (i11 == 0 && f11 > LlmConfig.TEMPERATURE_MIN)) {
                                                enumC15421b5 = EnumC15421b.PullDownToRefresh;
                                            } else {
                                                enumC15421b5 = EnumC15421b.PullUpToLoad;
                                            }
                                            interfaceC14924e3.mo63890f(enumC15421b5);
                                            parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else if (Math.abs(f10) >= this.f66335a && Math.abs(f10) > Math.abs(f11) && this.f66359m != 'v') {
                                        this.f66359m = 'h';
                                    }
                                }
                                if (this.f66361n) {
                                    i10 = ((int) f11) + this.f66341d;
                                    enumC15421b3 = this.f66301A0;
                                    if ((enumC15421b3.f83212a && (i10 < 0 || this.f66339c < 0)) || (enumC15421b3.f83213b && (i10 > 0 || this.f66339c > 0))) {
                                        this.f66339c = i10;
                                        eventTime = motionEvent.getEventTime();
                                        if (this.f66319J0 == null) {
                                            MotionEvent motionEventObtain5 = MotionEvent.obtain(eventTime, eventTime, 0, this.f66349h + f10, this.f66351i, 0);
                                            this.f66319J0 = motionEventObtain5;
                                            super.dispatchTouchEvent(motionEventObtain5);
                                        }
                                        motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 2, this.f66349h + f10, this.f66351i + i10, 0);
                                        super.dispatchTouchEvent(motionEventObtain);
                                        if (this.f66315H0 && f11 > this.f66335a && this.f66337b < 0) {
                                            this.f66315H0 = false;
                                        }
                                        if (i10 <= 0 && ((this.f66320K || this.f66302B) && this.f66378v0.mo77388f())) {
                                            this.f66355k = f14;
                                            this.f66351i = f14;
                                            this.f66341d = 0;
                                            this.f66384y0.mo63890f(EnumC15421b.PullDownToRefresh);
                                        } else if (i10 < 0 || !((this.f66320K || this.f66304C) && this.f66378v0.mo77390h())) {
                                            i12 = i10;
                                        } else {
                                            this.f66355k = f14;
                                            this.f66351i = f14;
                                            this.f66341d = 0;
                                            this.f66384y0.mo63890f(EnumC15421b.PullUpToLoad);
                                        }
                                        enumC15421b4 = this.f66301A0;
                                        if ((!enumC15421b4.f83212a && i12 < 0) || (enumC15421b4.f83213b && i12 > 0)) {
                                            if (this.f66337b != 0) {
                                                m63878u(LlmConfig.TEMPERATURE_MIN);
                                            }
                                            return true;
                                        }
                                        if (this.f66319J0 != null) {
                                            this.f66319J0 = null;
                                            motionEventObtain.setAction(3);
                                            super.dispatchTouchEvent(motionEventObtain);
                                        }
                                        motionEventObtain.recycle();
                                        i10 = i12;
                                    }
                                    m63878u(i10);
                                    return true;
                                }
                                if (this.f66315H0 && f11 > this.f66335a && this.f66337b < 0) {
                                    this.f66315H0 = false;
                                }
                            } else if (actionMasked == 3) {
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }
                        this.f66383y.addMovement(motionEvent);
                        this.f66383y.computeCurrentVelocity(1000, this.f66377v);
                        this.f66379w = (int) this.f66383y.getYVelocity();
                        m63883z(LlmConfig.TEMPERATURE_MIN);
                        this.f66383y.clear();
                        this.f66359m = 'n';
                        motionEvent2 = this.f66319J0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                            this.f66319J0 = null;
                            long eventTime3 = motionEvent.getEventTime();
                            MotionEvent motionEventObtain6 = MotionEvent.obtain(eventTime3, eventTime3, actionMasked, this.f66349h, f14, 0);
                            super.dispatchTouchEvent(motionEventObtain6);
                            motionEventObtain6.recycle();
                        }
                        m63880w();
                        if (this.f66361n) {
                            this.f66361n = false;
                            return true;
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                }
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        Paint paint;
        Paint paint2;
        InterfaceC14921b interfaceC14921b = this.f66378v0;
        View view2 = interfaceC14921b != null ? interfaceC14921b.getView() : null;
        InterfaceC14920a interfaceC14920a = this.f66374t0;
        if (interfaceC14920a != null && interfaceC14920a.getView() == view) {
            if (!m63876s(this.f66302B) || (!this.f66316I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.f66337b, view.getTop());
                int i10 = this.f66305C0;
                if (i10 != 0 && (paint2 = this.f66380w0) != null) {
                    paint2.setColor(i10);
                    if (this.f66374t0.getSpinnerStyle().f83227c) {
                        iMax = view.getBottom();
                    } else if (this.f66374t0.getSpinnerStyle() == C15422c.f83219d) {
                        iMax = view.getBottom() + this.f66337b;
                    }
                    int i11 = iMax;
                    canvas.drawRect(LlmConfig.TEMPERATURE_MIN, view.getTop(), getWidth(), i11, this.f66380w0);
                    iMax = i11;
                }
                if ((this.f66306D && this.f66374t0.getSpinnerStyle() == C15422c.f83221f) || this.f66374t0.getSpinnerStyle().f83227c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j10);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        InterfaceC14920a interfaceC14920a2 = this.f66376u0;
        if (interfaceC14920a2 != null && interfaceC14920a2.getView() == view) {
            if (!m63876s(this.f66304C) || (!this.f66316I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f66337b, view.getBottom());
                int i12 = this.f66307D0;
                if (i12 != 0 && (paint = this.f66380w0) != null) {
                    paint.setColor(i12);
                    if (this.f66376u0.getSpinnerStyle().f83227c) {
                        iMin = view.getTop();
                    } else if (this.f66376u0.getSpinnerStyle() == C15422c.f83219d) {
                        iMin = view.getTop() + this.f66337b;
                    }
                    int i13 = iMin;
                    canvas.drawRect(LlmConfig.TEMPERATURE_MIN, i13, getWidth(), view.getBottom(), this.f66380w0);
                    iMin = i13;
                }
                if ((this.f66308E && this.f66376u0.getSpinnerStyle() == C15422c.f83221f) || this.f66376u0.getSpinnerStyle().f83227c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j10);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C11722k(getContext(), attributeSet);
    }

    @Override // p419jj.InterfaceC14925f
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f66350h0.m4194a();
    }

    public InterfaceC14922c getRefreshFooter() {
        InterfaceC14920a interfaceC14920a = this.f66376u0;
        if (interfaceC14920a instanceof InterfaceC14922c) {
            return (InterfaceC14922c) interfaceC14920a;
        }
        return null;
    }

    public InterfaceC14923d getRefreshHeader() {
        InterfaceC14920a interfaceC14920a = this.f66374t0;
        if (interfaceC14920a instanceof InterfaceC14923d) {
            return (InterfaceC14923d) interfaceC14920a;
        }
        return null;
    }

    public EnumC15421b getState() {
        return this.f66386z0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        if (this.f66328Q) {
            return this.f66320K || this.f66302B || this.f66304C;
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public ValueAnimator m63867j(int i10, int i11, Interpolator interpolator, int i12) {
        if (this.f66337b == i10) {
            return null;
        }
        ValueAnimator valueAnimator = this.f66323L0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f66323L0.cancel();
            this.f66323L0 = null;
        }
        this.f66321K0 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f66337b, i10);
        this.f66323L0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i12);
        this.f66323L0.setInterpolator(interpolator);
        this.f66323L0.addListener(new C11715d());
        this.f66323L0.addUpdateListener(new C11716e());
        this.f66323L0.setStartDelay(i11);
        this.f66323L0.start();
        return this.f66323L0;
    }

    /* JADX INFO: renamed from: k */
    public void m63868k(float f10) {
        EnumC15421b enumC15421b;
        if (this.f66323L0 == null) {
            if (f10 > LlmConfig.TEMPERATURE_MIN && ((enumC15421b = this.f66386z0) == EnumC15421b.Refreshing || enumC15421b == EnumC15421b.TwoLevel)) {
                this.f66321K0 = new RunnableC11720i(f10, this.f66352i0);
                return;
            }
            if (f10 < LlmConfig.TEMPERATURE_MIN && (this.f66386z0 == EnumC15421b.Loading || ((this.f66314H && this.f66331T && this.f66332U && m63876s(this.f66304C)) || (this.f66322L && !this.f66331T && m63876s(this.f66304C) && this.f66386z0 != EnumC15421b.Refreshing)))) {
                this.f66321K0 = new RunnableC11720i(f10, -this.f66356k0);
            } else if (this.f66337b == 0 && this.f66318J) {
                this.f66321K0 = new RunnableC11720i(f10, 0);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC14925f m63869l(int i10) {
        return m63870m(i10, true, false);
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC14925f m63870m(int i10, boolean z10, boolean z11) {
        int i11 = i10 >> 16;
        int i12 = (i10 << 16) >> 16;
        RunnableC11719h runnableC11719h = new RunnableC11719h(i11, z11, z10);
        if (i12 > 0) {
            this.f66382x0.postDelayed(runnableC11719h, i12);
            return this;
        }
        runnableC11719h.run();
        return this;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC14925f m63871n() {
        return m63870m(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f66303B0))), 300) << 16, true, true);
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC14925f m63872o(int i10, boolean z10, Boolean bool) {
        int i11 = i10 >> 16;
        int i12 = (i10 << 16) >> 16;
        RunnableC11718g runnableC11718g = new RunnableC11718g(i11, bool, z10);
        if (i12 > 0) {
            this.f66382x0.postDelayed(runnableC11718g, i12);
            return this;
        }
        runnableC11718g.run();
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        InterfaceC14920a interfaceC14920a;
        super.onAttachedToWindow();
        boolean z10 = true;
        this.f66313G0 = true;
        if (!isInEditMode()) {
            if (this.f66376u0 != null) {
                if (!this.f66304C && this.f66333V) {
                    z10 = false;
                }
                this.f66304C = z10;
            }
            if (this.f66378v0 == null) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = getChildAt(i10);
                    InterfaceC14920a interfaceC14920a2 = this.f66374t0;
                    if ((interfaceC14920a2 == null || childAt != interfaceC14920a2.getView()) && ((interfaceC14920a = this.f66376u0) == null || childAt != interfaceC14920a.getView())) {
                        this.f66378v0 = new C16868a(childAt);
                    }
                }
            }
            if (this.f66378v0 == null) {
                int iM82867c = InterpolatorC16493b.m82867c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new C11722k(-1, -1));
                C16868a c16868a = new C16868a(textView);
                this.f66378v0 = c16868a;
                c16868a.getView().setPadding(iM82867c, iM82867c, iM82867c, iM82867c);
            }
            View viewFindViewById = findViewById(this.f66367q);
            View viewFindViewById2 = findViewById(this.f66369r);
            this.f66378v0.mo77386d(this.f66340c0);
            this.f66378v0.mo77384b(this.f66327P);
            this.f66378v0.mo77391i(this.f66384y0, viewFindViewById, viewFindViewById2);
            if (this.f66337b != 0) {
                m63879v(EnumC15421b.None);
                InterfaceC14921b interfaceC14921b = this.f66378v0;
                this.f66337b = 0;
                interfaceC14921b.mo77389g(0, this.f66371s, this.f66373t);
            }
        }
        int[] iArr = this.f66300A;
        if (iArr != null) {
            InterfaceC14920a interfaceC14920a3 = this.f66374t0;
            if (interfaceC14920a3 != null) {
                interfaceC14920a3.setPrimaryColors(iArr);
            }
            InterfaceC14920a interfaceC14920a4 = this.f66376u0;
            if (interfaceC14920a4 != null) {
                interfaceC14920a4.setPrimaryColors(this.f66300A);
            }
        }
        InterfaceC14921b interfaceC14921b2 = this.f66378v0;
        if (interfaceC14921b2 != null) {
            super.bringChildToFront(interfaceC14921b2.getView());
        }
        InterfaceC14920a interfaceC14920a5 = this.f66374t0;
        if (interfaceC14920a5 != null && interfaceC14920a5.getSpinnerStyle().f83226b) {
            super.bringChildToFront(this.f66374t0.getView());
        }
        InterfaceC14920a interfaceC14920a6 = this.f66376u0;
        if (interfaceC14920a6 == null || !interfaceC14920a6.getSpinnerStyle().f83226b) {
            return;
        }
        super.bringChildToFront(this.f66376u0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f66313G0 = false;
        this.f66333V = true;
        this.f66321K0 = null;
        ValueAnimator valueAnimator = this.f66323L0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f66323L0.removeAllUpdateListeners();
            this.f66323L0.setDuration(0L);
            this.f66323L0.cancel();
            this.f66323L0 = null;
        }
        InterfaceC14920a interfaceC14920a = this.f66374t0;
        if (interfaceC14920a != null && this.f66386z0 == EnumC15421b.Refreshing) {
            interfaceC14920a.mo63857e(this, false);
        }
        InterfaceC14920a interfaceC14920a2 = this.f66376u0;
        if (interfaceC14920a2 != null && this.f66386z0 == EnumC15421b.Loading) {
            interfaceC14920a2.mo63857e(this, false);
        }
        if (this.f66337b != 0) {
            this.f66384y0.mo63887c(0, true);
        }
        EnumC15421b enumC15421b = this.f66386z0;
        EnumC15421b enumC15421b2 = EnumC15421b.None;
        if (enumC15421b != enumC15421b2) {
            m63879v(enumC15421b2);
        }
        Handler handler = this.f66382x0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f66315H0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onFinishInflate() {
        int i10;
        int i11;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount > 3) {
            C3552j.m15396a("最多只支持3个子View，Most only support three sub view");
            return;
        }
        int i12 = -1;
        int i13 = 0;
        char c10 = 0;
        while (true) {
            if (i13 >= childCount) {
                break;
            }
            View childAt = super.getChildAt(i13);
            if (InterpolatorC16493b.m82869e(childAt) && (c10 < 2 || i13 == 1)) {
                i12 = i13;
                c10 = 2;
            } else if (!(childAt instanceof InterfaceC14920a) && c10 < 1) {
                c10 = i13 > 0 ? (char) 1 : (char) 0;
                i12 = i13;
            }
            i13++;
        }
        if (i12 >= 0) {
            this.f66378v0 = new C16868a(super.getChildAt(i12));
            if (i12 == 1) {
                i11 = childCount != 3 ? -1 : 2;
                i10 = 0;
            } else if (childCount == 2) {
                i10 = -1;
                i11 = 1;
            } else {
                i10 = -1;
                i11 = -1;
            }
        } else {
            i10 = -1;
            i11 = -1;
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt2 = super.getChildAt(i14);
            if (i14 == i10 || (i14 != i11 && i10 == -1 && this.f66374t0 == null && (childAt2 instanceof InterfaceC14923d))) {
                this.f66374t0 = childAt2 instanceof InterfaceC14923d ? (InterfaceC14923d) childAt2 : new C16870c(childAt2);
            } else if (i14 == i11 || (i11 == -1 && (childAt2 instanceof InterfaceC14922c))) {
                this.f66304C = this.f66304C || !this.f66333V;
                this.f66376u0 = childAt2 instanceof InterfaceC14922c ? (InterfaceC14922c) childAt2 : new C16869b(childAt2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = super.getChildAt(i14);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R$id.srl_tag))) {
                InterfaceC14921b interfaceC14921b = this.f66378v0;
                if (interfaceC14921b != null && interfaceC14921b.getView() == childAt) {
                    boolean z11 = isInEditMode() && this.f66316I && m63876s(this.f66302B) && this.f66374t0 != null;
                    View view = this.f66378v0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f66299M0;
                    int i15 = marginLayoutParams.leftMargin + paddingLeft;
                    int i16 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i15;
                    int measuredHeight = view.getMeasuredHeight() + i16;
                    if (z11 && m63877t(this.f66310F, this.f66374t0)) {
                        int i17 = this.f66352i0;
                        i16 += i17;
                        measuredHeight += i17;
                    }
                    view.layout(i15, i16, measuredWidth, measuredHeight);
                }
                InterfaceC14920a interfaceC14920a = this.f66374t0;
                if (interfaceC14920a != null && interfaceC14920a.getView() == childAt) {
                    boolean z12 = isInEditMode() && this.f66316I && m63876s(this.f66302B);
                    View view2 = this.f66374t0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f66299M0;
                    int i18 = marginLayoutParams2.leftMargin;
                    int i19 = marginLayoutParams2.topMargin + this.f66360m0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i18;
                    int measuredHeight2 = view2.getMeasuredHeight() + i19;
                    if (!z12 && this.f66374t0.getSpinnerStyle() == C15422c.f83219d) {
                        int i20 = this.f66352i0;
                        i19 -= i20;
                        measuredHeight2 -= i20;
                    }
                    view2.layout(i18, i19, measuredWidth2, measuredHeight2);
                }
                InterfaceC14920a interfaceC14920a2 = this.f66376u0;
                if (interfaceC14920a2 != null && interfaceC14920a2.getView() == childAt) {
                    boolean z13 = isInEditMode() && this.f66316I && m63876s(this.f66304C);
                    View view3 = this.f66376u0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f66299M0;
                    C15422c spinnerStyle = this.f66376u0.getSpinnerStyle();
                    int i21 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f66362n0;
                    if (this.f66331T && this.f66332U && this.f66314H && this.f66378v0 != null && this.f66376u0.getSpinnerStyle() == C15422c.f83219d && m63876s(this.f66304C)) {
                        View view4 = this.f66378v0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == C15422c.f83223h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f66362n0;
                    } else {
                        if (z13 || spinnerStyle == C15422c.f83222g || spinnerStyle == C15422c.f83221f) {
                            iMax = this.f66356k0;
                        } else if (spinnerStyle.f83227c && this.f66337b < 0) {
                            iMax = Math.max(m63876s(this.f66304C) ? -this.f66337b : 0, 0);
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i21, measuredHeight3, view3.getMeasuredWidth() + i21, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        float f10;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z11 = isInEditMode() && this.f66316I;
        int childCount = super.getChildCount();
        int i16 = 0;
        int measuredWidth = 0;
        int measuredHeight = 0;
        while (i16 < childCount) {
            View childAt = super.getChildAt(i16);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(R$id.srl_tag))) {
                z10 = z11;
            } else {
                InterfaceC14920a interfaceC14920a = this.f66374t0;
                if (interfaceC14920a == null || interfaceC14920a.getView() != childAt) {
                    z10 = z11;
                    f10 = 10.0f;
                } else {
                    View view = this.f66374t0.getView();
                    f10 = 10.0f;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f66299M0;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int iMax = this.f66352i0;
                    C15420a c15420a = this.f66354j0;
                    z10 = z11;
                    if (c15420a.f83192a < C15420a.f83185i.f83192a) {
                        int i17 = layoutParams.height;
                        if (i17 > 0) {
                            int i18 = i17 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            C15420a c15420a2 = C15420a.f83183g;
                            if (c15420a.m79821a(c15420a2)) {
                                this.f66352i0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f66354j0 = c15420a2;
                            }
                            iMax = i18;
                        } else if (i17 == -2 && (this.f66374t0.getSpinnerStyle() != C15422c.f83223h || !this.f66354j0.f83193b)) {
                            int iMax2 = Math.max((View.MeasureSpec.getSize(i11) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax2, Integer.MIN_VALUE));
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != iMax2) {
                                    C15420a c15420a3 = this.f66354j0;
                                    C15420a c15420a4 = C15420a.f83181e;
                                    if (c15420a3.m79821a(c15420a4)) {
                                        this.f66352i0 = measuredHeight2 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.f66354j0 = c15420a4;
                                    }
                                }
                                iMax = -1;
                            }
                        }
                    }
                    if (this.f66374t0.getSpinnerStyle() == C15422c.f83223h) {
                        iMax = View.MeasureSpec.getSize(i11);
                        i15 = -1;
                        i14 = 0;
                    } else {
                        if (!this.f66374t0.getSpinnerStyle().f83227c || z10) {
                            i14 = 0;
                        } else {
                            i14 = 0;
                            iMax = Math.max(0, m63876s(this.f66302B) ? this.f66337b : 0);
                        }
                        i15 = -1;
                    }
                    if (iMax != i15) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i14), MemoryConstants.f12967GB));
                    }
                    C15420a c15420a5 = this.f66354j0;
                    if (!c15420a5.f83193b) {
                        float f11 = this.f66364o0;
                        if (f11 < 10.0f) {
                            f11 *= this.f66352i0;
                        }
                        this.f66354j0 = c15420a5.m79822b();
                        this.f66374t0.mo76177i(this.f66384y0, this.f66352i0, (int) f11);
                    }
                    if (z10 && m63876s(this.f66302B)) {
                        measuredWidth += view.getMeasuredWidth();
                        measuredHeight += view.getMeasuredHeight();
                    }
                }
                InterfaceC14920a interfaceC14920a2 = this.f66376u0;
                if (interfaceC14920a2 == null || interfaceC14920a2.getView() != childAt) {
                    i12 = 0;
                } else {
                    View view2 = this.f66376u0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f66299M0;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int iMax3 = this.f66356k0;
                    C15420a c15420a6 = this.f66358l0;
                    if (c15420a6.f83192a < C15420a.f83185i.f83192a) {
                        int i19 = layoutParams2.height;
                        if (i19 > 0) {
                            iMax3 = marginLayoutParams2.bottomMargin + i19 + marginLayoutParams2.topMargin;
                            C15420a c15420a7 = C15420a.f83183g;
                            if (c15420a6.m79821a(c15420a7)) {
                                this.f66356k0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f66358l0 = c15420a7;
                            }
                        } else if (i19 == -2 && (this.f66376u0.getSpinnerStyle() != C15422c.f83223h || !this.f66358l0.f83193b)) {
                            int iMax4 = Math.max((View.MeasureSpec.getSize(i11) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                            int measuredHeight3 = view2.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax4) {
                                    C15420a c15420a8 = this.f66358l0;
                                    C15420a c15420a9 = C15420a.f83181e;
                                    if (c15420a8.m79821a(c15420a9)) {
                                        this.f66356k0 = measuredHeight3 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.f66358l0 = c15420a9;
                                    }
                                }
                                iMax3 = -1;
                            }
                        }
                    }
                    if (this.f66376u0.getSpinnerStyle() == C15422c.f83223h) {
                        iMax3 = View.MeasureSpec.getSize(i11);
                        i13 = -1;
                        i12 = 0;
                    } else {
                        if (!this.f66376u0.getSpinnerStyle().f83227c || z10) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                            iMax3 = Math.max(0, m63876s(this.f66304C) ? -this.f66337b : 0);
                        }
                        i13 = -1;
                    }
                    if (iMax3 != i13) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax3 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i12), MemoryConstants.f12967GB));
                    }
                    C15420a c15420a10 = this.f66358l0;
                    if (!c15420a10.f83193b) {
                        float f12 = this.f66366p0;
                        if (f12 < f10) {
                            f12 *= this.f66356k0;
                        }
                        this.f66358l0 = c15420a10.m79822b();
                        this.f66376u0.mo76177i(this.f66384y0, this.f66356k0, (int) f12);
                    }
                    if (z10 && m63876s(this.f66304C)) {
                        measuredWidth += view2.getMeasuredWidth();
                        measuredHeight += view2.getMeasuredHeight();
                    }
                }
                InterfaceC14921b interfaceC14921b = this.f66378v0;
                if (interfaceC14921b != null && interfaceC14921b.getView() == childAt) {
                    View view3 = this.f66378v0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f66299M0;
                    view3.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z10 || ((this.f66374t0 == null || !m63876s(this.f66302B) || !m63877t(this.f66310F, this.f66374t0)) ? i12 : 1) == 0) ? i12 : this.f66352i0) + ((!z10 || ((this.f66376u0 == null || !m63876s(this.f66304C) || !m63877t(this.f66312G, this.f66376u0)) ? i12 : 1) == 0) ? i12 : this.f66356k0), layoutParams3.height));
                    measuredWidth += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    measuredHeight += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i16++;
            z11 = z10;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(measuredWidth + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i10), View.resolveSize(Math.max(measuredHeight + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i11));
        this.f66353j = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return this.f66348g0.m4136a(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return (this.f66315H0 && f11 > LlmConfig.TEMPERATURE_MIN) || m63883z(-f11) || this.f66348g0.m4137b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        int i12 = this.f66342d0;
        int i13 = 0;
        if (i11 * i12 > 0) {
            int iAbs = Math.abs(i11);
            int iAbs2 = Math.abs(this.f66342d0);
            int i14 = this.f66342d0;
            if (iAbs > iAbs2) {
                this.f66342d0 = 0;
                i13 = i14;
            } else {
                this.f66342d0 = i14 - i11;
                i13 = i11;
            }
            m63878u(this.f66342d0);
        } else if (i11 > 0 && this.f66315H0) {
            int i15 = i12 - i11;
            this.f66342d0 = i15;
            m63878u(i15);
            i13 = i11;
        }
        this.f66348g0.m4138c(i10, i11 - i13, iArr, null);
        iArr[1] = iArr[1] + i13;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        InterfaceC15748g interfaceC15748g;
        ViewParent parent;
        InterfaceC15748g interfaceC15748g2;
        boolean zM4141f = this.f66348g0.m4141f(i10, i11, i12, i13, this.f66346f0);
        int i14 = i13 + this.f66346f0[1];
        if ((i14 < 0 && ((this.f66302B || this.f66320K) && (this.f66342d0 != 0 || (interfaceC15748g2 = this.f66340c0) == null || interfaceC15748g2.mo80876a(this.f66378v0.getView())))) || (i14 > 0 && ((this.f66304C || this.f66320K) && (this.f66342d0 != 0 || (interfaceC15748g = this.f66340c0) == null || interfaceC15748g.mo80877b(this.f66378v0.getView()))))) {
            EnumC15421b enumC15421b = this.f66301A0;
            if (enumC15421b == EnumC15421b.None || enumC15421b.f83216e) {
                this.f66384y0.mo63890f(i14 > 0 ? EnumC15421b.PullUpToLoad : EnumC15421b.PullDownToRefresh);
                if (!zM4141f && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i15 = this.f66342d0 - i14;
            this.f66342d0 = i15;
            m63878u(i15);
        }
        if (!this.f66315H0 || i11 >= 0) {
            return;
        }
        this.f66315H0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f66350h0.m4195b(view, view2, i10);
        this.f66348g0.m4151p(i10 & 2);
        this.f66342d0 = this.f66337b;
        this.f66344e0 = true;
        m63875r(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if (isEnabled() && isNestedScrollingEnabled() && (i10 & 2) != 0) {
            return this.f66320K || this.f66302B || this.f66304C;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f66350h0.m4197d(view);
        this.f66344e0 = false;
        this.f66342d0 = 0;
        m63880w();
        this.f66348g0.m4153r();
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC14925f m63873p(boolean z10) {
        return z10 ? m63872o(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f66303B0))), 300) << 16, true, Boolean.FALSE) : m63872o(0, false, null);
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC14925f m63874q() {
        return m63872o(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f66303B0))), 300) << 16, true, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: r */
    public boolean m63875r(int i10) {
        if (i10 == 0) {
            if (this.f66323L0 != null) {
                EnumC15421b enumC15421b = this.f66386z0;
                if (enumC15421b.f83217f || enumC15421b == EnumC15421b.TwoLevelReleased || enumC15421b == EnumC15421b.RefreshReleased || enumC15421b == EnumC15421b.LoadReleased) {
                    return true;
                }
                if (enumC15421b == EnumC15421b.PullDownCanceled) {
                    this.f66384y0.mo63890f(EnumC15421b.PullDownToRefresh);
                } else if (enumC15421b == EnumC15421b.PullUpCanceled) {
                    this.f66384y0.mo63890f(EnumC15421b.PullUpToLoad);
                }
                this.f66323L0.setDuration(0L);
                this.f66323L0.cancel();
                this.f66323L0 = null;
            }
            this.f66321K0 = null;
        }
        return this.f66323L0 != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (C0762c1.m3984U(this.f66378v0.mo77387e())) {
            this.f66365p = z10;
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m63876s(boolean z10) {
        return z10 && !this.f66324M;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f66328Q = z10;
        this.f66348g0.m4149n(z10);
    }

    public void setStateDirectLoading(boolean z10) {
        EnumC15421b enumC15421b = this.f66386z0;
        EnumC15421b enumC15421b2 = EnumC15421b.Loading;
        if (enumC15421b != enumC15421b2) {
            this.f66303B0 = System.currentTimeMillis();
            this.f66315H0 = true;
            m63879v(enumC15421b2);
            m63869l(2000);
            InterfaceC14920a interfaceC14920a = this.f66376u0;
            if (interfaceC14920a != null) {
                float f10 = this.f66366p0;
                if (f10 < 10.0f) {
                    f10 *= this.f66356k0;
                }
                interfaceC14920a.mo76175f(this, this.f66356k0, (int) f10);
            }
        }
    }

    public void setStateLoading(boolean z10) {
        C11713b c11713b = new C11713b(z10);
        m63879v(EnumC15421b.LoadReleased);
        ValueAnimator valueAnimatorMo63886b = this.f66384y0.mo63886b(-this.f66356k0);
        if (valueAnimatorMo63886b != null) {
            valueAnimatorMo63886b.addListener(c11713b);
        }
        InterfaceC14920a interfaceC14920a = this.f66376u0;
        if (interfaceC14920a != null) {
            float f10 = this.f66366p0;
            if (f10 < 10.0f) {
                f10 *= this.f66356k0;
            }
            interfaceC14920a.mo76176h(this, this.f66356k0, (int) f10);
        }
        if (valueAnimatorMo63886b == null) {
            c11713b.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z10) {
        C11714c c11714c = new C11714c(z10);
        m63879v(EnumC15421b.RefreshReleased);
        ValueAnimator valueAnimatorMo63886b = this.f66384y0.mo63886b(this.f66352i0);
        if (valueAnimatorMo63886b != null) {
            valueAnimatorMo63886b.addListener(c11714c);
        }
        InterfaceC14920a interfaceC14920a = this.f66374t0;
        if (interfaceC14920a != null) {
            float f10 = this.f66364o0;
            if (f10 < 10.0f) {
                f10 *= this.f66352i0;
            }
            interfaceC14920a.mo76176h(this, this.f66352i0, (int) f10);
        }
        if (valueAnimatorMo63886b == null) {
            c11714c.onAnimationEnd(null);
        }
    }

    public void setViceState(EnumC15421b enumC15421b) {
        EnumC15421b enumC15421b2 = this.f66386z0;
        if (enumC15421b2.f83215d && enumC15421b2.f83212a != enumC15421b.f83212a) {
            m63879v(EnumC15421b.None);
        }
        if (this.f66301A0 != enumC15421b) {
            this.f66301A0 = enumC15421b;
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m63877t(boolean z10, InterfaceC14920a interfaceC14920a) {
        return z10 || this.f66324M || interfaceC14920a == null || interfaceC14920a.getSpinnerStyle() == C15422c.f83221f;
    }

    /* JADX INFO: renamed from: u */
    public void m63878u(float f10) {
        EnumC15421b enumC15421b;
        float f11 = (!this.f66344e0 || this.f66327P || f10 >= LlmConfig.TEMPERATURE_MIN || this.f66378v0.mo77390h()) ? f10 : 0.0f;
        if (f11 > this.f66347g * 5 && getTag() == null && getTag(R$id.srl_tag) == null) {
            float f12 = this.f66355k;
            int i10 = this.f66347g;
            if (f12 < i10 / 6.0f && this.f66353j < i10 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R$id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        EnumC15421b enumC15421b2 = this.f66386z0;
        if (enumC15421b2 == EnumC15421b.TwoLevel && f11 > LlmConfig.TEMPERATURE_MIN) {
            this.f66384y0.mo63887c(Math.min((int) f11, getMeasuredHeight()), true);
        } else if (enumC15421b2 == EnumC15421b.Refreshing && f11 >= LlmConfig.TEMPERATURE_MIN) {
            int i11 = this.f66352i0;
            if (f11 < i11) {
                this.f66384y0.mo63887c((int) f11, true);
            } else {
                float f13 = this.f66364o0;
                if (f13 < 10.0f) {
                    f13 *= i11;
                }
                double d10 = f13 - i11;
                int iMax = Math.max((this.f66347g * 4) / 3, getHeight());
                int i12 = this.f66352i0;
                double d11 = iMax - i12;
                double dMax = Math.max(LlmConfig.TEMPERATURE_MIN, (f11 - i12) * this.f66357l);
                double d12 = -dMax;
                if (d11 == 0.0d) {
                    d11 = 1.0d;
                }
                this.f66384y0.mo63887c(((int) Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / d11)), dMax)) + this.f66352i0, true);
            }
        } else if (f11 < LlmConfig.TEMPERATURE_MIN && (enumC15421b2 == EnumC15421b.Loading || ((this.f66314H && this.f66331T && this.f66332U && m63876s(this.f66304C)) || (this.f66322L && !this.f66331T && m63876s(this.f66304C))))) {
            int i13 = this.f66356k0;
            if (f11 > (-i13)) {
                this.f66384y0.mo63887c((int) f11, true);
            } else {
                float f14 = this.f66366p0;
                if (f14 < 10.0f) {
                    f14 *= i13;
                }
                double d13 = f14 - i13;
                int iMax2 = Math.max((this.f66347g * 4) / 3, getHeight());
                int i14 = this.f66356k0;
                double d14 = iMax2 - i14;
                double d15 = -Math.min(LlmConfig.TEMPERATURE_MIN, (i14 + f11) * this.f66357l);
                double d16 = -d15;
                if (d14 == 0.0d) {
                    d14 = 1.0d;
                }
                this.f66384y0.mo63887c(((int) (-Math.min(d13 * (1.0d - Math.pow(100.0d, d16 / d14)), d15))) - this.f66356k0, true);
            }
        } else if (f11 >= LlmConfig.TEMPERATURE_MIN) {
            float f15 = this.f66364o0;
            double d17 = f15 < 10.0f ? this.f66352i0 * f15 : f15;
            double dMax2 = Math.max(this.f66347g / 2, getHeight());
            double dMax3 = Math.max(LlmConfig.TEMPERATURE_MIN, this.f66357l * f11);
            double d18 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.f66384y0.mo63887c((int) Math.min(d17 * (1.0d - Math.pow(100.0d, d18 / dMax2)), dMax3), true);
        } else {
            float f16 = this.f66366p0;
            double d19 = f16 < 10.0f ? this.f66356k0 * f16 : f16;
            double dMax4 = Math.max(this.f66347g / 2, getHeight());
            double d20 = -Math.min(LlmConfig.TEMPERATURE_MIN, this.f66357l * f11);
            double d21 = -d20;
            if (dMax4 == 0.0d) {
                dMax4 = 1.0d;
            }
            this.f66384y0.mo63887c((int) (-Math.min(d19 * (1.0d - Math.pow(100.0d, d21 / dMax4)), d20)), true);
        }
        if (!this.f66322L || this.f66331T || !m63876s(this.f66304C) || f11 >= LlmConfig.TEMPERATURE_MIN || (enumC15421b = this.f66386z0) == EnumC15421b.Refreshing || enumC15421b == EnumC15421b.Loading || enumC15421b == EnumC15421b.LoadFinish) {
            return;
        }
        if (this.f66330S) {
            this.f66321K0 = null;
            this.f66384y0.mo63886b(-this.f66356k0);
        }
        setStateDirectLoading(false);
        this.f66382x0.postDelayed(new RunnableC11717f(), this.f66345f);
    }

    /* JADX INFO: renamed from: v */
    public void m63879v(EnumC15421b enumC15421b) {
        EnumC15421b enumC15421b2 = this.f66386z0;
        if (enumC15421b2 == enumC15421b) {
            if (this.f66301A0 != enumC15421b2) {
                this.f66301A0 = enumC15421b2;
                return;
            }
            return;
        }
        this.f66386z0 = enumC15421b;
        this.f66301A0 = enumC15421b;
        InterfaceC14920a interfaceC14920a = this.f66374t0;
        InterfaceC14920a interfaceC14920a2 = this.f66376u0;
        if (interfaceC14920a != null) {
            interfaceC14920a.mo63856b(this, enumC15421b2, enumC15421b);
        }
        if (interfaceC14920a2 != null) {
            interfaceC14920a2.mo63856b(this, enumC15421b2, enumC15421b);
        }
        if (enumC15421b == EnumC15421b.LoadFinish) {
            this.f66315H0 = false;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m63880w() {
        EnumC15421b enumC15421b = this.f66386z0;
        if (enumC15421b == EnumC15421b.TwoLevel) {
            if (this.f66379w <= -1000 || this.f66337b <= getHeight() / 2) {
                if (this.f66361n) {
                    this.f66384y0.mo63885a();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorMo63886b = this.f66384y0.mo63886b(getHeight());
                if (valueAnimatorMo63886b != null) {
                    valueAnimatorMo63886b.setDuration(this.f66343e);
                    return;
                }
                return;
            }
        }
        EnumC15421b enumC15421b2 = EnumC15421b.Loading;
        if (enumC15421b == enumC15421b2 || (this.f66314H && this.f66331T && this.f66332U && this.f66337b < 0 && m63876s(this.f66304C))) {
            int i10 = this.f66337b;
            int i11 = this.f66356k0;
            if (i10 < (-i11)) {
                this.f66384y0.mo63886b(-i11);
                return;
            } else {
                if (i10 > 0) {
                    this.f66384y0.mo63886b(0);
                    return;
                }
                return;
            }
        }
        EnumC15421b enumC15421b3 = this.f66386z0;
        EnumC15421b enumC15421b4 = EnumC15421b.Refreshing;
        if (enumC15421b3 == enumC15421b4) {
            int i12 = this.f66337b;
            int i13 = this.f66352i0;
            if (i12 > i13) {
                this.f66384y0.mo63886b(i13);
                return;
            } else {
                if (i12 < 0) {
                    this.f66384y0.mo63886b(0);
                    return;
                }
                return;
            }
        }
        if (enumC15421b3 == EnumC15421b.PullDownToRefresh) {
            this.f66384y0.mo63890f(EnumC15421b.PullDownCanceled);
            return;
        }
        if (enumC15421b3 == EnumC15421b.PullUpToLoad) {
            this.f66384y0.mo63890f(EnumC15421b.PullUpCanceled);
            return;
        }
        if (enumC15421b3 == EnumC15421b.ReleaseToRefresh) {
            this.f66384y0.mo63890f(enumC15421b4);
            return;
        }
        if (enumC15421b3 == EnumC15421b.ReleaseToLoad) {
            this.f66384y0.mo63890f(enumC15421b2);
            return;
        }
        if (enumC15421b3 == EnumC15421b.ReleaseToTwoLevel) {
            this.f66384y0.mo63890f(EnumC15421b.TwoLevelReleased);
            return;
        }
        if (enumC15421b3 == EnumC15421b.RefreshReleased) {
            if (this.f66323L0 == null) {
                this.f66384y0.mo63886b(this.f66352i0);
            }
        } else if (enumC15421b3 == EnumC15421b.LoadReleased) {
            if (this.f66323L0 == null) {
                this.f66384y0.mo63886b(-this.f66356k0);
            }
        } else {
            if (enumC15421b3 == EnumC15421b.LoadFinish || this.f66337b == 0) {
                return;
            }
            this.f66384y0.mo63886b(0);
        }
    }

    /* JADX INFO: renamed from: x */
    public InterfaceC14925f m63881x(boolean z10) {
        EnumC15421b enumC15421b = this.f66386z0;
        if (enumC15421b == EnumC15421b.Refreshing && z10) {
            m63874q();
            return this;
        }
        if (enumC15421b == EnumC15421b.Loading && z10) {
            m63871n();
            return this;
        }
        if (this.f66331T != z10) {
            this.f66331T = z10;
            InterfaceC14920a interfaceC14920a = this.f66376u0;
            if (interfaceC14920a instanceof InterfaceC14922c) {
                if (((InterfaceC14922c) interfaceC14920a).mo63855a(z10)) {
                    this.f66332U = true;
                    if (this.f66331T && this.f66314H && this.f66337b > 0 && this.f66376u0.getSpinnerStyle() == C15422c.f83219d && m63876s(this.f66304C) && m63877t(this.f66302B, this.f66374t0)) {
                        this.f66376u0.getView().setTranslationY(this.f66337b);
                        return this;
                    }
                } else {
                    this.f66332U = false;
                    new RuntimeException("Footer:" + this.f66376u0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC14925f m63882y(InterfaceC15746e interfaceC15746e) {
        this.f66338b0 = interfaceC15746e;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public boolean m63883z(float f10) {
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            f10 = this.f66379w;
        }
        if (Math.abs(f10) > this.f66375u) {
            int i10 = this.f66337b;
            if (i10 * f10 < LlmConfig.TEMPERATURE_MIN) {
                EnumC15421b enumC15421b = this.f66386z0;
                if (enumC15421b == EnumC15421b.Refreshing || enumC15421b == EnumC15421b.Loading || (i10 < 0 && this.f66331T)) {
                    this.f66321K0 = new RunnableC11721j(f10).m63884a();
                    return true;
                }
                if (enumC15421b.f83218g) {
                    return true;
                }
            }
            if ((f10 < LlmConfig.TEMPERATURE_MIN && ((this.f66318J && (this.f66304C || this.f66320K)) || ((this.f66386z0 == EnumC15421b.Loading && i10 >= 0) || (this.f66322L && m63876s(this.f66304C))))) || (f10 > LlmConfig.TEMPERATURE_MIN && ((this.f66318J && this.f66302B) || this.f66320K || (this.f66386z0 == EnumC15421b.Refreshing && this.f66337b <= 0)))) {
                this.f66317I0 = false;
                this.f66381x.fling(0, 0, 0, (int) (-f10), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f66381x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$k */
    public static class C11722k extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f66423a;

        /* JADX INFO: renamed from: b */
        public C15422c f66424b;

        public C11722k(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f66423a = 0;
            this.f66424b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.f66423a = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f66423a);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f66424b = C15422c.f83224i[typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, C15422c.f83219d.f83225a)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public C11722k(int i10, int i11) {
            super(i10, i11);
            this.f66423a = 0;
            this.f66424b = null;
        }
    }
}
