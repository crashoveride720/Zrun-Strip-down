package com.baidu.nplatform.comapi.map.gesture;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.baidu.navisdk.framework.C4665a;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7536c {

    /* JADX INFO: renamed from: a */
    private VelocityTracker f36257a;

    /* JADX INFO: renamed from: b */
    public final int f36258b;

    /* JADX INFO: renamed from: c */
    public final int f36259c;

    public C7536c() {
        ViewConfiguration viewConfiguration = null;
        if (C4665a.m20958c().m20959a() != null) {
            try {
                viewConfiguration = ViewConfiguration.get(C4665a.m20958c().m20959a());
            } catch (Exception unused) {
            }
        }
        if (viewConfiguration == null) {
            this.f36259c = ViewConfiguration.getMinimumFlingVelocity();
            this.f36258b = ViewConfiguration.getMaximumFlingVelocity();
        } else {
            this.f36259c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f36258b = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39965a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f36257a;
        if (velocityTracker == null) {
            this.f36257a = VelocityTracker.obtain();
        } else {
            velocityTracker.addMovement(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39966b() {
        this.f36257a = VelocityTracker.obtain();
    }

    /* JADX INFO: renamed from: c */
    public Pair<C7534a.d, C7534a.d> m39967c() {
        VelocityTracker velocityTracker = this.f36257a;
        if (velocityTracker == null) {
            return new Pair<>(new C7534a.d(0.0d, 0.0d), new C7534a.d(0.0d, 0.0d));
        }
        velocityTracker.computeCurrentVelocity(1000, this.f36258b);
        return new Pair<>(new C7534a.d(this.f36257a.getXVelocity(0), this.f36257a.getYVelocity(0)), new C7534a.d(this.f36257a.getXVelocity(1), this.f36257a.getYVelocity(1)));
    }

    /* JADX INFO: renamed from: a */
    public void m39964a() {
        VelocityTracker velocityTracker = this.f36257a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f36257a = null;
        }
    }
}
