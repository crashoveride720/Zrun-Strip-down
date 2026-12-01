package com.baidu.p055ar.face.algo;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class FaceAlgoConfig implements Parcelable {
    public static final Parcelable.Creator<FaceAlgoConfig> CREATOR = new Parcelable.Creator<FaceAlgoConfig>() { // from class: com.baidu.ar.face.algo.FaceAlgoConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FaceAlgoConfig createFromParcel(Parcel parcel) {
            return new FaceAlgoConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FaceAlgoConfig[] newArray(int i10) {
            return new FaceAlgoConfig[i10];
        }
    };
    boolean autoCalibrate;
    boolean debug;
    float eyeCloseProbThreshold;
    int failureThreshold;
    boolean forceLost;
    boolean isAnimojiMode;
    int maxTrackingFace;
    float minDetectionWidth;
    boolean mirror;
    boolean needExpression;
    boolean needHeadPose;
    boolean needRefineEyes;
    boolean needRefineIris;
    boolean needRefineMouth;
    boolean needSkeleton;
    boolean needTriggers;
    int runningMode;
    float trackingMouthSmoothAlpha;
    float trackingMouthThreshold;
    int trackingQuality;
    int trackingRotation;
    float trackingSmoothAlpha;
    float trackingSmoothThreshold;

    public FaceAlgoConfig(Parcel parcel) {
        this.runningMode = 0;
        this.maxTrackingFace = 1;
        this.trackingRotation = -1;
        this.failureThreshold = 5;
        this.minDetectionWidth = 100.0f;
        this.trackingSmoothAlpha = 0.1f;
        this.trackingSmoothThreshold = 1.0f;
        this.trackingMouthThreshold = -1.0f;
        this.trackingMouthSmoothAlpha = 0.0075f;
        this.eyeCloseProbThreshold = -1.0f;
        this.mirror = true;
        this.isAnimojiMode = false;
        this.needRefineEyes = false;
        this.needRefineIris = false;
        this.needHeadPose = true;
        this.needSkeleton = true;
        this.needTriggers = true;
        this.forceLost = false;
        this.needRefineMouth = false;
        this.needExpression = false;
        this.debug = false;
        this.runningMode = parcel.readInt();
        this.maxTrackingFace = parcel.readInt();
        this.trackingRotation = parcel.readInt();
        this.failureThreshold = parcel.readInt();
        this.minDetectionWidth = parcel.readFloat();
        this.trackingSmoothAlpha = parcel.readFloat();
        this.trackingSmoothThreshold = parcel.readFloat();
        this.trackingMouthThreshold = parcel.readFloat();
        this.trackingMouthSmoothAlpha = parcel.readFloat();
        this.eyeCloseProbThreshold = parcel.readFloat();
        this.mirror = parcel.readByte() != 0;
        this.isAnimojiMode = parcel.readByte() != 0;
        this.needRefineEyes = parcel.readByte() != 0;
        this.needRefineIris = parcel.readByte() != 0;
        this.needRefineMouth = parcel.readByte() != 0;
        this.needHeadPose = parcel.readByte() != 0;
        this.needSkeleton = parcel.readByte() != 0;
        this.needTriggers = parcel.readByte() != 0;
        this.needExpression = parcel.readByte() != 0;
        this.forceLost = parcel.readByte() != 0;
        this.debug = parcel.readByte() != 0;
    }

    public FaceAlgoConfig cloneInstance() {
        FaceAlgoConfig faceAlgoConfig = new FaceAlgoConfig(this.trackingRotation, this.failureThreshold, this.trackingSmoothAlpha, this.trackingSmoothThreshold);
        faceAlgoConfig.setAnimateRunningMode(this.needHeadPose, this.needSkeleton, this.needTriggers);
        faceAlgoConfig.setAutoCalibrate(this.autoCalibrate);
        faceAlgoConfig.setRunningMode(this.runningMode);
        faceAlgoConfig.setMirror(this.mirror);
        faceAlgoConfig.setIsAnimojiMode(this.isAnimojiMode);
        faceAlgoConfig.setMaxTrackingFace(this.maxTrackingFace);
        faceAlgoConfig.setNeedRefineEyes(this.needRefineEyes);
        faceAlgoConfig.setForceLost(this.forceLost);
        faceAlgoConfig.setNeedRefineMouth(this.needRefineMouth);
        faceAlgoConfig.setNeedExpression(this.needExpression);
        faceAlgoConfig.setTrackingMouthThreshold(this.trackingMouthThreshold);
        faceAlgoConfig.setTrackingMouthSmoothAlpha(this.trackingMouthSmoothAlpha);
        return faceAlgoConfig;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setAnimateRunningMode(boolean z10, boolean z11, boolean z12) {
        this.needHeadPose = z10;
        this.needSkeleton = z11;
        this.needTriggers = z12;
    }

    public void setAutoCalibrate(boolean z10) {
        this.autoCalibrate = z10;
    }

    public void setDebug(boolean z10) {
        this.debug = z10;
    }

    public void setEyeCloseProbThreshold(float f10) {
        this.eyeCloseProbThreshold = f10;
    }

    public void setFailureThreshold(int i10) {
        this.failureThreshold = i10;
    }

    public void setForceLost(boolean z10) {
        this.forceLost = z10;
    }

    public void setIsAnimojiMode(boolean z10) {
        this.isAnimojiMode = z10;
    }

    public void setMaxTrackingFace(int i10) {
        this.maxTrackingFace = i10;
    }

    public void setMirror(boolean z10) {
        this.mirror = z10;
    }

    public void setNeedExpression(boolean z10) {
        this.needExpression = z10;
    }

    public void setNeedHeadPose(boolean z10) {
        this.needHeadPose = z10;
    }

    public void setNeedRefineEyes(boolean z10) {
        this.needRefineEyes = z10;
        this.needRefineIris = z10;
    }

    public void setNeedRefineMouth(boolean z10) {
        this.needRefineMouth = z10;
    }

    public void setNeedSkeleton(boolean z10) {
        this.needSkeleton = z10;
    }

    public void setNeedTriggers(boolean z10) {
        this.needTriggers = z10;
    }

    public void setRunningMode(int i10) {
        this.runningMode = i10;
    }

    public void setTrackingMouthSmoothAlpha(float f10) {
        this.trackingMouthSmoothAlpha = f10;
    }

    public void setTrackingMouthThreshold(float f10) {
        this.trackingMouthThreshold = f10;
    }

    public void setTrackingRT(int i10) {
        this.trackingRotation = i10;
    }

    public void setTrackingSmoothAlpha(float f10) {
        this.trackingSmoothAlpha = f10;
    }

    public void setTrackingSmoothThreshold(float f10) {
        this.trackingSmoothThreshold = f10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.runningMode);
        parcel.writeInt(this.maxTrackingFace);
        parcel.writeInt(this.trackingRotation);
        parcel.writeInt(this.failureThreshold);
        parcel.writeFloat(this.minDetectionWidth);
        parcel.writeFloat(this.trackingSmoothAlpha);
        parcel.writeFloat(this.trackingSmoothThreshold);
        parcel.writeFloat(this.trackingMouthThreshold);
        parcel.writeFloat(this.trackingMouthSmoothAlpha);
        parcel.writeFloat(this.eyeCloseProbThreshold);
        parcel.writeByte(this.mirror ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAnimojiMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needRefineEyes ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needRefineIris ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needRefineMouth ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needHeadPose ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needSkeleton ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needTriggers ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needExpression ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forceLost ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.debug ? (byte) 1 : (byte) 0);
    }

    public FaceAlgoConfig(int i10, int i11, float f10, float f11) {
        this.runningMode = 0;
        this.maxTrackingFace = 1;
        this.minDetectionWidth = 100.0f;
        this.trackingMouthThreshold = -1.0f;
        this.trackingMouthSmoothAlpha = 0.0075f;
        this.eyeCloseProbThreshold = -1.0f;
        this.mirror = true;
        this.isAnimojiMode = false;
        this.needRefineEyes = false;
        this.needRefineIris = false;
        this.needHeadPose = true;
        this.needSkeleton = true;
        this.needTriggers = true;
        this.forceLost = false;
        this.needRefineMouth = false;
        this.needExpression = false;
        this.debug = false;
        this.trackingRotation = i10;
        this.failureThreshold = i11;
        this.trackingSmoothAlpha = f10;
        this.trackingSmoothThreshold = f11;
    }

    public FaceAlgoConfig(int i10) {
        this.runningMode = 0;
        this.maxTrackingFace = 1;
        this.failureThreshold = 5;
        this.minDetectionWidth = 100.0f;
        this.trackingSmoothAlpha = 0.1f;
        this.trackingSmoothThreshold = 1.0f;
        this.trackingMouthThreshold = -1.0f;
        this.trackingMouthSmoothAlpha = 0.0075f;
        this.eyeCloseProbThreshold = -1.0f;
        this.mirror = true;
        this.isAnimojiMode = false;
        this.needRefineEyes = false;
        this.needRefineIris = false;
        this.needHeadPose = true;
        this.needSkeleton = true;
        this.needTriggers = true;
        this.forceLost = false;
        this.needRefineMouth = false;
        this.needExpression = false;
        this.debug = false;
        this.trackingRotation = i10;
    }
}
