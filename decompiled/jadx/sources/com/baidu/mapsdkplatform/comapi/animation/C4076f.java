package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Point;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4076f extends BDAnimation {

    /* JADX INFO: renamed from: a */
    private Animator f20289a = null;

    /* JADX INFO: renamed from: b */
    private long f20290b = 0;

    /* JADX INFO: renamed from: c */
    private Interpolator f20291c = null;

    /* JADX INFO: renamed from: d */
    private TypeEvaluator f20292d = null;

    /* JADX INFO: renamed from: e */
    private Animation.AnimationListener f20293e = null;

    /* JADX INFO: renamed from: f */
    private int f20294f = 1;

    /* JADX INFO: renamed from: g */
    private int f20295g = 0;

    /* JADX INFO: renamed from: h */
    private Object[] f20296h;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.f$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4076f.this.f20293e != null) {
                C4076f.this.f20293e.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4076f.this.f20293e != null) {
                C4076f.this.f20293e.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4076f.this.f20293e != null) {
                C4076f.this.f20293e.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4076f.this.f20293e != null) {
                C4076f.this.f20293e.onAnimationStart();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.f$b */
    @TargetApi(11)
    public class b implements TypeEvaluator {
        public b() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f10, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d10 = latLng.longitude;
            double d11 = f10;
            double d12 = d10 + ((latLng2.longitude - d10) * d11);
            double d13 = latLng.latitude;
            return new LatLng(d13 + (d11 * (latLng2.latitude - d13)), d12);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.animation.f$c */
    @TargetApi(11)
    public class c implements TypeEvaluator {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f10, Object obj, Object obj2) {
            Point point = (Point) obj;
            Point point2 = (Point) obj2;
            int i10 = point.x;
            float f11 = i10 + ((point2.x - i10) * f10);
            int i11 = point.y;
            return new Point((int) f11, (int) (i11 + (f10 * (point2.y - i11))));
        }
    }

    public C4076f(LatLng... latLngArr) {
        this.f20296h = latLngArr;
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public ObjectAnimator m17509a(Marker marker) {
        ObjectAnimator objectAnimatorOfObject;
        boolean zIsFixed = marker.isFixed();
        Object[] objArr = this.f20296h;
        if (zIsFixed) {
            if (!(objArr[0] instanceof Point)) {
                throw new ClassCastException("BDMapSDKException: if the marker is fixed on screen, the parameters of Transformation must be android.graphics.Point");
            }
            objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "fixedScreenPosition", new c(), this.f20296h);
        } else {
            if (!(objArr[0] instanceof LatLng)) {
                throw new ClassCastException("BDMapSDKException: if the marker isn't fixed on screen, the parameters of Transformation must be Latlng");
            }
            TypeEvaluator typeEvaluator = this.f20292d;
            objectAnimatorOfObject = typeEvaluator != null ? ObjectAnimator.ofObject(marker, "position", typeEvaluator, objArr) : ObjectAnimator.ofObject(marker, "position", new b(), this.f20296h);
        }
        if (objectAnimatorOfObject != null) {
            objectAnimatorOfObject.setRepeatCount(this.f20295g);
            objectAnimatorOfObject.setRepeatMode(m17508a());
            objectAnimatorOfObject.setDuration(this.f20290b);
            Interpolator interpolator = this.f20291c;
            if (interpolator != null) {
                objectAnimatorOfObject.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfObject;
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
        Animator animator = this.f20289a;
        if (animator != null) {
            animator.cancel();
            this.f20289a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM17509a = m17509a(marker);
        this.f20289a = objectAnimatorM17509a;
        addAnimationListener(objectAnimatorM17509a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f20293e = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i10) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.f20290b = j10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f20291c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i10) {
        if (i10 > 0 || i10 == -1) {
            this.f20295g = i10;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i10) {
        this.f20294f = i10;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
        this.f20292d = typeEvaluator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f20289a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4076f(Point... pointArr) {
        this.f20296h = pointArr;
    }

    /* JADX INFO: renamed from: a */
    public int m17508a() {
        return this.f20294f;
    }
}
