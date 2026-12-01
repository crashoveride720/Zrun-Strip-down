package p480mf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import p614rp.C18248r0;

/* JADX INFO: renamed from: mf.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C15981a {

    /* JADX INFO: renamed from: mf.a$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15984d f84649a;

        public a(InterfaceC15984d interfaceC15984d) {
            this.f84649a = interfaceC15984d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84649a.mo81598b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f84649a.mo81597a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Animator m81595a(InterfaceC15984d interfaceC15984d, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC15984d, (Property<InterfaceC15984d, V>) InterfaceC15984d.c.f84653a, (TypeEvaluator) InterfaceC15984d.b.f84651b, (Object[]) new InterfaceC15984d.e[]{new InterfaceC15984d.e(f10, f11, f12)});
        InterfaceC15984d.e revealInfo = interfaceC15984d.getRevealInfo();
        if (revealInfo == null) {
            C18248r0.m88772a("Caller must set a non-null RevealInfo before calling this.");
            return null;
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC15984d, (int) f10, (int) f11, revealInfo.f84657c, f12);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public static Animator.AnimatorListener m81596b(InterfaceC15984d interfaceC15984d) {
        return new a(interfaceC15984d);
    }
}
