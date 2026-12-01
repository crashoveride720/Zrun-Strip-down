package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4075e extends BDAnimation {

    /* JADX INFO: renamed from: a */
    private Animator f20280a = null;

    /* JADX INFO: renamed from: b */
    private long f20281b = 0;

    /* JADX INFO: renamed from: c */
    private Interpolator f20282c = null;

    /* JADX INFO: renamed from: d */
    private Animation.AnimationListener f20283d = null;

    /* JADX INFO: renamed from: e */
    private int f20284e = 1;

    /* JADX INFO: renamed from: f */
    private int f20285f = 0;

    /* JADX INFO: renamed from: g */
    private float[] f20286g;

    /* JADX INFO: renamed from: h */
    private int f20287h;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.e$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4075e.this.f20283d != null) {
                C4075e.this.f20283d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4075e.this.f20283d != null) {
                C4075e.this.f20283d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4075e.this.f20283d != null) {
                C4075e.this.f20283d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4075e.this.f20283d != null) {
                C4075e.this.f20283d.onAnimationStart();
            }
        }
    }

    public C4075e(int i10, float... fArr) {
        this.f20286g = fArr;
        this.f20287h = i10;
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public ObjectAnimator m17506a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat;
        int i10 = this.f20287h;
        if (i10 == 1) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "scaleX", this.f20286g);
        } else {
            objectAnimatorOfFloat = i10 == 2 ? ObjectAnimator.ofFloat(marker, "scaleY", this.f20286g) : null;
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f20285f);
            objectAnimatorOfFloat.setRepeatMode(m17505a());
            objectAnimatorOfFloat.setDuration(this.f20281b);
            Interpolator interpolator = this.f20282c;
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
        Animator animator = this.f20280a;
        if (animator != null) {
            animator.cancel();
            this.f20280a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM17506a = m17506a(marker);
        this.f20280a = objectAnimatorM17506a;
        addAnimationListener(objectAnimatorM17506a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f20283d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.f20281b = j10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f20282c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i10) {
        if (i10 > 0 || i10 == -1) {
            this.f20285f = i10;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i10) {
        this.f20284e = i10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f20280a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: renamed from: a */
    public int m17505a() {
        return this.f20284e;
    }
}
