package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.view.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0792j1 {

    /* JADX INFO: renamed from: a */
    public final WeakReference<View> f3792a;

    /* JADX INFO: renamed from: androidx.core.view.j1$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0796k1 f3793a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f3794b;

        public a(InterfaceC0796k1 interfaceC0796k1, View view) {
            this.f3793a = interfaceC0796k1;
            this.f3794b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3793a.mo2475a(this.f3794b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3793a.mo1893b(this.f3794b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3793a.mo1894c(this.f3794b);
        }
    }

    public C0792j1(View view) {
        this.f3792a = new WeakReference<>(view);
    }

    /* JADX INFO: renamed from: b */
    public C0792j1 m4200b(float f10) {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m4201c() {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public long m4202d() {
        View view = this.f3792a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public C0792j1 m4203e(long j10) {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C0792j1 m4204f(Interpolator interpolator) {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C0792j1 m4205g(InterfaceC0796k1 interfaceC0796k1) {
        View view = this.f3792a.get();
        if (view != null) {
            m4206h(view, interfaceC0796k1);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m4206h(View view, InterfaceC0796k1 interfaceC0796k1) {
        if (interfaceC0796k1 != null) {
            view.animate().setListener(new a(interfaceC0796k1, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* JADX INFO: renamed from: i */
    public C0792j1 m4207i(long j10) {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C0792j1 m4208j(final InterfaceC0804m1 interfaceC0804m1) {
        final View view = this.f3792a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC0804m1 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.i1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC0804m1.mo2056a(view);
                }
            } : null);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public void m4209k() {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* JADX INFO: renamed from: l */
    public C0792j1 m4210l(float f10) {
        View view = this.f3792a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
