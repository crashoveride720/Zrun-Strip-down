package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.zijun.voicelib.llm.LlmConfig;
import p424k.InterfaceC15121f;

/* JADX INFO: renamed from: androidx.appcompat.widget.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0618i0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final float f2583a;

    /* JADX INFO: renamed from: b */
    public final int f2584b;

    /* JADX INFO: renamed from: c */
    public final int f2585c;

    /* JADX INFO: renamed from: d */
    public final View f2586d;

    /* JADX INFO: renamed from: e */
    public Runnable f2587e;

    /* JADX INFO: renamed from: f */
    public Runnable f2588f;

    /* JADX INFO: renamed from: g */
    public boolean f2589g;

    /* JADX INFO: renamed from: h */
    public int f2590h;

    /* JADX INFO: renamed from: i */
    public final int[] f2591i = new int[2];

    /* JADX INFO: renamed from: androidx.appcompat.widget.i0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC0618i0.this.f2586d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.i0$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0618i0.this.m2601e();
        }
    }

    public AbstractViewOnTouchListenerC0618i0(View view) {
        this.f2586d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2583a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2584b = tapTimeout;
        this.f2585c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2599h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    /* JADX INFO: renamed from: a */
    public final void m2600a() {
        Runnable runnable = this.f2588f;
        if (runnable != null) {
            this.f2586d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f2587e;
        if (runnable2 != null) {
            this.f2586d.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC15121f mo2079b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo2080c();

    /* JADX INFO: renamed from: d */
    public boolean mo2303d() {
        InterfaceC15121f interfaceC15121fMo2079b = mo2079b();
        if (interfaceC15121fMo2079b == null || !interfaceC15121fMo2079b.mo2113a()) {
            return true;
        }
        interfaceC15121fMo2079b.dismiss();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m2601e() {
        m2600a();
        View view = this.f2586d;
        if (view.isEnabled() && !view.isLongClickable() && mo2080c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f2589g = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2602f(MotionEvent motionEvent) {
        C0614g0 c0614g0;
        View view = this.f2586d;
        InterfaceC15121f interfaceC15121fMo2079b = mo2079b();
        if (interfaceC15121fMo2079b != null && interfaceC15121fMo2079b.mo2113a() && (c0614g0 = (C0614g0) interfaceC15121fMo2079b.mo2120p()) != null && c0614g0.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m2604i(view, motionEventObtainNoHistory);
            m2605j(c0614g0, motionEventObtainNoHistory);
            boolean zMo2552e = c0614g0.mo2552e(motionEventObtainNoHistory, this.f2590h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo2552e && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX INFO: renamed from: g */
    public final boolean m2603g(MotionEvent motionEvent) {
        View view = this.f2586d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2590h = motionEvent.getPointerId(0);
            if (this.f2587e == null) {
                this.f2587e = new a();
            }
            view.postDelayed(this.f2587e, this.f2584b);
            if (this.f2588f == null) {
                this.f2588f = new b();
            }
            view.postDelayed(this.f2588f, this.f2585c);
        } else if (actionMasked == 1) {
            m2600a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f2590h);
            if (iFindPointerIndex >= 0 && !m2599h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f2583a)) {
                m2600a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            m2600a();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2604i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f2591i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2605j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f2591i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f2589g;
        if (z11) {
            z10 = m2602f(motionEvent) || !mo2303d();
        } else {
            z10 = m2603g(motionEvent) && mo2080c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
                this.f2586d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f2589g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f2589g = false;
        this.f2590h = -1;
        Runnable runnable = this.f2587e;
        if (runnable != null) {
            this.f2586d.removeCallbacks(runnable);
        }
    }
}
