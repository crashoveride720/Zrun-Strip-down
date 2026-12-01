package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.core.view.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0855z0 {

    /* JADX INFO: renamed from: a */
    public static Map<VelocityTracker, C0752a1> f3858a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: androidx.core.view.z0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m4334a(VelocityTracker velocityTracker, int i10) {
            return velocityTracker.getAxisVelocity(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4329a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f3858a.containsKey(velocityTracker)) {
                f3858a.put(velocityTracker, new C0752a1());
            }
            f3858a.get(velocityTracker).m3828a(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4330b(VelocityTracker velocityTracker, int i10) {
        m4331c(velocityTracker, i10, Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static void m4331c(VelocityTracker velocityTracker, int i10, float f10) {
        velocityTracker.computeCurrentVelocity(i10, f10);
        C0752a1 c0752a1M4333e = m4333e(velocityTracker);
        if (c0752a1M4333e != null) {
            c0752a1M4333e.m3830c(i10, f10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static float m4332d(VelocityTracker velocityTracker, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.m4334a(velocityTracker, i10);
        }
        if (i10 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i10 == 1) {
            return velocityTracker.getYVelocity();
        }
        C0752a1 c0752a1M4333e = m4333e(velocityTracker);
        return c0752a1M4333e != null ? c0752a1M4333e.m3831d(i10) : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: e */
    public static C0752a1 m4333e(VelocityTracker velocityTracker) {
        return f3858a.get(velocityTracker);
    }
}
