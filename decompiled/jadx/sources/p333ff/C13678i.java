package p333ff;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: renamed from: ff.i */
/* JADX INFO: loaded from: classes4.dex */
public class C13678i {

    /* JADX INFO: renamed from: a */
    public long f76488a;

    /* JADX INFO: renamed from: b */
    public long f76489b;

    /* JADX INFO: renamed from: c */
    public TimeInterpolator f76490c;

    /* JADX INFO: renamed from: d */
    public int f76491d;

    /* JADX INFO: renamed from: e */
    public int f76492e;

    public C13678i(long j10, long j11) {
        this.f76490c = null;
        this.f76491d = 0;
        this.f76492e = 1;
        this.f76488a = j10;
        this.f76489b = j11;
    }

    /* JADX INFO: renamed from: b */
    public static C13678i m73007b(ValueAnimator valueAnimator) {
        C13678i c13678i = new C13678i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m73008f(valueAnimator));
        c13678i.f76491d = valueAnimator.getRepeatCount();
        c13678i.f76492e = valueAnimator.getRepeatMode();
        return c13678i;
    }

    /* JADX INFO: renamed from: f */
    public static TimeInterpolator m73008f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return C13670a.f76474b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return C13670a.f76475c;
        }
        return interpolator instanceof DecelerateInterpolator ? C13670a.f76476d : interpolator;
    }

    /* JADX INFO: renamed from: a */
    public void m73009a(Animator animator) {
        animator.setStartDelay(m73010c());
        animator.setDuration(m73011d());
        animator.setInterpolator(m73012e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m73013g());
            valueAnimator.setRepeatMode(m73014h());
        }
    }

    /* JADX INFO: renamed from: c */
    public long m73010c() {
        return this.f76488a;
    }

    /* JADX INFO: renamed from: d */
    public long m73011d() {
        return this.f76489b;
    }

    /* JADX INFO: renamed from: e */
    public TimeInterpolator m73012e() {
        TimeInterpolator timeInterpolator = this.f76490c;
        return timeInterpolator != null ? timeInterpolator : C13670a.f76474b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13678i)) {
            return false;
        }
        C13678i c13678i = (C13678i) obj;
        if (m73010c() == c13678i.m73010c() && m73011d() == c13678i.m73011d() && m73013g() == c13678i.m73013g() && m73014h() == c13678i.m73014h()) {
            return m73012e().getClass().equals(c13678i.m73012e().getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public int m73013g() {
        return this.f76491d;
    }

    /* JADX INFO: renamed from: h */
    public int m73014h() {
        return this.f76492e;
    }

    public int hashCode() {
        return (((((((((int) (m73010c() ^ (m73010c() >>> 32))) * 31) + ((int) (m73011d() ^ (m73011d() >>> 32)))) * 31) + m73012e().getClass().hashCode()) * 31) + m73013g()) * 31) + m73014h();
    }

    public String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m73010c() + " duration: " + m73011d() + " interpolator: " + m73012e().getClass() + " repeatCount: " + m73013g() + " repeatMode: " + m73014h() + "}\n";
    }

    public C13678i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f76491d = 0;
        this.f76492e = 1;
        this.f76488a = j10;
        this.f76489b = j11;
        this.f76490c = timeInterpolator;
    }
}
