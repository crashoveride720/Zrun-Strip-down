package com.baidu.mapapi.animation;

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
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapapi.map.TrackAnimationUpdateListener;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.AbstractC7590a;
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
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TrackAnimation extends Animation {

    /* JADX INFO: renamed from: com.baidu.mapapi.animation.TrackAnimation$a */
    public class C3758a implements BmTrackAnimation.InterfaceC7589a {
        public C3758a() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation.InterfaceC7589a
        /* JADX INFO: renamed from: a */
        public void mo16505a(C7591b c7591b, float f10, float f11) {
            if (((BmTrackAnimation) TrackAnimation.this.bmAnimation).trackAnimationUpdateListener != null) {
                ((BmTrackAnimation) TrackAnimation.this.bmAnimation).trackAnimationUpdateListener.onTrackUpdate(CoordUtil.mc2ll(new GeoPoint(c7591b.f36628b, c7591b.f36627a)), f10, f11);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.animation.TrackAnimation$b */
    public class C3759b implements BmAnimation.InterfaceC7588a {
        public C3759b() {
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

    public TrackAnimation(List<LatLng> list) {
        if (list == null || list.isEmpty()) {
            C3582i.m15514a("BDMapSDKException: the trackPath is null");
            throw null;
        }
        if (!OverlayUtil.isOverlayUpgrade()) {
            C3582i.m15514a("BDMapSDKException: TrackAnimation must be used in Overlay2.0");
            throw null;
        }
        this.bmAnimation = new BmTrackAnimation();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(i10));
            arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        BmGeoElement bmGeoElement = new BmGeoElement();
        bmGeoElement.m40460a(arrayList);
        ((BmTrackAnimation) this.bmAnimation).setTrackPath(bmGeoElement);
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void cancel() {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.bmAnimation.cancel();
        }
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        BmAnimation bmAnimation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.bmAnimation) == null) {
            return;
        }
        bmAnimation.setAnimationListener(animationListener);
        this.bmAnimation.setAnimationListener(new C3759b());
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setDuration(long j10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.bmAnimation.setDuration(j10);
        }
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        AbstractC7590a bmAnticipateOvershootInterpolator;
        if (OverlayUtil.isOverlayUpgrade()) {
            if (interpolator instanceof LinearInterpolator) {
                bmAnticipateOvershootInterpolator = new BmLinearInterpolator();
            } else if (interpolator instanceof CycleInterpolator) {
                bmAnticipateOvershootInterpolator = new BmCycleInterpolator();
            } else if (interpolator instanceof BounceInterpolator) {
                bmAnticipateOvershootInterpolator = new BmBounceInterpolator();
            } else if (interpolator instanceof DecelerateInterpolator) {
                bmAnticipateOvershootInterpolator = new BmDecelerateInterpolator();
            } else if (interpolator instanceof OvershootInterpolator) {
                bmAnticipateOvershootInterpolator = new BmOvershootInterpolator();
            } else if (interpolator instanceof AccelerateInterpolator) {
                bmAnticipateOvershootInterpolator = new BmAccelerateInterpolator();
            } else if (interpolator instanceof AccelerateDecelerateInterpolator) {
                bmAnticipateOvershootInterpolator = new BmAccelerateDecelerateInterpolator();
            } else if (interpolator instanceof AnticipateInterpolator) {
                bmAnticipateOvershootInterpolator = new BmAnticipateInterpolator();
            } else {
                bmAnticipateOvershootInterpolator = interpolator instanceof AnticipateOvershootInterpolator ? new BmAnticipateOvershootInterpolator() : null;
            }
            if (bmAnticipateOvershootInterpolator != null) {
                this.bmAnimation.setInterpolator(bmAnticipateOvershootInterpolator);
            }
        }
    }

    public void setRepeatDelay(long j10) {
        BmAnimation bmAnimation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.bmAnimation) == null) {
            return;
        }
        bmAnimation.setRepeatDelay(j10);
    }

    public void setStartDelay(long j10) {
        BmAnimation bmAnimation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.bmAnimation) == null) {
            return;
        }
        bmAnimation.setStartDelay(j10);
    }

    public void setTrackLine(Overlay overlay) {
        if (overlay != null && OverlayUtil.isOverlayUpgrade()) {
            ((BmTrackAnimation) this.bmAnimation).setTrackLine(overlay.getDrawItem());
        }
    }

    public void setTrackPath(List<LatLng> list) {
        if (!OverlayUtil.isOverlayUpgrade() || list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(i10));
            arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        BmGeoElement bmGeoElement = new BmGeoElement();
        bmGeoElement.m40460a(arrayList);
        ((BmTrackAnimation) this.bmAnimation).setTrackPath(bmGeoElement);
    }

    public void setTrackPos(LatLng latLng, LatLng latLng2) {
        if (OverlayUtil.isOverlayUpgrade()) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
            ((BmTrackAnimation) this.bmAnimation).setTrackPos(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()), new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
        }
    }

    public void setTrackPosRadio(float f10, float f11) {
        if (OverlayUtil.isOverlayUpgrade()) {
            ((BmTrackAnimation) this.bmAnimation).setTrackPosRadio(f10, f11);
        }
    }

    public void setTrackUpdateListener(TrackAnimationUpdateListener trackAnimationUpdateListener) {
        if (OverlayUtil.isOverlayUpgrade()) {
            ((BmTrackAnimation) this.bmAnimation).setTrackAnimationUpdateListener(trackAnimationUpdateListener);
            ((BmTrackAnimation) this.bmAnimation).setTrackUpdateListener(new C3758a());
        }
    }

    public void setTrackPosRadio(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            ((BmTrackAnimation) this.bmAnimation).setTrackPosRadio(f10);
        }
    }

    public void setTrackPos(LatLng latLng) {
        if (OverlayUtil.isOverlayUpgrade()) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            ((BmTrackAnimation) this.bmAnimation).setTrackPos(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
    }
}
