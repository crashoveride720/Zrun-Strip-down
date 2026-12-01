package com.google.android.material.navigation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import p333ff.C13670a;
import p447l1.C15608c;

/* JADX INFO: renamed from: com.google.android.material.navigation.b */
/* JADX INFO: loaded from: classes4.dex */
public class C10426b {

    /* JADX INFO: renamed from: a */
    public static final int f63270a = Color.alpha(-1728053248);

    /* JADX INFO: renamed from: com.google.android.material.navigation.b$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ DrawerLayout f63271a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f63272b;

        public a(DrawerLayout drawerLayout, View view) {
            this.f63271a = drawerLayout;
            this.f63272b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f63271a.m4603e(this.f63272b, false);
            this.f63271a.setScrimColor(-1728053248);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Animator.AnimatorListener m60832b(DrawerLayout drawerLayout, View view) {
        return new a(drawerLayout, view);
    }

    /* JADX INFO: renamed from: c */
    public static ValueAnimator.AnimatorUpdateListener m60833c(final DrawerLayout drawerLayout) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigation.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                drawerLayout.setScrimColor(C15608c.m80130k(-1728053248, C13670a.m72988c(C10426b.f63270a, 0, valueAnimator.getAnimatedFraction())));
            }
        };
    }
}
