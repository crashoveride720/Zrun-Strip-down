package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.material.internal.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C10403n {

    /* JADX INFO: renamed from: a */
    public final ArrayList<b> f63192a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public b f63193b = null;

    /* JADX INFO: renamed from: c */
    public ValueAnimator f63194c = null;

    /* JADX INFO: renamed from: d */
    public final Animator.AnimatorListener f63195d = new a();

    /* JADX INFO: renamed from: com.google.android.material.internal.n$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10403n c10403n = C10403n.this;
            if (c10403n.f63194c == animator) {
                c10403n.f63194c = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int[] f63197a;

        /* JADX INFO: renamed from: b */
        public final ValueAnimator f63198b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f63197a = iArr;
            this.f63198b = valueAnimator;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m60735a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f63195d);
        this.f63192a.add(bVar);
    }
}
