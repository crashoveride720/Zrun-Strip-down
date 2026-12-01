package com.baidu.p055ar;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes.dex */
public class DuMixSource {

    /* JADX INFO: renamed from: bZ */
    private String f13774bZ;

    /* JADX INFO: renamed from: ca */
    private String f13775ca;

    /* JADX INFO: renamed from: cb */
    private SurfaceTexture f13776cb;

    /* JADX INFO: renamed from: cc */
    private int f13777cc;

    /* JADX INFO: renamed from: cd */
    private int f13778cd;

    /* JADX INFO: renamed from: ce */
    private boolean f13779ce;

    /* JADX INFO: renamed from: cf */
    private BusinessType f13780cf;
    private int mArType;
    private boolean mFrontCamera;
    private double[] mGPSInfo;
    private String mResFilePath;

    public DuMixSource(DuMixSource duMixSource) {
        this.mArType = -1;
        this.mResFilePath = "";
        this.mFrontCamera = false;
        this.f13777cc = 0;
        this.f13778cd = 0;
        this.f13779ce = true;
        this.f13780cf = BusinessType.CAMEXP;
        this.f13774bZ = duMixSource.getArKey();
        this.mArType = duMixSource.getArType();
        this.mResFilePath = duMixSource.getResFilePath();
        this.f13776cb = duMixSource.getCameraSource();
        this.f13777cc = duMixSource.getSourceWidth();
        this.f13778cd = duMixSource.getSourceHeight();
        this.mGPSInfo = duMixSource.getGPSInfo();
        this.f13779ce = duMixSource.isNeedDrawBackground();
        this.f13780cf = duMixSource.f13780cf;
    }

    public String getArKey() {
        return this.f13774bZ;
    }

    public int getArType() {
        return this.mArType;
    }

    public String getBaiduMapCuid() {
        return this.f13775ca;
    }

    public BusinessType getBusinessType() {
        return this.f13780cf;
    }

    public SurfaceTexture getCameraSource() {
        return this.f13776cb;
    }

    public double[] getGPSInfo() {
        return this.mGPSInfo;
    }

    public String getResFilePath() {
        return this.mResFilePath;
    }

    public int getSourceHeight() {
        return this.f13778cd;
    }

    public int getSourceWidth() {
        return this.f13777cc;
    }

    public boolean isFrontCamera() {
        return this.mFrontCamera;
    }

    public boolean isNeedDrawBackground() {
        return this.f13779ce;
    }

    public void setArKey(String str) {
        this.f13774bZ = str;
    }

    public void setArType(int i10) {
        this.mArType = i10;
    }

    public void setBaiduMapCuid(String str) {
        this.f13775ca = str;
    }

    public void setCameraSource(SurfaceTexture surfaceTexture) {
        this.f13776cb = surfaceTexture;
    }

    public void setFrontCamera(boolean z10) {
        this.mFrontCamera = z10;
    }

    public void setGPSInfo(double[] dArr) {
        this.mGPSInfo = dArr;
    }

    public void setNeedDrawBackground(boolean z10) {
        this.f13779ce = z10;
    }

    public void setResFilePath(String str) {
        this.mResFilePath = str;
    }

    public void setSourceHeight(int i10) {
        this.f13778cd = i10;
    }

    public void setSourceWidth(int i10) {
        this.f13777cc = i10;
    }

    public DuMixSource(SurfaceTexture surfaceTexture, int i10, int i11, BusinessType businessType) {
        this.mArType = -1;
        this.mResFilePath = "";
        this.mFrontCamera = false;
        this.f13777cc = 0;
        this.f13778cd = 0;
        this.f13779ce = true;
        BusinessType businessType2 = BusinessType.NPC;
        this.f13776cb = surfaceTexture;
        this.f13777cc = i10;
        this.f13778cd = i11;
        this.f13780cf = businessType;
    }

    public DuMixSource(SurfaceTexture surfaceTexture, int i10, int i11) {
        this(surfaceTexture, i10, i11, BusinessType.CAMEXP);
    }
}
