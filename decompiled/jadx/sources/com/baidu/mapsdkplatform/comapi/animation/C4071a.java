package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4071a extends BDAnimation {

    /* JADX INFO: renamed from: a */
    private Animator f20249a = null;

    /* JADX INFO: renamed from: b */
    private long f20250b = 0;

    /* JADX INFO: renamed from: c */
    private Interpolator f20251c = null;

    /* JADX INFO: renamed from: d */
    private Animation.AnimationListener f20252d = null;

    /* JADX INFO: renamed from: e */
    private int f20253e = 1;

    /* JADX INFO: renamed from: f */
    private int f20254f = 0;

    /* JADX INFO: renamed from: g */
    private float[] f20255g;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.a$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4071a.this.f20252d != null) {
                C4071a.this.f20252d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4071a.this.f20252d != null) {
                C4071a.this.f20252d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4071a.this.f20252d != null) {
                C4071a.this.f20252d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4071a.this.f20252d != null) {
                C4071a.this.f20252d.onAnimationStart();
            }
        }
    }

    public C4071a(float... fArr) {
        this.f20255g = fArr;
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public ObjectAnimator m17494a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "alpha", this.f20255g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f20254f);
            objectAnimatorOfFloat.setRepeatMode(m17493a());
            objectAnimatorOfFloat.setDuration(this.f20250b);
            Interpolator interpolator = this.f20251c;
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
        Animator animator = this.f20249a;
        if (animator != null) {
            animator.cancel();
            this.f20249a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM17494a = m17494a(marker);
        this.f20249a = objectAnimatorM17494a;
        addAnimationListener(objectAnimatorM17494a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f20252d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.f20250b = j10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f20251c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i10) {
        if (i10 > 0 || i10 == -1) {
            this.f20254f = i10;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i10) {
        this.f20253e = i10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f20249a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: renamed from: a */
    public int m17493a() {
        return this.f20253e;
    }
}
