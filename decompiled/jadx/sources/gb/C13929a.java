package gb;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: gb.a */
/* JADX INFO: loaded from: classes3.dex */
public class C13929a {

    /* JADX INFO: renamed from: a */
    public ValueAnimator.AnimatorUpdateListener f77240a;

    /* JADX INFO: renamed from: b */
    public float f77241b = 1.0f;

    /* JADX INFO: renamed from: c */
    public float f77242c = 1.0f;

    public C13929a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f77240a = animatorUpdateListener;
    }

    /* JADX INFO: renamed from: a */
    public void m73706a(int i10) {
        m73707b(i10, C13930b.f77245a);
    }

    /* JADX INFO: renamed from: b */
    public void m73707b(int i10, C13930b.c0 c0Var) {
        ObjectAnimator objectAnimatorM73710e = m73710e(i10, c0Var);
        objectAnimatorM73710e.addUpdateListener(this.f77240a);
        objectAnimatorM73710e.start();
    }

    /* JADX INFO: renamed from: c */
    public float m73708c() {
        return this.f77242c;
    }

    /* JADX INFO: renamed from: d */
    public float m73709d() {
        return this.f77241b;
    }

    /* JADX INFO: renamed from: e */
    public final ObjectAnimator m73710e(int i10, C13930b.c0 c0Var) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseX", LlmConfig.TEMPERATURE_MIN, 1.0f);
        objectAnimatorOfFloat.setInterpolator(c0Var);
        objectAnimatorOfFloat.setDuration(i10);
        return objectAnimatorOfFloat;
    }
}
