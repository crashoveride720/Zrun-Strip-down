package com.google.android.material.snackbar;

import ag.C0214h;
import ag.C0218l;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import bg.InterfaceC1600a;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.C10412w;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.List;
import p333ff.C13670a;
import p470m1.C15846a;
import p517of.C16836a;
import p731xf.C20156c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a */
    public final int f63455a;

    /* JADX INFO: renamed from: b */
    public final int f63456b;

    /* JADX INFO: renamed from: c */
    public final int f63457c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f63458d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f63459e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f63460f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f63461g;

    /* JADX INFO: renamed from: h */
    public final C10469o f63462h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC1600a f63463i;

    /* JADX INFO: renamed from: j */
    public boolean f63464j;

    /* JADX INFO: renamed from: k */
    public final Runnable f63465k;

    /* JADX INFO: renamed from: l */
    public int f63466l;

    /* JADX INFO: renamed from: m */
    public int f63467m;

    /* JADX INFO: renamed from: n */
    public int f63468n;

    /* JADX INFO: renamed from: o */
    public int f63469o;

    /* JADX INFO: renamed from: p */
    public int f63470p;

    /* JADX INFO: renamed from: q */
    public int f63471q;

    /* JADX INFO: renamed from: r */
    public boolean f63472r;

    /* JADX INFO: renamed from: s */
    public List<AbstractC10467m<B>> f63473s;

    /* JADX INFO: renamed from: t */
    public Behavior f63474t;

    /* JADX INFO: renamed from: u */
    public final AccessibilityManager f63475u;

    /* JADX INFO: renamed from: v */
    public C10470a.b f63476v;

    /* JADX INFO: renamed from: w */
    public static final TimeInterpolator f63451w = C13670a.f76474b;

    /* JADX INFO: renamed from: x */
    public static final TimeInterpolator f63452x = C13670a.f76473a;

    /* JADX INFO: renamed from: y */
    public static final TimeInterpolator f63453y = C13670a.f76476d;

    /* JADX INFO: renamed from: A */
    public static final boolean f63448A = false;

    /* JADX INFO: renamed from: B */
    public static final int[] f63449B = {R$attr.snackbarStyle};

    /* JADX INFO: renamed from: C */
    public static final String f63450C = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: z */
    public static final Handler f63454z = new Handler(Looper.getMainLooper(), new C10462h());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: l */
        public final C10468n f63477l = new C10468n(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: J */
        public boolean mo59722J(View view) {
            return this.f63477l.m61034a(view);
        }

        /* JADX INFO: renamed from: U */
        public final void m61031U(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f63477l.m61036c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: o */
        public boolean mo3721o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f63477l.m61035b(coordinatorLayout, view, motionEvent);
            return super.mo3721o(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    public class C10455a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f63478a;

        public C10455a(int i10) {
            this.f63478a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m61003B(this.f63478a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    public class C10456b implements ValueAnimator.AnimatorUpdateListener {
        public C10456b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f63462h.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    public class C10457c implements ValueAnimator.AnimatorUpdateListener {
        public C10457c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f63462h.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f63462h.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    public class C10458d extends AnimatorListenerAdapter {
        public C10458d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m61004C();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f63463i.mo8290a(BaseTransientBottomBar.this.f63457c - BaseTransientBottomBar.this.f63455a, BaseTransientBottomBar.this.f63455a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    public class C10459e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public int f63483a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f63484b;

        public C10459e(int i10) {
            this.f63484b = i10;
            this.f63483a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            boolean z10 = BaseTransientBottomBar.f63448A;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (z10) {
                C0762c1.m3989Z(baseTransientBottomBar.f63462h, iIntValue - this.f63483a);
            } else {
                baseTransientBottomBar.f63462h.setTranslationY(iIntValue);
            }
            this.f63483a = iIntValue;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    public class C10460f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f63486a;

        public C10460f(int i10) {
            this.f63486a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m61003B(this.f63486a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f63463i.mo8291b(0, BaseTransientBottomBar.this.f63456b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    public class C10461g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public int f63488a = 0;

        public C10461g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            boolean z10 = BaseTransientBottomBar.f63448A;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (z10) {
                C0762c1.m3989Z(baseTransientBottomBar.f63462h, iIntValue - this.f63488a);
            } else {
                baseTransientBottomBar.f63462h.setTranslationY(iIntValue);
            }
            this.f63488a = iIntValue;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    public class C10462h implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).m61009H();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).m61025v(message.arg1);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    public class RunnableC10463i implements Runnable {
        public RunnableC10463i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.m61003B(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    public class C10464j implements SwipeDismissBehavior.InterfaceC10286c {
        public C10464j() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC10286c
        /* JADX INFO: renamed from: a */
        public void mo59730a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m61019p(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC10286c
        /* JADX INFO: renamed from: b */
        public void mo59731b(int i10) {
            if (i10 == 0) {
                C10470a.m61043c().m61053k(BaseTransientBottomBar.this.f63476v);
            } else if (i10 == 1 || i10 == 2) {
                C10470a.m61043c().m61052j(BaseTransientBottomBar.this.f63476v);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    public class RunnableC10465k implements Runnable {
        public RunnableC10465k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C10469o c10469o = BaseTransientBottomBar.this.f63462h;
            if (c10469o == null) {
                return;
            }
            if (c10469o.getParent() != null) {
                BaseTransientBottomBar.this.f63462h.setVisibility(0);
            }
            int animationMode = BaseTransientBottomBar.this.f63462h.getAnimationMode();
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (animationMode == 1) {
                baseTransientBottomBar.m61011J();
            } else {
                baseTransientBottomBar.m61013L();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    public class C10466l extends AnimatorListenerAdapter {
        public C10466l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m61004C();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    public static abstract class AbstractC10467m<B> {
        /* JADX INFO: renamed from: a */
        public void m61032a(B b10, int i10) {
        }

        /* JADX INFO: renamed from: b */
        public void m61033b(B b10) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    public static class C10468n {

        /* JADX INFO: renamed from: a */
        public C10470a.b f63494a;

        public C10468n(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m59726Q(0.1f);
            swipeDismissBehavior.m59724O(0.6f);
            swipeDismissBehavior.m59727R(0);
        }

        /* JADX INFO: renamed from: a */
        public boolean m61034a(View view) {
            return view instanceof C10469o;
        }

        /* JADX INFO: renamed from: b */
        public void m61035b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m3694u(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C10470a.m61043c().m61052j(this.f63494a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C10470a.m61043c().m61053k(this.f63494a);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m61036c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f63494a = baseTransientBottomBar.f63476v;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    public static class C10469o extends FrameLayout {

        /* JADX INFO: renamed from: l */
        public static final View.OnTouchListener f63495l = new a();

        /* JADX INFO: renamed from: a */
        public BaseTransientBottomBar<?> f63496a;

        /* JADX INFO: renamed from: b */
        public C0218l f63497b;

        /* JADX INFO: renamed from: c */
        public int f63498c;

        /* JADX INFO: renamed from: d */
        public final float f63499d;

        /* JADX INFO: renamed from: e */
        public final float f63500e;

        /* JADX INFO: renamed from: f */
        public final int f63501f;

        /* JADX INFO: renamed from: g */
        public final int f63502g;

        /* JADX INFO: renamed from: h */
        public ColorStateList f63503h;

        /* JADX INFO: renamed from: i */
        public PorterDuff.Mode f63504i;

        /* JADX INFO: renamed from: j */
        public Rect f63505j;

        /* JADX INFO: renamed from: k */
        public boolean f63506k;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o$a */
        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public C10469o(Context context, AttributeSet attributeSet) {
            super(C13368a.m71801c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.SnackbarLayout);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_elevation)) {
                C0762c1.m4035w0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_elevation, 0));
            }
            this.f63498c = typedArrayObtainStyledAttributes.getInt(R$styleable.SnackbarLayout_animationMode, 0);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_shapeAppearance) || typedArrayObtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_shapeAppearanceOverlay)) {
                this.f63497b = C0218l.m1013e(context2, attributeSet, 0, 0).m1053m();
            }
            this.f63499d = typedArrayObtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(C20156c.m95361a(context2, typedArrayObtainStyledAttributes, R$styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(C10412w.m60790i(typedArrayObtainStyledAttributes.getInt(R$styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f63500e = typedArrayObtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f63501f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_android_maxWidth, -1);
            this.f63502g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_maxActionInlineWidth, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f63495l);
            setFocusable(true);
            if (getBackground() == null) {
                C0762c1.m4027s0(this, m61039c());
            }
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f63496a = baseTransientBottomBar;
        }

        /* JADX INFO: renamed from: b */
        public void m61038b(ViewGroup viewGroup) {
            this.f63506k = true;
            viewGroup.addView(this);
            this.f63506k = false;
        }

        /* JADX INFO: renamed from: c */
        public final Drawable m61039c() {
            int iM84148k = C16836a.m84148k(this, R$attr.colorSurface, R$attr.colorOnSurface, getBackgroundOverlayColorAlpha());
            C0218l c0218l = this.f63497b;
            Drawable drawableM61001o = c0218l != null ? BaseTransientBottomBar.m61001o(iM84148k, c0218l) : BaseTransientBottomBar.m61000n(iM84148k, getResources());
            if (this.f63503h == null) {
                return C15846a.m81062r(drawableM61001o);
            }
            Drawable drawableM81062r = C15846a.m81062r(drawableM61001o);
            C15846a.m81059o(drawableM81062r, this.f63503h);
            return drawableM81062r;
        }

        /* JADX INFO: renamed from: d */
        public final void m61040d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f63505j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public float getActionTextColorAlpha() {
            return this.f63500e;
        }

        public int getAnimationMode() {
            return this.f63498c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f63499d;
        }

        public int getMaxInlineActionWidth() {
            return this.f63502g;
        }

        public int getMaxWidth() {
            return this.f63501f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f63496a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m61028y();
            }
            C0762c1.m4013l0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f63496a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m61029z();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f63496a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m61002A();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f63501f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f63501f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, MemoryConstants.f12967GB), i11);
                }
            }
        }

        public void setAnimationMode(int i10) {
            this.f63498c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f63503h != null) {
                drawable = C15846a.m81062r(drawable.mutate());
                C15846a.m81059o(drawable, this.f63503h);
                C15846a.m81060p(drawable, this.f63504i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f63503h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM81062r = C15846a.m81062r(getBackground().mutate());
                C15846a.m81059o(drawableM81062r, colorStateList);
                C15846a.m81060p(drawableM81062r, this.f63504i);
                if (drawableM81062r != getBackground()) {
                    super.setBackgroundDrawable(drawableM81062r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f63504i = mode;
            if (getBackground() != null) {
                Drawable drawableM81062r = C15846a.m81062r(getBackground().mutate());
                C15846a.m81060p(drawableM81062r, mode);
                if (drawableM81062r != getBackground()) {
                    super.setBackgroundDrawable(drawableM81062r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f63506k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m61040d((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f63496a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m61015N();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f63495l);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: n */
    public static GradientDrawable m61000n(int i10, Resources resources) {
        float dimension = resources.getDimension(R$dimen.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: o */
    public static C0214h m61001o(int i10, C0218l c0218l) {
        C0214h c0214h = new C0214h(c0218l);
        c0214h.m966b0(ColorStateList.valueOf(i10));
        return c0214h;
    }

    /* JADX INFO: renamed from: A */
    public void m61002A() {
        if (this.f63472r) {
            m61010I();
            this.f63472r = false;
        }
    }

    /* JADX INFO: renamed from: B */
    public void m61003B(int i10) {
        C10470a.m61043c().m61050h(this.f63476v);
        List<AbstractC10467m<B>> list = this.f63473s;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f63473s.get(size).m61032a(this, i10);
            }
        }
        ViewParent parent = this.f63462h.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f63462h);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m61004C() {
        C10470a.m61043c().m61051i(this.f63476v);
        List<AbstractC10467m<B>> list = this.f63473s;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f63473s.get(size).m61033b(this);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m61005D() {
        this.f63469o = m61018m();
        m61015N();
    }

    /* JADX INFO: renamed from: E */
    public final void m61006E(CoordinatorLayout.C0737f c0737f) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorM61022s = this.f63474t;
        if (swipeDismissBehaviorM61022s == null) {
            swipeDismissBehaviorM61022s = m61022s();
        }
        if (swipeDismissBehaviorM61022s instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorM61022s).m61031U(this);
        }
        swipeDismissBehaviorM61022s.m59725P(new C10464j());
        c0737f.m3747o(swipeDismissBehaviorM61022s);
        if (m61021r() == null) {
            c0737f.f3657g = 80;
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m61007F() {
        AccessibilityManager accessibilityManager = this.f63475u;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: renamed from: G */
    public final boolean m61008G() {
        return this.f63470p > 0 && !this.f63464j && m61027x();
    }

    /* JADX INFO: renamed from: H */
    public final void m61009H() {
        if (this.f63462h.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f63462h.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0737f) {
                m61006E((CoordinatorLayout.C0737f) layoutParams);
            }
            this.f63462h.m61038b(this.f63461g);
            m61005D();
            this.f63462h.setVisibility(4);
        }
        if (C0762c1.m3983T(this.f63462h)) {
            m61010I();
        } else {
            this.f63472r = true;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m61010I() {
        if (m61007F()) {
            m61016k();
            return;
        }
        if (this.f63462h.getParent() != null) {
            this.f63462h.setVisibility(0);
        }
        m61004C();
    }

    /* JADX INFO: renamed from: J */
    public final void m61011J() {
        ValueAnimator valueAnimatorM61020q = m61020q(LlmConfig.TEMPERATURE_MIN, 1.0f);
        ValueAnimator valueAnimatorM61023t = m61023t(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorM61020q, valueAnimatorM61023t);
        animatorSet.setDuration(this.f63455a);
        animatorSet.addListener(new C10466l());
        animatorSet.start();
    }

    /* JADX INFO: renamed from: K */
    public final void m61012K(int i10) {
        ValueAnimator valueAnimatorM61020q = m61020q(1.0f, LlmConfig.TEMPERATURE_MIN);
        valueAnimatorM61020q.setDuration(this.f63456b);
        valueAnimatorM61020q.addListener(new C10455a(i10));
        valueAnimatorM61020q.start();
    }

    /* JADX INFO: renamed from: L */
    public final void m61013L() {
        int iM61024u = m61024u();
        boolean z10 = f63448A;
        C10469o c10469o = this.f63462h;
        if (z10) {
            C0762c1.m3989Z(c10469o, iM61024u);
        } else {
            c10469o.setTranslationY(iM61024u);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iM61024u, 0);
        valueAnimator.setInterpolator(this.f63459e);
        valueAnimator.setDuration(this.f63457c);
        valueAnimator.addListener(new C10458d());
        valueAnimator.addUpdateListener(new C10459e(iM61024u));
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: M */
    public final void m61014M(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m61024u());
        valueAnimator.setInterpolator(this.f63459e);
        valueAnimator.setDuration(this.f63457c);
        valueAnimator.addListener(new C10460f(i10));
        valueAnimator.addUpdateListener(new C10461g());
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: N */
    public final void m61015N() {
        ViewGroup.LayoutParams layoutParams = this.f63462h.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(f63450C, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f63462h.f63505j == null) {
            Log.w(f63450C, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f63462h.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.f63462h.f63505j.bottom + (m61021r() != null ? this.f63469o : this.f63466l);
        int i11 = this.f63462h.f63505j.left + this.f63467m;
        int i12 = this.f63462h.f63505j.right + this.f63468n;
        int i13 = this.f63462h.f63505j.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.f63462h.requestLayout();
        }
        if ((z10 || this.f63471q != this.f63470p) && Build.VERSION.SDK_INT >= 29 && m61008G()) {
            this.f63462h.removeCallbacks(this.f63465k);
            this.f63462h.post(this.f63465k);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m61016k() {
        this.f63462h.post(new RunnableC10465k());
    }

    /* JADX INFO: renamed from: l */
    public final void m61017l(int i10) {
        if (this.f63462h.getAnimationMode() == 1) {
            m61012K(i10);
        } else {
            m61014M(i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m61018m() {
        if (m61021r() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        m61021r().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f63461g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f63461g.getHeight()) - i10;
    }

    /* JADX INFO: renamed from: p */
    public void m61019p(int i10) {
        C10470a.m61043c().m61045b(this.f63476v, i10);
    }

    /* JADX INFO: renamed from: q */
    public final ValueAnimator m61020q(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f63458d);
        valueAnimatorOfFloat.addUpdateListener(new C10456b());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: r */
    public View m61021r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public SwipeDismissBehavior<? extends View> m61022s() {
        return new Behavior();
    }

    /* JADX INFO: renamed from: t */
    public final ValueAnimator m61023t(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f63460f);
        valueAnimatorOfFloat.addUpdateListener(new C10457c());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: u */
    public final int m61024u() {
        int height = this.f63462h.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f63462h.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: renamed from: v */
    public final void m61025v(int i10) {
        if (m61007F() && this.f63462h.getVisibility() == 0) {
            m61017l(i10);
        } else {
            m61003B(i10);
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m61026w() {
        return C10470a.m61043c().m61047e(this.f63476v);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m61027x() {
        ViewGroup.LayoutParams layoutParams = this.f63462h.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0737f) && (((CoordinatorLayout.C0737f) layoutParams).m3738f() instanceof SwipeDismissBehavior);
    }

    /* JADX INFO: renamed from: y */
    public void m61028y() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f63462h.getRootWindowInsets()) == null) {
            return;
        }
        this.f63470p = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        m61015N();
    }

    /* JADX INFO: renamed from: z */
    public void m61029z() {
        if (m61026w()) {
            f63454z.post(new RunnableC10463i());
        }
    }
}
