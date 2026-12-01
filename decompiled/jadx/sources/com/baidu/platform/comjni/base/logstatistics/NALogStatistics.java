package com.baidu.platform.comjni.base.logstatistics;

import com.baidu.platform.comjni.NativeComponent;

/* JADX INFO: loaded from: classes3.dex */
public class NALogStatistics extends NativeComponent {
    public NALogStatistics() {
        create();
    }

    public static native boolean nativeAddLog(long j10, int i10, int i11, String str, String str2, String str3);

    public static native long nativeCreate();

    public static native boolean nativeRegisterCallback(long j10);

    public static native int nativeRelease(long j10);

    public static native boolean nativeSave(long j10);

    /* JADX INFO: renamed from: a */
    public boolean m42466a(int i10, int i11, String str, String str2, String str3) {
        return nativeAddLog(this.mNativePointer, i10, i11, str, str2, str3);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.mNativePointer == 0) {
            return 0;
        }
        int iNativeRelease = nativeRelease(this.mNativePointer);
        this.mNativePointer = 0L;
        return iNativeRelease;
    }
}
