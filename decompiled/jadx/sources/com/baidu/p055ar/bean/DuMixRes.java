package com.baidu.p055ar.bean;

/* JADX INFO: loaded from: classes.dex */
public class DuMixRes {
    public static final String JSON_AR_TYPE = "arType";
    public static final String JSON_CONTAIN_MUSIC = "containMusic";
    public static final String JSON_SUPPORT_FRONT_CAMERA = "supportFrontCamera";
    private int mArType = 0;
    private boolean mSupportFrontCamera = false;
    private boolean mContainMusic = false;

    public int getArType() {
        return this.mArType;
    }

    public boolean isContainMusic() {
        return this.mContainMusic;
    }

    public boolean isSupportFrontCamera() {
        return this.mSupportFrontCamera;
    }

    public void setArType(int i10) {
        this.mArType = i10;
    }

    public void setContainMusic(boolean z10) {
        this.mContainMusic = z10;
    }

    public void setSupportFrontCamera(boolean z10) {
        this.mSupportFrontCamera = z10;
    }
}
