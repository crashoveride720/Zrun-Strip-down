package com.baidu.navisdk.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.utils.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7431a {

    /* JADX INFO: renamed from: com.baidu.navisdk.utils.a$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f35611a;

        static {
            int[] iArr = new int[b.values().length];
            f35611a = iArr;
            try {
                iArr[b.ANIM_LEFT_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35611a[b.ANIM_RIGHT_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35611a[b.ANIM_LEFT_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35611a[b.ANIM_RIGHT_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35611a[b.ANIM_DOWN_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35611a[b.ANIM_DOWN_OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35611a[b.ANIM_TOP_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35611a[b.ANIM_TOP_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.utils.a$b */
    public enum b {
        ANIM_LEFT_IN,
        ANIM_RIGHT_IN,
        ANIM_LEFT_OUT,
        ANIM_RIGHT_OUT,
        ANIM_DOWN_IN,
        ANIM_DOWN_OUT,
        ANIM_TOP_IN,
        ANIM_TOP_OUT
    }

    /* JADX INFO: renamed from: a */
    public static Animation m39142a(b bVar) {
        switch (a.f35611a[bVar.ordinal()]) {
            case 1:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_left_in);
            case 2:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_right_in);
            case 3:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_left_out);
            case 4:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_right_out);
            case 5:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_down_in);
            case 6:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_down_out);
            case 7:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_top_in);
            case 8:
                return JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_top_out);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Animation m39143a(b bVar, long j10, long j11) {
        Animation animationM39142a = m39142a(bVar);
        if (animationM39142a != null && j10 >= 0) {
            animationM39142a.setStartOffset(j10);
        }
        if (animationM39142a != null && j11 >= 0) {
            animationM39142a.setDuration(j11);
        }
        return animationM39142a;
    }

    /* JADX INFO: renamed from: a */
    public static void m39144a(View view, float f10, int i10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, f10, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, f10, 1.0f);
        animatorSet.setDuration(i10);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: a */
    public static ObjectAnimator m39141a(View view, int i10, Animator.AnimatorListener animatorListener) {
        if (view == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, LlmConfig.TEMPERATURE_MIN);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(i10);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(animatorListener);
        animatorSet.start();
        return objectAnimatorOfFloat;
    }
}
