package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p333ff.C13671b;
import p333ff.C13678i;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c */
    public final C13678i f63946c;

    /* JADX INFO: renamed from: d */
    public final C13678i f63947d;

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    public class C10546a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f63948a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f63949b;

        public C10546a(boolean z10, View view) {
            this.f63948a = z10;
            this.f63949b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f63948a) {
                return;
            }
            this.f63949b.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f63948a) {
                this.f63949b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.f63946c = new C13678i(75L, 150L);
        this.f63947d = new C13678i(0L, 150L);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: H */
    public boolean mo3710H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo3710H(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* JADX INFO: renamed from: N */
    public AnimatorSet mo61555N(View view, View view2, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        m61578O(view2, z10, z11, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C13671b.m72989a(animatorSet, arrayList);
        animatorSet.addListener(new C10546a(z10, view2));
        return animatorSet;
    }

    /* JADX INFO: renamed from: O */
    public final void m61578O(View view, boolean z10, boolean z11, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        C13678i c13678i = z10 ? this.f63946c : this.f63947d;
        if (z10) {
            if (!z11) {
                view.setAlpha(LlmConfig.TEMPERATURE_MIN);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, LlmConfig.TEMPERATURE_MIN);
        }
        c13678i.m73009a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: i */
    public boolean mo3715i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63946c = new C13678i(75L, 150L);
        this.f63947d = new C13678i(0L, 150L);
    }
}
