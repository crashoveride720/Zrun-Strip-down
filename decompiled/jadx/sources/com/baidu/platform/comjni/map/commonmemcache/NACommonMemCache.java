package com.baidu.platform.comjni.map.commonmemcache;

import com.baidu.platform.comjni.NativeComponent;

/* JADX INFO: loaded from: classes3.dex */
public class NACommonMemCache extends NativeComponent {
    public NACommonMemCache() {
        create();
    }

    private static native long nativeCreate();

    private static native String nativeDecodeUsync(long j10, String str);

    private static native String nativeEnCrypt(long j10, String str);

    private static native String nativeEnCryptWithType(long j10, String str, String str2);

    private static native String nativeEnCryptWithUsync(long j10, String str);

    private static native String nativeGetKeyBundleString(long j10, String str);

    private static native String nativeGetKeyString(long j10, String str);

    private static native String nativeGetPhoneInfoBundle(long j10, boolean z10);

    private static native String nativeGetPhoneInfoUrl(long j10);

    private static native String nativeGetSataInfo(long j10, boolean z10, int i10, int i11);

    private static native void nativeIncCountOfPolicyCodes(long j10, int[] iArr, int i10);

    private static native void nativeInit(long j10, String str);

    private static native int nativeRelease(long j10);

    private static native void nativeSetAuthBlkBid(long j10, boolean z10, String[] strArr);

    private static native void nativeSetKeyBundle(long j10, String str, String str2);

    private static native void nativeSetKeyDouble(long j10, String str, double d10);

    private static native void nativeSetKeyFloat(long j10, String str, float f10);

    private static native void nativeSetKeyInt(long j10, String str, int i10);

    private static native void nativeSetKeyString(long j10, String str, String str2);

    /* JADX INFO: renamed from: a */
    public String m42499a(String str) {
        return nativeGetKeyBundleString(this.mNativePointer, str);
    }

    /* JADX INFO: renamed from: b */
    public void m42501b(String str) {
        nativeInit(this.mNativePointer, str);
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

    /* JADX INFO: renamed from: b */
    public void m42502b(String str, String str2) {
        nativeSetKeyBundle(this.mNativePointer, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m42500a(String str, String str2) {
        nativeSetKeyString(this.mNativePointer, str, str2);
    }
}
