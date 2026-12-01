package com.baidu.navisdk.jni.nativeif;

/* JADX INFO: loaded from: classes2.dex */
public final class JNISDKMap extends JniInterface {
    public JNISDKMap(long j10) {
        super(j10);
    }

    private final native boolean clearDIYImage(long j10, int i10);

    private final native boolean setDIYImageStatus(long j10, boolean z10, int i10);

    private final native boolean setDIYImageToMap(long j10, int i10, int i11, byte[] bArr, int i12, int i13, int i14);

    private final native boolean setPreOrderMode(long j10, boolean z10);

    public final boolean clearDIYImage(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return clearDIYImage(getJniEngineAddr(), i10);
    }

    public final boolean setDIYImageStatus(boolean z10, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setDIYImageStatus(getJniEngineAddr(), z10, i10);
    }

    public final boolean setDIYImageToMap(int i10, int i11, byte[] bArr, int i12, int i13, int i14) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setDIYImageToMap(getJniEngineAddr(), i10, i11, bArr, i12, i13, i14);
    }

    public final boolean setPreOrderMode(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setPreOrderMode(getJniEngineAddr(), z10);
    }
}
