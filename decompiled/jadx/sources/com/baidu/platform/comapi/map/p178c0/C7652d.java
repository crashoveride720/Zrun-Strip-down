package com.baidu.platform.comapi.map.p178c0;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.baidu.platform.comapi.JNIInitializer;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7652d {

    /* JADX INFO: renamed from: a */
    private VelocityTracker f37039a;

    /* JADX INFO: renamed from: b */
    public final int f37040b;

    /* JADX INFO: renamed from: c */
    public final int f37041c;

    public C7652d() {
        if (JNIInitializer.getCachedContext() == null) {
            this.f37041c = ViewConfiguration.getMinimumFlingVelocity();
            this.f37040b = ViewConfiguration.getMaximumFlingVelocity();
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(JNIInitializer.getCachedContext());
        if (viewConfiguration == null) {
            this.f37041c = ViewConfiguration.getMinimumFlingVelocity();
            this.f37040b = ViewConfiguration.getMaximumFlingVelocity();
        } else {
            this.f37041c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f37040b = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40806a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f37039a;
        if (velocityTracker == null) {
            this.f37039a = VelocityTracker.obtain();
        } else {
            velocityTracker.addMovement(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40807b() {
        this.f37039a = VelocityTracker.obtain();
    }

    /* JADX INFO: renamed from: c */
    public Pair<C7649a.d, C7649a.d> m40808c() {
        VelocityTracker velocityTracker = this.f37039a;
        if (velocityTracker == null) {
            return new Pair<>(new C7649a.d(0.0d, 0.0d), new C7649a.d(0.0d, 0.0d));
        }
        velocityTracker.computeCurrentVelocity(1000, this.f37040b);
        return new Pair<>(new C7649a.d(this.f37039a.getXVelocity(0), this.f37039a.getYVelocity(0)), new C7649a.d(this.f37039a.getXVelocity(1), this.f37039a.getYVelocity(1)));
    }

    /* JADX INFO: renamed from: a */
    public void m40805a() {
        VelocityTracker velocityTracker = this.f37039a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f37039a = null;
        }
    }
}
