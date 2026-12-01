package com.mcxtzhang.swipemenulib;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import com.artillery.ctc.uitls.MemoryConstants;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeMenuLayout extends ViewGroup {

    /* JADX INFO: renamed from: t */
    public static SwipeMenuLayout f66189t;

    /* JADX INFO: renamed from: u */
    public static boolean f66190u;

    /* JADX INFO: renamed from: a */
    public int f66191a;

    /* JADX INFO: renamed from: b */
    public int f66192b;

    /* JADX INFO: renamed from: c */
    public int f66193c;

    /* JADX INFO: renamed from: d */
    public int f66194d;

    /* JADX INFO: renamed from: e */
    public int f66195e;

    /* JADX INFO: renamed from: f */
    public int f66196f;

    /* JADX INFO: renamed from: g */
    public View f66197g;

    /* JADX INFO: renamed from: h */
    public PointF f66198h;

    /* JADX INFO: renamed from: i */
    public boolean f66199i;

    /* JADX INFO: renamed from: j */
    public PointF f66200j;

    /* JADX INFO: renamed from: k */
    public boolean f66201k;

    /* JADX INFO: renamed from: l */
    public VelocityTracker f66202l;

    /* JADX INFO: renamed from: m */
    public boolean f66203m;

    /* JADX INFO: renamed from: n */
    public boolean f66204n;

    /* JADX INFO: renamed from: o */
    public boolean f66205o;

    /* JADX INFO: renamed from: p */
    public boolean f66206p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f66207q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f66208r;

    /* JADX INFO: renamed from: s */
    public boolean f66209s;

    /* JADX INFO: renamed from: com.mcxtzhang.swipemenulib.SwipeMenuLayout$a */
    public class C11615a implements ValueAnimator.AnimatorUpdateListener {
        public C11615a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeMenuLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: renamed from: com.mcxtzhang.swipemenulib.SwipeMenuLayout$b */
    public class C11616b extends AnimatorListenerAdapter {
        public C11616b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SwipeMenuLayout.this.f66209s = true;
        }
    }

    /* JADX INFO: renamed from: com.mcxtzhang.swipemenulib.SwipeMenuLayout$c */
    public class C11617c implements ValueAnimator.AnimatorUpdateListener {
        public C11617c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeMenuLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: renamed from: com.mcxtzhang.swipemenulib.SwipeMenuLayout$d */
    public class C11618d extends AnimatorListenerAdapter {
        public C11618d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SwipeMenuLayout.this.f66209s = false;
        }
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f66198h = new PointF();
        this.f66199i = true;
        this.f66200j = new PointF();
        m63679e(context, attributeSet, i10);
    }

    public static SwipeMenuLayout getViewCache() {
        return f66189t;
    }

    /* JADX INFO: renamed from: b */
    public final void m63676b(MotionEvent motionEvent) {
        if (this.f66202l == null) {
            this.f66202l = VelocityTracker.obtain();
        }
        this.f66202l.addMovement(motionEvent);
    }

    /* JADX INFO: renamed from: c */
    public final void m63677c() {
        ValueAnimator valueAnimator = this.f66208r;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f66208r.cancel();
        }
        ValueAnimator valueAnimator2 = this.f66207q;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.f66207q.cancel();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: d */
    public final void m63678d(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), MemoryConstants.f12967GB);
        int i13 = 0;
        while (i13 < i10) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                if (marginLayoutParams.height == -1) {
                    int i14 = marginLayoutParams.width;
                    marginLayoutParams.width = childAt.getMeasuredWidth();
                    i12 = i11;
                    measureChildWithMargins(childAt, i12, 0, iMakeMeasureSpec, 0);
                    marginLayoutParams.width = i14;
                } else {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            i13++;
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float xVelocity;
        boolean z10;
        if (this.f66203m) {
            m63676b(motionEvent);
            VelocityTracker velocityTracker = this.f66202l;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f66201k = false;
                this.f66199i = true;
                this.f66205o = false;
                if (f66190u) {
                    return false;
                }
                f66190u = true;
                this.f66198h.set(motionEvent.getRawX(), motionEvent.getRawY());
                this.f66200j.set(motionEvent.getRawX(), motionEvent.getRawY());
                SwipeMenuLayout swipeMenuLayout = f66189t;
                if (swipeMenuLayout != null) {
                    if (swipeMenuLayout != this) {
                        swipeMenuLayout.m63681g();
                        this.f66205o = this.f66204n;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f66193c = motionEvent.getPointerId(0);
            } else if (action == 1) {
                if (Math.abs(motionEvent.getRawX() - this.f66200j.x) > this.f66191a) {
                    this.f66201k = true;
                }
                if (!this.f66205o) {
                    velocityTracker.computeCurrentVelocity(1000, this.f66192b);
                    xVelocity = velocityTracker.getXVelocity(this.f66193c);
                    if (Math.abs(xVelocity) > 1000.0f) {
                        z10 = this.f66206p;
                        if (xVelocity < -1000.0f) {
                            if (z10) {
                                m63682h();
                            } else {
                                m63681g();
                            }
                        } else if (z10) {
                            m63681g();
                        } else {
                            m63682h();
                        }
                    } else if (Math.abs(getScrollX()) > this.f66196f) {
                        m63682h();
                    } else {
                        m63681g();
                    }
                }
                m63680f();
                f66190u = false;
            } else if (action != 2) {
                if (action == 3) {
                    if (Math.abs(motionEvent.getRawX() - this.f66200j.x) > this.f66191a) {
                        this.f66201k = true;
                    }
                    if (!this.f66205o) {
                        velocityTracker.computeCurrentVelocity(1000, this.f66192b);
                        xVelocity = velocityTracker.getXVelocity(this.f66193c);
                        if (Math.abs(xVelocity) > 1000.0f) {
                            z10 = this.f66206p;
                            if (xVelocity < -1000.0f) {
                                if (z10) {
                                    m63682h();
                                } else {
                                    m63681g();
                                }
                            } else if (z10) {
                                m63681g();
                            } else {
                                m63682h();
                            }
                        } else if (Math.abs(getScrollX()) > this.f66196f) {
                            m63682h();
                        } else {
                            m63681g();
                        }
                    }
                    m63680f();
                    f66190u = false;
                }
            } else if (!this.f66205o) {
                float rawX = this.f66198h.x - motionEvent.getRawX();
                if (Math.abs(rawX) > 10.0f || Math.abs(getScrollX()) > 10) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (Math.abs(rawX) > this.f66191a) {
                    this.f66199i = false;
                }
                scrollBy((int) rawX, 0);
                if (this.f66206p) {
                    if (getScrollX() < 0) {
                        scrollTo(0, 0);
                    }
                    int scrollX = getScrollX();
                    int i10 = this.f66195e;
                    if (scrollX > i10) {
                        scrollTo(i10, 0);
                    }
                } else {
                    int scrollX2 = getScrollX();
                    int i11 = this.f66195e;
                    if (scrollX2 < (-i11)) {
                        scrollTo(-i11, 0);
                    }
                    if (getScrollX() > 0) {
                        scrollTo(0, 0);
                    }
                }
                this.f66198h.set(motionEvent.getRawX(), motionEvent.getRawY());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m63679e(Context context, AttributeSet attributeSet, int i10) {
        this.f66191a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f66192b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f66203m = true;
        this.f66204n = true;
        this.f66206p = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.SwipeMenuLayout, i10, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == R$styleable.SwipeMenuLayout_swipeEnable) {
                this.f66203m = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == R$styleable.SwipeMenuLayout_ios) {
                this.f66204n = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == R$styleable.SwipeMenuLayout_leftSwipe) {
                this.f66206p = typedArrayObtainStyledAttributes.getBoolean(index, true);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: f */
    public final void m63680f() {
        VelocityTracker velocityTracker = this.f66202l;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f66202l.recycle();
            this.f66202l = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m63681g() {
        f66189t = null;
        View view = this.f66197g;
        if (view != null) {
            view.setLongClickable(true);
        }
        m63677c();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getScrollX(), 0);
        this.f66208r = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new C11617c());
        this.f66208r.setInterpolator(new AccelerateInterpolator());
        this.f66208r.addListener(new C11618d());
        this.f66208r.setDuration(300L).start();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: h */
    public void m63682h() {
        f66189t = this;
        View view = this.f66197g;
        if (view != null) {
            view.setLongClickable(false);
        }
        m63677c();
        int scrollX = getScrollX();
        boolean z10 = this.f66206p;
        int i10 = this.f66195e;
        if (!z10) {
            i10 = -i10;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollX, i10);
        this.f66207q = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new C11615a());
        this.f66207q.setInterpolator(new OvershootInterpolator());
        this.f66207q.addListener(new C11616b());
        this.f66207q.setDuration(300L).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SwipeMenuLayout swipeMenuLayout = f66189t;
        if (this == swipeMenuLayout) {
            swipeMenuLayout.m63681g();
            f66189t = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f66203m) {
            int action = motionEvent.getAction();
            if (action == 1) {
                if (this.f66206p) {
                    if (getScrollX() > this.f66191a && motionEvent.getX() < getWidth() - getScrollX()) {
                        if (this.f66199i) {
                            m63681g();
                        }
                        return true;
                    }
                } else if ((-getScrollX()) > this.f66191a && motionEvent.getX() > (-getScrollX())) {
                    if (this.f66199i) {
                        m63681g();
                    }
                    return true;
                }
                if (this.f66201k) {
                    return true;
                }
            } else if (action == 2 && Math.abs(motionEvent.getRawX() - this.f66200j.x) > this.f66191a) {
                return true;
            }
            if (this.f66205o) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                if (i14 == 0 || this.f66206p) {
                    childAt.layout(paddingLeft, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft, getPaddingTop() + childAt.getMeasuredHeight());
                    int measuredWidth = childAt.getMeasuredWidth();
                    paddingLeft += measuredWidth;
                } else {
                    childAt.layout(paddingLeft2 - childAt.getMeasuredWidth(), getPaddingTop(), paddingLeft2, getPaddingTop() + childAt.getMeasuredHeight());
                    paddingLeft2 -= childAt.getMeasuredWidth();
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setClickable(true);
        this.f66195e = 0;
        this.f66194d = 0;
        int childCount = getChildCount();
        boolean z10 = View.MeasureSpec.getMode(i11) != 1073741824;
        int measuredWidth = 0;
        boolean z11 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            childAt.setClickable(true);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i10, i11);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                this.f66194d = Math.max(this.f66194d, childAt.getMeasuredHeight());
                if (z10 && marginLayoutParams.height == -1) {
                    z11 = true;
                }
                if (i12 > 0) {
                    this.f66195e += childAt.getMeasuredWidth();
                } else {
                    this.f66197g = childAt;
                    measuredWidth = childAt.getMeasuredWidth();
                }
            }
        }
        setMeasuredDimension(getPaddingLeft() + getPaddingRight() + measuredWidth, this.f66194d + getPaddingTop() + getPaddingBottom());
        this.f66196f = (this.f66195e * 4) / 10;
        if (z11) {
            m63678d(childCount, i10);
        }
    }

    @Override // android.view.View
    public boolean performLongClick() {
        if (Math.abs(getScrollX()) > this.f66191a) {
            return false;
        }
        return super.performLongClick();
    }

    public void setSwipeEnable(boolean z10) {
        this.f66203m = z10;
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
