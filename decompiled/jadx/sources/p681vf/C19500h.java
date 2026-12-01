package p681vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import com.google.android.material.R$dimen;
import com.zijun.voicelib.llm.LlmConfig;
import p269d.C12910b;
import p333ff.C13670a;
import p427k2.C15188b;

/* JADX INFO: renamed from: vf.h */
/* JADX INFO: loaded from: classes4.dex */
public class C19500h extends AbstractC19493a<View> {

    /* JADX INFO: renamed from: g */
    public final float f97936g;

    /* JADX INFO: renamed from: h */
    public final float f97937h;

    /* JADX INFO: renamed from: i */
    public final float f97938i;

    /* JADX INFO: renamed from: vf.h$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f97939a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f97940b;

        public a(boolean z10, int i10) {
            this.f97939a = z10;
            this.f97940b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C19500h.this.f97921b.setTranslationX(LlmConfig.TEMPERATURE_MIN);
            C19500h.this.m93676k(LlmConfig.TEMPERATURE_MIN, this.f97939a, this.f97940b);
        }
    }

    public C19500h(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f97936g = resources.getDimension(R$dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f97937h = resources.getDimension(R$dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f97938i = resources.getDimension(R$dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    /* JADX INFO: renamed from: f */
    public void m93671f() {
        if (super.m93649b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f97921b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f97921b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v10 = this.f97921b;
        if (v10 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v10;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f97924e);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m93672g(int i10, int i11) {
        return (C0830t.m4300b(i10, C0762c1.m3952A(this.f97921b)) & i11) == i11;
    }

    /* JADX INFO: renamed from: h */
    public void m93673h(C12910b c12910b, int i10, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z10 = c12910b.m69754b() == 0;
        boolean zM93672g = m93672g(i10, 3);
        float width = (this.f97921b.getWidth() * this.f97921b.getScaleX()) + m93674i(zM93672g);
        V v10 = this.f97921b;
        Property property = View.TRANSLATION_X;
        if (zM93672g) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v10, (Property<V, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new C15188b());
        objectAnimatorOfFloat.setDuration(C13670a.m72988c(this.f97922c, this.f97923d, c12910b.m69753a()));
        objectAnimatorOfFloat.addListener(new a(z10, i10));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: i */
    public final int m93674i(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.f97921b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: j */
    public void m93675j(C12910b c12910b) {
        super.m93651d(c12910b);
    }

    /* JADX INFO: renamed from: k */
    public void m93676k(float f10, boolean z10, int i10) {
        float fM93648a = m93648a(f10);
        boolean zM93672g = m93672g(i10, 3);
        boolean z11 = z10 == zM93672g;
        int width = this.f97921b.getWidth();
        int height = this.f97921b.getHeight();
        float f11 = width;
        if (f11 > LlmConfig.TEMPERATURE_MIN) {
            float f12 = height;
            if (f12 <= LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            float f13 = this.f97936g / f11;
            float f14 = this.f97937h / f11;
            float f15 = this.f97938i / f12;
            V v10 = this.f97921b;
            if (zM93672g) {
                f11 = 0.0f;
            }
            v10.setPivotX(f11);
            if (!z11) {
                f14 = -f13;
            }
            float fM72986a = C13670a.m72986a(LlmConfig.TEMPERATURE_MIN, f14, fM93648a);
            float f16 = fM72986a + 1.0f;
            this.f97921b.setScaleX(f16);
            float fM72986a2 = 1.0f - C13670a.m72986a(LlmConfig.TEMPERATURE_MIN, f15, fM93648a);
            this.f97921b.setScaleY(fM72986a2);
            V v11 = this.f97921b;
            if (v11 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v11;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(zM93672g ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z11 ? 1.0f - fM72986a : 1.0f;
                    float f18 = fM72986a2 != LlmConfig.TEMPERATURE_MIN ? (f16 / fM72986a2) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m93677l(C12910b c12910b, int i10) {
        if (super.m93652e(c12910b) == null) {
            return;
        }
        m93676k(c12910b.m69753a(), c12910b.m69754b() == 0, i10);
    }
}
