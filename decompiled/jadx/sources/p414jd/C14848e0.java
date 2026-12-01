package p414jd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.google.android.exoplayer2.p251ui.C8595b;
import com.google.android.exoplayer2.p251ui.C8597d;
import com.google.android.exoplayer2.p251ui.R$dimen;
import com.google.android.exoplayer2.p251ui.R$id;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: jd.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14848e0 {

    /* JADX INFO: renamed from: A */
    public boolean f80907A;

    /* JADX INFO: renamed from: B */
    public boolean f80908B;

    /* JADX INFO: renamed from: a */
    public final C8597d f80910a;

    /* JADX INFO: renamed from: b */
    public final View f80911b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f80912c;

    /* JADX INFO: renamed from: d */
    public final ViewGroup f80913d;

    /* JADX INFO: renamed from: e */
    public final ViewGroup f80914e;

    /* JADX INFO: renamed from: f */
    public final ViewGroup f80915f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f80916g;

    /* JADX INFO: renamed from: h */
    public final ViewGroup f80917h;

    /* JADX INFO: renamed from: i */
    public final ViewGroup f80918i;

    /* JADX INFO: renamed from: j */
    public final View f80919j;

    /* JADX INFO: renamed from: k */
    public final View f80920k;

    /* JADX INFO: renamed from: l */
    public final AnimatorSet f80921l;

    /* JADX INFO: renamed from: m */
    public final AnimatorSet f80922m;

    /* JADX INFO: renamed from: n */
    public final AnimatorSet f80923n;

    /* JADX INFO: renamed from: o */
    public final AnimatorSet f80924o;

    /* JADX INFO: renamed from: p */
    public final AnimatorSet f80925p;

    /* JADX INFO: renamed from: q */
    public final ValueAnimator f80926q;

    /* JADX INFO: renamed from: r */
    public final ValueAnimator f80927r;

    /* JADX INFO: renamed from: s */
    public final Runnable f80928s = new Runnable() { // from class: jd.r
        @Override // java.lang.Runnable
        public final void run() {
            this.f80996a.m77146Y();
        }
    };

    /* JADX INFO: renamed from: t */
    public final Runnable f80929t = new Runnable() { // from class: jd.x
        @Override // java.lang.Runnable
        public final void run() {
            this.f81002a.m77126D();
        }
    };

    /* JADX INFO: renamed from: u */
    public final Runnable f80930u = new Runnable() { // from class: jd.y
        @Override // java.lang.Runnable
        public final void run() {
            this.f81003a.m77130H();
        }
    };

    /* JADX INFO: renamed from: v */
    public final Runnable f80931v = new Runnable() { // from class: jd.z
        @Override // java.lang.Runnable
        public final void run() {
            this.f81004a.m77129G();
        }
    };

    /* JADX INFO: renamed from: w */
    public final Runnable f80932w = new Runnable() { // from class: jd.a0
        @Override // java.lang.Runnable
        public final void run() {
            this.f80894a.m77127E();
        }
    };

    /* JADX INFO: renamed from: x */
    public final View.OnLayoutChangeListener f80933x = new View.OnLayoutChangeListener() { // from class: jd.b0
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f80902a.m77135N(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };

    /* JADX INFO: renamed from: C */
    public boolean f80909C = true;

    /* JADX INFO: renamed from: z */
    public int f80935z = 0;

    /* JADX INFO: renamed from: y */
    public final List<View> f80934y = new ArrayList();

    /* JADX INFO: renamed from: jd.e0$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C14848e0.this.f80911b != null) {
                C14848e0.this.f80911b.setVisibility(4);
            }
            if (C14848e0.this.f80912c != null) {
                C14848e0.this.f80912c.setVisibility(4);
            }
            if (C14848e0.this.f80914e != null) {
                C14848e0.this.f80914e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(C14848e0.this.f80919j instanceof C8595b) || C14848e0.this.f80907A) {
                return;
            }
            ((C8595b) C14848e0.this.f80919j).m45389h(250L);
        }
    }

    /* JADX INFO: renamed from: jd.e0$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C14848e0.this.f80911b != null) {
                C14848e0.this.f80911b.setVisibility(0);
            }
            if (C14848e0.this.f80912c != null) {
                C14848e0.this.f80912c.setVisibility(0);
            }
            if (C14848e0.this.f80914e != null) {
                C14848e0.this.f80914e.setVisibility(C14848e0.this.f80907A ? 0 : 4);
            }
            if (!(C14848e0.this.f80919j instanceof C8595b) || C14848e0.this.f80907A) {
                return;
            }
            ((C8595b) C14848e0.this.f80919j).m45398s(250L);
        }
    }

    /* JADX INFO: renamed from: jd.e0$c */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8597d f80938a;

        public c(C8597d c8597d) {
            this.f80938a = c8597d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C14848e0.this.m77143V(1);
            if (C14848e0.this.f80908B) {
                this.f80938a.post(C14848e0.this.f80928s);
                C14848e0.this.f80908B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C14848e0.this.m77143V(3);
        }
    }

    /* JADX INFO: renamed from: jd.e0$d */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8597d f80940a;

        public d(C8597d c8597d) {
            this.f80940a = c8597d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C14848e0.this.m77143V(2);
            if (C14848e0.this.f80908B) {
                this.f80940a.post(C14848e0.this.f80928s);
                C14848e0.this.f80908B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C14848e0.this.m77143V(3);
        }
    }

    /* JADX INFO: renamed from: jd.e0$e */
    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8597d f80942a;

        public e(C8597d c8597d) {
            this.f80942a = c8597d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C14848e0.this.m77143V(2);
            if (C14848e0.this.f80908B) {
                this.f80942a.post(C14848e0.this.f80928s);
                C14848e0.this.f80908B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C14848e0.this.m77143V(3);
        }
    }

    /* JADX INFO: renamed from: jd.e0$f */
    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C14848e0.this.m77143V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C14848e0.this.m77143V(4);
        }
    }

    /* JADX INFO: renamed from: jd.e0$g */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C14848e0.this.m77143V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C14848e0.this.m77143V(4);
        }
    }

    /* JADX INFO: renamed from: jd.e0$h */
    public class h extends AnimatorListenerAdapter {
        public h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C14848e0.this.f80915f != null) {
                C14848e0.this.f80915f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C14848e0.this.f80917h != null) {
                C14848e0.this.f80917h.setVisibility(0);
                C14848e0.this.f80917h.setTranslationX(C14848e0.this.f80917h.getWidth());
                C14848e0.this.f80917h.scrollTo(C14848e0.this.f80917h.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: jd.e0$i */
    public class i extends AnimatorListenerAdapter {
        public i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C14848e0.this.f80917h != null) {
                C14848e0.this.f80917h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C14848e0.this.f80915f != null) {
                C14848e0.this.f80915f.setVisibility(0);
            }
        }
    }

    public C14848e0(C8597d c8597d) {
        this.f80910a = c8597d;
        this.f80911b = c8597d.findViewById(R$id.exo_controls_background);
        this.f80912c = (ViewGroup) c8597d.findViewById(R$id.exo_center_controls);
        this.f80914e = (ViewGroup) c8597d.findViewById(R$id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) c8597d.findViewById(R$id.exo_bottom_bar);
        this.f80913d = viewGroup;
        this.f80918i = (ViewGroup) c8597d.findViewById(R$id.exo_time);
        View viewFindViewById = c8597d.findViewById(R$id.exo_progress);
        this.f80919j = viewFindViewById;
        this.f80915f = (ViewGroup) c8597d.findViewById(R$id.exo_basic_controls);
        this.f80916g = (ViewGroup) c8597d.findViewById(R$id.exo_extra_controls);
        this.f80917h = (ViewGroup) c8597d.findViewById(R$id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = c8597d.findViewById(R$id.exo_overflow_show);
        this.f80920k = viewFindViewById2;
        View viewFindViewById3 = c8597d.findViewById(R$id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: jd.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f80903a.m77137P(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: jd.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f80903a.m77137P(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jd.d0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C14848e0.m77102d(this.f80905a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jd.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C14848e0.m77105g(this.f80997a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = c8597d.getResources();
        float dimension = resources.getDimension(R$dimen.exo_styled_bottom_bar_height) - resources.getDimension(R$dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R$dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f80921l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(c8597d));
        animatorSet.play(valueAnimatorOfFloat).with(m77098J(LlmConfig.TEMPERATURE_MIN, dimension, viewFindViewById)).with(m77098J(LlmConfig.TEMPERATURE_MIN, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f80922m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(c8597d));
        animatorSet2.play(m77098J(dimension, dimension2, viewFindViewById)).with(m77098J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f80923n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(c8597d));
        animatorSet3.play(valueAnimatorOfFloat).with(m77098J(LlmConfig.TEMPERATURE_MIN, dimension2, viewFindViewById)).with(m77098J(LlmConfig.TEMPERATURE_MIN, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f80924o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(m77098J(dimension, LlmConfig.TEMPERATURE_MIN, viewFindViewById)).with(m77098J(dimension, LlmConfig.TEMPERATURE_MIN, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f80925p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(m77098J(dimension2, LlmConfig.TEMPERATURE_MIN, viewFindViewById)).with(m77098J(dimension2, LlmConfig.TEMPERATURE_MIN, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.f80926q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jd.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C14848e0.m77100b(this.f81000a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
        this.f80927r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jd.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C14848e0.m77111m(this.f81001a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    /* JADX INFO: renamed from: B */
    public static int m77097B(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: J */
    public static ObjectAnimator m77098J(float f10, float f11, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m77100b(C14848e0 c14848e0, ValueAnimator valueAnimator) {
        c14848e0.getClass();
        c14848e0.m77149y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m77102d(C14848e0 c14848e0, ValueAnimator valueAnimator) {
        c14848e0.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = c14848e0.f80911b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = c14848e0.f80912c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = c14848e0.f80914e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m77105g(C14848e0 c14848e0, ValueAnimator valueAnimator) {
        c14848e0.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = c14848e0.f80911b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = c14848e0.f80912c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = c14848e0.f80914e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m77111m(C14848e0 c14848e0, ValueAnimator valueAnimator) {
        c14848e0.getClass();
        c14848e0.m77149y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: z */
    public static int m77123z(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: A */
    public boolean m77124A(View view) {
        return view != null && this.f80934y.contains(view);
    }

    /* JADX INFO: renamed from: C */
    public void m77125C() {
        int i10 = this.f80935z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        m77139R();
        if (!this.f80909C) {
            m77127E();
        } else if (this.f80935z == 1) {
            m77130H();
        } else {
            m77126D();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m77126D() {
        this.f80923n.start();
    }

    /* JADX INFO: renamed from: E */
    public final void m77127E() {
        m77143V(2);
    }

    /* JADX INFO: renamed from: F */
    public void m77128F() {
        int i10 = this.f80935z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        m77139R();
        m77127E();
    }

    /* JADX INFO: renamed from: G */
    public final void m77129G() {
        this.f80921l.start();
        m77138Q(this.f80930u, 2000L);
    }

    /* JADX INFO: renamed from: H */
    public final void m77130H() {
        this.f80922m.start();
    }

    /* JADX INFO: renamed from: I */
    public boolean m77131I() {
        return this.f80935z == 0 && this.f80910a.m45484h0();
    }

    /* JADX INFO: renamed from: K */
    public void m77132K() {
        this.f80910a.addOnLayoutChangeListener(this.f80933x);
    }

    /* JADX INFO: renamed from: L */
    public void m77133L() {
        this.f80910a.removeOnLayoutChangeListener(this.f80933x);
    }

    /* JADX INFO: renamed from: M */
    public void m77134M(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.f80911b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m77135N(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean zM77148a0 = m77148a0();
        if (this.f80907A != zM77148a0) {
            this.f80907A = zM77148a0;
            view.post(new Runnable() { // from class: jd.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80998a.m77147Z();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.f80907A || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: jd.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f80999a.m77136O();
            }
        });
    }

    /* JADX INFO: renamed from: O */
    public final void m77136O() {
        int i10;
        if (this.f80915f == null || this.f80916g == null) {
            return;
        }
        int width = (this.f80910a.getWidth() - this.f80910a.getPaddingLeft()) - this.f80910a.getPaddingRight();
        while (true) {
            if (this.f80916g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f80916g.getChildCount() - 2;
            View childAt = this.f80916g.getChildAt(childCount);
            this.f80916g.removeViewAt(childCount);
            this.f80915f.addView(childAt, 0);
        }
        View view = this.f80920k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iM77097B = m77097B(this.f80918i);
        int childCount2 = this.f80915f.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iM77097B += m77097B(this.f80915f.getChildAt(i11));
        }
        if (iM77097B <= width) {
            ViewGroup viewGroup = this.f80917h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f80927r.isStarted()) {
                return;
            }
            this.f80926q.cancel();
            this.f80927r.start();
            return;
        }
        View view2 = this.f80920k;
        if (view2 != null) {
            view2.setVisibility(0);
            iM77097B += m77097B(this.f80920k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.f80915f.getChildAt(i12);
            iM77097B -= m77097B(childAt2);
            arrayList.add(childAt2);
            if (iM77097B <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f80915f.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.f80916g.addView((View) arrayList.get(i10), this.f80916g.getChildCount() - 1);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m77137P(View view) {
        m77140S();
        if (view.getId() == R$id.exo_overflow_show) {
            this.f80926q.start();
        } else if (view.getId() == R$id.exo_overflow_hide) {
            this.f80927r.start();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m77138Q(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.f80910a.postDelayed(runnable, j10);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m77139R() {
        this.f80910a.removeCallbacks(this.f80932w);
        this.f80910a.removeCallbacks(this.f80929t);
        this.f80910a.removeCallbacks(this.f80931v);
        this.f80910a.removeCallbacks(this.f80930u);
    }

    /* JADX INFO: renamed from: S */
    public void m77140S() {
        if (this.f80935z == 3) {
            return;
        }
        m77139R();
        int showTimeoutMs = this.f80910a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f80909C) {
                m77138Q(this.f80932w, showTimeoutMs);
            } else if (this.f80935z == 1) {
                m77138Q(this.f80930u, 2000L);
            } else {
                m77138Q(this.f80931v, showTimeoutMs);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public void m77141T(boolean z10) {
        this.f80909C = z10;
    }

    /* JADX INFO: renamed from: U */
    public void m77142U(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.f80934y.remove(view);
            return;
        }
        if (this.f80907A && m77144W(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f80934y.add(view);
    }

    /* JADX INFO: renamed from: V */
    public final void m77143V(int i10) {
        int i11 = this.f80935z;
        this.f80935z = i10;
        if (i10 == 2) {
            this.f80910a.setVisibility(8);
        } else if (i11 == 2) {
            this.f80910a.setVisibility(0);
        }
        if (i11 != i10) {
            this.f80910a.m45485i0();
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m77144W(View view) {
        int id2 = view.getId();
        return id2 == R$id.exo_bottom_bar || id2 == R$id.exo_prev || id2 == R$id.exo_next || id2 == R$id.exo_rew || id2 == R$id.exo_rew_with_amount || id2 == R$id.exo_ffwd || id2 == R$id.exo_ffwd_with_amount;
    }

    /* JADX INFO: renamed from: X */
    public void m77145X() {
        if (!this.f80910a.m45484h0()) {
            this.f80910a.setVisibility(0);
            this.f80910a.m45495s0();
            this.f80910a.m45490n0();
        }
        m77146Y();
    }

    /* JADX INFO: renamed from: Y */
    public final void m77146Y() {
        if (!this.f80909C) {
            m77143V(0);
            m77140S();
            return;
        }
        int i10 = this.f80935z;
        if (i10 == 1) {
            this.f80924o.start();
        } else if (i10 == 2) {
            this.f80925p.start();
        } else if (i10 == 3) {
            this.f80908B = true;
        } else if (i10 == 4) {
            return;
        }
        m77140S();
    }

    /* JADX INFO: renamed from: Z */
    public final void m77147Z() {
        ViewGroup viewGroup = this.f80914e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f80907A ? 0 : 4);
        }
        View view = this.f80919j;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f80910a.getResources().getDimensionPixelSize(R$dimen.exo_styled_progress_margin_bottom);
            if (this.f80907A) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f80919j.setLayoutParams(marginLayoutParams);
            View view2 = this.f80919j;
            if (view2 instanceof C8595b) {
                C8595b c8595b = (C8595b) view2;
                if (this.f80907A) {
                    c8595b.m45390i(true);
                } else {
                    int i10 = this.f80935z;
                    if (i10 == 1) {
                        c8595b.m45390i(false);
                    } else if (i10 != 3) {
                        c8595b.m45397r();
                    }
                }
            }
        }
        for (View view3 : this.f80934y) {
            view3.setVisibility((this.f80907A && m77144W(view3)) ? 4 : 0);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m77148a0() {
        int width = (this.f80910a.getWidth() - this.f80910a.getPaddingLeft()) - this.f80910a.getPaddingRight();
        int height = (this.f80910a.getHeight() - this.f80910a.getPaddingBottom()) - this.f80910a.getPaddingTop();
        int iM77097B = m77097B(this.f80912c);
        ViewGroup viewGroup = this.f80912c;
        int paddingLeft = iM77097B - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f80912c.getPaddingRight() : 0);
        int iM77123z = m77123z(this.f80912c);
        ViewGroup viewGroup2 = this.f80912c;
        return width <= Math.max(paddingLeft, m77097B(this.f80918i) + m77097B(this.f80920k)) || height <= (iM77123z - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f80912c.getPaddingBottom() : 0)) + (m77123z(this.f80913d) * 2);
    }

    /* JADX INFO: renamed from: y */
    public final void m77149y(float f10) {
        ViewGroup viewGroup = this.f80917h;
        if (viewGroup != null) {
            this.f80917h.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f10)));
        }
        ViewGroup viewGroup2 = this.f80918i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup3 = this.f80915f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f10);
        }
    }
}
