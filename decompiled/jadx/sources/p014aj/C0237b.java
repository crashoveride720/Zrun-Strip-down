package p014aj;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: aj.b */
/* JADX INFO: loaded from: classes2.dex */
public class C0237b {

    /* JADX INFO: renamed from: a */
    public int f947a = -1;

    /* JADX INFO: renamed from: b */
    public int f948b = 0;

    /* JADX INFO: renamed from: c */
    public final ScaleGestureDetector f949c;

    /* JADX INFO: renamed from: d */
    public VelocityTracker f950d;

    /* JADX INFO: renamed from: e */
    public boolean f951e;

    /* JADX INFO: renamed from: f */
    public float f952f;

    /* JADX INFO: renamed from: g */
    public float f953g;

    /* JADX INFO: renamed from: h */
    public final float f954h;

    /* JADX INFO: renamed from: i */
    public final float f955i;

    /* JADX INFO: renamed from: j */
    public InterfaceC0238c f956j;

    /* JADX INFO: renamed from: aj.b$a */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            if (scaleFactor < LlmConfig.TEMPERATURE_MIN) {
                return true;
            }
            C0237b.this.f956j.mo1164b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    public C0237b(Context context, InterfaceC0238c interfaceC0238c) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f955i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f954h = viewConfiguration.getScaledTouchSlop();
        this.f956j = interfaceC0238c;
        this.f949c = new ScaleGestureDetector(context, new a());
    }

    /* JADX INFO: renamed from: b */
    public final float m1157b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f948b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m1158c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f948b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m1159d() {
        return this.f951e;
    }

    /* JADX INFO: renamed from: e */
    public boolean m1160e() {
        return this.f949c.isInProgress();
    }

    /* JADX INFO: renamed from: f */
    public boolean m1161f(MotionEvent motionEvent) {
        try {
            this.f949c.onTouchEvent(motionEvent);
            return m1162g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1162g(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f947a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f950d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f952f = m1157b(motionEvent);
            this.f953g = m1158c(motionEvent);
            this.f951e = false;
        } else if (action == 1) {
            this.f947a = -1;
            if (this.f951e && this.f950d != null) {
                this.f952f = m1157b(motionEvent);
                this.f953g = m1158c(motionEvent);
                this.f950d.addMovement(motionEvent);
                this.f950d.computeCurrentVelocity(1000);
                float xVelocity = this.f950d.getXVelocity();
                float yVelocity = this.f950d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f955i) {
                    this.f956j.mo1165c(this.f952f, this.f953g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker = this.f950d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f950d = null;
            }
        } else if (action == 2) {
            float fM1157b = m1157b(motionEvent);
            float fM1158c = m1158c(motionEvent);
            float f10 = fM1157b - this.f952f;
            float f11 = fM1158c - this.f953g;
            if (!this.f951e) {
                this.f951e = Math.sqrt((double) ((f10 * f10) + (f11 * f11))) >= ((double) this.f954h);
            }
            if (this.f951e) {
                this.f956j.mo1163a(f10, f11);
                this.f952f = fM1157b;
                this.f953g = fM1158c;
                VelocityTracker velocityTracker2 = this.f950d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f947a = -1;
            VelocityTracker velocityTracker3 = this.f950d;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f950d = null;
            }
        } else if (action == 6) {
            int iM1239b = C0247l.m1239b(motionEvent.getAction());
            if (motionEvent.getPointerId(iM1239b) == this.f947a) {
                int i10 = iM1239b == 0 ? 1 : 0;
                this.f947a = motionEvent.getPointerId(i10);
                this.f952f = motionEvent.getX(i10);
                this.f953g = motionEvent.getY(i10);
            }
        }
        int i11 = this.f947a;
        this.f948b = motionEvent.findPointerIndex(i11 != -1 ? i11 : 0);
        return true;
    }
}
