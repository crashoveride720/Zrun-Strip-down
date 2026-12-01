package com.baidu.mapapi.map;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissTouchListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private int f18916a;

    /* JADX INFO: renamed from: b */
    private int f18917b;

    /* JADX INFO: renamed from: c */
    private int f18918c;

    /* JADX INFO: renamed from: d */
    private long f18919d;

    /* JADX INFO: renamed from: e */
    private View f18920e;

    /* JADX INFO: renamed from: f */
    private DismissCallbacks f18921f;

    /* JADX INFO: renamed from: g */
    private int f18922g = 1;

    /* JADX INFO: renamed from: h */
    private float f18923h;

    /* JADX INFO: renamed from: i */
    private float f18924i;

    /* JADX INFO: renamed from: j */
    private boolean f18925j;

    /* JADX INFO: renamed from: k */
    private int f18926k;

    /* JADX INFO: renamed from: l */
    private Object f18927l;

    /* JADX INFO: renamed from: m */
    private VelocityTracker f18928m;

    /* JADX INFO: renamed from: n */
    private float f18929n;

    /* JADX INFO: renamed from: o */
    private boolean f18930o;

    /* JADX INFO: renamed from: p */
    private boolean f18931p;

    public interface DismissCallbacks {
        boolean canDismiss(Object obj);

        void onDismiss(View view, Object obj);

        void onNotify();
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.SwipeDismissTouchListener$a */
    public class C3815a extends AnimatorListenerAdapter {
        public C3815a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SwipeDismissTouchListener.this.m16874a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.SwipeDismissTouchListener$b */
    public class C3816b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f18933a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f18934b;

        public C3816b(ViewGroup.LayoutParams layoutParams, int i10) {
            this.f18933a = layoutParams;
            this.f18934b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SwipeDismissTouchListener.this.f18921f.onDismiss(SwipeDismissTouchListener.this.f18920e, SwipeDismissTouchListener.this.f18927l);
            SwipeDismissTouchListener.this.f18920e.setTranslationX(LlmConfig.TEMPERATURE_MIN);
            this.f18933a.height = this.f18934b;
            SwipeDismissTouchListener.this.f18920e.setLayoutParams(this.f18933a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.SwipeDismissTouchListener$c */
    public class C3817c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f18936a;

        public C3817c(ViewGroup.LayoutParams layoutParams) {
            this.f18936a = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f18936a.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            SwipeDismissTouchListener.this.f18920e.setLayoutParams(this.f18936a);
        }
    }

    public SwipeDismissTouchListener(View view, Object obj, DismissCallbacks dismissCallbacks) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f18916a = viewConfiguration.getScaledTouchSlop();
        this.f18917b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f18918c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f18919d = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f18920e = view;
        view.getContext();
        this.f18927l = obj;
        this.f18921f = dismissCallbacks;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public void m16874a() {
        ViewGroup.LayoutParams layoutParams = this.f18920e.getLayoutParams();
        int height = this.f18920e.getHeight();
        ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(this.f18919d);
        duration.addListener(new C3816b(layoutParams, height));
        duration.addUpdateListener(new C3817c(layoutParams));
        duration.start();
    }

    @Override // android.view.View.OnTouchListener
    @TargetApi(12)
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        motionEvent.offsetLocation(this.f18929n, LlmConfig.TEMPERATURE_MIN);
        if (this.f18922g < 2) {
            this.f18922g = this.f18920e.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = true;
        if (actionMasked == 0) {
            this.f18923h = motionEvent.getRawX();
            this.f18924i = motionEvent.getRawY();
            if (this.f18921f.canDismiss(this.f18927l)) {
                this.f18930o = false;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f18928m = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(motionEvent);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f18928m;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f18923h;
                    float rawY = motionEvent.getRawY() - this.f18924i;
                    if (Math.abs(rawX) > this.f18916a && Math.abs(rawY) < Math.abs(rawX) / 2.0f) {
                        this.f18925j = true;
                        int i10 = this.f18916a;
                        if (rawX <= LlmConfig.TEMPERATURE_MIN) {
                            i10 = -i10;
                        }
                        this.f18926k = i10;
                        this.f18920e.getParent().requestDisallowInterceptTouchEvent(true);
                        if (!this.f18930o) {
                            this.f18930o = true;
                            this.f18921f.onNotify();
                        }
                        if (Math.abs(rawX) <= this.f18922g / 3) {
                            this.f18931p = false;
                        } else if (!this.f18931p) {
                            this.f18931p = true;
                            this.f18921f.onNotify();
                        }
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f18920e.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.f18925j) {
                        this.f18929n = rawX;
                        this.f18920e.setTranslationX(rawX - this.f18926k);
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f18928m != null) {
                this.f18920e.animate().translationX(LlmConfig.TEMPERATURE_MIN).setDuration(this.f18919d).setListener(null);
                this.f18928m.recycle();
                this.f18928m = null;
                this.f18929n = LlmConfig.TEMPERATURE_MIN;
                this.f18923h = LlmConfig.TEMPERATURE_MIN;
                this.f18924i = LlmConfig.TEMPERATURE_MIN;
                this.f18925j = false;
            }
        } else if (this.f18928m != null) {
            float rawX2 = motionEvent.getRawX() - this.f18923h;
            this.f18928m.addMovement(motionEvent);
            this.f18928m.computeCurrentVelocity(1000);
            float xVelocity = this.f18928m.getXVelocity();
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(this.f18928m.getYVelocity());
            if (Math.abs(rawX2) > this.f18922g / 3 && this.f18925j) {
                z10 = rawX2 > LlmConfig.TEMPERATURE_MIN;
            } else if (this.f18917b > fAbs || fAbs > this.f18918c || fAbs2 >= fAbs || fAbs2 >= fAbs || !this.f18925j) {
                z10 = false;
                z11 = false;
            } else {
                boolean z12 = ((xVelocity > LlmConfig.TEMPERATURE_MIN ? 1 : (xVelocity == LlmConfig.TEMPERATURE_MIN ? 0 : -1)) < 0) == ((rawX2 > LlmConfig.TEMPERATURE_MIN ? 1 : (rawX2 == LlmConfig.TEMPERATURE_MIN ? 0 : -1)) < 0);
                if (this.f18928m.getXVelocity() > LlmConfig.TEMPERATURE_MIN) {
                    z11 = z12;
                    z10 = true;
                } else {
                    z11 = z12;
                }
            }
            if (z11) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = this.f18920e.animate();
                int i11 = this.f18922g;
                viewPropertyAnimatorAnimate.translationX(z10 ? i11 : -i11).setDuration(this.f18919d).setListener(new C3815a());
            } else if (this.f18925j) {
                this.f18920e.animate().translationX(LlmConfig.TEMPERATURE_MIN).setDuration(this.f18919d).setListener(null);
            }
            this.f18928m.recycle();
            this.f18928m = null;
            this.f18929n = LlmConfig.TEMPERATURE_MIN;
            this.f18923h = LlmConfig.TEMPERATURE_MIN;
            this.f18924i = LlmConfig.TEMPERATURE_MIN;
            this.f18925j = false;
        }
        return false;
    }
}
