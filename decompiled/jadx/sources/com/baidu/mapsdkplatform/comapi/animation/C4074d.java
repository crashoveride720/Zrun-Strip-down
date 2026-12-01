package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4074d extends BDAnimation {

    /* JADX INFO: renamed from: a */
    private Animator f20272a = null;

    /* JADX INFO: renamed from: b */
    private long f20273b = 0;

    /* JADX INFO: renamed from: c */
    private Interpolator f20274c = null;

    /* JADX INFO: renamed from: d */
    private Animation.AnimationListener f20275d = null;

    /* JADX INFO: renamed from: e */
    private int f20276e = 1;

    /* JADX INFO: renamed from: f */
    private int f20277f = 0;

    /* JADX INFO: renamed from: g */
    private float[] f20278g;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.d$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4074d.this.f20275d != null) {
                C4074d.this.f20275d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4074d.this.f20275d != null) {
                C4074d.this.f20275d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4074d.this.f20275d != null) {
                C4074d.this.f20275d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4074d.this.f20275d != null) {
                C4074d.this.f20275d.onAnimationStart();
            }
        }
    }

    public C4074d(float... fArr) {
        this.f20278g = fArr;
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public ObjectAnimator m17503a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "scale", this.f20278g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f20277f);
            objectAnimatorOfFloat.setRepeatMode(m17502a());
            objectAnimatorOfFloat.setDuration(this.f20273b);
            Interpolator interpolator = this.f20274c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void addAnimationListener(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.addListener(new a());
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void cancelAnimation() {
        Animator animator = this.f20272a;
        if (animator != null) {
            animator.cancel();
            this.f20272a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM17503a = m17503a(marker);
        this.f20272a = objectAnimatorM17503a;
        addAnimationListener(objectAnimatorM17503a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f20275d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.f20273b = j10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f20274c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i10) {
        if (i10 > 0 || i10 == -1) {
            this.f20277f = i10;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i10) {
        this.f20276e = i10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f20272a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: renamed from: a */
    public int m17502a() {
        return this.f20276e;
    }
}
