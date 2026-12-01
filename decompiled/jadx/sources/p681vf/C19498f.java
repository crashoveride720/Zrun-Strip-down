package p681vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R$dimen;
import com.zijun.voicelib.llm.LlmConfig;
import p269d.C12910b;
import p333ff.C13670a;
import p427k2.C15188b;

/* JADX INFO: renamed from: vf.f */
/* JADX INFO: loaded from: classes4.dex */
public class C19498f extends AbstractC19493a<View> {

    /* JADX INFO: renamed from: g */
    public final float f97933g;

    /* JADX INFO: renamed from: h */
    public final float f97934h;

    /* JADX INFO: renamed from: vf.f$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C19498f.this.f97921b.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            C19498f.this.m93669k(LlmConfig.TEMPERATURE_MIN);
        }
    }

    public C19498f(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f97933g = resources.getDimension(R$dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f97934h = resources.getDimension(R$dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    /* JADX INFO: renamed from: f */
    public void m93664f() {
        if (super.m93649b() == null) {
            return;
        }
        Animator animatorM93665g = m93665g();
        animatorM93665g.setDuration(this.f97924e);
        animatorM93665g.start();
    }

    /* JADX INFO: renamed from: g */
    public final Animator m93665g() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f97921b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f97921b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v10 = this.f97921b;
        if (v10 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v10;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C15188b());
        return animatorSet;
    }

    /* JADX INFO: renamed from: h */
    public void m93666h(C12910b c12910b, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f97921b, (Property<V, Float>) View.TRANSLATION_Y, this.f97921b.getHeight() * this.f97921b.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new C15188b());
        objectAnimatorOfFloat.setDuration(C13670a.m72988c(this.f97922c, this.f97923d, c12910b.m69753a()));
        objectAnimatorOfFloat.addListener(new a());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: i */
    public void m93667i(C12910b c12910b, Animator.AnimatorListener animatorListener) {
        Animator animatorM93665g = m93665g();
        animatorM93665g.setDuration(C13670a.m72988c(this.f97922c, this.f97923d, c12910b.m69753a()));
        if (animatorListener != null) {
            animatorM93665g.addListener(animatorListener);
        }
        animatorM93665g.start();
    }

    /* JADX INFO: renamed from: j */
    public void m93668j(C12910b c12910b) {
        super.m93651d(c12910b);
    }

    /* JADX INFO: renamed from: k */
    public void m93669k(float f10) {
        float fM93648a = m93648a(f10);
        float width = this.f97921b.getWidth();
        float height = this.f97921b.getHeight();
        if (width <= LlmConfig.TEMPERATURE_MIN || height <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        float f11 = this.f97933g / width;
        float f12 = this.f97934h / height;
        float fM72986a = 1.0f - C13670a.m72986a(LlmConfig.TEMPERATURE_MIN, f11, fM93648a);
        float fM72986a2 = 1.0f - C13670a.m72986a(LlmConfig.TEMPERATURE_MIN, f12, fM93648a);
        this.f97921b.setScaleX(fM72986a);
        this.f97921b.setPivotY(height);
        this.f97921b.setScaleY(fM72986a2);
        V v10 = this.f97921b;
        if (v10 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v10;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM72986a2 != LlmConfig.TEMPERATURE_MIN ? fM72986a / fM72986a2 : 1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m93670l(C12910b c12910b) {
        if (super.m93652e(c12910b) == null) {
            return;
        }
        m93669k(c12910b.m69753a());
    }
}
