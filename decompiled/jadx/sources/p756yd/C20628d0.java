package p756yd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.Objects;

/* JADX INFO: renamed from: yd.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C20628d0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC20632f0 f101473a;

    public C20628d0(ViewOnClickListenerC20632f0 viewOnClickListenerC20632f0) {
        Objects.requireNonNull(viewOnClickListenerC20632f0);
        this.f101473a = viewOnClickListenerC20632f0;
    }

    /* JADX INFO: renamed from: a */
    public final void m97218a(boolean z10) {
        ViewOnClickListenerC20632f0 viewOnClickListenerC20632f0 = this.f101473a;
        viewOnClickListenerC20632f0.setEnabled(z10);
        viewOnClickListenerC20632f0.m97220b().setEnabled(z10);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        m97218a(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m97218a(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        m97218a(false);
    }
}
