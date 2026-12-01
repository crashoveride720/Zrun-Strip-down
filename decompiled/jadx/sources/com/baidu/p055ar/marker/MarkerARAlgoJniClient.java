package com.baidu.p055ar.marker;

import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3149ga;
import com.baidu.p055ar.algo.FrameType;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.marker.model.TranslationPrior;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class MarkerARAlgoJniClient implements ILibLoader.InterfaceC3297c {
    private static final int ALGO_RESULT_CODE_INIT = -1;
    private static final int ALGO_RESULT_CODE_SUCCESS = 0;
    private InterfaceC3318a onAlgoSoLoadedComplteCallback;
    private long querySystemHandler = 0;
    private int isAlgoRelease = -1;

    /* JADX INFO: renamed from: com.baidu.ar.marker.MarkerARAlgoJniClient$a */
    public interface InterfaceC3318a {
        /* JADX INFO: renamed from: em */
        void mo14679em();

        /* JADX INFO: renamed from: en */
        void mo14680en();
    }

    public static String getVersion() {
        return nativeGetQueryVersion();
    }

    private native int nativeCreateQuerierSystem(long j10, int i10, int i11, float[] fArr, float[] fArr2, WorkType workType, TrackerType trackerType, String str, ReturnType returnType, int i12);

    private native int nativeGetFinalStepCount(long j10);

    private native int nativeGetLocationPoint(long j10, int[] iArr);

    private native int nativeGetPose(long j10, double[] dArr);

    private static native String nativeGetQueryVersion();

    private native float nativeGetStepLength(long j10);

    private native int nativeGetVpasSuccessCount(long j10);

    private native long nativeInitQuerySystem();

    private native int nativePauseSendingFrame(long j10);

    private native int nativeQueryFrame(long j10, byte[] bArr, double d10, float[] fArr, float[] fArr2, int i10, FrameType frameType);

    private native int nativeQueryFrameByteBuffer(long j10, ByteBuffer byteBuffer, double d10, float[] fArr, float[] fArr2, int i10, FrameType frameType);

    private native int nativeRelease(long j10);

    private native int nativeReset(long j10);

    private native int nativeResumeSendingFrame(long j10);

    private native int nativeTrackFrame(long j10, byte[] bArr, int i10, int i11, float[] fArr, float[] fArr2, double d10, float[] fArr3, float[] fArr4, TrackerStatus trackerStatus, double[] dArr, int i12, FrameType frameType);

    private native int nativeTrackFrame2(long j10, byte[] bArr, int i10, int i11, float[] fArr, float[] fArr2, double d10, float[] fArr3, float[] fArr4, TrackerStatus trackerStatus, double[] dArr, TranslationPrior translationPrior, float[] fArr5, int i12, FrameType frameType);

    private native int nativeTrackFrame3(long j10, byte[] bArr, int i10, int i11, float[] fArr, float[] fArr2, double d10, float[] fArr3, float[] fArr4, TrackerStatus trackerStatus, double[] dArr, float[] fArr5, int i12, FrameType frameType);

    private native int nativeVpsChoice(long j10, int i10);

    private native int nativeVpsServerReceiver(long j10, byte[] bArr);

    private boolean timeEffect(TranslationPrior translationPrior) {
        return Math.abs(System.currentTimeMillis() - translationPrior.getTime()) <= 5000;
    }

    public int chooseMap(int i10) {
        long j10 = this.querySystemHandler;
        if (j10 == 0) {
            return -2;
        }
        return nativeVpsChoice(j10, i10);
    }

    public int createQuerierSystem(int i10, int i11, float[] fArr, float[] fArr2, int i12, TrackerType trackerType, String str, int i13) {
        long jNativeInitQuerySystem = nativeInitQuerySystem();
        this.querySystemHandler = jNativeInitQuerySystem;
        this.isAlgoRelease = -1;
        WorkType workType = WorkType.WORK_LOCALIZATION;
        if (i12 == 3) {
            workType = WorkType.WORK_NAVIGATION;
        }
        return nativeCreateQuerierSystem(jNativeInitQuerySystem, i10, i11, fArr, fArr2, workType, trackerType, str, ReturnType.RETURN_LONGTITUDE_LATITUDE_6DOF_POSE, i13);
    }

    public int getFinalStepCount() {
        long j10 = this.querySystemHandler;
        if (j10 == 0) {
            return -1;
        }
        return nativeGetFinalStepCount(j10);
    }

    public int getLocationPoint(double[] dArr) {
        long j10 = this.querySystemHandler;
        if (j10 == 0) {
            return -2;
        }
        return nativeGetPose(j10, dArr);
    }

    public float getStepLength() {
        long j10 = this.querySystemHandler;
        if (j10 == 0) {
            return -1.0f;
        }
        return nativeGetStepLength(j10);
    }

    public int getVpasSuccessCount() {
        long j10 = this.querySystemHandler;
        if (j10 == 0) {
            return -1;
        }
        return nativeGetVpasSuccessCount(j10);
    }

    public void loadSoLibs() {
        try {
            C3135fn.require("dumixar");
            InterfaceC3318a interfaceC3318a = this.onAlgoSoLoadedComplteCallback;
            if (interfaceC3318a != null) {
                interfaceC3318a.mo14679em();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            InterfaceC3318a interfaceC3318a2 = this.onAlgoSoLoadedComplteCallback;
            if (interfaceC3318a2 != null) {
                interfaceC3318a2.mo14680en();
            }
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
    public void onError() {
        InterfaceC3318a interfaceC3318a = this.onAlgoSoLoadedComplteCallback;
        if (interfaceC3318a != null) {
            interfaceC3318a.mo14680en();
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
    public void onReady() {
        InterfaceC3318a interfaceC3318a = this.onAlgoSoLoadedComplteCallback;
        if (interfaceC3318a != null) {
            interfaceC3318a.mo14679em();
        }
    }

    public boolean queryFrame(byte[] bArr, double d10, float[] fArr, float[] fArr2, int i10, FrameType frameType) {
        long j10 = this.querySystemHandler;
        return j10 != 0 && nativeQueryFrame(j10, bArr, d10, fArr, fArr2, i10, frameType) == 0;
    }

    public boolean receivProtoBuf(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            long j10 = this.querySystemHandler;
            if (j10 != 0 && nativeVpsServerReceiver(j10, bArr) == 0) {
                return true;
            }
        }
        return false;
    }

    public int release() {
        long j10 = this.querySystemHandler;
        if (j10 == 0) {
            return 0;
        }
        int iNativeRelease = nativeRelease(j10);
        this.isAlgoRelease = iNativeRelease;
        this.querySystemHandler = 0L;
        return iNativeRelease;
    }

    public boolean reset() {
        long j10 = this.querySystemHandler;
        return j10 != 0 && nativeReset(j10) == 0;
    }

    public void setOnAlgoSoLoadedComplteCallback(InterfaceC3318a interfaceC3318a) {
        this.onAlgoSoLoadedComplteCallback = interfaceC3318a;
    }

    public boolean trackFrameBytes(byte[] bArr, C3149ga c3149ga) {
        if (this.querySystemHandler != 0 && c3149ga != null && this.isAlgoRelease != 0) {
            TranslationPrior translationPriorM13814eo = c3149ga.m13814eo();
            if (translationPriorM13814eo != null && !timeEffect(translationPriorM13814eo)) {
                translationPriorM13814eo = null;
            }
            if (nativeTrackFrame2(this.querySystemHandler, bArr, c3149ga.getWidth(), c3149ga.getHeight(), c3149ga.getIntrinsics(), c3149ga.getDistort(), c3149ga.m13816eq(), c3149ga.m13817er(), c3149ga.getPose(), c3149ga.m13818es(), c3149ga.getMagnet(), translationPriorM13814eo, c3149ga.m13815ep(), c3149ga.m13819et(), c3149ga.m13820eu()) == 0) {
                return true;
            }
        }
        return false;
    }
}
