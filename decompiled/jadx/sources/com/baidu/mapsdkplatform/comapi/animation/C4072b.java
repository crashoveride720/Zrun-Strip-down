package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.AlphaAnimation;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.animation.RotateAnimation;
import com.baidu.mapapi.animation.ScaleAnimation;
import com.baidu.mapapi.animation.SingleScaleAnimation;
import com.baidu.mapapi.animation.Transformation;
import com.baidu.mapapi.map.Marker;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4072b extends BDAnimation {

    /* JADX INFO: renamed from: a */
    private Animator f20257a = null;

    /* JADX INFO: renamed from: b */
    private long f20258b = 0;

    /* JADX INFO: renamed from: c */
    private Interpolator f20259c = null;

    /* JADX INFO: renamed from: d */
    private Animation.AnimationListener f20260d = null;

    /* JADX INFO: renamed from: e */
    private int f20261e = 0;

    /* JADX INFO: renamed from: f */
    private ArrayList<Animation> f20262f = new ArrayList<>();

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.b$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4072b.this.f20260d != null) {
                C4072b.this.f20260d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4072b.this.f20260d != null) {
                C4072b.this.f20260d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4072b.this.f20260d != null) {
                C4072b.this.f20260d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4072b.this.f20260d != null) {
                C4072b.this.f20260d.onAnimationStart();
            }
        }
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    private ObjectAnimator m17495a(Marker marker, Animation animation) {
        if (animation instanceof AlphaAnimation) {
            return ((C4071a) animation.bdAnimation).m17494a(marker);
        }
        if (animation instanceof RotateAnimation) {
            return ((C4073c) animation.bdAnimation).m17500a(marker);
        }
        if (animation instanceof Transformation) {
            return ((C4076f) animation.bdAnimation).m17509a(marker);
        }
        if (animation instanceof ScaleAnimation) {
            return ((C4074d) animation.bdAnimation).m17503a(marker);
        }
        if (animation instanceof SingleScaleAnimation) {
            return ((C4075e) animation.bdAnimation).m17506a(marker);
        }
        return null;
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
        Animator animator = this.f20257a;
        if (animator != null) {
            animator.cancel();
            this.f20257a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM17495a;
        this.f20257a = new AnimatorSet();
        ArrayList<Animation> arrayList = this.f20262f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.clear();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Animation animation2 = arrayList.get(i10);
            if (animation2 != null && (objectAnimatorM17495a = m17495a(marker, animation2)) != null) {
                arrayList2.add(objectAnimatorM17495a);
            }
        }
        long j10 = this.f20258b;
        if (j10 != 0) {
            this.f20257a.setDuration(j10);
        }
        Interpolator interpolator = this.f20259c;
        if (interpolator != null) {
            this.f20257a.setInterpolator(interpolator);
        }
        if (arrayList2.size() != 0) {
            int i11 = this.f20261e;
            if (i11 == 0) {
                ((AnimatorSet) this.f20257a).playTogether(arrayList2);
            } else if (i11 == 1) {
                ((AnimatorSet) this.f20257a).playSequentially(arrayList2);
            }
        }
        addAnimationListener(this.f20257a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f20260d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i10) {
        this.f20261e = i10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.f20258b = j10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f20259c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f20257a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: renamed from: a */
    public void m17497a(Animation animation) {
        if (this.f20262f.contains(animation)) {
            return;
        }
        this.f20262f.add(animation);
    }
}
