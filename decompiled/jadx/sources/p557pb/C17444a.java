package p557pb;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import p392ib.C14579a;
import p436kb.AbstractC15274b;
import p479mb.C15943c;
import p513ob.InterfaceC16734b;
import p513ob.InterfaceC16736d;
import sb.AbstractC18453i;
import sb.C18449e;
import sb.C18454j;

/* JADX INFO: renamed from: pb.a */
/* JADX INFO: loaded from: classes3.dex */
public class C17444a extends AbstractViewOnTouchListenerC17445b<BarLineChartBase<? extends AbstractC15274b<? extends InterfaceC16734b<? extends Entry>>>> {

    /* JADX INFO: renamed from: f */
    public Matrix f89000f;

    /* JADX INFO: renamed from: g */
    public Matrix f89001g;

    /* JADX INFO: renamed from: h */
    public C18449e f89002h;

    /* JADX INFO: renamed from: i */
    public C18449e f89003i;

    /* JADX INFO: renamed from: j */
    public float f89004j;

    /* JADX INFO: renamed from: k */
    public float f89005k;

    /* JADX INFO: renamed from: l */
    public float f89006l;

    /* JADX INFO: renamed from: m */
    public InterfaceC16736d f89007m;

    /* JADX INFO: renamed from: n */
    public VelocityTracker f89008n;

    /* JADX INFO: renamed from: o */
    public long f89009o;

    /* JADX INFO: renamed from: p */
    public C18449e f89010p;

    /* JADX INFO: renamed from: q */
    public C18449e f89011q;

    /* JADX INFO: renamed from: r */
    public float f89012r;

    /* JADX INFO: renamed from: s */
    public float f89013s;

    public C17444a(BarLineChartBase<? extends AbstractC15274b<? extends InterfaceC16734b<? extends Entry>>> barLineChartBase, Matrix matrix, float f10) {
        super(barLineChartBase);
        this.f89000f = new Matrix();
        this.f89001g = new Matrix();
        this.f89002h = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f89003i = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f89004j = 1.0f;
        this.f89005k = 1.0f;
        this.f89006l = 1.0f;
        this.f89009o = 0L;
        this.f89010p = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f89011q = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f89000f = matrix;
        this.f89012r = AbstractC18453i.m89520e(f10);
        this.f89013s = AbstractC18453i.m89520e(3.5f);
    }

    /* JADX INFO: renamed from: h */
    public static float m85309h(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getX(0) - motionEvent.getX(1));
    }

    /* JADX INFO: renamed from: i */
    public static float m85310i(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
    }

    /* JADX INFO: renamed from: k */
    public static void m85311k(C18449e c18449e, MotionEvent motionEvent) {
        float x10 = motionEvent.getX(0) + motionEvent.getX(1);
        float y10 = motionEvent.getY(0) + motionEvent.getY(1);
        c18449e.f94078c = x10 / 2.0f;
        c18449e.f94079d = y10 / 2.0f;
    }

    /* JADX INFO: renamed from: p */
    public static float m85312p(MotionEvent motionEvent) {
        float x10 = motionEvent.getX(0) - motionEvent.getX(1);
        float y10 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x10 * x10) + (y10 * y10));
    }

    /* JADX INFO: renamed from: f */
    public void m85313f() {
        C18449e c18449e = this.f89011q;
        float f10 = c18449e.f94078c;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (f10 == LlmConfig.TEMPERATURE_MIN && c18449e.f94079d == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f89011q.f94078c *= ((BarLineChartBase) this.f89018e).getDragDecelerationFrictionCoef();
        this.f89011q.f94079d *= ((BarLineChartBase) this.f89018e).getDragDecelerationFrictionCoef();
        float f12 = (jCurrentAnimationTimeMillis - this.f89009o) / 1000.0f;
        C18449e c18449e2 = this.f89011q;
        float f13 = c18449e2.f94078c * f12;
        float f14 = c18449e2.f94079d * f12;
        C18449e c18449e3 = this.f89010p;
        float f15 = c18449e3.f94078c + f13;
        c18449e3.f94078c = f15;
        float f16 = c18449e3.f94079d + f14;
        c18449e3.f94079d = f16;
        MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentAnimationTimeMillis, jCurrentAnimationTimeMillis, 2, f15, f16, 0);
        float f17 = ((BarLineChartBase) this.f89018e).m45013E() ? this.f89010p.f94078c - this.f89002h.f94078c : 0.0f;
        if (((BarLineChartBase) this.f89018e).m45014F()) {
            f11 = this.f89010p.f94079d - this.f89002h.f94079d;
        }
        m85316l(motionEventObtain, f17, f11);
        motionEventObtain.recycle();
        this.f89000f = ((BarLineChartBase) this.f89018e).getViewPortHandler().m89550I(this.f89000f, this.f89018e, false);
        this.f89009o = jCurrentAnimationTimeMillis;
        if (Math.abs(this.f89011q.f94078c) >= 0.01d || Math.abs(this.f89011q.f94079d) >= 0.01d) {
            AbstractC18453i.m89539x(this.f89018e);
            return;
        }
        ((BarLineChartBase) this.f89018e).mo45024f();
        ((BarLineChartBase) this.f89018e).postInvalidate();
        m85320q();
    }

    /* JADX INFO: renamed from: g */
    public C18449e m85314g(float f10, float f11) {
        C18454j viewPortHandler = ((BarLineChartBase) this.f89018e).getViewPortHandler();
        return C18449e.m89490c(f10 - viewPortHandler.m89547F(), m85315j() ? -(f11 - viewPortHandler.m89549H()) : -((((BarLineChartBase) this.f89018e).getMeasuredHeight() - f11) - viewPortHandler.m89546E()));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m85315j() {
        if (this.f89007m == null && ((BarLineChartBase) this.f89018e).m45009A()) {
            return true;
        }
        InterfaceC16736d interfaceC16736d = this.f89007m;
        return interfaceC16736d != null && ((BarLineChartBase) this.f89018e).mo45023c(interfaceC16736d.mo79046H());
    }

    /* JADX INFO: renamed from: l */
    public final void m85316l(MotionEvent motionEvent, float f10, float f11) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.DRAG;
        this.f89000f.set(this.f89001g);
        ((BarLineChartBase) this.f89018e).getOnChartGestureListener();
        if (m85315j()) {
            if (this.f89018e instanceof C14579a) {
                f10 = -f10;
            } else {
                f11 = -f11;
            }
        }
        this.f89000f.postTranslate(f10, f11);
    }

    /* JADX INFO: renamed from: m */
    public final void m85317m(MotionEvent motionEvent) {
        C15943c c15943cMo45006k = ((BarLineChartBase) this.f89018e).mo45006k(motionEvent.getX(), motionEvent.getY());
        if (c15943cMo45006k == null || c15943cMo45006k.m81448a(this.f89016c)) {
            return;
        }
        this.f89016c = c15943cMo45006k;
        ((BarLineChartBase) this.f89018e).m45036l(c15943cMo45006k, true);
    }

    /* JADX INFO: renamed from: n */
    public final void m85318n(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() >= 2) {
            ((BarLineChartBase) this.f89018e).getOnChartGestureListener();
            float fM85312p = m85312p(motionEvent);
            if (fM85312p > this.f89013s) {
                C18449e c18449e = this.f89003i;
                C18449e c18449eM85314g = m85314g(c18449e.f94078c, c18449e.f94079d);
                C18454j viewPortHandler = ((BarLineChartBase) this.f89018e).getViewPortHandler();
                int i10 = this.f89015b;
                if (i10 == 4) {
                    this.f89014a = AbstractViewOnTouchListenerC17445b.a.PINCH_ZOOM;
                    float f10 = fM85312p / this.f89006l;
                    boolean z10 = f10 < 1.0f;
                    boolean zM89562c = z10 ? viewPortHandler.m89562c() : viewPortHandler.m89560a();
                    boolean zM89563d = z10 ? viewPortHandler.m89563d() : viewPortHandler.m89561b();
                    float f11 = ((BarLineChartBase) this.f89018e).m45018J() ? f10 : 1.0f;
                    float f12 = ((BarLineChartBase) this.f89018e).m45019K() ? f10 : 1.0f;
                    if (zM89563d || zM89562c) {
                        this.f89000f.set(this.f89001g);
                        this.f89000f.postScale(f11, f12, c18449eM85314g.f94078c, c18449eM85314g.f94079d);
                    }
                } else if (i10 == 2 && ((BarLineChartBase) this.f89018e).m45018J()) {
                    this.f89014a = AbstractViewOnTouchListenerC17445b.a.X_ZOOM;
                    float fM85309h = m85309h(motionEvent) / this.f89004j;
                    if (fM85309h < 1.0f ? viewPortHandler.m89562c() : viewPortHandler.m89560a()) {
                        this.f89000f.set(this.f89001g);
                        this.f89000f.postScale(fM85309h, 1.0f, c18449eM85314g.f94078c, c18449eM85314g.f94079d);
                    }
                } else if (this.f89015b == 3 && ((BarLineChartBase) this.f89018e).m45019K()) {
                    this.f89014a = AbstractViewOnTouchListenerC17445b.a.Y_ZOOM;
                    float fM85310i = m85310i(motionEvent) / this.f89005k;
                    if (fM85310i < 1.0f ? viewPortHandler.m89563d() : viewPortHandler.m89561b()) {
                        this.f89000f.set(this.f89001g);
                        this.f89000f.postScale(1.0f, fM85310i, c18449eM85314g.f94078c, c18449eM85314g.f94079d);
                    }
                }
                C18449e.m89492f(c18449eM85314g);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m85319o(MotionEvent motionEvent) {
        this.f89001g.set(this.f89000f);
        this.f89002h.f94078c = motionEvent.getX();
        this.f89002h.f94079d = motionEvent.getY();
        this.f89007m = ((BarLineChartBase) this.f89018e).m45029y(motionEvent.getX(), motionEvent.getY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.DOUBLE_TAP;
        ((BarLineChartBase) this.f89018e).getOnChartGestureListener();
        if (((BarLineChartBase) this.f89018e).m45011C() && ((AbstractC15274b) ((BarLineChartBase) this.f89018e).getData()).m79073i() > 0) {
            C18449e c18449eM85314g = m85314g(motionEvent.getX(), motionEvent.getY());
            T t10 = this.f89018e;
            ((BarLineChartBase) t10).m45022N(((BarLineChartBase) t10).m45018J() ? 1.4f : 1.0f, ((BarLineChartBase) this.f89018e).m45019K() ? 1.4f : 1.0f, c18449eM85314g.f94078c, c18449eM85314g.f94079d);
            if (((BarLineChartBase) this.f89018e).m45039p()) {
                Log.i("BarlineChartTouch", "Double-Tap, Zooming In, x: " + c18449eM85314g.f94078c + ", y: " + c18449eM85314g.f94079d);
            }
            C18449e.m89492f(c18449eM85314g);
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.FLING;
        ((BarLineChartBase) this.f89018e).getOnChartGestureListener();
        return super.onFling(motionEvent, motionEvent2, f10, f11);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.LONG_PRESS;
        ((BarLineChartBase) this.f89018e).getOnChartGestureListener();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.SINGLE_TAP;
        ((BarLineChartBase) this.f89018e).getOnChartGestureListener();
        if (!((BarLineChartBase) this.f89018e).m45038o()) {
            return false;
        }
        m85323c(((BarLineChartBase) this.f89018e).mo45006k(motionEvent.getX(), motionEvent.getY()), motionEvent);
        return super.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (this.f89008n == null) {
            this.f89008n = VelocityTracker.obtain();
        }
        this.f89008n.addMovement(motionEvent);
        if (motionEvent.getActionMasked() == 3 && (velocityTracker = this.f89008n) != null) {
            velocityTracker.recycle();
            this.f89008n = null;
        }
        if (this.f89015b == 0) {
            this.f89017d.onTouchEvent(motionEvent);
        }
        if (!((BarLineChartBase) this.f89018e).m45012D() && !((BarLineChartBase) this.f89018e).m45018J() && !((BarLineChartBase) this.f89018e).m45019K()) {
            return true;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            m85325e(motionEvent);
            m85320q();
            m85319o(motionEvent);
        } else if (action == 1) {
            VelocityTracker velocityTracker2 = this.f89008n;
            int pointerId = motionEvent.getPointerId(0);
            velocityTracker2.computeCurrentVelocity(1000, AbstractC18453i.m89530o());
            float yVelocity = velocityTracker2.getYVelocity(pointerId);
            float xVelocity = velocityTracker2.getXVelocity(pointerId);
            if ((Math.abs(xVelocity) > AbstractC18453i.m89531p() || Math.abs(yVelocity) > AbstractC18453i.m89531p()) && this.f89015b == 1 && ((BarLineChartBase) this.f89018e).m45037n()) {
                m85320q();
                this.f89009o = AnimationUtils.currentAnimationTimeMillis();
                this.f89010p.f94078c = motionEvent.getX();
                this.f89010p.f94079d = motionEvent.getY();
                C18449e c18449e = this.f89011q;
                c18449e.f94078c = xVelocity;
                c18449e.f94079d = yVelocity;
                AbstractC18453i.m89539x(this.f89018e);
            }
            int i10 = this.f89015b;
            if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
                ((BarLineChartBase) this.f89018e).mo45024f();
                ((BarLineChartBase) this.f89018e).postInvalidate();
            }
            this.f89015b = 0;
            ((BarLineChartBase) this.f89018e).m45035j();
            VelocityTracker velocityTracker3 = this.f89008n;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f89008n = null;
            }
            m85322b(motionEvent);
        } else if (action == 2) {
            int i11 = this.f89015b;
            if (i11 == 1) {
                ((BarLineChartBase) this.f89018e).m45032g();
                boolean zM45013E = ((BarLineChartBase) this.f89018e).m45013E();
                float y10 = LlmConfig.TEMPERATURE_MIN;
                float x10 = zM45013E ? motionEvent.getX() - this.f89002h.f94078c : 0.0f;
                if (((BarLineChartBase) this.f89018e).m45014F()) {
                    y10 = motionEvent.getY() - this.f89002h.f94079d;
                }
                m85316l(motionEvent, x10, y10);
            } else if (i11 == 2 || i11 == 3 || i11 == 4) {
                ((BarLineChartBase) this.f89018e).m45032g();
                if (((BarLineChartBase) this.f89018e).m45018J() || ((BarLineChartBase) this.f89018e).m45019K()) {
                    m85318n(motionEvent);
                }
            } else if (i11 == 0 && Math.abs(AbstractViewOnTouchListenerC17445b.m85321a(motionEvent.getX(), this.f89002h.f94078c, motionEvent.getY(), this.f89002h.f94079d)) > this.f89012r && ((BarLineChartBase) this.f89018e).m45012D()) {
                if (!((BarLineChartBase) this.f89018e).m45015G() || !((BarLineChartBase) this.f89018e).m45030z()) {
                    float fAbs = Math.abs(motionEvent.getX() - this.f89002h.f94078c);
                    float fAbs2 = Math.abs(motionEvent.getY() - this.f89002h.f94079d);
                    if ((((BarLineChartBase) this.f89018e).m45013E() || fAbs2 >= fAbs) && (((BarLineChartBase) this.f89018e).m45014F() || fAbs2 <= fAbs)) {
                        this.f89014a = AbstractViewOnTouchListenerC17445b.a.DRAG;
                        this.f89015b = 1;
                    }
                } else if (((BarLineChartBase) this.f89018e).m45016H()) {
                    this.f89014a = AbstractViewOnTouchListenerC17445b.a.DRAG;
                    if (((BarLineChartBase) this.f89018e).m45016H()) {
                        m85317m(motionEvent);
                    }
                }
            }
        } else if (action == 3) {
            this.f89015b = 0;
            m85322b(motionEvent);
        } else if (action != 5) {
            if (action == 6) {
                AbstractC18453i.m89541z(motionEvent, this.f89008n);
                this.f89015b = 5;
            }
        } else if (motionEvent.getPointerCount() >= 2) {
            ((BarLineChartBase) this.f89018e).m45032g();
            m85319o(motionEvent);
            this.f89004j = m85309h(motionEvent);
            this.f89005k = m85310i(motionEvent);
            float fM85312p = m85312p(motionEvent);
            this.f89006l = fM85312p;
            if (fM85312p > 10.0f) {
                if (((BarLineChartBase) this.f89018e).m45017I()) {
                    this.f89015b = 4;
                } else if (((BarLineChartBase) this.f89018e).m45018J() != ((BarLineChartBase) this.f89018e).m45019K()) {
                    this.f89015b = ((BarLineChartBase) this.f89018e).m45018J() ? 2 : 3;
                } else {
                    this.f89015b = this.f89004j > this.f89005k ? 2 : 3;
                }
            }
            m85311k(this.f89003i, motionEvent);
        }
        this.f89000f = ((BarLineChartBase) this.f89018e).getViewPortHandler().m89550I(this.f89000f, this.f89018e, true);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m85320q() {
        C18449e c18449e = this.f89011q;
        c18449e.f94078c = LlmConfig.TEMPERATURE_MIN;
        c18449e.f94079d = LlmConfig.TEMPERATURE_MIN;
    }
}
