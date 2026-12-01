package com.baidu.navisdk.ugc.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j */
/* JADX INFO: loaded from: classes2.dex */
public class C6619j {

    /* JADX INFO: renamed from: a */
    private static ViewGroup f31306a;

    /* JADX INFO: renamed from: b */
    private static ImageView f31307b;

    /* JADX INFO: renamed from: c */
    private static f f31308c;

    /* JADX INFO: renamed from: d */
    private static View.OnClickListener f31309d = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j$b */
    public class b implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6619j.f31308c != null) {
                C6619j.f31308c.m33289a(1);
            }
            C7411b.m39083r().m39087a("3.u", "1", null, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f31310a;

        public c(View view) {
            this.f31310a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = Float.valueOf(valueAnimator.getAnimatedValue() + "").floatValue();
            ViewGroup.LayoutParams layoutParams = this.f31310a.getLayoutParams();
            layoutParams.height = (int) (((float) ScreenUtil.getInstance().dip2px(44)) * fFloatValue);
            this.f31310a.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j$d */
    public class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f31311a;

        public d(View view) {
            this.f31311a = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f31311a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j$e */
    public class e implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f31312a;

        public e(View view) {
            this.f31312a = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f31312a.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void m33289a(int i10);
    }

    /* JADX INFO: renamed from: a */
    private static void m33284a(Context context, ViewGroup viewGroup, ImageView imageView) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d() && viewGroup != null) {
            enumC7268i.m38122e("UgcModule_OthersUgcMapsViewConstructor", "constructUgcReportBtn mContainer.getVisibility(): " + viewGroup.getVisibility() + ", false");
        }
        if (context == null || viewGroup == null || viewGroup.getVisibility() == 0) {
            return;
        }
        viewGroup.setOnClickListener(f31309d);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        C6614e.m33258a(4096, imageView, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m33287b(View view, long j10) {
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", LlmConfig.TEMPERATURE_MIN, 1.0f);
        objectAnimatorOfFloat.addUpdateListener(new c(view));
        objectAnimatorOfFloat.setDuration(j10);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", LlmConfig.TEMPERATURE_MIN, 1.0f);
        objectAnimatorOfFloat2.setDuration(j10);
        objectAnimatorOfFloat2.addListener(new d(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new e(view));
        animatorSet.start();
    }

    /* JADX INFO: renamed from: c */
    public static void m33288c() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_OthersUgcMapsViewConstructor", "updateUgcReportBtn: ");
        }
        if (f31306a == null || f31307b == null) {
            return;
        }
        m33284a(C4665a.m20958c().m20959a(), f31306a, f31307b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.j$a */
    public class a implements InterfaceC7447e {
        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29460a(String str, View view, Bitmap bitmap, int i10) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_OthersUgcMapsViewConstructor", "onLoadingComplete: --> TYPE_UGC_ACT_ENTRY_ICON");
            }
            C6619j.m33287b(C6619j.f31306a, 200L);
            if (C6619j.f31308c != null) {
                C6619j.f31308c.m33289a(8);
            }
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29459a(String str, View view) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_OthersUgcMapsViewConstructor", "onLoadingStarted: --> TYPE_UGC_ACT_ENTRY_ICON");
            }
        }
    }
}
