package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import p503o1.C16638a;

/* JADX INFO: renamed from: com.google.android.material.appbar.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10274a<V extends View> extends C10276c<V> {

    /* JADX INFO: renamed from: d */
    public Runnable f62292d;

    /* JADX INFO: renamed from: e */
    public OverScroller f62293e;

    /* JADX INFO: renamed from: f */
    public boolean f62294f;

    /* JADX INFO: renamed from: g */
    public int f62295g;

    /* JADX INFO: renamed from: h */
    public int f62296h;

    /* JADX INFO: renamed from: i */
    public int f62297i;

    /* JADX INFO: renamed from: j */
    public VelocityTracker f62298j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final CoordinatorLayout f62299a;

        /* JADX INFO: renamed from: b */
        public final V f62300b;

        public a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f62299a = coordinatorLayout;
            this.f62300b = v10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f62300b == null || (overScroller = AbstractC10274a.this.f62293e) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            AbstractC10274a abstractC10274a = AbstractC10274a.this;
            if (!zComputeScrollOffset) {
                abstractC10274a.mo59546R(this.f62299a, this.f62300b);
            } else {
                abstractC10274a.m59605T(this.f62299a, this.f62300b, abstractC10274a.f62293e.getCurrY());
                C0762c1.m4003g0(this.f62300b, this);
            }
        }
    }

    public AbstractC10274a() {
        this.f62295g = -1;
        this.f62297i = -1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: H */
    public boolean mo3710H(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f62298j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f62298j.computeCurrentVelocity(1000);
                m59603N(coordinatorLayout, v10, -mo59544P(v10), 0, this.f62298j.getYVelocity(this.f62295g));
                z10 = true;
            }
            this.f62294f = false;
            this.f62295g = -1;
            velocityTracker = this.f62298j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f62298j = null;
            }
            velocityTracker2 = this.f62298j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f62294f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f62295g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f62296h - y10;
            this.f62296h = y10;
            m59604S(coordinatorLayout, v10, i10, mo59543O(v10), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f62295g = motionEvent.getPointerId(i11);
                this.f62296h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f62298j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f62294f || z10;
        z10 = false;
        this.f62294f = false;
        this.f62295g = -1;
        velocityTracker = this.f62298j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f62298j = null;
        }
        velocityTracker2 = this.f62298j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f62294f) {
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean mo59542L(V v10) {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final void m59602M() {
        if (this.f62298j == null) {
            this.f62298j = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m59603N(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, float f10) {
        Runnable runnable = this.f62292d;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.f62292d = null;
        }
        if (this.f62293e == null) {
            this.f62293e = new OverScroller(v10.getContext());
        }
        this.f62293e.fling(0, mo59577I(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f62293e.computeScrollOffset()) {
            mo59546R(coordinatorLayout, v10);
            return false;
        }
        a aVar = new a(coordinatorLayout, v10);
        this.f62292d = aVar;
        C0762c1.m4003g0(v10, aVar);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public int mo59543O(V v10) {
        return -v10.getHeight();
    }

    /* JADX INFO: renamed from: P */
    public int mo59544P(V v10) {
        return v10.getHeight();
    }

    /* JADX INFO: renamed from: Q */
    public int mo59545Q() {
        return mo59577I();
    }

    /* JADX INFO: renamed from: R */
    public void mo59546R(CoordinatorLayout coordinatorLayout, V v10) {
    }

    /* JADX INFO: renamed from: S */
    public final int m59604S(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        return mo59547U(coordinatorLayout, v10, mo59545Q() - i10, i11, i12);
    }

    /* JADX INFO: renamed from: T */
    public int m59605T(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        return mo59547U(coordinatorLayout, v10, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: U */
    public int mo59547U(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int iM83414b;
        int iMo59577I = mo59577I();
        if (i11 == 0 || iMo59577I < i11 || iMo59577I > i12 || iMo59577I == (iM83414b = C16638a.m83414b(i10, i11, i12))) {
            return 0;
        }
        mo59578K(iM83414b);
        return iMo59577I - iM83414b;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: o */
    public boolean mo3721o(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f62297i < 0) {
            this.f62297i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f62294f) {
            int i10 = this.f62295g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f62296h) > this.f62297i) {
                this.f62296h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f62295g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = mo59542L(v10) && coordinatorLayout.m3694u(v10, x10, y11);
            this.f62294f = z10;
            if (z10) {
                this.f62296h = y11;
                this.f62295g = motionEvent.getPointerId(0);
                m59602M();
                OverScroller overScroller = this.f62293e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f62293e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f62298j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public AbstractC10274a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62295g = -1;
        this.f62297i = -1;
    }
}
