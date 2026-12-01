package com.baidu.nplatform.comjni.engine;

import android.os.Bundle;
import com.baidu.navisdk.p169vi.VMsg;

/* JADX INFO: loaded from: classes3.dex */
public class AppEngine {
    private static final int eBundle = 0;

    public static boolean GetFlaxLength(Bundle bundle) {
        return JNIEngine.GetFlaxLength(bundle);
    }

    public static boolean InitEngine(Bundle bundle) {
        try {
            JNIEngine.initClass(new Bundle(), 0);
            return JNIEngine.InitEngine(bundle);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean StartSocketProc() {
        return JNIEngine.StartSocketProc();
    }

    public static boolean UnInitEngine() {
        try {
            return JNIEngine.UnInitEngine();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void despatchMessage(int i10, int i11, int i12) {
        VMsg.dispatchMessage(i10, i11, i12);
    }
}
