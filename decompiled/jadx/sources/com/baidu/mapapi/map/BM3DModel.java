package com.baidu.mapapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.Bm3DModel;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class BM3DModel extends Overlay {

    /* JADX INFO: renamed from: g */
    String f18093g;

    /* JADX INFO: renamed from: h */
    String f18094h;

    /* JADX INFO: renamed from: i */
    LatLng f18095i;

    /* JADX INFO: renamed from: l */
    float f18098l;

    /* JADX INFO: renamed from: m */
    float f18099m;

    /* JADX INFO: renamed from: n */
    float f18100n;

    /* JADX INFO: renamed from: o */
    float f18101o;

    /* JADX INFO: renamed from: p */
    float f18102p;

    /* JADX INFO: renamed from: q */
    float f18103q;

    /* JADX INFO: renamed from: s */
    boolean f18105s;

    /* JADX INFO: renamed from: t */
    int f18106t;

    /* JADX INFO: renamed from: u */
    int f18107u;

    /* JADX INFO: renamed from: v */
    float f18108v;

    /* JADX INFO: renamed from: w */
    private Bm3DModel f18109w;

    /* JADX INFO: renamed from: x */
    Animation f18110x;

    /* JADX INFO: renamed from: y */
    boolean f18111y;

    /* JADX INFO: renamed from: j */
    float f18096j = 1.0f;

    /* JADX INFO: renamed from: k */
    boolean f18097k = false;

    /* JADX INFO: renamed from: r */
    BM3DModelOptions.BM3DModelType f18104r = BM3DModelOptions.BM3DModelType.BM3DModelTypeObj;

    public BM3DModel() {
        this.type = EnumC4085d.BM3DModel;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        if (TextUtils.isEmpty(this.f18093g)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel modelPath can not be null");
            return null;
        }
        bundle.putString("modelPath", this.f18093g);
        if (TextUtils.isEmpty(this.f18094h)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel mModelName can not be null");
            return null;
        }
        bundle.putString("modelName", this.f18094h);
        LatLng latLng = this.f18095i;
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel mPosition can not be null");
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("modelType", this.f18104r.ordinal());
        bundle.putFloat("scale", this.f18096j);
        bundle.putInt("zoomFixed", this.f18097k ? 1 : 0);
        bundle.putFloat("rotateX", this.f18098l);
        bundle.putFloat("rotateY", this.f18099m);
        bundle.putFloat("rotateZ", this.f18100n);
        bundle.putFloat("offsetX", this.f18101o);
        bundle.putFloat("offsetY", this.f18102p);
        bundle.putFloat("offsetZ", this.f18103q);
        bundle.putInt("animationIndex", this.f18107u);
        bundle.putBoolean("animationIsEnable", this.f18105s);
        bundle.putInt("animationRepeatCount", this.f18106t);
        bundle.putFloat("animationSpeed", this.f18108v);
        bundle.putBoolean("alwaysShowFront", this.f18111y);
        return bundle;
    }

    public void cancelAnimation() {
        if (this.f18110x == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18110x.bmAnimation.cancel();
        this.f18760f.m40484b();
    }

    public int getAnimationIndex() {
        return this.f18107u;
    }

    public int getAnimationRepeatCount() {
        return this.f18106t;
    }

    public float getAnimationSpeed() {
        return this.f18108v;
    }

    public BM3DModelOptions.BM3DModelType getBM3DModelType() {
        return this.f18104r;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem getDrawItem() {
        return this.f18109w;
    }

    public String getModelName() {
        return this.f18094h;
    }

    public String getModelPath() {
        return this.f18093g;
    }

    public float getOffsetX() {
        return this.f18101o;
    }

    public float getOffsetY() {
        return this.f18102p;
    }

    public float getOffsetZ() {
        return this.f18103q;
    }

    public LatLng getPosition() {
        return this.f18095i;
    }

    public float getRotateX() {
        return this.f18098l;
    }

    public float getRotateY() {
        return this.f18099m;
    }

    public float getRotateZ() {
        return this.f18100n;
    }

    public float getScale() {
        return this.f18096j;
    }

    public boolean isSkeletonAnimationEnable() {
        return this.f18105s;
    }

    public boolean isZoomFixed() {
        return this.f18097k;
    }

    public void pauseAnimation() {
        if (this.f18110x == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18110x.bmAnimation.pause();
        this.f18760f.m40484b();
    }

    public void resumeAnimation() {
        if (this.f18110x == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18110x.bmAnimation.resume();
        this.f18760f.m40484b();
    }

    public void setAnimation(Animation animation) {
        BmAnimation bmAnimation;
        if (animation == null) {
            return;
        }
        this.f18110x = animation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.f18110x.bmAnimation) == null) {
            return;
        }
        this.f18109w.m40446a(bmAnimation);
        this.f18760f.m40484b();
    }

    public void setAnimationIndex(int i10) {
        this.f18107u = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40369e(i10);
        this.f18760f.m40484b();
    }

    public void setAnimationRepeatCount(int i10) {
        this.f18106t = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40371f(i10);
        this.f18760f.m40484b();
    }

    public void setAnimationSpeed(float f10) {
        this.f18108v = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40365b(f10);
        this.f18760f.m40484b();
    }

    public void setBM3DModelType(BM3DModelOptions.BM3DModelType bM3DModelType) {
        this.f18104r = bM3DModelType;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40363a(this.f18093g, this.f18094h, this.f18104r.getType());
        this.f18760f.m40484b();
    }

    public void setModelName(String str) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel modelName can not be null");
            return;
        }
        this.f18094h = str;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40363a(this.f18093g, this.f18094h, this.f18104r.getType());
        this.f18760f.m40484b();
    }

    public void setModelPath(String str) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel modelPath can not be null");
            return;
        }
        this.f18093g = str;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40363a(this.f18093g, this.f18094h, this.f18104r.getType());
        this.f18760f.m40484b();
    }

    public void setOffset(float f10, float f11, float f12) {
        this.f18101o = f10;
        this.f18102p = f11;
        this.f18103q = f12;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40360a(this.f18101o, this.f18102p, this.f18103q);
        this.f18760f.m40484b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel position can not be null");
            return;
        }
        this.f18095i = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18109w == null || this.f18760f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18095i);
            this.f18109w.m40362a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f18760f.m40484b();
        }
    }

    public void setRotate(float f10, float f11, float f12) {
        this.f18098l = f10;
        this.f18099m = f11;
        this.f18100n = f12;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40361a(this.f18098l, this.f18099m, this.f18100n);
        this.f18760f.m40484b();
    }

    public void setScale(float f10) {
        this.f18096j = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40366c(this.f18096j);
        this.f18760f.m40484b();
    }

    public void setSkeletonAnimationEnable(boolean z10) {
        this.f18105s = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40368d(this.f18105s);
        this.f18760f.m40484b();
    }

    public void setZoomFixed(boolean z10) {
        this.f18097k = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f18109w;
        if (bm3DModel == null || this.f18760f == null) {
            return;
        }
        bm3DModel.m40370e(!this.f18097k);
        this.f18760f.m40484b();
    }

    public void startAnimation() {
        if (this.f18110x == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18110x.bmAnimation.start();
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        Bm3DModel bm3DModel = new Bm3DModel();
        this.f18109w = bm3DModel;
        bm3DModel.m40359a(this);
        setDrawItem(this.f18109w);
        super.toDrawItem();
        this.f18109w.m40363a(this.f18093g, this.f18094h, this.f18104r.getType());
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18095i);
        this.f18109w.m40362a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        this.f18109w.m40370e(!this.f18097k);
        this.f18109w.m40366c(this.f18096j);
        this.f18109w.m40361a(this.f18098l, this.f18099m, this.f18100n);
        this.f18109w.m40360a(this.f18101o, this.f18102p, this.f18103q);
        this.f18109w.m40368d(this.f18105s);
        this.f18109w.m40365b(this.f18108v);
        this.f18109w.m40371f(this.f18106t);
        this.f18109w.m40369e(this.f18107u);
        this.f18109w.m40367c(this.f18111y);
        return this.f18109w;
    }
}
