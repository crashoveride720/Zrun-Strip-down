package com.baidu.mapapi.animation;

import android.graphics.Point;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.animation.C4076f;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.BmAccelerateDecelerateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmAccelerateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmAnticipateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmAnticipateOvershootInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmBounceInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmCycleInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmDecelerateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmLinearInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmOvershootInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmTranslateAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class Transformation extends Animation {

    /* JADX INFO: renamed from: d */
    private LatLng[] f17958d;

    /* JADX INFO: renamed from: com.baidu.mapapi.animation.Transformation$a */
    public class C3760a implements BmAnimation.InterfaceC7588a {
        public C3760a() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC7588a
        /* JADX INFO: renamed from: a */
        public void mo16502a(BmAnimation bmAnimation) {
            Animation.AnimationListener animationListener;
            if (bmAnimation == null || (animationListener = bmAnimation.animationListener) == null) {
                return;
            }
            animationListener.onAnimationStart();
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC7588a
        /* JADX INFO: renamed from: b */
        public void mo16503b(BmAnimation bmAnimation) {
            Animation.AnimationListener animationListener;
            if (bmAnimation == null || (animationListener = bmAnimation.animationListener) == null) {
                return;
            }
            animationListener.onAnimationEnd();
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC7588a
        /* JADX INFO: renamed from: c */
        public void mo16504c(BmAnimation bmAnimation) {
            Animation.AnimationListener animationListener;
            if (bmAnimation == null || (animationListener = bmAnimation.animationListener) == null) {
                return;
            }
            animationListener.onAnimationRepeat();
        }
    }

    public Transformation(LatLng... latLngArr) {
        if (latLngArr == null || latLngArr.length == 0) {
            C3582i.m15514a("BDMapSDKException: the latlngs is null");
            throw null;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngArr[0]);
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngArr[latLngArr.length - 1]);
            this.bmAnimation = new BmTranslateAnimation(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()), new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
        } else {
            this.bdAnimation = new C4076f(latLngArr);
        }
        this.f17958d = latLngArr;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void cancel() {
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.bdAnimation.cancelAnimation();
            return;
        }
        BmAnimation bmAnimation = this.bmAnimation;
        if (bmAnimation == null) {
            return;
        }
        bmAnimation.cancel();
    }

    @Override // com.baidu.mapapi.animation.Animation
    public long getDuration() {
        return this.f17943c;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public int getRepeatCount() {
        return this.f17942b;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public Animation.RepeatMode getRepeatMode() {
        return this.f17941a;
    }

    public LatLng[] getValues() {
        return this.f17958d;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.bdAnimation.setAnimationListener(animationListener);
            return;
        }
        BmAnimation bmAnimation = this.bmAnimation;
        if (bmAnimation == null) {
            return;
        }
        bmAnimation.setAnimationListener(animationListener);
        this.bmAnimation.setAnimationListener(new C3760a());
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setDuration(long j10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            BmAnimation bmAnimation = this.bmAnimation;
            if (bmAnimation == null) {
                return;
            } else {
                bmAnimation.setDuration(j10);
            }
        } else {
            this.bdAnimation.setDuration(j10);
        }
        this.f17943c = j10;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.bdAnimation.setInterpolator(interpolator);
            return;
        }
        if (this.bmAnimation == null) {
            return;
        }
        if (interpolator instanceof LinearInterpolator) {
            this.bmAnimation.setInterpolator(new BmLinearInterpolator());
            return;
        }
        if (interpolator instanceof CycleInterpolator) {
            this.bmAnimation.setInterpolator(new BmCycleInterpolator());
            return;
        }
        if (interpolator instanceof BounceInterpolator) {
            this.bmAnimation.setInterpolator(new BmBounceInterpolator());
            return;
        }
        if (interpolator instanceof DecelerateInterpolator) {
            this.bmAnimation.setInterpolator(new BmDecelerateInterpolator());
            return;
        }
        if (interpolator instanceof OvershootInterpolator) {
            this.bmAnimation.setInterpolator(new BmOvershootInterpolator());
            return;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            this.bmAnimation.setInterpolator(new BmAccelerateInterpolator());
            return;
        }
        if (interpolator instanceof AccelerateDecelerateInterpolator) {
            this.bmAnimation.setInterpolator(new BmAccelerateDecelerateInterpolator());
        } else if (interpolator instanceof AnticipateInterpolator) {
            this.bmAnimation.setInterpolator(new BmAnticipateInterpolator());
        } else if (interpolator instanceof AnticipateOvershootInterpolator) {
            this.bmAnimation.setInterpolator(new BmAnticipateOvershootInterpolator());
        }
    }

    public void setRepeatCount(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            BmAnimation bmAnimation = this.bmAnimation;
            if (bmAnimation == null) {
                return;
            } else {
                bmAnimation.setRepeatCount(i10);
            }
        } else {
            this.bdAnimation.setRepeatCount(i10);
        }
        this.f17942b = i10;
    }

    public void setRepeatDelay(long j10) {
        BmAnimation bmAnimation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.bmAnimation) == null) {
            return;
        }
        bmAnimation.setRepeatDelay(j10);
    }

    public void setRepeatMode(Animation.RepeatMode repeatMode) {
        if (OverlayUtil.isOverlayUpgrade()) {
            BmAnimation bmAnimation = this.bmAnimation;
            if (bmAnimation == null) {
                return;
            } else {
                bmAnimation.setRepeatMode(repeatMode.ordinal());
            }
        } else if (repeatMode == Animation.RepeatMode.RESTART) {
            this.bdAnimation.setRepeatMode(1);
        } else if (repeatMode == Animation.RepeatMode.REVERSE) {
            this.bdAnimation.setRepeatMode(2);
        }
        this.f17941a = repeatMode;
    }

    public void setStartDelay(long j10) {
        BmAnimation bmAnimation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.bmAnimation) == null) {
            return;
        }
        bmAnimation.setStartDelay(j10);
    }

    public Transformation(Point... pointArr) {
        if (pointArr != null && pointArr.length != 0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                Point point = pointArr[0];
                this.bmAnimation = new BmTranslateAnimation(new C7591b(point.x, point.y), new C7591b(pointArr[pointArr.length - 1].x, pointArr[pointArr.length - 1].y));
                return;
            } else {
                this.bdAnimation = new C4076f(pointArr);
                return;
            }
        }
        C3582i.m15514a("BDMapSDKException: the points is null");
        throw null;
    }
}
