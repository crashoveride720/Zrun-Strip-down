package com.google.android.material.floatingactionbutton;

import ag.C0214h;
import ag.C0215i;
import ag.C0218l;
import ag.InterfaceC0221o;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.internal.C10403n;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import p333ff.C13670a;
import p333ff.C13671b;
import p333ff.C13675f;
import p333ff.C13676g;
import p333ff.C13677h;
import p470m1.C15846a;
import p630t1.C18595i;
import p681vf.C19501i;
import p757yf.C20665b;
import p783zf.InterfaceC21247b;
import tf.C18882a;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10383a {

    /* JADX INFO: renamed from: D */
    public static final TimeInterpolator f62965D = C13670a.f76475c;

    /* JADX INFO: renamed from: E */
    public static final int f62966E = R$attr.motionDurationLong2;

    /* JADX INFO: renamed from: F */
    public static final int f62967F = R$attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: G */
    public static final int f62968G = R$attr.motionDurationMedium1;

    /* JADX INFO: renamed from: H */
    public static final int f62969H = R$attr.motionEasingEmphasizedAccelerateInterpolator;

    /* JADX INFO: renamed from: I */
    public static final int[] f62970I = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: J */
    public static final int[] f62971J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: K */
    public static final int[] f62972K = {R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: L */
    public static final int[] f62973L = {R.attr.state_hovered, R.attr.state_enabled};

    /* JADX INFO: renamed from: M */
    public static final int[] f62974M = {R.attr.state_enabled};

    /* JADX INFO: renamed from: N */
    public static final int[] f62975N = new int[0];

    /* JADX INFO: renamed from: C */
    public ViewTreeObserver.OnPreDrawListener f62978C;

    /* JADX INFO: renamed from: a */
    public C0218l f62979a;

    /* JADX INFO: renamed from: b */
    public C0214h f62980b;

    /* JADX INFO: renamed from: c */
    public Drawable f62981c;

    /* JADX INFO: renamed from: d */
    public C18882a f62982d;

    /* JADX INFO: renamed from: e */
    public Drawable f62983e;

    /* JADX INFO: renamed from: f */
    public boolean f62984f;

    /* JADX INFO: renamed from: h */
    public float f62986h;

    /* JADX INFO: renamed from: i */
    public float f62987i;

    /* JADX INFO: renamed from: j */
    public float f62988j;

    /* JADX INFO: renamed from: k */
    public int f62989k;

    /* JADX INFO: renamed from: l */
    public final C10403n f62990l;

    /* JADX INFO: renamed from: m */
    public Animator f62991m;

    /* JADX INFO: renamed from: n */
    public C13677h f62992n;

    /* JADX INFO: renamed from: o */
    public C13677h f62993o;

    /* JADX INFO: renamed from: p */
    public float f62994p;

    /* JADX INFO: renamed from: r */
    public int f62996r;

    /* JADX INFO: renamed from: t */
    public ArrayList<Animator.AnimatorListener> f62998t;

    /* JADX INFO: renamed from: u */
    public ArrayList<Animator.AnimatorListener> f62999u;

    /* JADX INFO: renamed from: v */
    public ArrayList<j> f63000v;

    /* JADX INFO: renamed from: w */
    public final FloatingActionButton f63001w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC21247b f63002x;

    /* JADX INFO: renamed from: g */
    public boolean f62985g = true;

    /* JADX INFO: renamed from: q */
    public float f62995q = 1.0f;

    /* JADX INFO: renamed from: s */
    public int f62997s = 0;

    /* JADX INFO: renamed from: y */
    public final Rect f63003y = new Rect();

    /* JADX INFO: renamed from: z */
    public final RectF f63004z = new RectF();

    /* JADX INFO: renamed from: A */
    public final RectF f62976A = new RectF();

    /* JADX INFO: renamed from: B */
    public final Matrix f62977B = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f63005a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f63006b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ k f63007c;

        public a(boolean z10, k kVar) {
            this.f63006b = z10;
            this.f63007c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f63005a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10383a.this.f62997s = 0;
            C10383a.this.f62991m = null;
            if (this.f63005a) {
                return;
            }
            FloatingActionButton floatingActionButton = C10383a.this.f63001w;
            boolean z10 = this.f63006b;
            floatingActionButton.m60795b(z10 ? 8 : 4, z10);
            k kVar = this.f63007c;
            if (kVar != null) {
                kVar.mo60505b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C10383a.this.f63001w.m60795b(0, this.f63006b);
            C10383a.this.f62997s = 1;
            C10383a.this.f62991m = animator;
            this.f63005a = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$b */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f63009a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ k f63010b;

        public b(boolean z10, k kVar) {
            this.f63009a = z10;
            this.f63010b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10383a.this.f62997s = 0;
            C10383a.this.f62991m = null;
            k kVar = this.f63010b;
            if (kVar != null) {
                kVar.mo60504a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C10383a.this.f63001w.m60795b(0, this.f63009a);
            C10383a.this.f62997s = 2;
            C10383a.this.f62991m = animator;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$c */
    public class c extends C13676g {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            C10383a.this.f62995q = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f63013a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f63014b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f63015c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f63016d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ float f63017e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ float f63018f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ float f63019g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Matrix f63020h;

        public d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f63013a = f10;
            this.f63014b = f11;
            this.f63015c = f12;
            this.f63016d = f13;
            this.f63017e = f14;
            this.f63018f = f15;
            this.f63019g = f16;
            this.f63020h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C10383a.this.f63001w.setAlpha(C13670a.m72987b(this.f63013a, this.f63014b, LlmConfig.TEMPERATURE_MIN, 0.2f, fFloatValue));
            C10383a.this.f63001w.setScaleX(C13670a.m72986a(this.f63015c, this.f63016d, fFloatValue));
            C10383a.this.f63001w.setScaleY(C13670a.m72986a(this.f63017e, this.f63016d, fFloatValue));
            C10383a.this.f62995q = C13670a.m72986a(this.f63018f, this.f63019g, fFloatValue);
            C10383a.this.m60551h(C13670a.m72986a(this.f63018f, this.f63019g, fFloatValue), this.f63020h);
            C10383a.this.f63001w.setImageMatrix(this.f63020h);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$e */
    public class e implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a */
        public FloatEvaluator f63022a = new FloatEvaluator();

        public e() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f10, Float f11, Float f12) {
            float fFloatValue = this.f63022a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = LlmConfig.TEMPERATURE_MIN;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$f */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C10383a.this.m60522H();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$g */
    public class g extends m {
        public g() {
            super(C10383a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.m
        /* JADX INFO: renamed from: a */
        public float mo60573a() {
            return LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$h */
    public class h extends m {
        public h() {
            super(C10383a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.m
        /* JADX INFO: renamed from: a */
        public float mo60573a() {
            C10383a c10383a = C10383a.this;
            return c10383a.f62986h + c10383a.f62987i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$i */
    public class i extends m {
        public i() {
            super(C10383a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.m
        /* JADX INFO: renamed from: a */
        public float mo60573a() {
            C10383a c10383a = C10383a.this;
            return c10383a.f62986h + c10383a.f62988j;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo60509a();

        /* JADX INFO: renamed from: b */
        void mo60510b();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$k */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo60504a();

        /* JADX INFO: renamed from: b */
        void mo60505b();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$l */
    public class l extends m {
        public l() {
            super(C10383a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.m
        /* JADX INFO: renamed from: a */
        public float mo60573a() {
            return C10383a.this.f62986h;
        }
    }

    public C10383a(FloatingActionButton floatingActionButton, InterfaceC21247b interfaceC21247b) {
        this.f63001w = floatingActionButton;
        this.f63002x = interfaceC21247b;
        C10403n c10403n = new C10403n();
        this.f62990l = c10403n;
        c10403n.m60735a(f62970I, m60555k(new i()));
        c10403n.m60735a(f62971J, m60555k(new h()));
        c10403n.m60735a(f62972K, m60555k(new h()));
        c10403n.m60735a(f62973L, m60555k(new h()));
        c10403n.m60735a(f62974M, m60555k(new l()));
        c10403n.m60735a(f62975N, m60555k(new g()));
        this.f62994p = floatingActionButton.getRotation();
    }

    /* JADX INFO: renamed from: A */
    public void mo60515A() {
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public void m60516B() {
        C0214h c0214h = this.f62980b;
        if (c0214h != null) {
            C0215i.m1007f(this.f63001w, c0214h);
        }
        if (mo60525K()) {
            this.f63001w.getViewTreeObserver().addOnPreDrawListener(m60561q());
        }
    }

    /* JADX INFO: renamed from: C */
    public void mo60517C() {
        throw null;
    }

    /* JADX INFO: renamed from: D */
    public void m60518D() {
        ViewTreeObserver viewTreeObserver = this.f63001w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f62978C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f62978C = null;
        }
    }

    /* JADX INFO: renamed from: E */
    public void mo60519E(int[] iArr) {
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public void mo60520F(float f10, float f11, float f12) {
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public void m60521G(Rect rect) {
        C18595i.m90008h(this.f62983e, "Didn't initialize content background");
        if (!mo60540Z()) {
            this.f63002x.mo60507b(this.f62983e);
        } else {
            this.f63002x.mo60507b(new InsetDrawable(this.f62983e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    /* JADX INFO: renamed from: H */
    public void m60522H() {
        float rotation = this.f63001w.getRotation();
        if (this.f62994p != rotation) {
            this.f62994p = rotation;
            mo60544d0();
        }
    }

    /* JADX INFO: renamed from: I */
    public void m60523I() {
        ArrayList<j> arrayList = this.f63000v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo60510b();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m60524J() {
        ArrayList<j> arrayList = this.f63000v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo60509a();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean mo60525K() {
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public void m60526L(ColorStateList colorStateList) {
        C0214h c0214h = this.f62980b;
        if (c0214h != null) {
            c0214h.setTintList(colorStateList);
        }
        C18882a c18882a = this.f62982d;
        if (c18882a != null) {
            c18882a.m91793c(colorStateList);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m60527M(PorterDuff.Mode mode) {
        C0214h c0214h = this.f62980b;
        if (c0214h != null) {
            c0214h.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m60528N(float f10) {
        if (this.f62986h != f10) {
            this.f62986h = f10;
            mo60520F(f10, this.f62987i, this.f62988j);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m60529O(boolean z10) {
        this.f62984f = z10;
    }

    /* JADX INFO: renamed from: P */
    public final void m60530P(C13677h c13677h) {
        this.f62993o = c13677h;
    }

    /* JADX INFO: renamed from: Q */
    public final void m60531Q(float f10) {
        if (this.f62987i != f10) {
            this.f62987i = f10;
            mo60520F(this.f62986h, f10, this.f62988j);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m60532R(float f10) {
        this.f62995q = f10;
        Matrix matrix = this.f62977B;
        m60551h(f10, matrix);
        this.f63001w.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: S */
    public final void m60533S(int i10) {
        if (this.f62996r != i10) {
            this.f62996r = i10;
            m60546e0();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m60534T(int i10) {
        this.f62989k = i10;
    }

    /* JADX INFO: renamed from: U */
    public final void m60535U(float f10) {
        if (this.f62988j != f10) {
            this.f62988j = f10;
            mo60520F(this.f62986h, this.f62987i, f10);
        }
    }

    /* JADX INFO: renamed from: V */
    public void mo60536V(ColorStateList colorStateList) {
        Drawable drawable = this.f62981c;
        if (drawable != null) {
            C15846a.m81059o(drawable, C20665b.m97269d(colorStateList));
        }
    }

    /* JADX INFO: renamed from: W */
    public void m60537W(boolean z10) {
        this.f62985g = z10;
        m60548f0();
    }

    /* JADX INFO: renamed from: X */
    public final void m60538X(C0218l c0218l) {
        this.f62979a = c0218l;
        C0214h c0214h = this.f62980b;
        if (c0214h != null) {
            c0214h.setShapeAppearanceModel(c0218l);
        }
        Object obj = this.f62981c;
        if (obj instanceof InterfaceC0221o) {
            ((InterfaceC0221o) obj).setShapeAppearanceModel(c0218l);
        }
        C18882a c18882a = this.f62982d;
        if (c18882a != null) {
            c18882a.m91796f(c0218l);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m60539Y(C13677h c13677h) {
        this.f62992n = c13677h;
    }

    /* JADX INFO: renamed from: Z */
    public boolean mo60540Z() {
        throw null;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m60541a0() {
        return C0762c1.m3983T(this.f63001w) && !this.f63001w.isInEditMode();
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m60542b0() {
        return !this.f62984f || this.f63001w.getSizeDimension() >= this.f62989k;
    }

    /* JADX INFO: renamed from: c0 */
    public void m60543c0(k kVar, boolean z10) {
        AnimatorSet animatorSetM60554j;
        C10383a c10383a;
        if (m60570z()) {
            return;
        }
        Animator animator = this.f62991m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = this.f62992n == null;
        boolean zM60541a0 = m60541a0();
        FloatingActionButton floatingActionButton = this.f63001w;
        if (!zM60541a0) {
            floatingActionButton.m60795b(0, z10);
            this.f63001w.setAlpha(1.0f);
            this.f63001w.setScaleY(1.0f);
            this.f63001w.setScaleX(1.0f);
            m60532R(1.0f);
            if (kVar != null) {
                kVar.mo60504a();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            FloatingActionButton floatingActionButton2 = this.f63001w;
            float f10 = LlmConfig.TEMPERATURE_MIN;
            floatingActionButton2.setAlpha(LlmConfig.TEMPERATURE_MIN);
            this.f63001w.setScaleY(z11 ? 0.4f : 0.0f);
            this.f63001w.setScaleX(z11 ? 0.4f : 0.0f);
            if (z11) {
                f10 = 0.4f;
            }
            m60532R(f10);
        }
        C13677h c13677h = this.f62992n;
        if (c13677h != null) {
            animatorSetM60554j = m60553i(c13677h, 1.0f, 1.0f, 1.0f);
            c10383a = this;
        } else {
            animatorSetM60554j = m60554j(1.0f, 1.0f, 1.0f, f62966E, f62967F);
            c10383a = this;
        }
        animatorSetM60554j.addListener(new b(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = c10383a.f62998t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM60554j.addListener(it.next());
            }
        }
        animatorSetM60554j.start();
    }

    /* JADX INFO: renamed from: d0 */
    public void mo60544d0() {
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public void m60545e(Animator.AnimatorListener animatorListener) {
        if (this.f62999u == null) {
            this.f62999u = new ArrayList<>();
        }
        this.f62999u.add(animatorListener);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m60546e0() {
        m60532R(this.f62995q);
    }

    /* JADX INFO: renamed from: f */
    public void m60547f(Animator.AnimatorListener animatorListener) {
        if (this.f62998t == null) {
            this.f62998t = new ArrayList<>();
        }
        this.f62998t.add(animatorListener);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m60548f0() {
        Rect rect = this.f63003y;
        mo60562r(rect);
        m60521G(rect);
        this.f63002x.mo60506a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: g */
    public void m60549g(j jVar) {
        if (this.f63000v == null) {
            this.f63000v = new ArrayList<>();
        }
        this.f63000v.add(jVar);
    }

    /* JADX INFO: renamed from: g0 */
    public void m60550g0(float f10) {
        C0214h c0214h = this.f62980b;
        if (c0214h != null) {
            c0214h.m965a0(f10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m60551h(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f63001w.getDrawable();
        if (drawable == null || this.f62996r == 0) {
            return;
        }
        RectF rectF = this.f63004z;
        RectF rectF2 = this.f62976A;
        rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f62996r;
        rectF2.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f62996r;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m60552h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* JADX INFO: renamed from: i */
    public final AnimatorSet m60553i(C13677h c13677h, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f63001w, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        c13677h.m73002e("opacity").m73009a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f63001w, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        c13677h.m73002e("scale").m73009a(objectAnimatorOfFloat2);
        m60552h0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f63001w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        c13677h.m73002e("scale").m73009a(objectAnimatorOfFloat3);
        m60552h0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        m60551h(f12, this.f62977B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f63001w, new C13675f(), new c(), new Matrix(this.f62977B));
        c13677h.m73002e("iconScale").m73009a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C13671b.m72989a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: j */
    public final AnimatorSet m60554j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f63001w.getAlpha(), f10, this.f63001w.getScaleX(), f11, this.f63001w.getScaleY(), this.f62995q, f12, new Matrix(this.f62977B)));
        arrayList.add(valueAnimatorOfFloat);
        C13671b.m72989a(animatorSet, arrayList);
        animatorSet.setDuration(C19501i.m93683f(this.f63001w.getContext(), i10, this.f63001w.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(C19501i.m93684g(this.f63001w.getContext(), i11, C13670a.f76474b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: k */
    public final ValueAnimator m60555k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f62965D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(LlmConfig.TEMPERATURE_MIN, 1.0f);
        return valueAnimator;
    }

    /* JADX INFO: renamed from: l */
    public final Drawable m60556l() {
        return this.f62983e;
    }

    /* JADX INFO: renamed from: m */
    public float mo60557m() {
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m60558n() {
        return this.f62984f;
    }

    /* JADX INFO: renamed from: o */
    public final C13677h m60559o() {
        return this.f62993o;
    }

    /* JADX INFO: renamed from: p */
    public float m60560p() {
        return this.f62987i;
    }

    /* JADX INFO: renamed from: q */
    public final ViewTreeObserver.OnPreDrawListener m60561q() {
        if (this.f62978C == null) {
            this.f62978C = new f();
        }
        return this.f62978C;
    }

    /* JADX INFO: renamed from: r */
    public void mo60562r(Rect rect) {
        int iM60566v = m60566v();
        float fMo60557m = this.f62985g ? mo60557m() + this.f62988j : LlmConfig.TEMPERATURE_MIN;
        int iMax = Math.max(iM60566v, (int) Math.ceil(fMo60557m));
        int iMax2 = Math.max(iM60566v, (int) Math.ceil(fMo60557m * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    /* JADX INFO: renamed from: s */
    public float m60563s() {
        return this.f62988j;
    }

    /* JADX INFO: renamed from: t */
    public final C0218l m60564t() {
        return this.f62979a;
    }

    /* JADX INFO: renamed from: u */
    public final C13677h m60565u() {
        return this.f62992n;
    }

    /* JADX INFO: renamed from: v */
    public int m60566v() {
        if (this.f62984f) {
            return Math.max((this.f62989k - this.f63001w.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public void m60567w(k kVar, boolean z10) {
        C10383a c10383a;
        AnimatorSet animatorSetM60554j;
        if (m60569y()) {
            return;
        }
        Animator animator = this.f62991m;
        if (animator != null) {
            animator.cancel();
        }
        if (!m60541a0()) {
            this.f63001w.m60795b(z10 ? 8 : 4, z10);
            if (kVar != null) {
                kVar.mo60505b();
                return;
            }
            return;
        }
        C13677h c13677h = this.f62993o;
        if (c13677h != null) {
            animatorSetM60554j = m60553i(c13677h, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            c10383a = this;
        } else {
            c10383a = this;
            animatorSetM60554j = c10383a.m60554j(LlmConfig.TEMPERATURE_MIN, 0.4f, 0.4f, f62968G, f62969H);
        }
        animatorSetM60554j.addListener(new a(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = c10383a.f62999u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM60554j.addListener(it.next());
            }
        }
        animatorSetM60554j.start();
    }

    /* JADX INFO: renamed from: x */
    public void mo60568x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m60569y() {
        int visibility = this.f63001w.getVisibility();
        int i10 = this.f62997s;
        if (visibility == 0) {
            return i10 == 1;
        }
        return i10 != 2;
    }

    /* JADX INFO: renamed from: z */
    public boolean m60570z() {
        int visibility = this.f63001w.getVisibility();
        int i10 = this.f62997s;
        if (visibility != 0) {
            return i10 == 2;
        }
        return i10 != 1;
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$m */
    public abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public boolean f63029a;

        /* JADX INFO: renamed from: b */
        public float f63030b;

        /* JADX INFO: renamed from: c */
        public float f63031c;

        public m() {
        }

        /* JADX INFO: renamed from: a */
        public abstract float mo60573a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10383a.this.m60550g0((int) this.f63031c);
            this.f63029a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f63029a) {
                C0214h c0214h = C10383a.this.f62980b;
                this.f63030b = c0214h == null ? LlmConfig.TEMPERATURE_MIN : c0214h.m995w();
                this.f63031c = mo60573a();
                this.f63029a = true;
            }
            C10383a c10383a = C10383a.this;
            float f10 = this.f63030b;
            c10383a.m60550g0((int) (f10 + ((this.f63031c - f10) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ m(C10383a c10383a, a aVar) {
            this();
        }
    }
}
