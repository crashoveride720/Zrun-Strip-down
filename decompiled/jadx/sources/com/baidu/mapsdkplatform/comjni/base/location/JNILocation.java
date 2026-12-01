package com.baidu.mapsdkplatform.comjni.base.location;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class JNILocation {
    public native boolean CoordinateEncryptEx(int i10, float f10, float f11, Bundle bundle, String str);

    public native int Create();

    public native int QueryInterface(int i10);

    public native int Release(int i10);
}
