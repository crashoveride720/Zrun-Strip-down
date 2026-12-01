package com.baidu.p055ar.arplay.core.engine;

import android.content.SharedPreferences;
import android.util.Log;
import com.baidu.p055ar.C2925ab;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ARPDataInteraction implements ARPContent.InterfaceC2943a {
    private C2925ab mDataStore;
    private InterfaceC2946a mHtmlCallback;
    private InterfaceC2947b mInteraction = null;
    boolean mIsCaseCreated = false;
    public ByteBuffer mMaskBuffer;
    private InterfaceC2948c mVideoCallback;

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPDataInteraction$a */
    public interface InterfaceC2946a {
        /* JADX INFO: renamed from: e */
        boolean mo12997e(int i10, int i11);
    }

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPDataInteraction$b */
    public interface InterfaceC2947b {
        /* JADX INFO: renamed from: a */
        void mo12998a(float f10, float f11, float f12);
    }

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPDataInteraction$c */
    public interface InterfaceC2948c {
        /* JADX INFO: renamed from: a */
        void mo12994a(String str, int i10, String str2, String str3);
    }

    public static void onInteractionFinish(Object obj, float f10, float f11, float f12) {
        ARPDataInteraction aRPDataInteraction = (ARPDataInteraction) ((WeakReference) obj).get();
        if (aRPDataInteraction == null) {
            return;
        }
        aRPDataInteraction.onInteractionFinish(f10, f11, f12);
    }

    private static void updateVideoFrame(Object obj, String str, int i10, String str2, String str3) {
        ARPDataInteraction aRPDataInteraction = (ARPDataInteraction) ((WeakReference) obj).get();
        if (aRPDataInteraction == null) {
            return;
        }
        aRPDataInteraction.updateVideoFrame(str, i10, str2, str3);
    }

    public static boolean updateWebViewFrame(Object obj, int i10, int i11) {
        ARPDataInteraction aRPDataInteraction = (ARPDataInteraction) ((WeakReference) obj).get();
        if (aRPDataInteraction == null) {
            return false;
        }
        return aRPDataInteraction.updateWebViewFrame(i10, i11);
    }

    public void addAlgoType(int[] iArr, int i10) {
        nativeAddAlgoType(iArr, i10);
    }

    public void clearARMemory() {
        C2925ab c2925ab = this.mDataStore;
        if (c2925ab != null) {
            c2925ab.clearARMemory();
        }
    }

    public void clearAlgoCache() {
        nativeClearAlgoCache();
    }

    public void destroy() {
        nativeRelease();
    }

    public void destroyMockAlgoHandle(long j10) {
        nativeDestoryMockFaceAlgoHandle(j10);
    }

    public String getValue(int i10, String str) {
        C2925ab c2925ab = this.mDataStore;
        if (c2925ab != null) {
            return c2925ab.getValue(i10, str);
        }
        Log.e("ARPDataInteraction", "get value error!");
        return "";
    }

    public void initDataStore(SharedPreferences sharedPreferences) {
        if (this.mDataStore == null) {
            C2925ab c2925ab = new C2925ab();
            this.mDataStore = c2925ab;
            c2925ab.m12860a(sharedPreferences);
        }
    }

    public long mockFaceAlgoHandle(long j10, float[] fArr) {
        return nativeMockFaceAlgoHandle(j10, fArr);
    }

    public native void nativeAddAlgoType(int[] iArr, int i10);

    public native void nativeClearAlgoCache();

    public native void nativeDestoryMockFaceAlgoHandle(long j10);

    public native long nativeMockFaceAlgoHandle(long j10, float[] fArr);

    public native void nativeRelease();

    public native void nativeRemoveAlgoType(int[] iArr);

    public native void nativeSetAlgoDataHandle(long j10);

    public native void nativeSetAlgoHandle(long j10);

    public native void nativeSetFaceLandMark(long j10, int i10);

    public native void nativeSetFaceLandMarkFrameAcheMode(int i10);

    public native void nativeSetup(Object obj);

    public native void nativeUpdateAlgoDataToNode(int i10, int i11, ByteBuffer byteBuffer);

    @Override // com.baidu.p055ar.arplay.core.engine.ARPContent.InterfaceC2943a
    public void onCaseLoaded(boolean z10) {
        this.mIsCaseCreated = z10;
    }

    public void onGestureUpdate(int i10, long j10, int i11, float f10, float f11, float f12, float f13, int i12, float f14, float f15, float f16, float f17, int i13, float f18) {
        onGestureUpdateNative(i10, j10, i11, f10, f11, f12, f13, i12, f14, f15, f16, f17, i13, f18, false);
    }

    public native void onGestureUpdateNative(int i10, long j10, int i11, float f10, float f11, float f12, float f13, int i12, float f14, float f15, float f16, float f17, int i13, float f18, boolean z10);

    public void onGestureUpdateWithScaleFinish(int i10, long j10, int i11, float f10, float f11, float f12, float f13, int i12, float f14, float f15, float f16, float f17, int i13, float f18, boolean z10) {
        onGestureUpdateNative(i10, j10, i11, f10, f11, f12, f13, i12, f14, f15, f16, f17, i13, f18, z10);
    }

    public void onTouchUpdate(int i10, float f10, float f11, float f12, float f13, long j10, int i11, float f14) {
        onTouchUpdateNative(i10, f10, f11, f12, f13, j10, i11, f14);
    }

    public native void onTouchUpdateNative(int i10, float f10, float f11, float f12, float f13, long j10, int i11, float f14);

    public void removeAlgoType(int[] iArr) {
        nativeRemoveAlgoType(iArr);
    }

    public synchronized void setAlgoDataHandle(long j10) {
        nativeSetAlgoHandle(j10);
    }

    public void setFaceLandMarkFrameAcheMode(int i10) {
        nativeSetFaceLandMarkFrameAcheMode(i10);
    }

    public synchronized void setHtmlUpdateCallback(InterfaceC2946a interfaceC2946a) {
        this.mHtmlCallback = interfaceC2946a;
    }

    public void setInteraction(InterfaceC2947b interfaceC2947b) {
        this.mInteraction = interfaceC2947b;
    }

    public void setValue(int i10, String str, String str2) {
        C2925ab c2925ab = this.mDataStore;
        if (c2925ab != null) {
            c2925ab.setValue(i10, str, str2);
        } else {
            Log.e("ARPDataInteraction", "set value error!");
        }
    }

    public synchronized void setVideoUpdateCallback(InterfaceC2948c interfaceC2948c) {
        this.mVideoCallback = interfaceC2948c;
    }

    public void setup() {
        nativeSetup(new WeakReference(this));
    }

    public void updateAlgoDataToNode(int i10, int i11, byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        this.mMaskBuffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.put(bArr);
        nativeUpdateAlgoDataToNode(i10, i11, this.mMaskBuffer);
    }

    public void onInteractionFinish(float f10, float f11, float f12) {
        InterfaceC2947b interfaceC2947b = this.mInteraction;
        if (interfaceC2947b != null) {
            interfaceC2947b.mo12998a(f10, f11, f12);
        }
    }

    public void updateVideoFrame(String str, int i10, String str2, String str3) {
        InterfaceC2948c interfaceC2948c = this.mVideoCallback;
        if (interfaceC2948c == null || !this.mIsCaseCreated) {
            return;
        }
        interfaceC2948c.mo12994a(str, i10, str2, str3);
    }

    private static void setValue(Object obj, int i10, String str, String str2) {
        ARPDataInteraction aRPDataInteraction = (ARPDataInteraction) ((WeakReference) obj).get();
        if (aRPDataInteraction == null) {
            return;
        }
        aRPDataInteraction.setValue(i10, str, str2);
    }

    public boolean updateWebViewFrame(int i10, int i11) {
        InterfaceC2946a interfaceC2946a = this.mHtmlCallback;
        if (interfaceC2946a == null || !this.mIsCaseCreated) {
            return false;
        }
        return interfaceC2946a.mo12997e(i10, i11);
    }

    private static String getValue(Object obj, int i10, String str) {
        ARPDataInteraction aRPDataInteraction = (ARPDataInteraction) ((WeakReference) obj).get();
        return aRPDataInteraction == null ? "" : aRPDataInteraction.getValue(i10, str);
    }
}
