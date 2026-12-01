package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4073c extends BDAnimation {

    /* JADX INFO: renamed from: a */
    private Animator f20264a = null;

    /* JADX INFO: renamed from: b */
    private long f20265b = 0;

    /* JADX INFO: renamed from: c */
    private Interpolator f20266c = null;

    /* JADX INFO: renamed from: d */
    private Animation.AnimationListener f20267d = null;

    /* JADX INFO: renamed from: e */
    private int f20268e = 1;

    /* JADX INFO: renamed from: f */
    private int f20269f = 0;

    /* JADX INFO: renamed from: g */
    private float[] f20270g;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.c$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4073c.this.f20267d != null) {
                C4073c.this.f20267d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4073c.this.f20267d != null) {
                C4073c.this.f20267d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4073c.this.f20267d != null) {
                C4073c.this.f20267d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4073c.this.f20267d != null) {
                C4073c.this.f20267d.onAnimationStart();
            }
        }
    }

    public C4073c(float... fArr) {
        this.f20270g = fArr;
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public ObjectAnimator m17500a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "rotate", this.f20270g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f20269f);
            objectAnimatorOfFloat.setRepeatMode(m17499a());
            objectAnimatorOfFloat.setDuration(this.f20265b);
            Interpolator interpolator = this.f20266c;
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
        Animator animator = this.f20264a;
        if (animator != null) {
            animator.cancel();
            this.f20264a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM17500a = m17500a(marker);
        this.f20264a = objectAnimatorM17500a;
        addAnimationListener(objectAnimatorM17500a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f20267d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.f20265b = j10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f20266c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i10) {
        if (i10 > 0 || i10 == -1) {
            this.f20269f = i10;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i10) {
        this.f20268e = i10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f20264a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: renamed from: a */
    public int m17499a() {
        return this.f20268e;
    }
}
