package com.baidu.navisdk.widget.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.b */
/* JADX INFO: loaded from: classes3.dex */
class C7454b {

    /* JADX INFO: renamed from: a */
    private int f35685a = -1;

    /* JADX INFO: renamed from: b */
    private int f35686b = 0;

    /* JADX INFO: renamed from: c */
    private final ScaleGestureDetector f35687c;

    /* JADX INFO: renamed from: d */
    private VelocityTracker f35688d;

    /* JADX INFO: renamed from: e */
    private boolean f35689e;

    /* JADX INFO: renamed from: f */
    private float f35690f;

    /* JADX INFO: renamed from: g */
    private float f35691g;

    /* JADX INFO: renamed from: h */
    private final float f35692h;

    /* JADX INFO: renamed from: i */
    private final float f35693i;

    /* JADX INFO: renamed from: j */
    private InterfaceC7455c f35694j;

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.b$a */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            C7454b.this.f35694j.mo39233a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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

    public C7454b(Context context, InterfaceC7455c interfaceC7455c) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f35693i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f35692h = viewConfiguration.getScaledTouchSlop();
        this.f35694j = interfaceC7455c;
        this.f35687c = new ScaleGestureDetector(context, new a());
    }

    /* JADX INFO: renamed from: b */
    private float m39226b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f35686b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* JADX INFO: renamed from: c */
    private float m39227c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f35686b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m39228d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f35685a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f35688d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f35690f = m39226b(motionEvent);
            this.f35691g = m39227c(motionEvent);
            this.f35689e = false;
        } else if (action == 1) {
            this.f35685a = -1;
            if (this.f35689e && this.f35688d != null) {
                this.f35690f = m39226b(motionEvent);
                this.f35691g = m39227c(motionEvent);
                this.f35688d.addMovement(motionEvent);
                this.f35688d.computeCurrentVelocity(1000);
                float xVelocity = this.f35688d.getXVelocity();
                float yVelocity = this.f35688d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f35693i) {
                    this.f35694j.mo39234a(this.f35690f, this.f35691g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker = this.f35688d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f35688d = null;
            }
        } else if (action == 2) {
            float fM39226b = m39226b(motionEvent);
            float fM39227c = m39227c(motionEvent);
            float f10 = fM39226b - this.f35690f;
            float f11 = fM39227c - this.f35691g;
            if (!this.f35689e) {
                this.f35689e = Math.sqrt((double) ((f10 * f10) + (f11 * f11))) >= ((double) this.f35692h);
            }
            if (this.f35689e) {
                this.f35694j.mo39232a(f10, f11);
                this.f35690f = fM39226b;
                this.f35691g = fM39227c;
                VelocityTracker velocityTracker2 = this.f35688d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f35685a = -1;
            VelocityTracker velocityTracker3 = this.f35688d;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f35688d = null;
            }
        } else if (action == 6) {
            int iM39311a = C7464l.m39311a(motionEvent.getAction());
            if (motionEvent.getPointerId(iM39311a) == this.f35685a) {
                int i10 = iM39311a == 0 ? 1 : 0;
                this.f35685a = motionEvent.getPointerId(i10);
                this.f35690f = motionEvent.getX(i10);
                this.f35691g = motionEvent.getY(i10);
            }
        }
        int i11 = this.f35685a;
        this.f35686b = motionEvent.findPointerIndex(i11 != -1 ? i11 : 0);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m39230a(MotionEvent motionEvent) {
        try {
            this.f35687c.onTouchEvent(motionEvent);
            return m39228d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m39229a() {
        return this.f35689e;
    }

    /* JADX INFO: renamed from: b */
    public boolean m39231b() {
        return this.f35687c.isInProgress();
    }
}
