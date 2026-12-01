package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;
import p621s5.AbstractC18382j;
import p621s5.C18400w;

/* JADX INFO: renamed from: com.google.android.material.internal.r */
/* JADX INFO: loaded from: classes4.dex */
public class C10407r extends AbstractC18382j {

    /* JADX INFO: renamed from: com.google.android.material.internal.r$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f63221a;

        public a(TextView textView) {
            this.f63221a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f63221a.setScaleX(fFloatValue);
            this.f63221a.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m60760o0(C18400w c18400w) {
        View view = c18400w.f93929b;
        if (view instanceof TextView) {
            c18400w.f93928a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: i */
    public void mo60761i(C18400w c18400w) {
        m60760o0(c18400w);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: l */
    public void mo60762l(C18400w c18400w) {
        m60760o0(c18400w);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: p */
    public Animator mo60763p(ViewGroup viewGroup, C18400w c18400w, C18400w c18400w2) {
        if (c18400w == null || c18400w2 == null || !(c18400w.f93929b instanceof TextView)) {
            return null;
        }
        View view = c18400w2.f93929b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = c18400w.f93928a;
        Map<String, Object> map2 = c18400w2.f93928a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
