package com.baidu.nplatform.comjni.engine;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class JNIEngine {
    public static native boolean GetFlaxLength(Bundle bundle);

    public static native boolean InitEngine(Bundle bundle);

    public static native boolean StartSocketProc();

    public static native boolean UnInitEngine();

    public static native int initClass(Object obj, int i10);

    public static native boolean removeUrlLog();

    public static native void setOpenLog(boolean z10);
}
