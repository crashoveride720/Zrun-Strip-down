package com.baidu.p055ar.face.algo;

/* JADX INFO: loaded from: classes.dex */
public class FaceAlgoData {
    FaceAlgoConfig mAlgoConfig;
    FaceFrame mFaceFrame;

    public FaceAlgoConfig getAlgoConfig() {
        return this.mAlgoConfig;
    }

    public FaceFrame getFaceFrame() {
        return this.mFaceFrame;
    }

    public void setAlgoConfig(FaceAlgoConfig faceAlgoConfig) {
        this.mAlgoConfig = faceAlgoConfig;
    }

    public void setFaceFrame(FaceFrame faceFrame) {
        this.mFaceFrame = faceFrame;
    }
}
