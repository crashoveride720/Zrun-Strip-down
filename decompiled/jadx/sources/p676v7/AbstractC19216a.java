package p676v7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: v7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19216a extends ValueAnimator {

    /* JADX INFO: renamed from: a */
    public final Set<ValueAnimator.AnimatorUpdateListener> f97140a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public final Set<Animator.AnimatorListener> f97141b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c */
    public final Set<Animator.AnimatorPauseListener> f97142c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public void mo92774a() {
        Iterator<Animator.AnimatorListener> it = this.f97141b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f97141b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f97142c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f97140a.add(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: b */
    public void m92775b(boolean z10) {
        Iterator<Animator.AnimatorListener> it = this.f97141b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m92776c() {
        Iterator<Animator.AnimatorPauseListener> it = this.f97142c.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m92777d() {
        Iterator<Animator.AnimatorListener> it = this.f97141b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m92778f() {
        Iterator<Animator.AnimatorPauseListener> it = this.f97142c.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m92779g(boolean z10) {
        Iterator<Animator.AnimatorListener> it = this.f97141b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z10);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    /* JADX INFO: renamed from: h */
    public void m92780h() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f97140a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f97141b.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f97140a.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f97141b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f97142c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f97140a.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j10) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j10) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }
}
