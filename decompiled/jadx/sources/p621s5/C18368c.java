package p621s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: s5.c */
/* JADX INFO: loaded from: classes.dex */
public class C18368c extends AbstractC18391n0 {
    public C18368c(int i10) {
        m89300u0(i10);
    }

    /* JADX INFO: renamed from: w0 */
    public static float m89184w0(C18400w c18400w, float f10) {
        Float f11;
        return (c18400w == null || (f11 = (Float) c18400w.f93928a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: L */
    public boolean mo89163L() {
        return true;
    }

    @Override // p621s5.AbstractC18391n0, p621s5.AbstractC18382j
    /* JADX INFO: renamed from: l */
    public void mo60762l(C18400w c18400w) {
        super.mo60762l(c18400w);
        Float fValueOf = (Float) c18400w.f93929b.getTag(R$id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = c18400w.f93929b.getVisibility() == 0 ? Float.valueOf(C18365a0.m89151b(c18400w.f93929b)) : Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        }
        c18400w.f93928a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // p621s5.AbstractC18391n0
    /* JADX INFO: renamed from: q0 */
    public Animator mo89185q0(ViewGroup viewGroup, View view, C18400w c18400w, C18400w c18400w2) {
        C18365a0.m89152c(view);
        return m89187v0(view, m89184w0(c18400w, LlmConfig.TEMPERATURE_MIN), 1.0f);
    }

    @Override // p621s5.AbstractC18391n0
    /* JADX INFO: renamed from: s0 */
    public Animator mo89186s0(ViewGroup viewGroup, View view, C18400w c18400w, C18400w c18400w2) {
        C18365a0.m89152c(view);
        Animator animatorM89187v0 = m89187v0(view, m89184w0(c18400w, 1.0f), LlmConfig.TEMPERATURE_MIN);
        if (animatorM89187v0 == null) {
            C18365a0.m89154e(view, m89184w0(c18400w2, 1.0f));
        }
        return animatorM89187v0;
    }

    /* JADX INFO: renamed from: v0 */
    public final Animator m89187v0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        C18365a0.m89154e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C18365a0.f93760b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        m89222A().mo89245c(aVar);
        return objectAnimatorOfFloat;
    }

    public C18368c() {
    }

    /* JADX INFO: renamed from: s5.c$a */
    public static class a extends AnimatorListenerAdapter implements AbstractC18382j.h {

        /* JADX INFO: renamed from: a */
        public final View f93795a;

        /* JADX INFO: renamed from: b */
        public boolean f93796b = false;

        public a(View view) {
            this.f93795a = view;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
            this.f93795a.setTag(R$id.transition_pause_alpha, Float.valueOf(this.f93795a.getVisibility() == 0 ? C18365a0.m89151b(this.f93795a) : LlmConfig.TEMPERATURE_MIN));
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: i */
        public void mo89188i(AbstractC18382j abstractC18382j, boolean z10) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
            this.f93795a.setTag(R$id.transition_pause_alpha, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C18365a0.m89154e(this.f93795a, 1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f93796b) {
                this.f93795a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            C18365a0.m89154e(this.f93795a, 1.0f);
            C18365a0.m89150a(this.f93795a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f93795a.hasOverlappingRendering() && this.f93795a.getLayerType() == 0) {
                this.f93796b = true;
                this.f93795a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }
    }
}
