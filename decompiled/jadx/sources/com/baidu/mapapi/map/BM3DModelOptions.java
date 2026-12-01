package com.baidu.mapapi.map;

import android.text.TextUtils;
import com.baidu.mapapi.model.LatLng;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class BM3DModelOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private String f18112a;

    /* JADX INFO: renamed from: b */
    private String f18113b;

    /* JADX INFO: renamed from: c */
    private LatLng f18114c;

    /* JADX INFO: renamed from: f */
    private float f18117f;

    /* JADX INFO: renamed from: g */
    private float f18118g;

    /* JADX INFO: renamed from: h */
    private float f18119h;

    /* JADX INFO: renamed from: i */
    private float f18120i;

    /* JADX INFO: renamed from: j */
    private float f18121j;

    /* JADX INFO: renamed from: k */
    private float f18122k;

    /* JADX INFO: renamed from: l */
    private boolean f18123l;

    /* JADX INFO: renamed from: q */
    private int f18128q;

    /* JADX INFO: renamed from: d */
    private float f18115d = 1.0f;

    /* JADX INFO: renamed from: e */
    private boolean f18116e = false;

    /* JADX INFO: renamed from: m */
    private boolean f18124m = true;
    public ModelYawAxis yawAxis = ModelYawAxis.Z;

    /* JADX INFO: renamed from: n */
    private BM3DModelType f18125n = BM3DModelType.BM3DModelTypeObj;

    /* JADX INFO: renamed from: o */
    private boolean f18126o = false;

    /* JADX INFO: renamed from: p */
    private int f18127p = 0;

    /* JADX INFO: renamed from: r */
    private float f18129r = 1.0f;

    public enum BM3DModelType {
        BM3DModelTypeObj(0),
        BM3DModelTypeglTF(2);


        /* JADX INFO: renamed from: b */
        private final int f18131b;

        BM3DModelType(int i10) {
            this.f18131b = i10;
        }

        public int getType() {
            return this.f18131b;
        }
    }

    public enum ModelYawAxis {
        Z,
        X,
        Y
    }

    public BM3DModelOptions animationIndex(int i10) {
        this.f18128q = i10;
        return this;
    }

    public BM3DModelOptions animationRepeatCount(int i10) {
        this.f18127p = i10;
        return this;
    }

    public BM3DModelOptions animationSpeed(float f10) {
        this.f18129r = f10;
        return this;
    }

    public int getAnimationIndex() {
        return this.f18128q;
    }

    public int getAnimationRepeatCount() {
        return this.f18127p;
    }

    public float getAnimationSpeed() {
        return this.f18129r;
    }

    public BM3DModelType getBM3DModelType() {
        return this.f18125n;
    }

    public String getModelName() {
        return this.f18113b;
    }

    public String getModelPath() {
        return this.f18112a;
    }

    public float getOffsetX() {
        return this.f18120i;
    }

    public float getOffsetY() {
        return this.f18121j;
    }

    public float getOffsetZ() {
        return this.f18122k;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        BM3DModel bM3DModel = new BM3DModel();
        if (TextUtils.isEmpty(this.f18112a)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel modelPath can not be null");
            return null;
        }
        bM3DModel.f18093g = this.f18112a;
        if (TextUtils.isEmpty(this.f18113b)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel mModelName can not be null");
            return null;
        }
        bM3DModel.f18094h = this.f18113b;
        LatLng latLng = this.f18114c;
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel mPosition can not be null");
            return null;
        }
        bM3DModel.f18095i = latLng;
        bM3DModel.f18096j = this.f18115d;
        bM3DModel.f18097k = this.f18116e;
        bM3DModel.f18098l = this.f18117f;
        bM3DModel.f18099m = this.f18118g;
        bM3DModel.f18100n = this.f18119h;
        bM3DModel.f18101o = this.f18120i;
        bM3DModel.f18102p = this.f18121j;
        bM3DModel.f18103q = this.f18122k;
        bM3DModel.f18758d = this.f18124m;
        bM3DModel.f18104r = this.f18125n;
        bM3DModel.f18107u = this.f18128q;
        bM3DModel.f18105s = this.f18126o;
        bM3DModel.f18106t = this.f18127p;
        bM3DModel.f18108v = this.f18129r;
        bM3DModel.f18111y = this.f18123l;
        return bM3DModel;
    }

    public LatLng getPosition() {
        return this.f18114c;
    }

    public float getRotateX() {
        return this.f18117f;
    }

    public float getRotateY() {
        return this.f18118g;
    }

    public float getRotateZ() {
        return this.f18119h;
    }

    public float getScale() {
        return this.f18115d;
    }

    public int getYawAxis() {
        return this.yawAxis.ordinal();
    }

    public boolean isSkeletonAnimationEnable() {
        return this.f18126o;
    }

    public boolean isVisible() {
        return this.f18124m;
    }

    public boolean isZoomFixed() {
        return this.f18116e;
    }

    public boolean ismAlwaysShow() {
        return this.f18123l;
    }

    public BM3DModelOptions setAlwaysShow(boolean z10) {
        this.f18123l = z10;
        return this;
    }

    public BM3DModelOptions setBM3DModelType(BM3DModelType bM3DModelType) {
        this.f18125n = bM3DModelType;
        return this;
    }

    public BM3DModelOptions setModelName(String str) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel modelName can not be null");
            return null;
        }
        this.f18113b = str;
        return this;
    }

    public BM3DModelOptions setModelPath(String str) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("BDMapSDKException: BM3DModel modelPath can not be null");
            return null;
        }
        this.f18112a = str;
        return this;
    }

    public BM3DModelOptions setOffset(float f10, float f11, float f12) {
        this.f18120i = f10;
        this.f18121j = f11;
        this.f18122k = f12;
        return this;
    }

    public BM3DModelOptions setPosition(LatLng latLng) {
        if (latLng != null) {
            this.f18114c = latLng;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: BM3DModel position can not be null");
        return null;
    }

    public BM3DModelOptions setRotate(float f10, float f11, float f12) {
        this.f18117f = f10;
        this.f18118g = f11;
        this.f18119h = f12;
        return this;
    }

    public BM3DModelOptions setScale(float f10) {
        this.f18115d = f10;
        return this;
    }

    public BM3DModelOptions setSkeletonAnimationEnable(boolean z10) {
        this.f18126o = z10;
        return this;
    }

    public BM3DModelOptions setYawAxis(ModelYawAxis modelYawAxis) {
        this.yawAxis = modelYawAxis;
        return this;
    }

    public BM3DModelOptions setZoomFixed(boolean z10) {
        this.f18116e = z10;
        return this;
    }

    public BM3DModelOptions visible(boolean z10) {
        this.f18124m = z10;
        return this;
    }
}
