package com.baidu.p055ar.baidumap;

import android.opengl.EGLContext;
import com.baidu.p055ar.obr.OBRConfig;

/* JADX INFO: loaded from: classes.dex */
public class MapDuMixParams {

    /* JADX INFO: renamed from: bd */
    private boolean f14212bd = false;

    /* JADX INFO: renamed from: be */
    private EGLContext f14213be = null;

    /* JADX INFO: renamed from: bp */
    private OBRConfig f14214bp = null;
    private int height;

    /* JADX INFO: renamed from: lT */
    private String f14215lT;

    /* JADX INFO: renamed from: lU */
    private double[] f14216lU;
    private String mBuildingId;
    private int width;

    public String getBuildingId() {
        return this.mBuildingId;
    }

    public String getCuid() {
        return this.f14215lT;
    }

    public int getHeight() {
        return this.height;
    }

    public double[] getInitGPSInfo() {
        return this.f14216lU;
    }

    public OBRConfig getOBRConfig() {
        return this.f14214bp;
    }

    public EGLContext getShareContext() {
        return this.f14213be;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isUseTextureIO() {
        return this.f14212bd;
    }

    public void setBuildingId(String str) {
        this.mBuildingId = str;
    }

    public void setCuid(String str) {
        this.f14215lT = str;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setInitGPSInfo(double[] dArr) {
        this.f14216lU = dArr;
    }

    public void setOBRConfig(OBRConfig oBRConfig) {
        this.f14214bp = oBRConfig;
    }

    public void setShareContext(EGLContext eGLContext) {
        this.f14213be = eGLContext;
    }

    public void setUseTextureIO(boolean z10) {
        this.f14212bd = z10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
