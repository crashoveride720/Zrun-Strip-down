package com.baidu.p055ar.mdl;

import android.content.res.AssetManager;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ARMdlInterfaceJNI {
    public static native int getVersion();

    public static native int initBodyKeyPoint(String str, String str2);

    public static native int initBodyKeyPointFromAssetDir(String str, String str2);

    public static native int initGesture(String str, String str2, String str3, int i10, int i11, float f10, float f11, float f12, int i12);

    public static native int initGestureFromAsset(String str, String str2, String str3, int i10, int i11, float f10, float f11, float f12, int i12);

    public static native int initHairSeg(String str);

    public static native int initHairSegFromAssetDir(String str);

    public static native int initHandSkeleton(String str, String str2);

    public static native int initHandSkeletonFromAsset(String str, String str2);

    public static native int initHeadSeg(String str);

    public static native int initHeadSegFromAsset(String str);

    public static native int initHumanSeg(String str, int i10, int[] iArr, boolean z10);

    public static native int initHumanSegFromAssetDir(String str, int i10, int[] iArr, boolean z10);

    public static native int initObjDetect(String str, String str2);

    public static native int initObjDetectFromAsset(String str, String str2);

    public static native int initPose(String str, String str2, String str3, int i10, float f10, float[] fArr, float[] fArr2);

    public static native int initPoseFromAsset(String str, String str2, String str3, int i10, float f10, float[] fArr, float[] fArr2);

    public static native int initSkySeg(String str);

    public static native int initSkySegFromAssetDir(String str);

    public static native int predictBodyKeyPoint(ByteBuffer byteBuffer, int i10, int i11, int i12, float[] fArr);

    public static native int predictGesture(ByteBuffer byteBuffer, int i10, int i11, int i12, boolean z10, float[] fArr);

    public static native int predictHairSeg(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, byte[] bArr, long j10);

    public static native float[] predictHandSkeleton(ByteBuffer byteBuffer, int i10, int i11, int i12, boolean z10);

    public static native int predictHandSkeletonByHandle(long j10, int i10);

    public static native int predictHeadSeg(long j10, boolean z10);

    public static native int predictHumanSeg(ByteBuffer byteBuffer, int i10, int i11, int i12, boolean z10, byte[] bArr, int[] iArr, long j10);

    public static native int predictObjDetect(ByteBuffer byteBuffer, int i10, int i11, int i12, boolean z10, float[] fArr);

    public static native int predictPose(ByteBuffer byteBuffer, int i10, int i11, int i12, boolean z10, float[] fArr);

    public static native int predictSkySeg(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, byte[] bArr, long j10);

    public static native int releaseBodyKeyPoint();

    public static native int releaseGesture();

    public static native int releaseHairSeg();

    public static native int releaseHandSkeleton();

    public static native int releaseHeadSeg();

    public static native int releaseHumanSeg();

    public static native int releaseObjDetect();

    public static native int releasePose();

    public static native int releaseSkySeg();

    public static native int setAssetManager(AssetManager assetManager);

    public static native int setCacheDir(String str);

    public static native int updateLastFaceInfo(long j10);
}
